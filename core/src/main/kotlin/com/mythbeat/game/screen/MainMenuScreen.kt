package com.mythbeat.game.screen

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.mythbeat.game.AegisGame

class MainMenuScreen(private val game: AegisGame) : ScreenAdapter() {
    private val batch = SpriteBatch()
    private val font = BitmapFont()

    override fun render(delta: Float) {
        if (Gdx.input.justTouched()) {
            game.screen = LevelSelectScreen(game)
        }
        Gdx.gl.glClearColor(0.06f, 0.05f, 0.1f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)
        batch.begin()
        font.draw(batch, "AEGIS OF EMBERS", 70f, 280f)
        font.draw(batch, "Play  Levels  Upgrades  Settings  Credits", 70f, 240f)
        font.draw(batch, "Tap to continue", 70f, 200f)
        batch.end()
    }

    override fun dispose() {
        batch.dispose(); font.dispose()
    }
}
