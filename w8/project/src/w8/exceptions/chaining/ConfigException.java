package w8.exceptions.chaining;

public class ConfigException extends Exception {
    public ConfigException(String message, Throwable cause) {
        super(message, cause);                   // keeps the original exception
    }
}
