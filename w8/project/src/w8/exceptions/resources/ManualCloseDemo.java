package w8.exceptions.resources;

public class ManualCloseDemo {
    static void work() {                         // the style before Java 7
        Resource r = new Resource("db", true);
        try {
            r.use(true);                         // throws "use failed"
        } finally {
            r.close();                           // throws "close failed"...
        }
    }

    public static void main(String[] args) {
        try {
            work();
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());   // close failed: db
        }                                        // "use failed" is lost!
    }
}
