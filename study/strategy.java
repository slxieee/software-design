// 简洁的 Strategy 模式示例（单文件演示）
// Strategy 接口：定义可互换的算法
interface Strategy {
    int doOperation(int a, int b);
}

// 具体策略 A：加法
class AddStrategy implements Strategy {
    @Override
    public int doOperation(int a, int b) { return a + b; }
}

// 具体策略 B：减法
class SubtractStrategy implements Strategy {
    @Override
    public int doOperation(int a, int b) { return a - b; }
}

// 具体策略 C：乘法
class MultiplyStrategy implements Strategy {
    @Override
    public int doOperation(int a, int b) { return a * b; }
}

// Context：持有一个 Strategy，并通过它执行算法
class Context {
    private Strategy strategy;

    public Context(Strategy strategy) { this.strategy = strategy; }

    public void setStrategy(Strategy strategy) { this.strategy = strategy; }

    public int executeStrategy(int a, int b) {
        return strategy.doOperation(a, b);
    }
}

// 演示类（非 public，文件名可为 strategy.java）
class StrategyDemo {
    public static void main(String[] args) {
        Context ctx = new Context(new AddStrategy());
        System.out.println("Add: " + ctx.executeStrategy(3, 4));

        ctx.setStrategy(new SubtractStrategy());
        System.out.println("Subtract: " + ctx.executeStrategy(10, 5));

        ctx.setStrategy(new MultiplyStrategy());
        System.out.println("Multiply: " + ctx.executeStrategy(6, 7));
    }
}
