package com.mygamecatch;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class CatchGame extends ApplicationAdapter {

    private ShapeRenderer shapeRenderer;
    private Bucket bucket;
    private Array<Raindrop> raindrops;
    private float timeSinceLastDrop;
    private int score;



    private static final float DROP_SPAWN_TIME = 1.0f;
    private static final float BUCKET_SPEED = 400f;

    @Override

    public void create() {
        shapeRenderer = new ShapeRenderer();
        float bucketX = Gdx.graphics.getWidth() / 2f - Bucket.WIDTH / 2f;
        bucket = new Bucket(bucketX, 20);
        raindrops = new Array<>();
        timeSinceLastDrop = 0;
        score = 0;
    }


    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();


        update(delta);
        draw();
    }

    private void update(float delta) {

        handleInput(delta);

        timeSinceLastDrop += delta;
        if (timeSinceLastDrop >= DROP_SPAWN_TIME) {
            Sound dropSound = Gdx.audio.newSound(Gdx.files.internal("drop.mp3"));
            dropSound.play();
            spawnRaindrop();

            timeSinceLastDrop = 0;
        }

        for (int i = raindrops.size - 1; i >= 0; i--) {
            Raindrop drop = raindrops.get(i);
            drop.update(delta);

            if (drop.bounds.overlaps(bucket.bounds)) {
                raindrops.removeIndex(i);
                score++;
                continue;
            }

            if (drop.isOffScreen()) {
                raindrops.removeIndex(i);
            }
        }
    }
    private void handleInput(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            bucket.move(-BUCKET_SPEED * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            bucket.move(BUCKET_SPEED * delta);
        }
        if(Gdx.input.isTouched()) {
            float touchX = Gdx.input.getX() - Bucket.WIDTH / 2f;
            bucket.setPosition(touchX, bucket.bounds.y);
        }

        if (bucket.bounds.x < 0) bucket.bounds.x = 0;
        if (bucket.bounds.x > Gdx.graphics.getWidth() - Bucket.WIDTH){
            bucket.bounds.x = Gdx.graphics.getWidth() - Bucket.WIDTH;
        }
    }
    private void spawnRaindrop() {
        float x = (float) (Math.random() * (Gdx.graphics.getWidth() - Bucket.WIDTH));
        float y = Gdx.graphics.getHeight();
        float speed = 100 + score * 5;
        raindrops.add(new Raindrop(x, y, speed));
    }

    private void draw() {
        ScreenUtils.clear(0.53f, 0.81f, 0.92f, 1);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        shapeRenderer.setColor(0.55f, 0.27f, 0.07f, 1);
        shapeRenderer.rect(bucket.bounds.x, bucket.bounds.y, bucket.bounds.width, bucket.bounds.height);

        shapeRenderer.setColor(0.2f, 0.4f, 0.9f, 1);
        for (Raindrop drop : raindrops) {
            shapeRenderer.circle(drop.bounds.x + Raindrop.WIDTH / 2f, drop.bounds.y + Raindrop.HEIGHT / 2f, Raindrop.WIDTH / 2f);
        }

        shapeRenderer.end();

        Gdx.graphics.setTitle("Catch Game - Score: " + score);
    }
    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
