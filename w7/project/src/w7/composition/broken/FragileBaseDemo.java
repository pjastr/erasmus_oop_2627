package w7.composition.broken;

import java.util.List;

public class FragileBaseDemo {
    public static void main(String[] args) {
        CountingSet set = new CountingSet();
        set.addAll(List.of("red", "green", "blue"));
        System.out.println(set.size());          // 3
        System.out.println(set.getAddCount());   // 6, not 3!
    }
}
