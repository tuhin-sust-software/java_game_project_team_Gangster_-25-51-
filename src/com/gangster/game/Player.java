package com.gangster.game;

import java.awt.Color;
import java.awt.Graphics;

public class Player extends AbstractGameEntity {
    private static final int PLAYER_WIDTH = 44;
    private static final int PLAYER_HEIGHT = 32;
    private static final int PLAYER_SPEED = 6;

    private boolean movingLeft;
    private boolean movingRight;

    public Player(int x, int y) {
        super(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
    }

    public void setMovingLeft(boolean movingLeft) {
        this.movingLeft = movingLeft;
    }

    public void setMovingRight(boolean movingRight) {
        this.movingRight = movingRight;
    }

    public Bullet shoot() {
        int bulletX = getX() + getWidth() / 2 - 3;
        int bulletY = getY() - 14;
        return new Bullet(bulletX, bulletY);
    }

    @Override
    public void update() {
        int newX = getX();

        if (movingLeft) {
            newX -= PLAYER_SPEED;
        }
        if (movingRight) {
            newX += PLAYER_SPEED;
        }

        newX = Math.max(0, Math.min(newX, GamePanel.WIDTH - getWidth()));
        setPosition(newX, getY());
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.setColor(Color.CYAN);

        int[] xPoints = {
            getX(),
            getX() + getWidth() / 2,
            getX() + getWidth()
        };

        int[] yPoints = {
            getY() + getHeight(),
            getY(),
            getY() + getHeight()
        };

        graphics.fillPolygon(xPoints, yPoints, 3);
    }
}
