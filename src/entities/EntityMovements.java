package entities;

import utils.PointD;

public interface EntityMovements {
    double getShootReload();
    double getMovementDuration();
    PointD getMovementEquation(double t);
}