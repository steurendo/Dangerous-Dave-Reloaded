package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Beyblade extends MovingEntity {
    private static final int[][] STEPS = {
            {-6, -4}, {-8, -2}, {-11, 0}, {-14, 0}, {-10, 0}, {-11, 0}, {-11, 0}, {-10, 0}, {-9, 1}, {-5, 1},
            {-3, 2}, {-2, 2}, {-2, 4}, {-1, 5}, {0, 6}, {0, 6}, {1, 8}, {5, 6}, {11, 7}, {9, 6},
            {8, 9}, {2, 7}, {6, 5}, {4, 10}, {11, 6}, {15, 2}, {14, -2}, {11, -3}, {9, -8}, {4, -7},
            {1, -7}, {1, -8}, {0, -7}, {0, -7}, {0, -8}, {-1, -7}, {-3, -8}, {-3, -5}, {0, -5}, {-2, -5}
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

    public Beyblade(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
    }

    @Override
    public double getShootReload() {
        return 3;
    }

    @Override
    public double getMovementDuration() {
        return 2.5;
    }

    @Override
    public PointD getMovementEquation(double t) {
        double position = t * N;
        int n = Math.min((int) position, N - 1);
        double f = position - n; // avanzamento nel tratto n, da 0 a 1
        return new PointD(
                8 + catmullRom(n, 0, f),
                catmullRom(n, 1, f)
        ).scale(SCALE);
    }

    private static double catmullRom(int n, int c, double f) {
        double p0 = POINTS[(n + N - 1) % N][c], p1 = POINTS[n][c];
        double p2 = POINTS[(n + 1) % N][c], p3 = POINTS[(n + 2) % N][c];
        return p1 + 0.5 * f * ((p2 - p0) + f * ((2 * p0 - 5 * p1 + 4 * p2 - p3) + f * (3 * (p1 - p2) + p3 - p0)));
    }
}