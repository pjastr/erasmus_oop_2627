package w8.exceptions.resources;

public class SuppressedDemo {
    public static void main(String[] args) {
        try (Resource r = new Resource("db", true)) {
            r.use(true);                         // the main exception
        } catch (IllegalStateException e) {      // close() also failed
            System.out.println("main: " + e.getMessage());
            for (Throwable s : e.getSuppressed()) {
                System.out.println("suppressed: " + s.getMessage());
            }
        }
    }
}
