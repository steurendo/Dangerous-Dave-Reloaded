package entities;

import utils.PointD;
import utils.Timing;

import static entities.Directions.STILL;

public class Shot {
    private final static double SPEED = 5;

    private PointD location;
    private int direction;

    public Shot() {
        location = new PointD();
        direction = STILL;
    }

    public double getX() {
        return location.x;
    }

    public double getY() {
        return location.y;
    }

    public PointD getLocation() {
        return location;
    }

    public int getDirection() {
        return direction;
    }

    public boolean isVisible() {
        return direction != STILL;
    }

    public void setLocation(PointD location) {
        this.location = location;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }

    public void update() {
        location.x += direction * SPEED * Timing.scale();
    }

    public boolean isInRange(PointD playerLocation) {
        return Math.abs(playerLocation.x - location.x) < 400;
    }

    public void reset() {
        direction = STILL;
    }
}