package w7.types;

public class InterfaceExtendsDemo {
    static void copy(Input from, Output to) {    // needs only what it uses
        for (String line = from.readLine(); line != null; line = from.readLine()) {
            to.writeLine(line.toUpperCase());
        }
    }

    public static void main(String[] args) {
        Terminal source = new MemoryTerminal();
        Terminal target = new MemoryTerminal();
        source.writeLine("hello");
        source.writeLine("interfaces");

        copy(source, target);                    // Terminal is an Input
        System.out.println(target.readLine());   // HELLO  and an Output
        System.out.println(target.readLine());   // INTERFACES
        System.out.println(target instanceof Input);   // true
    }
}
