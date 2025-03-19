import * as vscode from 'vscode';
import * as path from 'path';
import * as fs from 'fs';

// 表示文件或目录的树节点
class FileSystemItem extends vscode.TreeItem {
    constructor(
        public readonly resourceUri: vscode.Uri,
        public readonly isDirectory: boolean
    ) {
        // 设置图标
        super(
            resourceUri,
            isDirectory
                ? vscode.TreeItemCollapsibleState.Collapsed
                : vscode.TreeItemCollapsibleState.None
        );

        // 设置标签为文件名
        this.label = path.basename(resourceUri.fsPath);

        this.contextValue = isDirectory ? 'directory' : 'file';

        // 对于文件，添加点击打开命令
        if (!isDirectory) {
            this.command = {
                command: 'vscode.open',
                title: 'Open File',
                arguments: [resourceUri]
            };
        }
    }
}

// TreeView 数据提供者
class FinderTreeDataProvider implements vscode.TreeDataProvider<FileSystemItem> {
    private _onDidChangeTreeData: vscode.EventEmitter<FileSystemItem | undefined | null | void> =
        new vscode.EventEmitter<FileSystemItem | undefined | null | void>();

    readonly onDidChangeTreeData: vscode.Event<FileSystemItem | undefined | null | void> =
        this._onDidChangeTreeData.event;

    constructor(private workspaceRoot: string | undefined) { }

    refresh(): void {
        this._onDidChangeTreeData.fire();
    }

    getTreeItem(element: FileSystemItem): vscode.TreeItem {
        return element;
    }

    async getChildren(element?: FileSystemItem): Promise<FileSystemItem[]> {
        // 如果没有打开工作区，则返回空
        if (!this.workspaceRoot && !element) {
            vscode.window.showInformationMessage('No workspace folder is open');
            return Promise.resolve([]);
        }

        // 获取目录路径
        const directoryPath = element
            ? element.resourceUri.fsPath
            : this.workspaceRoot;

        if (!directoryPath) {
            return Promise.resolve([]);
        }

        try {
            // 读取目录内容
            const files = await fs.promises.readdir(directoryPath);

            // 创建子项
            const children = await Promise.all(
                files.map(async file => {
                    const filePath = path.join(directoryPath, file);
                    const stat = await fs.promises.stat(filePath);
                    return new FileSystemItem(
                        vscode.Uri.file(filePath),
                        stat.isDirectory()
                    );
                })
            );

            // 文件夹优先排序
            return children.sort((a, b) => {
                if (a.isDirectory && !b.isDirectory) {
                    return -1;
                }
                if (!a.isDirectory && b.isDirectory) {
                    return 1;
                }
                return (a.label as string).localeCompare(b.label as string);
            });
        } catch (err) {
            vscode.window.showErrorMessage(`Error reading directory: ${err}`);
            return [];
        }
    }
}

export function activate(context: vscode.ExtensionContext) {
    // 获取当前工作区根目录
    const workspaceRoot = vscode.workspace.workspaceFolders
        ? vscode.workspace.workspaceFolders[0].uri.fsPath
        : undefined;

    // 创建数据提供者
    const finderProvider = new FinderTreeDataProvider(workspaceRoot);

    // 注册树视图
    const treeView = vscode.window.createTreeView('designpattern.finder', {
        treeDataProvider: finderProvider,
        showCollapseAll: true
    });

    // 注册刷新命令
    const refreshCommand = vscode.commands.registerCommand('finder.refresh', () => {
        finderProvider.refresh();
    });

    // 添加到订阅中
    context.subscriptions.push(treeView, refreshCommand);
}