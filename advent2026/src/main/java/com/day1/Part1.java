package main.java.com.day1;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.Comparator;
import java.util.stream.Stream;

public class Part1 implements Resolver {

    public static void main(String[] args) {
        String[] input = new String[]{"57", "57", "55", "57", "76", "78", "57", "45", "43", "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76"};
        Utils.assertThat(input, new Part1(), 186276);

        String[] input2 = Utils.readInput("advent2026/src/main/java/com/day1/input.txt");
        Utils.assertThat(input2, new Part1(), 225441216);
    }

    /**
     * Analyze your list of IDs. What do you get if you multiply together the three IDs which appear most often?
     *
     * @return
     */
    @Override
    public long resolve(String[] rows) {

        int n = 3;//ищем 3 самых повторяющихся элемента массива.
        int[][] top = new int[rows.length][2];
        var list = Stream.of(rows)
                .map(Integer::parseInt)
                .sorted()
                .toList();
        int prev = -1;
        int k = -1;//уникальные значения

        for (int current : list) {
            if (current != prev) {
                k++;
                top[k][0] = current;
                top[k][1] = 1;
            } else {
                top[k][1] = top[k][1] + 1;
            }

            prev = current;
        }

        //сортирует top по второму индексу
        int topN = Stream.of(top)
                .sorted(Comparator.comparingInt((int[] t) -> t[1]).reversed())
                .limit(n)
                .map(i -> i[0])
                .reduce(1, (i, j) -> i * j);

        return topN;
    }
}
