package main.java.com.day1;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.Arrays;

public class Part1Indexes implements Resolver {

    public static void main(String[] args) {

        String[] input = new String[]{"57", "57", "55", "57", "76", "78", "57", "45", "43", "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76"};
        Utils.assertThat(input, new Part1(), 186276);

        String[] input2 = Utils.readInput("advent2026/src/main/java/com/day1/input.txt");
        Utils.assertThat(input2, new Part1Indexes(), 225441216);

    }


    @Override
    public long resolve(String[] input) {

        int[] array = Arrays.stream(input)
                .map(Integer::parseInt)
                .mapToInt(i -> i)
                .toArray();


        int max = Arrays.stream(array).max().orElseThrow();
        int[] counts = new int[max + 1];

        for (int value : array) {
            counts[value]++;
        }


        int firstValue = -1, firstCount = 0;
        int secondValue = -1, secondCount = 0;
        int thirdValue = -1, thirdCount = 0;

        for (int value = 0; value < counts.length; value++) {
            int count = counts[value];
            if (count == 0) continue;

            if (count > firstCount) {
                thirdValue = secondValue;
                thirdCount = secondCount;
                secondValue = firstValue;
                secondCount = firstCount;
                firstValue = value;
                firstCount = count;
            } else if (count > secondCount) {
                thirdValue = secondValue;
                thirdCount = secondCount;
                secondValue = value;
                secondCount = count;
            } else if (count > thirdCount) {
                thirdValue = value;
                thirdCount = count;
            }
        }

        return (long) firstValue * secondValue * thirdValue;

    }

}
