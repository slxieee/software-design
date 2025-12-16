# Abstract Factory 模式结构

```mermaid
classDiagram
    class AbstractFactory {
        <<Interface>>
        +createProductA()
        +createProductB()
    }
    class Factory1 {
        +createProductA()
        +createProductB()
    }
    class Factory2 {
        +createProductA()
        +createProductB()
    }
    class ProductA1
    class ProductA2
    class ProductB1
    class ProductB2
    
    AbstractFactory <|.. Factory1
    AbstractFactory <|.. Factory2
    ProductA1 <-- Factory1
    ProductB1 <-- Factory1
    ProductA2 <-- Factory2
    ProductB2 <-- Factory2
```

- 图示说明：`AbstractFactory` 定义创建同一产品族的接口，`Factory1/Factory2` 分别生产 `ProductA1/ProductB1` 和 `ProductA2/ProductB2`。
- 运行时客户端可以通过 `AbstractFactory` 引用切换不同工厂，从而在不修改客户代码的前提下，获得一致的产品组合。
