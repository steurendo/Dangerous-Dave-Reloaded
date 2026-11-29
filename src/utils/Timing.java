package utils;

public final class Timing {
    private static double scale = 1;

    private Timing() {
    }

    public static double scale() {
        return scale;
    }
    public static double step() {
        return Timing.scale() / 60;
    }

    public static void setFrameTime(double seconds) {
        scale = seconds * 60;
    }
}
