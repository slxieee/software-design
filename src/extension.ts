// The module 'vscode' contains the VS Code extensibility API
// Import the module and reference it with the alias vscode in your code below
import * as vscode from 'vscode';
import { activate as activateCommand } from './designpattern/command';
import { activate as activateFinder } from './designpattern/adapter';
import { activate as activateObserver } from './designpattern/observer';
import { activate as activateVisitor } from './designpattern/visitor';
import { activate as activateDecorator } from './designpattern/decorator';
// This method is called when your extension is activated
// Your extension is activated the very first time the command is executed
export function activate(context: vscode.ExtensionContext) {

	activateDecorator(context);
	activateVisitor(context);
	activateCommand(context);
	activateFinder(context);
	activateObserver(context);
}
// This method is called when your extension is deactivated
export function deactivate() { }
