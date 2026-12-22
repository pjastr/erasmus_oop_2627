package w9.inspiration;

public final class MaxOverloads {                // steps 1-3: one copy per type
    private MaxOverloads() {
    }

    public static int max(int[] values) {        // step 1: int[]
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        int best = values[0];
        for (int v : values) {
            if (v > best) {                      // > works only for numbers
                best = v;
            }
        }
        return best;
    }

    public static String max(String[] values) {  // step 2: String[]
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        String best = values[0];
        for (String v : values) {
            if (v.compareTo(best) > 0) {         // v > best: error: bad operand types
                best = v;                        // for binary operator '>'
            }
        }
        return best;
    }

    public static Integer max(Integer[] values) {   // step 3: Integer[]
        if (values.length == 0) {
            throw new IllegalArgumentException("empty array");
        }
        Integer best = values[0];
        for (Integer v : values) {
            if (v.compareTo(best) > 0) {         // the same code as for String!
                best = v;
            }
        }
        return best;
    }
    // ...and the next copies: Double[], Character[], LocalDate[], Student[], ...
}
