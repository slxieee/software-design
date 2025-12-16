# Visitor 模式结构

```mermaid
classDiagram
    class Element {
        <<Interface>>
        +accept(ElementVisitor)
    }
    class Book {
        -title: String
        -price: double
        +accept(ElementVisitor)
    }
    class Video {
        -name: String
        -price: double
        +accept(ElementVisitor)
    }
    class Game {
        -title: String
        -price: double
        +accept(ElementVisitor)
    }
    class ElementVisitor {
        <<Interface>>
        +visit(Book)
        +visit(Video)
        +visit(Game)
    }
    class PriceVisitor {
        +visit(Book)
        +visit(Video)
        +visit(Game)
    }
    class ReportVisitor {
        +visit(Book)
        +visit(Video)
        +visit(Game)
    }
    
    Element <|.. Book
    Element <|.. Video
    Element <|.. Game
    ElementVisitor <|.. PriceVisitor
    ElementVisitor <|.. ReportVisitor
    Book --> ElementVisitor
```

- 图示表达每个 `Element` 都实现 `accept()`，将自身传递给 `ElementVisitor` 的相应 `visit()`。
- 通过独立的 `PriceVisitor` 和 `ReportVisitor`，在不改动元素类的前提下扩展新的操作，例如计价或报表输出。
