# Observer 模式结构

```mermaid
classDiagram
    class Subject {
        <<Interface>>
        +register(Observer)
        +unregister(Observer)
        +notifyObservers()
    }
    class ConcreteSubject {
        -observers: List
        -state: String
        +setState(String)
        +getState()
        +register(Observer)
        +unregister(Observer)
        +notifyObservers()
    }
    class Observer {
        <<Interface>>
        +update(String)
    }
    class ConcreteObserver {
        -name: String
        +update(String)
    }
    
    Subject <|.. ConcreteSubject
    Observer <|.. ConcreteObserver
    ConcreteSubject o-- Observer
```

- 图示展示 `ConcreteSubject` 维护 `Observer` 列表并在状态变更时通知每一个订阅者。
- `ConcreteObserver` 实现 `update()` 接口，客户端可灵活添加/移除监听器，实现发布-订阅的解耦。
