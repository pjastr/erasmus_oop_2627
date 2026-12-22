package w8.comparing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VersionDemo {
    public static void main(String[] args) {
        List<String> texts = new ArrayList<>(List.of("1.9.0", "1.10.0", "1.2.3", "1.10.0"));
        List<Version> versions = new ArrayList<>();
        for (String t : texts) {
            versions.add(Version.parse(t));
        }

        Collections.sort(texts);                 // String order: char by char
        Collections.sort(versions);              // Version order: number by number
        System.out.println(texts);               // [1.10.0, 1.10.0, 1.2.3, 1.9.0]
        System.out.println(versions);            // [1.2.3, 1.9.0, 1.10.0, 1.10.0]

        Version v = Version.parse("1.10.0");
        System.out.println(v.compareTo(Version.parse("1.10.0")) == 0);   // true
        System.out.println(v.equals(Version.parse("1.10.0")));            // true
    }
}
