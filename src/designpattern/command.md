# vscode 中的命令模式

# 命令模式简介
命令模式的结构如下:
```plantuml
@startuml
interface Command{
    +execute()
}

class ConcreteCommand implements Command{
    +execute()
    state
}
class Receiver{
    +action()
}
class Invoker{
}
Receiver <- ConcreteCommand
Invoker -> Command

note right of ConcreteCommand: receiver.action()

@enduml
```

# 在vscode中实现一个命令
示例代码是vscode中的一个刷新文件目录结构的命令，包括下面几个部分：

1. 构造和注册命令
```typescript
//extension.ts
const refreshCommand = vscode.commands.registerCommand('finder.refresh', () => {
    finderProvider.refresh();
});
context.subscriptions.push(saveSubscription);
```

2. 在命令面板中挂载命令（Invoker 1）

```json
    "menus": {
      "view/title": [
        {
          "command": "finder.refresh",
          "when": "view == designpattern.finder",
          "group": "navigation"
        }
      ],
      ....
    }
```

3. 在Finder视图菜单上挂载命令（Invoker 2）
```json
    "menus": {
      "view/title": [
        {
          "command": "finder.refresh",
          "when": "view == designpattern.finder",
          "group": "navigation"
        }
      ],
      ....
    }
```

# Command 模式分析

## Command Interface:
在VS Code中，使用了函数式的方式来实现命令模式。与传统命令模式的不同之处在于，这里没有设计一个命令接口，而是使用了函数类型。

上面的代码注册了一个命令，其中，() => { finderProvider.refresh() } 相当于实现了Command的execute()方法。

可以认为注册到命令表中的命令的接口是：

```typescript
interface Command {
    title: string;
    execute(): void;
    dispose(): void;
}
```


## ConcreteCommand

refreshCommand是这个接口的一个实现(ConcreteCommand)。

## Receiver
命令模式中的一个重要的角色：Receiver，在这里就是 finderProvider.refresh() 。


## Invoker
示例中命令有两个Invoker，分别位于Finder视图菜单上和命令面板上。

