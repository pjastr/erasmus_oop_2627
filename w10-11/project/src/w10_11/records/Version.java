package w10_11.records;

import java.util.Comparator;

public record Version(int major, int minor, int patch) implements Comparable<Version> {
    private static final Comparator<Version> ORDER =        // lecture 8, now as a chain
            Comparator.comparingInt(Version::major)
                    .thenComparingInt(Version::minor)
                    .thenComparingInt(Version::patch);

    public static Version parse(String text) {
        String[] parts = text.split("\\.");
        return new Version(Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }

    @Override
    public int compareTo(Version other) {        // consistent with the generated equals()
        return ORDER.compare(this, other);
    }

    @Override
    public String toString() {                   // generated members can be overridden
        return major + "." + minor + "." + patch;
    }
}
