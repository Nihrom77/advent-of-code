package main.java.com.day5;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;

public class Part1 implements Resolver {

    public static void main(String[] args) {
        var resolver = new Part1();

        Utils.assertThat(new String[]{"[9] [*9] [/2] [1->9] [oct] [bksp]"},
                resolver,
                4268L
        );

        Utils.assertThat(Utils.readInput("advent2026/src/main/java/com/day5/input.txt"), resolver, 14373);
    }

    /**
     * 0, pushing [3] -> 3
     * 3, pushing [3] -> 33
     * 123, pushing [*11] -> 1353
     * 118, pushing [/7] -> 2 rounded down
     * 101, pushing [1->8] -> 808
     * 0, pushing [0->8] -> 8
     * 123, pushing [oct] -> 173 (octal representation)
     * 173, pushing [oct] -> 255
     * 26, pushing [bksp] -> 2 (removes the rightmost digit)
     * 7, pushing [bksp] -> 0 (removes the rightmost digit)
     * <p>
     * <p>
     * every number that they can reach with at most three button presses
     * <p>
     * <p>
     * example: buttons: [9] [*9] [/2] [1->9] [oct] [bksp]
     * <p>
     * все перестановки из 3х любых команд из набора, которые дают уникальные числа. Суммируем все числа.
     * 0: (no buttons pushed)
     * 1: [9][oct][bksp]
     * 2: [9][/2][/2]
     * 4: [9][/2]
     * 5: [9][oct][/2]
     * 8: [9][*9][bksp]
     * 9: [9]
     * 11: [9][oct]
     * 13: [9][oct][oct]
     * 36: [9][/2][*9]
     * 40: [9][*9][/2]
     * 49: [9][9][/2]
     * 81: [9][*9]
     * 89: [9][*9][1->9]
     * 99: [9][9]
     * 119: [9][oct][9]
     * 121: [9][*9][oct]
     * 143: [9][9][oct]
     * 729: [9][*9][*9]
     * 819: [9][*9][9]
     * 891: [9][9][*9]
     * 999: [9][9][9]
     */
    @Override
    public long resolve(String[] input) {

        Set<Long> uniqNums = new TreeSet<>();

        uniqNums.add(0L);
        Button[] buttons = Arrays.stream(input[0].split(" "))
                .map(Button::new)
                .toArray(Button[]::new);

        var list = pickButtons(buttons, 3);

        for (List<Button> miniProgram : list) {
            long currentNum = 0;
            for (Button button : miniProgram) {
                currentNum = button.apply(currentNum);
            }
            uniqNums.add(currentNum);
        }

        return uniqNums.stream()
                .mapToInt(Long::intValue)
                .sum();
    }

    public List<List<Button>> pickButtons(Button[] elements, int maxLength) {

        int n = elements.length;
        int[] idx = new int[maxLength];
        List<List<Button>> result = new ArrayList<>();

        int depth = 0;
        idx[0] = -1;

        while (depth >= 0) {
            idx[depth]++;

            if (idx[depth] == n) {      // варианты на этой позиции кончились
                depth--;                // шаг назад (аналог return)
                continue;
            }

            List<Button> combo = new ArrayList<>(depth + 1);
            for (int i = 0; i <= depth; i++) {
                combo.add(elements[idx[i]]);
            }
            result.add(combo);

            if (depth + 1 < maxLength) { // шаг вглубь (аналог рекурсивного вызова)
                depth++;
                idx[depth] = -1;
            }
        }
        return result;
    }

    private static class Button {
        private final Function<Long, Long> function;
        private final String button;

        public Button(String button) {
            this.button = button;
            if (button.matches("\\[[1-9]\\]")) { //[A]
                long opNum = Long.parseLong(button.substring(1, 2));

                this.function = (Long num) -> {
                    if (num == 0) {
                        return opNum;
                    } else {
                        return num * 10 + opNum;
                    }
                };

            } else if (button.matches("\\[\\*[1-9]\\]")) {//[*A]
                long opNum = Long.parseLong(button.substring(2, 3));

                this.function = (Long num) -> {
                    if (num == 0) {
                        return 0L;
                    } else {
                        return num * opNum;
                    }
                };

            } else if (button.matches("\\[/[1-9]\\]")) {
                long opNum = Long.parseLong(button.substring(2, 3));
                this.function = (Long num) -> {
                    if (num == 0) {
                        return 0L;
                    } else {
                        return (long) Math.floor((double) num / opNum);
                    }
                };
            } else if (button.matches("\\[[0-9]\\-\\>[0-9]\\]")) {//[A->B]
                String a = button.substring(1, 2);
                String b = button.substring(4, 5);

                this.function = (Long num) -> Long.valueOf(String.valueOf(num).replace(a, b));
            } else if (button.equals("[oct]")) {
                this.function = (Long num) -> {
                    if (num == 0) {
                        return 0L;
                    } else {
                        return Long.parseLong(Long.toOctalString(num));
                    }
                };
            } else if (button.equals("[bksp]")) {

                this.function = (Long num) -> num / 10;
            } else {
                throw new RuntimeException("Unknown button: " + button);
            }
        }

        public Long apply(Long num) {
            return this.function.apply(num);
        }

        @Override
        public String toString() {
            return button;
        }
    }
}
