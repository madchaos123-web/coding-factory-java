package gr.aueb.cf.ch13;

/**
 * This class implements the Singleton design pattern using lazy initialization.
 */
public class OnlyOneCodingFactoryLazy {

    public static OnlyOneCodingFactoryLazy instance;

    public static OnlyOneCodingFactoryLazy getInstance(){
        if (instance == null) {
            instance = new OnlyOneCodingFactoryLazy();
        }
        return instance;
    }
    public void doSomething() {
        System.out.println("Doing something...");
    }
}
