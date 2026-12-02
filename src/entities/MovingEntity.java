package entities;

import entities.enemies.*;
import utils.PointD;
import utils.Timing;

public abstract class MovingEntity extends Entity implements EntityMovements {
    public final static double DEAD_COUNTER = 2.5;

    protected final PointD spawnpoint;
    protected final Shot shot;
    protected boolean alive;
    private double deadCounter;
    private double movementProgress = 0;

    protected MovingEntity(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        super(texture, code, figuresNumber, spawnpoint.clone(), width, height, scoreValue, mortal);

        this.spawnpoint = spawnpoint;
        textureY = 58;
        if (code >= 1)
            textureY += 30;
        if (code >= 2)
            textureY += 34;
        if (code >= 3)
            textureY += 42;
        if (code >= 4)
            textureY += 40;
        if (code >= 5)
            textureY += 10;
        if (code >= 6)
            textureY += 16;
        if (code >= 7)
            textureY += 30;
        if (code >= 8)
            textureY += 32;
        if (code >= 9)
            textureY += 8;
        textureWidth = 720;
        textureHeight = 304;
        alive = true;
        deadCounter = DEAD_COUNTER;
        shot = new Shot();
    }

    @FunctionalInterface
    interface MovingEntityFactory {
        MovingEntity create(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal);
    }

    public static MovingEntity factory(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        MovingEntityFactory[] entitiesClass = {Spider::new, Beyblade::new, Virus::new, Matchstick::new, Ufo::new, Hamburger::new, Watermelon::new, Disk::new};
        if (code >= 0 && code < 8)
            return entitiesClass[code].create(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
        return null;
    }

    public boolean isAlive() {
        return alive;
    }

    public Shot getShot() {
        return shot;
    }

    private boolean canShot(PointD playerLocation) {
        return shot.getDirection() == Directions.STILL && Math.abs(playerLocation.x - location.x) < 400;
    }

    private void shotTowardsPlayer(PointD playerLocation) {
        int direction = location.x > playerLocation.x ? Directions.LEFT : Directions.RIGHT;
        shot.setLocation(new PointD(location.x + (width / 2 * direction), location.y));
        shot.setDirection(direction);
    }

    public void init() {
        visible = true;
        alive = true;
        deadCounter = DEAD_COUNTER;
        movementProgress = 0;
        location = spawnpoint.clone();
    }

    public void die() {
        alive = false;
    }

    public boolean checkCollisionWithShot(Shot shot) {
        PointD shotLocation;

        shotLocation = shot.getLocation();
        return (Math.abs(location.x - shotLocation.x) < width / 2 + 8 &&
                Math.abs(location.y - shotLocation.y) < height / 2 + 3);
    }

    public void update(PointD playerLocation) {
        if (!alive && deadCounter >= 0)
            deadCounter -= Timing.step();
        if (deadCounter <= 0)
            visible = false;
        if (shot.isVisible())
            shot.update();
        if (!shot.isInRange(playerLocation))
            shot.reset();
        if (alive) {
            if (canShot(playerLocation))
                shotTowardsPlayer(playerLocation);
            double dtNorm = Timing.step() / getMovementDuration();
            movementProgress = (movementProgress + dtNorm) % 1;
            location = spawnpoint.plus(getMovementEquation(movementProgress));
        }
    }
}