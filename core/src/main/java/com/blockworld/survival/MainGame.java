package com.blockworld.survival;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class MainGame extends ApplicationAdapter {

    private SpriteBatch batch;
    private BitmapFont font;

    @Override
    public void create() {

        batch = new SpriteBatch();
        font = new BitmapFont();

        font.setColor(Color.WHITE);

        Gdx.app.log("BLOCKWORLD", "CREATE SUCCESS");
    }

    @Override
    public void render() {

        Gdx.gl.glClearColor(
            0.05f, 0.35f, 0.12f, 1f
        );

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT
        );

        batch.begin();

        font.draw(
            batch,
            "BLOCK WORLD SURVIVAL 3D",
            30,
            Gdx.graphics.getHeight() - 60
        );

        font.draw(
            batch,
            "DIAGNOSTIC TEST SUCCESS",
            30,
            Gdx.graphics.getHeight() - 110
        );

        batch.end();
    }

    @Override
    public void dispose() {

        batch.dispose();
        font.dispose();
    }
}
