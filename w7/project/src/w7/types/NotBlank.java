package w7.types;

public class NotBlank implements Validator {
    @Override
    public boolean isValid(String text) {
        return text != null && !text.isBlank();
    }
}
