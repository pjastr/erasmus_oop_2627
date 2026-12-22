package w7.types;

import java.util.ArrayList;
import java.util.List;

public class MemoryTerminal implements Terminal {   // must implement all 3 methods
    private final List<String> lines = new ArrayList<>();

    @Override
    public String readLine() {
        return lines.isEmpty() ? null : lines.removeFirst();
    }

    @Override
    public void writeLine(String text) {
        lines.add(text);
    }

    @Override
    public void clear() {
        lines.clear();
    }
}
