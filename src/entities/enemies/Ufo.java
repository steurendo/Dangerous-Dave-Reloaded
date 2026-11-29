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
        return 2.5;
    }

    @Override
    public PointD getMovementStep(double t) {
        double fx = 1;
        double fy = 1;

        double Nx = 3 * 32 / 2d;
        double Ny = 6 * 32 / 2d;

        double Fx = 2 * Math.PI * fx;
        double Fy = 2 * Math.PI * fy;

        return new PointD(
                Nx * Fx * Math.cos(Fx * t),
                Ny * Fy * Math.sin(Fy * t)
        );
    }
}