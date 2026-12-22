package w9.iterators;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class MapIterationDemo {
    public static void main(String[] args) {
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("apples", 10);
        stock.put("pears", 0);
        stock.put("plums", 4);
        stock.put("figs", 0);

        for (String key : stock.keySet()) {      // keys only
            System.out.print(key + " ");
        }
        System.out.println();
        int total = 0;
        for (int amount : stock.values()) {      // values only
            total += amount;
        }
        System.out.println("total: " + total);   // total: 14

        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> e = it.next();
            if (e.getValue() == 0) {
                it.remove();                     // removes the entry from the map
            } else {
                e.setValue(e.getValue() * 2);    // changes the value in the map
            }
        }
        System.out.println(stock);               // {apples=20, plums=8}
        stock.values().removeIf(v -> v < 10);    // views write through
        System.out.println(stock);               // {apples=20}
    }
}
