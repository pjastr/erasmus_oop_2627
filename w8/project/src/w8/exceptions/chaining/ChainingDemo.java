package w8.exceptions.chaining;

public class ChainingDemo {
    public static void main(String[] args) {
        try {
            ConfigLoader.load("app.properties");
        } catch (ConfigException e) {
            System.out.println(e.getMessage());               // high level
            Throwable cause = e.getCause();
            System.out.println("cause: " + cause.getClass().getName()
                    + ": " + cause.getMessage());             // low level
            e.printStackTrace(System.out);                    // ... Caused by: ...
        }
    }
}
