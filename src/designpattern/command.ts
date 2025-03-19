import * as vscode from 'vscode';

const helloWorldDisposable = vscode.commands.registerCommand('designpattern.helloWorld', () => {
    vscode.window.showInformationMessage('Hello World from designpattern!');
});

export function activate(context: vscode.ExtensionContext) {
    context.subscriptions.push(helloWorldDisposable);
}
