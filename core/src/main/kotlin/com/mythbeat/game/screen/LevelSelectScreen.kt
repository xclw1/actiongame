package com.mythbeat.game.screen

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.mythbeat.game.AegisGame
import com.mythbeat.game.data.LevelRepository

class LevelSelectScreen(private val game: AegisGame) : ScreenAdapter() {
    private val batch = SpriteBatch()
    private val font = BitmapFont()
    private val levels = LevelRepository().listLevels()
    private var selected = 0

    override fun render(delta: Float) {
        if (Gdx.input.justTouched()) {
            selected = (selected + 1) % levels.size
            game.screen = GameplayScreen(game, levels[selected])
        }
        Gdx.gl.glClearColor(0.1f, 0.08f, 0.13f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)
        batch.begin()
        font.draw(batch, "LEVELS", 60f, 280f)
        levels.forEachIndexed { i, id -> font.draw(batch, "${if (i == selected) ">" else " "} $id", 60f, 240f - (i * 28f)) }
        font.draw(batch, "Tap to start selected", 60f, 120f)
        batch.end()
    }

    override fun dispose() {
        batch.dispose(); font.dispose()
    }
}
