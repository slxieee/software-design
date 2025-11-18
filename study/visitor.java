// Visitor 设计模式示例 - 简单的报表生成系统

// 元素接口
interface Element {
    void accept(ElementVisitor visitor);
}

// 访问者接口
interface ElementVisitor {
    void visit(Book book);
    void visit(Video video);
    void visit(Game game);
}

// 具体元素类
/*
 * 元素类就要implements Element接口，实现accept方法
 */
class Book implements Element {
    private String title;
    private double price;

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    @Override // 实现accept方法
    public void accept(ElementVisitor visitor) {
        visitor.visit(this); // accept方法调用访问者的visit方法，并传入当前对象。
        // 之后visitor就可以直接操作传入的Book对象了。
    }
}

class Video implements Element {
    private String name;
    private double price;

    public Video(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void accept(ElementVisitor visitor) {
        visitor.visit(this);
    }
}

class Game implements Element {
    private String title;
    private double price;

    public Game(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void accept(ElementVisitor visitor) {
        visitor.visit(this);
    }
}

// 具体访问者类
class PriceVisitor implements ElementVisitor {
    private double totalPrice = 0;

    @Override
    public void visit(Book book) {
        totalPrice += book.getPrice();
    }

    @Override
    public void visit(Video video) {
        totalPrice += video.getPrice() * 1.1; // 视频增加10%税费
    }

    @Override
    public void visit(Game game) {
        totalPrice += game.getPrice() * 1.2; // 游戏增加20%税费
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}

class ReportVisitor implements ElementVisitor {
    @Override
    public void visit(Book book) {
        System.out.println("Book: " + book.getTitle() + " $" + book.getPrice());
    }

    @Override
    public void visit(Video video) {
        System.out.println("Video: " + video.getName() + " $" + video.getPrice());
    }

    @Override
    public void visit(Game game) {
        System.out.println("Game: " + game.getTitle() + " $" + game.getPrice());
    }
}

// 客户端
public class visitor {
    public static void main(String[] args) {
        // 创建商品集合
        Element[] elements = new Element[] {
            new Book("Java Guide", 49.99),
            new Video("Tutorial", 19.99),
            new Game("The Witcher", 59.99)
        };

        // 报表访问者
        ReportVisitor reporter = new ReportVisitor();
        System.out.println("=== 商品报表 ===");
        for (Element element : elements) {
            element.accept(reporter);
            // 每个元素调用accept，就相当于调用了reporter的visit方法，传入当前元素
        }

        // 价格访问者
        PriceVisitor pricer = new PriceVisitor();
        System.out.println("\n=== 计算总价（含税） ===");
        for (Element element : elements) {
            element.accept(pricer);
        }
        System.out.println("Total: $" + String.format("%.2f", pricer.getTotalPrice()));
    }
}
