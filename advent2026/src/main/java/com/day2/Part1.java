package main.java.com.day2;


import main.java.com.common.Resolver;
import main.java.com.common.Utils;

public class Part1 implements Resolver {

    public static void main(String[] args) {
        Utils.assertThat(
                new String[]{"obbvb"},
                new Part1(),
                16L
        );

        Utils.assertThat(
                Utils.readInput("advent2026/src/main/java/com/day2/input.txt"),
                new Part1(),
                3937
        );

    }

    /**
     * colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)
     * The robot starts at a red waypoint.
     * <p>
     * roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...
     * <p>
     * r -> o (1 step)
     * r -> r (6 steps)
     * <p>
     * Example:
     * input program: obbvb
     * ro: r -> o: 1 step (not position)
     * roygb: o -> b:  3 step
     * roygbvroygb: b -> b 6 steps
     * roygbvroygbv: b -> v 1 step
     * roygbvroygbvroygb v -> b 5 steps
     * <p>
     * total steps 1 + 3 + 6 + 1 + 5 = 16
     * <p>
     * A robot with program roygbv would travel a total distance of 11.
     * A robot with program vbgyor would travel a total distance of 30.
     * A robot with program vvvvvv would travel a total distance of 35.
     */
    @Override
    public long resolve(String[] input) {
        String program = input[0];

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
