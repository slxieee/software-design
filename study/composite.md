# Composite 模式结构

```mermaid
classDiagram
    class Component {
        <<Interface>>
        +operation()
    }
    class Leaf {
        +operation()
    }
    class Composite {
        -children: List
        +add(Component)
        +remove(Component)
        +operation()
    }
    
    Component <|.. Leaf
    Component <|.. Composite
    Composite o-- Component
```

- 图示表达 `Composite` 和 `Leaf` 共享 `Component`，客户端统一调用 `operation()` 以递归展开操作。
- `Composite` 内部维护 `Component` 列表，能包含更多 `Composite` 或 `Leaf`，符合树形结构标准。
