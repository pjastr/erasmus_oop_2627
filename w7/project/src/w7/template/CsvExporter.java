package w7.template;

public class CsvExporter extends Exporter {
    @Override
    protected String header(String[] columns) {
        return row(columns);
    }

    @Override
    protected String row(String[] values) {
        return String.join(";", values) + "\n";
    }
}
