package w10_11.records;

import java.util.List;

public record LeakyCourse(String name, List<String> students) {
}                                                // no copy: shares the caller's list
