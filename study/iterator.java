import java.util.ArrayList;
import java.util.List;

// 极简 Iterator 模式示例（放在同一文件以便演示）
interface MyIterator<T> {
    boolean hasNext();
    T next();
}

interface MyAggregate<T> {
    MyIterator<T> iterator();
    void add(T item);
    int size();
}

class ConcreteIterator<T> implements MyIterator<T> {
    private final List<T> items;
    private int index = 0;

    public ConcreteIterator(List<T> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return index < items.size();
    }

    @Override
    public T next() {
        return items.get(index++);
    }
}

class ConcreteAggregate<T> implements MyAggregate<T> {
    private final List<T> items = new ArrayList<>();

    @Override
    public MyIterator<T> iterator() {
        return new ConcreteIterator<>(items);
    }

    @Override
    public void add(T item) {
        items.add(item);
    }

    @Override
    public int size() {
        return items.size();
    }
}

// 演示类（非 public，文件名可以是 iterator.java）
class IteratorDemo {
    public static void main(String[] args) {
        ConcreteAggregate<String> agg = new ConcreteAggregate<>();
        agg.add("one");
        agg.add("two");
        agg.add("three");

        MyIterator<String> it = agg.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
