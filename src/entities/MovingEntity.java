package entities;

import entities.enemies.Spider;
import utils.PointD;
import utils.Timing;

public abstract class MovingEntity extends Entity implements EntityMovements {
    public final static int DEAD_COUNTER = 150;

    protected final PointD spawnpoint;
    protected final Shoot shoot;
    protected boolean alive;
    private double deadCounter;
    protected double shootReload;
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
        shoot = new Shoot();
        shootReload = 0;
    }

    @FunctionalInterface
    interface MovingEntityFactory {
        MovingEntity create(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal);
    }

    public static MovingEntity factory(int texture, int code, int figuresNumber, PointD spawnpoint, double width, double height, int scoreValue, boolean mortal) {
        MovingEntityFactory[] entitiesClass = {Spider::new};//, Beyblade::new, Virus::new, Matchstick::new, Ufo::new, Hamburger::new, Watermelon::new, Disk::new};
        if (code >= 0 && code < 1)
            return entitiesClass[code].create(texture, code, figuresNumber, spawnpoint, width, height, scoreValue, mortal);
        return null;
    }

    public boolean isAlive() {
        return alive;
    }

    public Shoot getShoot() {
        return shoot;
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

    public boolean checkCollisionWithShoot(Shoot shoot) {
        PointD shootLocation;

        shootLocation = shoot.getLocation();
        return (Math.abs(location.x - shootLocation.x) < width / 2 + 8 &&
                Math.abs(location.y - shootLocation.y) < height / 2 + 3);
    }

    public void update(PointD playerLocation) {
        if (!alive && deadCounter >= 0)
            deadCounter -= Timing.step();
        if (deadCounter <= 0)
            visible = false;
        if (shoot.isVisible())
            shoot.update();
        if (alive) {
            if (Math.abs(shoot.getX() - location.x) > 400)
                shoot.setDirection(0);
            if (shootReload > 0)
                shootReload -= Timing.step();
            if (shootReload <= 0) {
                int direction = location.x > playerLocation.x ? Directions.LEFT : Directions.RIGHT;
                shoot.setLocation(new PointD(location.x + (width / 2 * direction), location.y));
                shoot.setDirection(direction);
                shootReload = getShootReload();
            }

//            double dx = 0, dy = 0;
//            if (code == 0) {
//                dx += Math.cos(movingNumber * 1.8) * 4;
//                dy += Math.sin(movingNumber * 10) * 2;
//            } else if (code == 1) {
//                dx -= Math.sin(movingNumber * 2) * 2.6;
//                dy += Math.cos(movingNumber * 2) * 0.8;
//            } else if (code == 2) {
//                dx -= Math.cos(movingNumber * 4) * 2;
//                dy += Math.sin(movingNumber * 4) * 2;
//                dx -= Math.cos(movingNumber * 15) * 1;
//                dy += Math.sin(movingNumber * 15) * 1;
//            } else if (code == 3)
//                dx += Math.cos(movingNumber * 4) > 0 ? 4 : -4;
//            else if (code == 4) {
//                dx += Math.cos(movingNumber * 4) * 1.4;
//                dy += Math.sin(movingNumber * 4) * 3.4;
//            } else if (code == 5) {
//                dx -= Math.cos(movingNumber * 4) * 2;
//                dy += Math.sin(movingNumber * 4) * 2;
//                dx -= Math.cos(movingNumber * 15) * 1;
//                dy -= Math.sin(movingNumber * 15) * 1;
//            } else if (code == 6) {
//                dx += Math.cos(movingNumber * 8) > 0 ? 3 : -3;
//                dy += Math.sin(movingNumber * 60) * 2;
//            } else if (code == 7)
//                dx += Math.cos(movingNumber * 8) * 10;
            double dtNorm = Timing.step() / getMovementDuration();
            movementProgress = (movementProgress + dtNorm) % 1;
            location = location.plus(getMovementStep(movementProgress).scale(dtNorm));
        }
    }
}