package w8.exceptions.basics;

public class FinallyPitfallsDemo {
    @SuppressWarnings("finally")
    static int overrideReturn() {
        try {
            return 1;
        } finally {
            return 2;                            // replaces the result
        }
    }

    @SuppressWarnings("finally")
    static String swallow() {
        try {
            throw new IllegalStateException("important");
        } finally {
            return "ok?";                        // the exception is LOST
        }
    }

    static int changeVariable() {
        int x = 1;
        try {
            return x;                            // the value 1 is saved here
        } finally {
            x = 99;                              // does not change the result
        }
    }

    public static void main(String[] args) {
        System.out.println(overrideReturn());    // 2
        System.out.println(swallow());           // ok?
        System.out.println(changeVariable());    // 1
    }
}
