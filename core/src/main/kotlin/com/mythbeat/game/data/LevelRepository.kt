package com.mythbeat.game.data

import com.badlogic.gdx.Gdx
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue

class LevelRepository {
    private val mapper = jacksonObjectMapper()

    fun load(id: String): LevelData {
        val text = Gdx.files.internal("levels/$id.json").readString()
        return mapper.readValue(text)
    }

    fun listLevels(): List<String> = listOf("ruined_agora", "caverns_of_ash", "underworld_gate")
}
