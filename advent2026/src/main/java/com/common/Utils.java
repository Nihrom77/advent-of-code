package main.java.com.common;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

public final class Utils {

    private static final com.sun.management.ThreadMXBean TMX =
            (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();

    public static String[] readInput(String path) {
        try {
            return Files.readAllLines(Path.of(path)).toArray(new String[]{});
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void assertThat(String[] input, Resolver resolver, long expected) {
        long before = TMX.getCurrentThreadAllocatedBytes();
        long t1 = System.currentTimeMillis();

        long result = resolver.resolve(input);

        long t2 = System.currentTimeMillis();
        long after = TMX.getCurrentThreadAllocatedBytes();

        long used =  (after - before) / 1024;

        if (expected != result) {
            throw new RuntimeException("expected=" + expected + " get=" + result);
        } else {
            System.out.println("Processed " + expected + " in " + (t2 - t1) + "ms; Memmory: "+ used+"Kb");

        }
    }

}
