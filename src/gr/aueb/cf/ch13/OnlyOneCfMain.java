package gr.aueb.cf.ch13;

public class OnlyOneCfMain {

    public static void main(String[] args) {
        OnlyOneCodingFactory factory = OnlyOneCodingFactory.getInstance();
        factory.doSomething();
    }
}
