package com.mygamecatch;

import com.badlogic.gdx.math.Rectangle;

public class Raindrop {
    public Rectangle bounds;
    public static final float WIDTH = 32;
    public static final float HEIGHT = 32;
    public float speed;

    public Raindrop(float x, float y, float speed) {
        bounds = new Rectangle(x, y, WIDTH, HEIGHT);
        this.speed = speed;
    }

    public void update(float delta) {
        bounds.y -= speed * delta;
    }

    public boolean isOffScreen() {
        return bounds.y < -HEIGHT;
    }
}
