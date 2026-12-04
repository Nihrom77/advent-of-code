package main.java.com.day2;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Part2 implements Resolver {
    public static void main(String[] args) {
        Utils.assertThat(new String[]{"rybryb"}, new Part2(), 32L);
        Utils.assertThat(new String[]{"vrvbvg"}, new Part2(), 33L);
        Utils.assertThat(new String[]{"groovyyoyo"}, new Part2(), 55L);
        Utils.assertThat(new String[]{"roygbvroygbvroygbv"}, new Part2(), 103L);


        Utils.assertThat(
                Utils.readInput("advent2026/src/main/java/com/day2/input.txt"),
                new Part2(),
                6397L
        );
    }


    /**
     * roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
     * <p>
     * r -> y
     * roygbv..roygbv
     * o -> o 6 distance
     * o -> r 5 distance
     * o -> v 4 distance
     * o -> b 3 distance
     * o -> g 2 distance
     * o -> y 1 distance
     * <p>
     * <p>
     * <p>
     * program rybryb
     * r -> y самый ли длинный путь? 1
     * r -> b
     * r -> r 6 steps, меняем [r, y->r, b, r->y, y, b]
     * <p>
     * <p>
     * rybryb -> rrbbyy
     * vrvbvg -> rvvvbg
     */
    public String rearrangeProgram(String program) {
        String s = "roygbv";

        //r -> 6
        //v -> 5
        String sCoded = "612345";

        int[] program1 = new int[program.length()];
        for (int i = 0; i < program.length(); i++) {
            int index = s.indexOf(program.charAt(i));
            program1[i] = sCoded.charAt(index);
        }


        String reProgram = IntStream.of(program1)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .map(num -> {
                    int index = sCoded.indexOf(num);
                    return "" + s.charAt(index);
                }).collect(Collectors.joining());


        return reProgram;
    }

    @Override
    public long resolve(String[] input) {
        String program = rearrangeProgram(input[0]);

        String s = "roygbv";
        int position = 0;
        int steps = 0;
        int totalSteps = 0;
        char prevChar = 'r';
        for (char c : program.toCharArray()) {
            String str = s.substring(s.indexOf(prevChar)) + s;
            int nextPosition = str.indexOf(c);
            if (nextPosition == 0) {
                //same symbols
                nextPosition = str.substring(1).indexOf(c) + 1;
            }
            steps += nextPosition - position;
            position = nextPosition;

            totalSteps += steps;
            prevChar = c;
        }

        return totalSteps;
    }
}
