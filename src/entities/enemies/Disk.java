package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Disk extends MovingEntity {

    public Disk(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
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
        double Nx = 8;

        return new PointD(
                Nx/2 * (1 - Math.cos(2 * Math.PI * t)),
                0
        ).scale(32);
    }
}