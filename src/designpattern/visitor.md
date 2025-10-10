
# TypeScript 中的 Visitor 模式

在命令中搜索 "Show Type Definitions",会显示一个下拉列表显示所有的类型。然后选中一个类型，IDE会定位到选择的类型。

## TypeScript AST Visitor 模式与传统面向对象 Visitor 模式的区别

在 <mcfile name="visitor.ts" path="/Users/zhangtiange/Courses/vscode-plugin/vscode-dp/src/designpattern/visitor.ts"></mcfile> 中的 `collectAllTypeAlias` 函数使用了 TypeScript AST Visitor 模式，这与传统的面向对象设计模式中的 Visitor 模式有以下主要区别：

### 1. 访问者角色不同
- **传统 Visitor 模式**：访问者是独立的类，实现 `Visitor` 接口，包含对每个元素类型的访问方法
- **TypeScript AST Visitor**：访问者是一个函数（`ts.Visitor` 类型），通过回调函数来处理不同类型的 AST 节点

### 2. 元素结构不同
- **传统 Visitor 模式**：元素类需要实现 `accept(visitor)` 方法，主动接受访问者
- **TypeScript AST Visitor**：AST 节点是被动被遍历的，由 TypeScript 编译器 API 控制遍历过程

### 3. 遍历控制方式不同
- **传统 Visitor 模式**：由客户端代码控制遍历顺序，显式调用元素的 `accept` 方法
- **TypeScript AST Visitor**：使用 `ts.visitNode` 和 `ts.visitEachChild` 函数进行递归遍历，遍历顺序由编译器 API 决定

### 4. 类型检查方式不同
- **传统 Visitor 模式**：通过方法重载来实现类型特定的处理
- **TypeScript AST Visitor**：使用 TypeScript 的类型守卫函数（如 `ts.isTypeAliasDeclaration`）来识别节点类型

### 5. 数据收集方式不同
- **传统 Visitor 模式**：访问者通常维护内部状态来收集信息
- **TypeScript AST Visitor**：通过闭包捕获外部变量（如 `typeDefinitions` 数组）来收集信息