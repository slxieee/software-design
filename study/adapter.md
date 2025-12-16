# Adapter 模式结构

```mermaid
classDiagram
    class Target {
        <<Interface>>
        +request()
    }
    class Adapter {
        -adaptee: Adaptee
        +request()
    }
    class Adaptee {
        <<Interface>>
        +specificRequest()
    }
    
    Target <|.. Adapter
    Adaptee o-- Adapter
```

- 图示突出 `Adapter` 持有 `Adaptee` 引用并实现 `Target` 接口，内部完成协议转换。
- 客户端通过 `Target` 接口调用 `Adapter` ，无需感知 `Adaptee` 的原始方法签名。
