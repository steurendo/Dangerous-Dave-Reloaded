package entities;

import utils.PointD;

public interface EntityMovements {
    double getMovementDuration();
    PointD getMovementEquation(double t);
}