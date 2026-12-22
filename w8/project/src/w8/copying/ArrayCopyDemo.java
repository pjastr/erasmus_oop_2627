package w8.copying;

import java.util.Arrays;

public class ArrayCopyDemo {
    static int[][] deepCopy(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();           // copy every row
        }
        return copy;
    }

    public static void main(String[] args) {
        int[][] grid = {{1, 2}, {3, 4}};

        int[][] shallow = grid.clone();          // a new array of the SAME rows
        shallow[0][0] = 99;
        System.out.println(Arrays.deepToString(grid));    // [[99, 2], [3, 4]]

        int[][] deep = deepCopy(grid);
        deep[1][1] = -1;
        System.out.println(Arrays.deepToString(grid));    // [[99, 2], [3, 4]]
        System.out.println(Arrays.deepToString(deep));    // [[99, 2], [3, -1]]

        int[] longer = Arrays.copyOf(grid[1], 4);         // other copying tools
        System.out.println(Arrays.toString(longer));      // [3, 4, 0, 0]
    }
}
