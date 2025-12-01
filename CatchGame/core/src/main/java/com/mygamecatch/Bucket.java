package com.mygamecatch;

import java.awt.*;
import com.badlogic.gdx.math.Rectangle;

public class Bucket {
    public Rectangle bounds;
    public static final float WIDTH = 64;
    public static final float HEIGHT = 64;

    public Bucket(float x, float y) {
        bounds = new Rectangle(x, y, WIDTH, HEIGHT);
    }
    public void setPosition(float x, float y) {
        bounds.x = x;
        bounds.y = y;
    }
    public void move(float dx) {
        bounds.x += dx;
    }
}
