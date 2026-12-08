package main.java.com.day5;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;

public class Part2 implements Resolver {

    public static void main(String[] args) {
        var resolver = new Part2();

        Utils.assertThat(new String[]{"[9] [*9] [/2] [1->9] [oct] [bksp]"},
                resolver,
                35332647L
        );


        Utils.assertThat(Utils.readInput("advent2026/src/main/java/com/day5/input.txt"), resolver, 41386628);
    }

    /**
     * the fancy microwave's screen can only display at most four digits
     * 4096, pushing [*2] ->  8192
     * 8192 pushing  [*2] ->  8192
     * <p>
     * any number of button presses
     */
    @Override
    public long resolve(String[] input) {

        Button[] elements = Arrays.stream(input[0].split(" "))
                .map(Button::new)
                .toArray(Button[]::new);

        Set<Long> uniqNums = new TreeSet<>();
        for (var root : elements) {
            tree(List.of(root), elements, uniqNums);
        }
        return uniqNums.stream()
                .mapToInt(Long::intValue)
                .sum();

    }

    private void tree(List<Button> chain, Button[] elements, Set<Long> uniqNums) {
        long newNum = computeButtons(chain);
        if (newNum > 9999 || uniqNums.contains(newNum)) {
            return;
        } else {
            uniqNums.add(newNum);
            for (var button : elements) {
                var newChain = new ArrayList<>(chain);
                newChain.add(button);
                tree(newChain, elements, uniqNums);
            }
        }

    }


    private Long computeButtons(List<Button> buttons) {
        long currentNum = 0;
        for (Button button : buttons) {
            currentNum = button.apply(currentNum);
        }
        return currentNum;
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
