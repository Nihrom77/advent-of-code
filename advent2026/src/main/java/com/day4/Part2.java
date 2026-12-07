package main.java.com.day4;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

public class Part2 implements Resolver {

    public static void main(String[] args) {
        var resolver = new Part2();
        Utils.assertThat(new String[]{
                        "rro??",
                        "?g",
                        "?g???",
                        "??r?????",
                        "??g?",
                        "??",
                        "yy?v?o",
                        "???v",
                        "b?g??",
                        "?y??v?or",
                        "????r?o",
                        "??",
                        "?????",
                        "?r??v?r"},
                resolver,
                16L
        );


        String[] input = Utils.readInput("advent2026/src/main/java/com/day4/input.txt");
        Utils.assertThat(input, resolver, 1759);
    }

    @Override
    public long resolve(String[] input) {

        StringBuilder builder = new StringBuilder();

        for (String str : input) {
            builder.append(str);
        }

        return resolveIn(builder.toString());
    }

    public long resolveIn(String str) {
        long total = 0;

        if (str.matches("[\\?]*")) {//Вся строка из ???
            total += 1;
        } else if (isOnlyOneChar(str)) { //одна любая буква, но может повторяться, например ?y????y?
            total += 1;

        } else {

            for (int n = 2; n < str.length() + 1; n++) {
                String[] arrN = splitByLength(str, n);
                boolean isOk = isSubStringEquals(arrN);
                if (isOk) {
                    total += n;
                    break;
                }
            }
        }

        return total;
    }

    /**
     * "1234567", 3 -> [123, 456, 7??]
     */
    public String[] splitByLength(String s, int n) {

        int len = s.length();
        int count = (len + n - 1) / n;
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            int from = i * n;
            int to = Math.min(from + n, len);
            String part = s.substring(from, to);

            if (part.length() < n) {
                part = part + "?".repeat(n - part.length());
            }
            result[i] = part;
        }
        return result;
    }

    /**
     * rgb
     * rgb
     * r??
     * значения в столбиках должны совпадать, либо быть ?
     * r = r = r
     * g = g = ?
     * b = b = ?
     * <p>
     * <p>
     * Строки - элементы массива точно все одинаковой длины
     */
    public boolean isSubStringEquals(String[] arr) {
        for (int i = 0; i < arr[0].length(); i++) {
            StringBuilder b = new StringBuilder();
            for (int j = 0; j < arr.length; j++) {//столбцы
                char c = arr[j].charAt(i);
                if (c != '?') {
                    b.append(c);
                    if (b.length() > 1 && b.charAt(b.length() - 1) != b.charAt(b.length() - 2)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    boolean isOnlyOneChar(String str) {
        char c = '-';

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != '?' && c == '-') {
                c = str.charAt(i);
            } else if (str.charAt(i) != '?' && c != str.charAt(i)) {
                return false;
            }

        }
        return true;
    }
}
