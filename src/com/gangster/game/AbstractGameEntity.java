package com.gangster.game;

import java.awt.Rectangle;

public abstract class AbstractGameEntity implements GameEntity {
    private int x;
    private int y;
    private final int width;
    private final int height;
    private boolean alive = true;

    protected AbstractGameEntity(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    protected int getX() {
        return x;
    }

    protected int getY() {
        return y;
    }

    protected int getWidth() {
        return width;
    }

    protected int getHeight() {
        return height;
    }

    protected void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    protected void moveBy(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    protected void setAlive(boolean alive) {
        this.alive = alive;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    @Override
    public boolean isAlive() {
        return alive;
    }
}
