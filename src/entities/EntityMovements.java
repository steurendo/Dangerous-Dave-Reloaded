package entities;

import utils.PointD;

public interface EntityMovements {
    double getShootReload();
    double getMovementDuration();
    PointD getMovementStep(double t);
}