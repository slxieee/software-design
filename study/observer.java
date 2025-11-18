import java.util.ArrayList;
import java.util.List;

// 简洁的 Observer 模式示例（放在同一个文件中，便于演示）
interface Observer {
    void update(String message);
}

interface Subject {
    void register(Observer o);
    void unregister(Observer o);
    void notifyObservers();
}

class ConcreteSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String state;

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    @Override
    public void register(Observer o) {
        observers.add(o);
    }

    @Override
    public void unregister(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : new ArrayList<>(observers)) {
            o.update(state);
        }
    }
}

class ConcreteObserver implements Observer {
    private final String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received update: " + message);
    }
}

// 非 public 的演示类，文件名可以是 observer.java
class ObserverDemo {
    public static void main(String[] args) {
        ConcreteSubject subject = new ConcreteSubject();

        Observer a = new ConcreteObserver("Observer-A");
        Observer b = new ConcreteObserver("Observer-B");

        subject.register(a);
        subject.register(b);

        subject.setState("First event");
        subject.notifyObservers();

        subject.unregister(a);

        subject.setState("Second event");
        subject.notifyObservers();
    }
}
