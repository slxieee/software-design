import java.util.ArrayList;
import java.util.List;

// 极简 Composite 模式示例（单文件演示）
interface Component {
    void operation();
}

// 叶子节点：实际对象
class Leaf implements Component {
    private final String name;

    public Leaf(String name) { this.name = name; }

    @Override
    public void operation() {
        System.out.println("Leaf: " + name);
    }
}

// 组合节点：可以包含子组件
class Composite implements Component {
    private final String name;
    private final List<Component> children = new ArrayList<>();

    public Composite(String name) { this.name = name; }

    public void add(Component c) { children.add(c); }
    public void remove(Component c) { children.remove(c); }

    @Override
    public void operation() {
        System.out.println("Composite: " + name);
        for (Component c : children) {
            c.operation();
        }
    }
}

// 演示类（非 public，文件名可为 composite.java）
class CompositeDemo {
    public static void main(String[] args) {
        Composite root = new Composite("root");

        Leaf leaf1 = new Leaf("A");
        Leaf leaf2 = new Leaf("B");

        Composite sub = new Composite("sub");
        Leaf leaf3 = new Leaf("C");

        root.add(leaf1);
        root.add(sub);
        sub.add(leaf2);
        sub.add(leaf3);

        // 客户端通过 Component 接口调用，树状结构统一处理
        root.operation();
    }
}
