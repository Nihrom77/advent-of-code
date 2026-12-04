package main.java.com.day1;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.Comparator;
import java.util.stream.Stream;

public class Part2 implements Resolver {
    public static void main(String[] args) {
        String[] input = Utils.readInput("advent2026/src/main/java/com/day1_SupplyIds/input-test.txt");
        Utils.assertThat(input, new Part2(), 193050);

        String[] input2 = Utils.readInput("advent2026/src/main/java/com/day1_SupplyIds/input.txt");
        Utils.assertThat(input2, new Part2(), 62025920);
    }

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
                .filter(t -> t[1] > 0)
                .sorted(Comparator.comparingInt((int[] t) -> t[1]))
                .limit(n)
                .map(i -> i[0])
                .reduce(1, (i, j) -> i * j);

        System.out.println(topN);

        return topN;
    }

}
