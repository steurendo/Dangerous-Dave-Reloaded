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
        return 10;
    }

    @Override
    public PointD getMovementEquation(double t) {
        double fx = 1;
        double fy = 8;

        double Nx = 20 * 32 / 2d;
        double Ny = 2 * 32 / 2d;

        double Fx = 2 * Math.PI * fx;
        double Fy = 2 * Math.PI * fy;

        return new PointD(
                -Nx * Fx * Math.cos(Fx * t),
                Ny * Fy * Math.cos(Fy * t)
        );
    }
}