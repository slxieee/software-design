// 简洁的 Decorator 模式示例（放在同一文件以便演示）
// Component：定义要装饰的接口
interface Component {
    void operation();
}

// ConcreteComponent：被装饰的具体对象
class ConcreteComponent implements Component {
    @Override
    public void operation() {
        System.out.println("ConcreteComponent: operation");
    }
}

// Decorator：抽象装饰类，实现 Component 并持有一个 Component 引用
abstract class Decorator implements Component {
    protected final Component component;

    public Decorator(Component component) {
        this.component = component;
    }

    @Override
    public void operation() {
        component.operation();
    }
}

// 具体装饰器 A：在委托前后添加行为
class ConcreteDecoratorA extends Decorator {
    public ConcreteDecoratorA(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        super.operation();
        addedBehavior();
    }

    private void addedBehavior() {
        System.out.println("ConcreteDecoratorA: added behavior");
    }
}

// 具体装饰器 B：另一种附加行为
class ConcreteDecoratorB extends Decorator {
    public ConcreteDecoratorB(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("ConcreteDecoratorB: before");
        super.operation();
        System.out.println("ConcreteDecoratorB: after");
    }
}

// 演示类（非 public，文件名可为 decorator.java）
class DecoratorDemo {
    public static void main(String[] args) {
        Component core = new ConcreteComponent();

        // 用装饰器 A 包裹核心对象
        Component decoratedA = new ConcreteDecoratorA(core);

        // 再用装饰器 B 包裹上一步的结果（可以链式装饰）
        Component decoratedB = new ConcreteDecoratorB(decoratedA);

        // 客户端只通过 Component 接口调用，且感知不到装饰器的存在
        decoratedB.operation();
    }
}
