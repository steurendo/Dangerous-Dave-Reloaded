package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Watermelon extends MovingEntity {

    public Watermelon(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
    }

    @Override
    public double getShootReload() {
        return 3;
    }

    @Override
    public double getMovementDuration() {
        return 1.2;
    }

    @Override
    public PointD getMovementEquation(double t) {
        double fy = 6;

        double Ax = 4;
        double Ny = 0.2;

        double Fy = 2 * Math.PI * fy;

        return new PointD(
                Ax * 2 * (t < 0.5 ? t : (1 - t)),
                Ny/2 * Math.cos(Fy * t)
        ).scale(32);
    }
}