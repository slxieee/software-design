# 设计模式学习指南

本文件夹包含 8 个常见的 Java 设计模式示例。以下为各模式的简要介绍。

## 1. Observer（观察者模式）
**原理**：定义一对多的依赖关系，当一个对象的状态改变时，所有依赖它的对象都会被通知并自动更新。

**核心角色**：
- Subject（主题）：持有观察者列表，状态变化时通知所有观察者
- Observer（观察者）：定义更新接口

**使用场景**：事件系统、消息通知、MVC 中的数据绑定等

---

## 2. Adapter（适配器模式）
**原理**：将一个不兼容的接口转换为客户端期望的接口，使不同接口的类能够协同工作。

**核心角色**：
- Target（目标接口）：客户端期望的接口
- Adaptee（已有类）：提供不兼容的接口
- Adapter（适配器）：转换 Adaptee 的接口为 Target

**使用场景**：复用遗留代码、第三方库集成、接口统一等

---

## 3. Command（命令模式）
**原理**：将请求封装成一个对象，以便参数化客户端不同的请求，队列化，记录日志，支持撤销等操作。

**核心角色**：
- Command（命令）：定义命令接口
- Receiver（接收者）：真正执行操作的对象
- Invoker（调用者）：持有命令对象，触发命令执行

**使用场景**：撤销/重做、事务处理、任务队列、宏操作等

---

## 4. Decorator（装饰者模式）
**原理**：动态给对象添加职责，比继承更灵活。通过包装的方式在不改变原对象的前提下扩展功能。

**核心角色**：
- Component（抽象组件）：被装饰的接口
- ConcreteComponent（具体组件）：原始对象
- Decorator（装饰器）：实现 Component 并持有一个 Component 引用，在调用前后添加行为

**使用场景**：I/O 流包装、权限检查、日志记录、功能增强等

---

## 5. Iterator（迭代器模式）
**原理**：提供一种方法顺序访问一个集合对象的元素，而无需暴露该对象的底层表示。

**核心角色**：
- Iterator（迭代器）：定义遍历接口（hasNext、next）
- Aggregate（集合）：定义创建迭代器的接口
- ConcreteIterator / ConcreteAggregate：具体实现

**使用场景**：遍历集合、Java 的 Iterator 接口、For-each 循环等

---

## 6. Composite（组合模式）
**原理**：将对象组合成树状结构以表示"部分-整体"的层次关系，让客户端以统一的方式处理单个对象和组合对象。

**核心角色**：
- Component（抽象组件）：定义统一接口
- Leaf（叶子节点）：没有子元素的对象
- Composite（组合节点）：可以包含子元素

**使用场景**：文件系统、UI 组件树、菜单嵌套结构等

---

## 7. Abstract Factory（抽象工厂模式）
**原理**：提供一个创建一族相关或相互依赖对象的接口，而无需指定它们具体的类。

**核心角色**：
- AbstractFactory（抽象工厂）：定义创建产品族的接口
- ConcreteFactory（具体工厂）：实现创建一族具体产品
- Product（产品）：抽象产品

**使用场景**：跨平台 UI 库、数据库驱动切换、主题系统等

---

## 8. Strategy（策略模式）
**原理**：定义一族算法，将每个算法封装起来，并让它们可以互换。让算法独立于使用它的客户端。

**核心角色**：
- Strategy（策略）：定义算法接口
- ConcreteStrategy（具体策略）：实现具体算法
- Context（环境）：持有一个 Strategy，通过它执行算法

**使用场景**：支付方式选择、排序算法切换、登陆策略等

---

## 快速运行示例

每个示例都包含 `Demo` 类，可通过以下方式编译并运行：

```bash
# 编译所有文件
javac *.java

# 运行某个示例（如 Observer）
java ObserverDemo

# 运行所有示例
java ObserverDemo && java AdapterDemo && java CommandDemo && java DecoratorDemo && java IteratorDemo && java CompositeDemo && java AbstractFactoryDemo && java StrategyDemo
```

---

## 小结

- **创建型**：Abstract Factory、Builder（未列）、Singleton（未列）等，关注对象的创建
- **结构型**：Adapter、Decorator、Composite 等，关注对象之间的组合
- **行为型**：Observer、Command、Iterator、Strategy 等，关注对象之间的交互和职责分配

这 8 个模式是最常用和最基础的设计模式，掌握它们有助于写出更灵活、可维护的代码。
