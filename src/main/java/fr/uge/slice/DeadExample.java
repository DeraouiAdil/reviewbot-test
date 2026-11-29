package fr.uge.slice;

public final class DeadExample {
    public static void check(int value) {
        if (value < 0) {
            new IllegalStateException("negative value");
        }
    }
}
