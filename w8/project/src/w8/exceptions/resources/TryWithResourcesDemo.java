package w8.exceptions.resources;

public class TryWithResourcesDemo {
    public static void main(String[] args) {
        try (Resource file = new Resource("file");
             Resource net = new Resource("network")) {
            file.use(false);
            net.use(false);
        }                                        // closed in REVERSE order
        System.out.println("---");

        try (Resource db = new Resource("db")) {
            db.use(true);
        } catch (IllegalStateException e) {      // the resource is already closed
            System.out.println("catch: " + e.getMessage());
        } finally {
            System.out.println("finally");
        }
        System.out.println("---");

        Resource log = new Resource("log");
        try (log) {                              // Java 9: effectively final variable
            log.use(false);
        }
        // log = null;                           // error: variable log used as a try-with-
                                                 // resources resource neither final nor
                                                 // effectively final
    }
}
