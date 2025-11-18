// 简洁的 Command 模式示例（放在同一文件以便演示）
// Command 接口：客户端通过 Invoker 调用 Command
interface Command {
    void execute();
}

// Receiver：真正执行操作的对象
class Receiver {
    void action() {
        System.out.println("Receiver: action performed");
    }
}

// 具体命令：把请求封装为对象，持有 Receiver 引用
class ConcreteCommand implements Command {
    private final Receiver receiver;

    public ConcreteCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.action();
    }
}

// Invoker：调用命令对象
class Invoker {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void invoke() {
        if (command != null) command.execute();
    }
}

// 演示类（非 public，文件名可为 command.java）
class CommandDemo {
    public static void main(String[] args) {
        Receiver receiver = new Receiver();
        Command cmd = new ConcreteCommand(receiver);

        Invoker invoker = new Invoker();
        invoker.setCommand(cmd);

        // 客户端通过 invoker 触发命令，解耦请求者与接收者
        invoker.invoke();
    }
}
