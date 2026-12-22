package w8.exceptions.resources;

public class Resource implements AutoCloseable {
    private final String name;
    private final boolean failOnClose;

    public Resource(String name) {
        this(name, false);
    }

    public Resource(String name, boolean failOnClose) {
        this.name = name;
        this.failOnClose = failOnClose;
        System.out.println("open " + name);
    }

    public void use(boolean fail) {
        System.out.println("use " + name);
        if (fail) {
            throw new IllegalStateException("use failed: " + name);
        }
    }

    @Override
    public void close() {                        // AutoCloseable: throws Exception,
        System.out.println("close " + name);     // here narrowed to nothing
        if (failOnClose) {
            throw new IllegalStateException("close failed: " + name);
        }
    }
}
