# Command 模式

命令模式的结构如下:{{plantuml格式的类图}}

在VS Code中，使用了函数式的方式来实现命令模式。与传统命令模式的不同之处在于，没有设计一个命令接口，而是使用了函数类型。

```typescript
type Command = (...args: any[]) => any;
vscode.commands.registerCommand(string, Command) 生成了一个命令，同时也是一个函数。
```

```typescript
const refreshCommand = vscode.commands.registerCommand('finder.refresh', () => {
    finderProvider.refresh();
});
```

生成了一个命令，其中，() => { finderProvider.refresh() } 相当与定义了Command的execute()方法。

可以认为这个命令的接口是

```typescript
interface Command {
    title: string;
    execute(): void;
    dispose(): void;
}
```

refreshCommand是这个接口的一个实现。

命令模式中的一个重要的角色：Invoker，在这里就是 finderProvider.refresh() 。

在 package.json 中注册命令到特定的位置

1. 注册到Finder视图菜单上
```json
    "menus": {
      "view/title": [
        {
          "command": "finder.refresh",
          "when": "view == designpattern.finder",
          "group": "navigation@1"
        }
      ],
      ....
    }
```

1. 注册到命令面板
```json
    "commands": [
      {
        "command": "finder.refresh",
        "title": "Refresh Finder"
      }
    ]
```

