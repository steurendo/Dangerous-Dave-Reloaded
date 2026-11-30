package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

import java.util.ArrayList;
import java.util.List;

public class Beyblade extends MovingEntity {
    private static final double[][] POINTS = {{0, 0}, {0, 1}, {3, 4}, {6, 4}, {7, 3}, {7, 0}, {6, -1}, {1, -1}};
    private static final double[] POINT_TIMES = {0, 1, 5.2426406871192851464050661726291, 8.2426406871192851464050661726291,
            9.6568542494923801952067548968388, 12.6568542494923801952067548968388, 14.0710678118654752440084436210485,
            19.0710678118654752440084436210485, 21.556349186104045536818575966307};
    private static final double CORNER = 0.5;

    private static final double[] TIMES;
    private static final double[][] X, Y;

    static {
        List<double[]> knots = new ArrayList<>();
        int n = POINTS.length;
        for (int i = 0; i < n; i++) {
            double[] a = POINTS[i], b = POINTS[(i + 1) % n];
            double length = Math.hypot(b[0] - a[0], b[1] - a[1]);
            double[] fractions = length <= 2 * CORNER ? new double[]{0.5} : new double[]{CORNER / length, 0.5, 1 - CORNER / length};
            for (double f : fractions)
                knots.add(new double[]{
                        (POINT_TIMES[i] + f * (POINT_TIMES[i + 1] - POINT_TIMES[i])) / POINT_TIMES[n],
                        a[0] + f * (b[0] - a[0]),
                        a[1] + f * (b[1] - a[1])
                });
        }

        TIMES = new double[knots.size() + 1];
        for (int i = 0; i < knots.size(); i++)
            TIMES[i] = knots.get(i)[0];
        TIMES[knots.size()] = TIMES[0] + 1;
        X = akima(knots, 1);
        Y = akima(knots, 2);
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
        return 3;
    }

    @Override
    public PointD getMovementEquation(double t) {
        if (t < TIMES[0])
            t += 1;
        int i = 0;
        while (t >= TIMES[i + 1])
            i++;

        double d = t - TIMES[i];
        return new PointD(
                X[i][0] + d * (X[i][1] + d * (X[i][2] + d * X[i][3])),
                Y[i][0] + d * (Y[i][1] + d * (Y[i][2] + d * Y[i][3]))
        ).scale(32);
    }

    private static double[][] akima(List<double[]> knots, int c) {
        int m = knots.size();
        double[] slope = new double[m], derivative = new double[m];
        for (int i = 0; i < m; i++)
            slope[i] = (knots.get((i + 1) % m)[c] - knots.get(i)[c]) / (TIMES[i + 1] - TIMES[i]);
        for (int i = 0; i < m; i++) {
            double before = slope[(i + m - 1) % m], after = slope[i];
            double wBefore = Math.abs(slope[(i + 1) % m] - after), wAfter = Math.abs(before - slope[(i + m - 2) % m]);
            derivative[i] = wBefore + wAfter > 1e-12 ? (wBefore * before + wAfter * after) / (wBefore + wAfter) : (before + after) / 2;
        }

        double[][] k = new double[m][];
        for (int i = 0; i < m; i++) {
            double h = TIMES[i + 1] - TIMES[i], d0 = derivative[i], d1 = derivative[(i + 1) % m];
            k[i] = new double[]{knots.get(i)[c], d0, (3 * slope[i] - 2 * d0 - d1) / h, (d0 + d1 - 2 * slope[i]) / (h * h)};
        }
        return k;
    }
}