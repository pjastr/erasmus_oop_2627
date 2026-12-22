package w7.template;

import java.util.List;

public class ExportDemo {
    public static void main(String[] args) {
        List<String[]> rows = List.of(
                new String[] {"name", "grade"},
                new String[] {"Anna", "5.0"},
                new String[] {"Piotr", "4.5"});

        Exporter[] exporters = {new CsvExporter(), new MarkdownExporter()};
        for (Exporter e : exporters) {
            System.out.print(e.export(rows));    // the same algorithm,
            System.out.println();                // different steps
        }
    }
}
