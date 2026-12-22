package w7.composition;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

public class CountingSet {                       // composition: HAS a Set
    private final Set<String> items;
    private int addCount = 0;

    public CountingSet(Set<String> items) {      // any Set implementation
        this.items = Objects.requireNonNull(items);
    }

    public boolean add(String s) {
        addCount++;
        return items.add(s);                     // delegation
    }

    public boolean addAll(Collection<String> c) {
        addCount += c.size();
        return items.addAll(c);                  // calls items.add(),
    }                                            // not this.add()

    public boolean contains(String s) {
        return items.contains(s);
    }

    public int size() {
        return items.size();
    }

    public int getAddCount() {
        return addCount;
    }

    @Override
    public String toString() {
        return items.toString();
    }
}
