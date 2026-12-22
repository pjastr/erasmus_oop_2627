package w10_11.records;

import java.util.Objects;

public record Email(String value) {
    public Email {
        Objects.requireNonNull(value, "value");
        value = value.trim().toLowerCase();      // normalization: assigns the PARAMETER
        if (!value.contains("@")) {
            throw new IllegalArgumentException("not an e-mail: " + value);
        }
    }
}
