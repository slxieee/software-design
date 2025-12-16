# Command 模式结构

```mermaid
classDiagram
    class Command {
        <<Interface>>
        +execute()
    }
    class ConcreteCommand {
        -receiver: Receiver
        +execute()
    }
    class Receiver {
        +action()
    }
    class Invoker {
        -command: Command
        +setCommand(Command)
        +invoke()
    }
    
    Command <|.. ConcreteCommand
    Receiver o-- ConcreteCommand
    Invoker o-- Command
```

- 图示展示 `ConcreteCommand` 封装 `Receiver` 操作，`Invoker` 持有 `Command` 并调用 `execute()`。
- 客户端通过 `Invoker` 触发命令，`Receiver` 解耦执行逻辑，便于命令队列、撤销等扩展。
