package main.java.com.day4;

import main.java.com.common.Resolver;
import main.java.com.common.Utils;

public class Part1 implements Resolver {
    public static void main(String[] args) {
        var resolver = new Part1();
        Utils.assertThat(new String[]{
                        "rgbrgbrgbr",
                        "?rv",
                        "o??v???y",
                        "??bg?v??",
                        "??b?????",
                        "???",
                        "?v??v?"},
                resolver,
                17L
        );


        String[] input = Utils.readInput("advent2026/src/main/java/com/day4/input.txt");
        Utils.assertThat(input, resolver, 7947);
    }


    /**
     * Barcodes consist of an ordered list of any of six colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
     * the barcode printer charges money per instruction and not based on the length of the barcode being printed
     * <p>
     * rgbrgbrgbr -> rgbrgbrgbr expensive
     * shortest sequence of instructions possible
     * rgb -> rgbrgbrgbr (3 instruction)
     * the final gb or any future rgbs are cut off automatically
     * <p>
     * <p>
     * ?rv, contains an illegible color
     * подходит любой цвет, например, orv но нужно минимально, поэтому пусть будет vrv, она стоит (2)
     * <p>
     * o??v???y - (5) ovyvo -> ovyvoovy
     * <p>
     * ??bg?v?? -> (4) bvbg -> bvbgbvbg
     * <p>
     * ??b????? -> (1) b -> bbbbbbbb
     * <p>
     * ???? -> (1) b -> bbbb
     * <p>
     * input:
     * rgbrgbrgbr
     * ?rv
     * o??v???y
     * ??bg?v??
     * ??b?????
     * ???
     * <p>
     * output -> 3 + 2 + 5 + 4 + 1 + 1 = 16
     * <p>
     * <p>
     * o??v???y
     */
    @Override
    public long resolve(String[] input) {
        long total = 0;

        for (String str : input) {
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
