package entities.enemies;

import entities.MovingEntity;
import utils.PointD;

public class Ufo extends MovingEntity {

    public Ufo(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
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
        double Nx = 3;
        double Ny = 6;;

        return new PointD(
                Nx/2 * Math.sin(2 * Math.PI * t),
                Ny/2 * (1 - Math.cos(2 * Math.PI * t))
        ).scale(32);
    }
}