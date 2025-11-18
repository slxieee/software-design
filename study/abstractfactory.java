// 简洁的 Abstract Factory 模式示例（单文件演示）
// 抽象工厂接口
interface AbstractFactory {
    ProductA createProductA();
    ProductB createProductB();
}

// 产品 A 接口与具体实现
interface ProductA { void useA(); }
class ProductA1 implements ProductA { public void useA() { System.out.println("ProductA1 used"); } }
class ProductA2 implements ProductA { public void useA() { System.out.println("ProductA2 used"); } }

// 产品 B 接口与具体实现
interface ProductB { void useB(); }
class ProductB1 implements ProductB { public void useB() { System.out.println("ProductB1 used"); } }
class ProductB2 implements ProductB { public void useB() { System.out.println("ProductB2 used"); } }

// 具体工厂 1：创建一族产品 1
class Factory1 implements AbstractFactory {
    public ProductA createProductA() { return new ProductA1(); }
    public ProductB createProductB() { return new ProductB1(); }
}

// 具体工厂 2：创建另一族产品 2
class Factory2 implements AbstractFactory {
    public ProductA createProductA() { return new ProductA2(); }
    public ProductB createProductB() { return new ProductB2(); }
}

// 客户端示例（非 public，文件名可为 abstractfactory.java）
class AbstractFactoryDemo {
    public static void main(String[] args) {
        AbstractFactory f1 = new Factory1();
        ProductA a1 = f1.createProductA();
        ProductB b1 = f1.createProductB();
        a1.useA();
        b1.useB();

        AbstractFactory f2 = new Factory2();
        ProductA a2 = f2.createProductA();
        ProductB b2 = f2.createProductB();
        a2.useA();
        b2.useB();
    }
}
