# Iterator 模式结构

```mermaid
classDiagram
    class MyAggregate {
        <<Interface>>
        +iterator()
        +add(T)
        +size()
    }
    class ConcreteAggregate {
        -items: List
        +iterator()
        +add(T)
        +size()
    }
    class MyIterator {
        <<Interface>>
        +hasNext()
        +next()
    }
    class ConcreteIterator {
        -items: List
        -index: int
        +hasNext()
        +next()
    }
    
    MyAggregate <|.. ConcreteAggregate
    MyIterator <|.. ConcreteIterator
    ConcreteAggregate o-- ConcreteIterator
```

- 图示展示聚合 (`ConcreteAggregate`) 提供 `iterator()`，返回 `ConcreteIterator` 用于顺序遍历。
- 客户端通过迭代器接口 `hasNext()/next()` 操作集合，而不暴露内部数据结构。
