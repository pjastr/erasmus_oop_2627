package w7.composition.broken;

import java.util.Collection;
import java.util.HashSet;

public class CountingSet extends HashSet<String> {      // inheritance
    private int addCount = 0;                           // attempted additions

    @Override
    public boolean add(String s) {
        addCount++;
        return super.add(s);
    }

    @Override
    public boolean addAll(Collection<? extends String> c) {
        addCount += c.size();
        return super.addAll(c);                         // calls add() for
    }                                                   // each element!

    public int getAddCount() {
        return addCount;
    }
}
