package com.gangster.game;

import java.awt.Color;
import java.awt.Graphics;

public class Bullet extends AbstractGameEntity {
    private static final int BULLET_WIDTH = 6;
    private static final int BULLET_HEIGHT = 14;
    private static final int BULLET_SPEED = 9;

    public Bullet(int x, int y) {
        super(x, y, BULLET_WIDTH, BULLET_HEIGHT);
    }
//tuhin//
    @Override
    public void update() {
        moveBy(0, -BULLET_SPEED);

        if (getY() + getHeight() < 0) {
            setAlive(false);
        }
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(Color.YELLOW);
        graphics.fillRect(getX(), getY(), getWidth(), getHeight());
    }

    public void destroy() {
        setAlive(false);
    }
}
