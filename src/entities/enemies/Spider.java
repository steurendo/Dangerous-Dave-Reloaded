package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Spider extends MovingEntity {
    private static final int[][] STEPS = {
            {5, 3}, {2, 4}, {0, 5}, {-3, 4}, {-4, 4}, {-5, 3}, {-7, 2}, {-6, 2}, {-6, 1}, {-7, 1},
            {-8, -2}, {-5, -3}, {-6, -3}, {-7, -2}, {-7, -3}, {-5, -2}, {-7, -3}, {-6, -3}, {-7, -3}, {-9, -2},
            {-10, 0}, {-9, 1}, {-7, 2}, {-9, 2}, {-8, 3}, {-8, 0}, {-9, 0}, {-9, 1}, {-10, 2}, {-7, 0},
            {-3, -1}, {-2, -4}, {1, -4}, {3, -3}, {3, -1}, {3, -1}, {6, -2}, {8, -2}, {8, -1}, {11, -1},
            {14, -1}, {14, -2}, {15, 0}, {18, 0}, {17, 0}, {17, 1}, {14, 1}, {15, 1}, {10, 2}, {6, 2},
            {6, 2}
    };
    private static final double SCALE = 2;
    private static final int N = STEPS.length;
    private static final double[][] POINTS = new double[N][2];

    static {
        for (int n = 1; n < N; n++) {
            POINTS[n][0] = POINTS[n - 1][0] + STEPS[n - 1][0];
            POINTS[n][1] = POINTS[n - 1][1] + STEPS[n - 1][1];
        }
    }

    public Spider(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
    }

    @Override
    public double getShootReload() {
        return 3;
    }

    @Override
    public double getMovementDuration() {
        return 3.5;
    }

    @Override
    public PointD getMovementEquation(double t) {
        double position = t * N;
        int n = Math.min((int) position, N - 1);
        double f = position - n;
        return new PointD(
                catmullRom(n, 0, f),
                catmullRom(n, 1, f)
        ).scale(SCALE);
    }

    private static double catmullRom(int n, int c, double f) {
        double p0 = POINTS[(n + N - 1) % N][c], p1 = POINTS[n][c];
        double p2 = POINTS[(n + 1) % N][c], p3 = POINTS[(n + 2) % N][c];
        return p1 + 0.5 * f * ((p2 - p0) + f * ((2 * p0 - 5 * p1 + 4 * p2 - p3) + f * (3 * (p1 - p2) + p3 - p0)));
    }
}