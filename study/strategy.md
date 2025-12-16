# Strategy 模式结构

```mermaid
classDiagram
    class Strategy {
        <<Interface>>
        +doOperation(a, b)
    }
    class AddStrategy {
        +doOperation(a, b)
    }
    class SubtractStrategy {
        +doOperation(a, b)
    }
    class MultiplyStrategy {
        +doOperation(a, b)
    }
    class Context {
        -strategy: Strategy
        +setStrategy(Strategy)
        +executeStrategy(a, b)
    }
    
    Strategy <|.. AddStrategy
    Strategy <|.. SubtractStrategy
    Strategy <|.. MultiplyStrategy
    Context o-- Strategy
```

- 图示表达 `Context` 持有 `Strategy` 抽象，调用 `executeStrategy()` 时委托给具体策略。
- 客户端可在运行时通过 `setStrategy()` 替换算法，使行为可插拔而不用修改 `Context` 逻辑。
