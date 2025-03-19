// The module 'vscode' contains the VS Code extensibility API
// Import the module and reference it with the alias vscode in your code below
import * as vscode from 'vscode';
import ts from 'typescript';
import { activate as activateFinder } from './designpattern/adapter';
import { activate as activateObserver } from './designpattern/observer';
// This method is called when your extension is activated
// Your extension is activated the very first time the command is executed
export function activate(context: vscode.ExtensionContext) {

	// Use the console to output diagnostic information (console.log) and errors (console.error)
	// This line of code will only be executed once when your extension is activated
	console.log('Congratulations, your extension "designpattern" is now active!');

	// The command has been defined in the package.json file
	// Now provide the implementation of the command with registerCommand
	// The commandId parameter must match the command field in package.json


	const helloWorldDisposable = vscode.commands.registerCommand('designpattern.helloWorld', () => {
		vscode.window.showInformationMessage('Hello World from designpattern!');
	});


	const showTypesDisposable = vscode.commands.registerCommand('designpattern.showTypes', async () => {
		let document: vscode.TextDocument;
		if (vscode.window.activeTextEditor?.document.languageId === 'typescript') {
			document = vscode.window.activeTextEditor.document;
		} else if (vscode.workspace.workspaceFolders) {
			const uri = vscode.Uri.parse(await vscode.window.showInputBox({
				prompt: 'Enter TypeScript file path',
				value: vscode.workspace.workspaceFolders[0].uri.path
			}) || '');
			document = await vscode.workspace.openTextDocument(uri);
		}
		else {
			return;
		}

		if (document.languageId !== 'typescript') {
			return;
		}

		const typeDefinitions = collectAllTypeAlias(document)

		const items = typeDefinitions.map(def => ({
			label: def.name,
			description: `(Line ${def.line})`,
			def
		}));

		const selected = await vscode.window.showQuickPick(items, {
			placeHolder: 'Select a type to navigate to its definition'
		});

		if (selected) {
			const editor = await vscode.window.showTextDocument(document);
			const position = document.positionAt(selected.def.pos);
			editor.selection = new vscode.Selection(position, position);
			editor.revealRange(new vscode.Range(position, position));
		}
	});
	context.subscriptions.push(helloWorldDisposable, showTypesDisposable);
	activateFinder(context);
	activateObserver(context);
}

function collectAllTypeAlias(document: vscode.TextDocument): Array<{ name: string, pos: number, line: number }> {
	const sourceCode = document.getText();
	const sourceFile = ts.createSourceFile(
		document.fileName,
		sourceCode,
		ts.ScriptTarget.Latest,
		true
	);
	const typeDefinitions: Array<{ name: string, pos: number, line: number }> = [];
	const visitor: ts.Visitor = (node) => {
		if (ts.isTypeAliasDeclaration(node)) {
			const line = document.positionAt(node.getStart()).line + 1;
			typeDefinitions.push({
				name: node.name.getText(),
				pos: node.getStart(),
				line
			});
		}
		return ts.visitEachChild(node, visitor, undefined);
	};

	ts.visitNode(sourceFile, visitor);
	return typeDefinitions
}

// This method is called when your extension is deactivated
export function deactivate() { }
