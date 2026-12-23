package gr.aueb.cf.ch13;

/**
 * This class implements the Singleton design pattern using eager initialization.
 */
public class OnlyOneCodingFactory {
    private final static OnlyOneCodingFactory instance = new OnlyOneCodingFactory();

    private OnlyOneCodingFactory() {
    }

    public static OnlyOneCodingFactory getInstance() {
        return instance;
    }
    public void doSomething() {
        System.out.println("Doing something...");
    }
}
