package DesignParrten;

public class singleTonExample {
    // Eager initialization 즉시 초기화
    private static final singleTonExample INSTANCE = new Singleton();;

    // Private constructor to prevent instantiation
    private singleTonExample() {}
    pulbic static singleTonExample getInstance() {
        return INSTANCE;
    }
}
