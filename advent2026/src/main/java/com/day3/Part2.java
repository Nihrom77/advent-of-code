package main.java.com.day3;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

public class Part2 implements Resolver {
    public static void main(String[] args) {
        Resolver resolver = new Part2();

        Utils.assertThat(new String[]{
                        ".#...",
                        "....#",
                        ".....",
                        "#....",
                        "...#."},
                resolver,
                1L
        );
        Utils.assertThat(new String[]{
                        ".#..#",
                        "....#",
                        ".....",
                        "##..#",
                        "...#."},
                resolver,
                2L
        );

        Utils.assertThat(new String[]{
                        "..#..",
                        ".....",
                        "#...#",
                        ".....",
                        "..#.."},
                resolver,
                1L
        );

        Utils.assertThat(new String[]{
                        "....#..",
                        ".......",
                        "#......",
                        ".......",
                        "......#",
                        ".......",
                        "..#...."},
                resolver,
                1L
        );

        Utils.assertThat(new String[]{
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#"},
                resolver,
                6L
        );
        Utils.assertThat(new String[]{
                        "..#....",
                        "....#..",
                        ".#....#",
                        "...#...",
                        "#....#.",
                        "..#....",
                        "....#.."},
                resolver,
                6L
        );

        Utils.assertThat(new String[]{
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#"},
                resolver,
                5L
        );

        Utils.assertThat(new String[]{
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######"},
                resolver,
                196L
        );

        Utils.assertThat(
                Utils.readInput("advent2026/src/main/java/com/day3/input.txt"),
                resolver,
                1119L
        );
    }

    @Override
    public long resolve(String[] input) {
        int total = 0;

        for (int i = 0; i + 1 < input.length; i++) {//строки
            String line = input[i];

            for (int j = 0; j + 1 < line.length(); j++) {//столбцы
                char current = line.charAt(j);
                if (current == '#' && j + 1 != line.length()) {
                    //левый верхний угол квадрата

                    for (int k = j + 1; k < line.length(); k++) {
                        char rightUp = line.charAt(k);
                        //не повернутый квадрат сторона = k-j
                        if (rightUp == '#'
                            && i + k - j < input.length
                            && input[i + k - j].charAt(j) == '#'//нижний левый
                            && input[i + k - j].charAt(k) == '#') {//нижний правый
                            total++;

//                            System.out.println(total + ":");
//                            System.out.println("[" + i + "," + j + "]" + "  " + "[" + (i) + "," + k + "]");
//                            System.out.println("[" + (i + k - j) + "," + (j) + "]" + "  " + "[" + (i + k - j) + "," + (k) + "]");
//                            System.out.println();
                        }
                        //повернутый квадрат
                        for (int kN = 1; kN < line.length(); kN++) {//смещение вниз
                            //[i,j] //левый верхний
                            //[i+kN, k] //правый верхний
                            //[i + k - j, j-kN]//левый нижний
                            //[i + k - j + kN, k-kN]//правый нижний


                            if (input[i].charAt(j) == '#' //левый верхний
                                && i + kN < input.length
                                && input[i + kN].charAt(k) == '#'  //правый верхний
                                && i + k - j >= 0
                                && i + k - j < input.length
                                && i + k - j + kN >= 0
                                && i + k - j + kN < input.length
                                && j - kN >= 0
                                && j - kN < input.length
                                && k - kN >= 0
                                && k - kN < input.length
                                && input[i + k - j].charAt(j - kN) == '#'
                                && input[i + k - j + kN].charAt(k - kN) == '#') {


                                total++;
//                                System.out.println(total + ":");
//                                System.out.println("[" + i + "," + j + "]" + "  " + "[" + (i + kN) + "," + k + "]");
//                                System.out.println("[" + (i + k - j) + "," + (j - kN) + "]" + "  " + "[" + (i + k - j + kN) + "," + (k - kN) + "]");
//                                System.out.println();
                            }
                        }

                    }
                }
            }
        }
        return total;
    }
}
