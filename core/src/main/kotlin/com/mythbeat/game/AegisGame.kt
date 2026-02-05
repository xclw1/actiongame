package com.mythbeat.game

import com.badlogic.gdx.Game
import com.mythbeat.game.screen.MainMenuScreen

class AegisGame : Game() {
    val saveService = SaveService()
    override fun create() {
        setScreen(MainMenuScreen(this))
    }
}
