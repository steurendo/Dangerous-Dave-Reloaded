package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Hamburger extends MovingEntity {
    private static final int[][] STEPS = {
            {-6, 1}, {-4, 2}, {-4, 3}, {-3, 4}, {-1, 3}, {-4, 3}, {-3, 2}, {-5, 2}, {-2, 3}, {0, 4},
            {4, 2}, {5, 2}, {4, 1}, {3, 3}, {2, 5}, {5, 3}, {4, 2}, {6, 1}, {5, 0}, {5, -1},
            {4, -2}, {2, -3}, {1, -3}, {1, -3}, {3, -3}, {5, -1}, {3, -1}, {3, -2}, {2, -3}, {0, -3},
            {-3, -2}, {-5, -2}, {-7, -1}, {-3, -2}, {-2, -3}, {-1, -3}, {-2, -3}, {-3, -3}, {-4, -2}, {-5, 0}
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

    public Hamburger(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
    }

    @Override
    public double getShootReload() {
        return 3;
    }

    @Override
    public double getMovementDuration() {
        return 3;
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