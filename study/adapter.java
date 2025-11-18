// 简洁的 Adapter 模式示例（放在同一文件以便演示）
// Target: 客户端期望的接口
interface Target {
    void request(); // 实现接口转接
}

// Adaptee: 已存在但接口不兼容的类
class Adaptee {
    void specificRequest() {
        System.out.println("Adaptee: specificRequest()");
    }
}

// Adapter: 将 Adaptee 的接口转换为 Target
class Adapter implements Target {
    private final Adaptee adaptee;

    public Adapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void request() {
        // 可以在这里做适配/转换逻辑
        adaptee.specificRequest();
    }
}

// 演示类（非 public，文件名可为 adapter.java）
class AdapterDemo {
    public static void main(String[] args) {
        Adaptee adaptee = new Adaptee();
        Target target = new Adapter(adaptee);

        // 客户端通过 Target 调用，不需要知道内部是 Adaptee
        target.request();
    }
}
