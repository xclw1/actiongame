package com.mythbeat.game.logic

import com.mythbeat.game.data.ArenaZone

class ArenaCombatController(private val zone: ArenaZone) {
    var barrierLocked: Boolean = false
        private set
    var currentWaveIndex: Int = 0
        private set
    var inClearBeat: Boolean = false
        private set
    var completed: Boolean = false
        private set
    var clearBeatTimer: Float = 0f
        private set

    fun onEnterZone() {
        barrierLocked = true
        currentWaveIndex = 0
        inClearBeat = false
        completed = false
        clearBeatTimer = 0f
    }

    fun enemyWaveDefeated() {
        if (completed || inClearBeat) return
        inClearBeat = true
        clearBeatTimer = 1.0f
    }

    fun update(delta: Float) {
        if (!inClearBeat) return
        clearBeatTimer -= delta
        if (clearBeatTimer > 0f) return
        inClearBeat = false
        if (currentWaveIndex < zone.waves.lastIndex) {
            currentWaveIndex++
        } else {
            completed = true
            barrierLocked = false
        }
    }
}
