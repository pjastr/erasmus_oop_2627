package w7.types;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;

public class SpecialInterfacesDemo {
    static String fastestWay(List<Integer> list) {
        return list instanceof RandomAccess      // marker: get(i) is O(1)
                ? "loop with get(i)" : "iterator";
    }

    public static void main(String[] args) {
        System.out.println(fastestWay(new ArrayList<>()));   // loop with get(i)
        System.out.println(fastestWay(new LinkedList<>()));  // iterator
        System.out.println("text" instanceof Serializable);  // true

        Validator v = new NotBlank();
        System.out.println(v.check("Java"));     // OK
        System.out.println(v.check("   "));      // invalid: '   '
    }
}
