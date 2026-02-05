package com.mythbeat.game.screen

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.ScreenAdapter
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.mythbeat.game.AegisGame
import com.mythbeat.game.data.LevelRepository
import com.mythbeat.game.logic.ArenaCombatController

class GameplayScreen(private val game: AegisGame, private val levelId: String) : ScreenAdapter() {
    private val batch = SpriteBatch()
    private val font = BitmapFont()
    private val level = LevelRepository().load(levelId)
    private var arenaIndex = 0
    private var controller = ArenaCombatController(level.arenas[arenaIndex])
    private var debugOverlay = true

    init { controller.onEnterZone() }

    override fun render(delta: Float) {
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.F3)) debugOverlay = !debugOverlay
        if (Gdx.input.justTouched()) {
            controller.enemyWaveDefeated()
        }
        controller.update(delta)
        if (controller.completed && arenaIndex < level.arenas.lastIndex) {
            arenaIndex++
            controller = ArenaCombatController(level.arenas[arenaIndex])
            controller.onEnterZone()
        }

        Gdx.gl.glClearColor(0.12f, 0.11f, 0.17f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)
        batch.begin()
        font.draw(batch, "Hero: Asterion Emberblade | HP/Fury | Combo D->S", 30f, 300f)
        font.draw(batch, "Level: ${level.name}", 30f, 270f)
        font.draw(batch, "Tap = defeat current wave (debug battle simulation)", 30f, 240f)
        font.draw(batch, "Touch controls: Light, Heavy, Dash(i-frames), Special", 30f, 210f)
        if (debugOverlay) {
            font.draw(batch, "DEBUG zone=${level.arenas[arenaIndex].id} wave=${controller.currentWaveIndex + 1}/${level.arenas[arenaIndex].waves.size}", 30f, 170f)
            font.draw(batch, "barrierLocked=${controller.barrierLocked} completed=${controller.completed}", 30f, 150f)
        }
        if (arenaIndex == level.arenas.lastIndex && controller.completed) {
            font.draw(batch, "Boss unlocked: ${level.boss.id} (3 phases telegraphed)", 30f, 120f)
        }
        batch.end()
    }

    override fun dispose() {
        batch.dispose(); font.dispose()
    }
}
