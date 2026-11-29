package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Matchstick extends MovingEntity {

    public Matchstick(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
    }

    @Override
    public double getShootReload() {
        return 2;
    }

    @Override
    public double getMovementDuration() {
        return 2.3;
    }

    @Override
    public PointD getMovementEquation(double t) {
        t = (t + 0.75) % 1;
        double Ax = 10 * 32;

        return new PointD(
                -0.5 + 2 * Ax * (t < 0.5 ? t : (1 - t)),
                0
        );
    }
}