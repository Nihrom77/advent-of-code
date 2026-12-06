package main.java.com.day3;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

public class Part1 implements Resolver {

    public static void main(String[] args) {
        Resolver resolver = new Part1();

        Utils.assertThat(new String[]{
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#"},
                resolver,
                1L
        );
        Utils.assertThat(new String[]{
                        ".#..#",
                        ".....",
                        ".....",
                        ".#..#",
                        "....."},
                resolver,
                1L
        );
        Utils.assertThat(new String[]{
                        "#..#",
                        ".##.",
                        ".##.",
                        "#..#"},
                resolver,
                2L
        );
        Utils.assertThat(new String[]{
                        "#.#.#",
                        ".....",
                        "#.#.#",
                        ".....",
                        "#.#.#"},
                resolver,
                5L
        );
        Utils.assertThat(new String[]{
                        "#####",
                        "#####",
                        "#####",
                        "#####",
                        "#####"},
                resolver,
                30L
        );


        Utils.assertThat(
                Utils.readInput("advent2026/src/main/java/com/day3/input.txt"),
                resolver,
                298L
        );

    }

    /**
     * all of the trees in the area (your puzzle input)
     * The map is a grid where each position either contains a tree (#) or just ground (.).
     * Your job is to count the number of times that four trees occur exactly at the four corners of a grid-aligned square.
     *
     * @param input
     * @return
     */
    @Override
    public long resolve(String[] input) {
        int total = 0;

        for (int i = 0; i + 1 < input.length; i++) {
            String line = input[i];

            for (int j = 0; j + 1 < line.length(); j++) {
                char current = line.charAt(j);
                if (current == '#' && j + 1 != line.length()) {
                    //левый верхний угол квадрата

                    for (int k = j + 1; k < line.length(); k++) {
                        char rightUp = line.charAt(k);
                        //сторона = k-j
                        if (rightUp == '#'
                            && i + k - j < input.length
                            && input[i + k - j].charAt(j) == '#'
                            && input[i + k - j].charAt(k) == '#') {
                            total++;
                        }
                    }
                }
            }
        }
        return total;
    }
}
