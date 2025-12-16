# Decorator 模式结构

```mermaid
classDiagram
    class Component {
        <<Interface>>
        +operation()
    }
    class ConcreteComponent {
        +operation()
    }
    class Decorator {
        -component: Component
        +operation()
    }
    class ConcreteDecoratorA {
        +operation()
    }
    class ConcreteDecoratorB {
        +operation()
    }
    
    Component <|.. ConcreteComponent
    Component <|.. Decorator
    Decorator <|.. ConcreteDecoratorA
    Decorator <|.. ConcreteDecoratorB
    Decorator o-- Component
```

- 图示强调装饰器继承 `Component` 并持有另一个 `Component`，形成可链式嵌套的组合。
- 客户端只依赖 `Component` 接口即可访问被装饰对象，同时可以动态叠加新行为。
