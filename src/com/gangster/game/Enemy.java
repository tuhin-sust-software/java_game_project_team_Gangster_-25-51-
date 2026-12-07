package com.gangster.game;

import java.awt.Color;
import java.awt.Graphics;
import java.util.concurrent.ThreadLocalRandom;

public class Enemy extends AbstractGameEntity {
    private static final int ENEMY_SIZE = 32;
    private static final int MIN_SPEED = 2;
    private static final int MAX_SPEED = 4;

    private final int speed;

    public Enemy() {
        super(
            ThreadLocalRandom.current().nextInt(GamePanel.WIDTH - ENEMY_SIZE),
            -ENEMY_SIZE,
            ENEMY_SIZE,
            ENEMY_SIZE
        );

        speed = ThreadLocalRandom.current().nextInt(MIN_SPEED, MAX_SPEED + 1);
    }

    @Override
    public void update() {
        moveBy(0, speed);

        if (getY() > GamePanel.HEIGHT) {
            setAlive(false);
        }
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(Color.RED);
        graphics.fillOval(getX(), getY(), getWidth(), getHeight());
    }

    public void destroy() {
        setAlive(false);
    }
}
