// The module 'vscode' contains the VS Code extensibility API
// Import the module and reference it with the alias vscode in your code below
import * as vscode from 'vscode';
import { activate as activateCommand } from './designpattern/command';
import { activate as activateFinder } from './designpattern/adapter';
import { activate as activateObserver } from './designpattern/observer';
import { activate as activateVisitor } from './designpattern/visitor';
// This method is called when your extension is activated
// Your extension is activated the very first time the command is executed
export function activate(context: vscode.ExtensionContext) {

	// Use the console to output diagnostic information (console.log) and errors (console.error)
	// This line of code will only be executed once when your extension is activated

	activateVisitor(context);
	activateCommand(context);
	activateFinder(context);
	activateObserver(context);
}
// This method is called when your extension is deactivated
export function deactivate() { }
