package w7.template;

import java.util.List;

public abstract class Exporter {
    public final String export(List<String[]> rows) {   // template method
        StringBuilder out = new StringBuilder();
        out.append(header(rows.getFirst()));
        for (String[] row : rows.subList(1, rows.size())) {
            out.append(row(row));
        }
        out.append(footer(rows.size() - 1));
        return out.toString();
    }

    protected abstract String header(String[] columns);  // required steps
    protected abstract String row(String[] values);

    protected String footer(int count) {                 // hook: optional step
        return "";
    }
}
