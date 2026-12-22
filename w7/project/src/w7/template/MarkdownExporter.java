package w7.template;

public class MarkdownExporter extends Exporter {
    @Override
    protected String header(String[] columns) {
        return row(columns) + "|---".repeat(columns.length) + "|\n";
    }

    @Override
    protected String row(String[] values) {
        return "| " + String.join(" | ", values) + " |\n";
    }

    @Override
    protected String footer(int count) {                 // uses the hook
        return "rows: " + count + "\n";
    }
}
