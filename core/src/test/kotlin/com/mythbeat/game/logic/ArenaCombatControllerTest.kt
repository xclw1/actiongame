package com.mythbeat.game.logic

import com.mythbeat.game.data.ArenaZone
import com.mythbeat.game.data.EnemySpawn
import com.mythbeat.game.data.RectBounds
import com.mythbeat.game.data.SpawnPoint
import com.mythbeat.game.data.Wave
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ArenaCombatControllerTest {
    private fun zoneWithThreeWaves() = ArenaZone(
        id = "test",
        bounds = RectBounds(0f, 0f, 10f, 5f),
        waves = List(3) {
            Wave(
                enemies = listOf(
                    EnemySpawn("grunt_skeleton", 1, listOf(SpawnPoint(1f, 1f)), 0.5f)
                )
            )
        }
    )

    @Test
    fun `defeating all waves unlocks barrier`() {
        val controller = ArenaCombatController(zoneWithThreeWaves())
        controller.onEnterZone()
        assertTrue(controller.barrierLocked)

        repeat(3) {
            controller.enemyWaveDefeated()
            controller.update(1.1f)
        }

        assertTrue(controller.completed)
        assertFalse(controller.barrierLocked)
    }

    @Test
    fun `wave advances only after clear beat delay`() {
        val controller = ArenaCombatController(zoneWithThreeWaves())
        controller.onEnterZone()

        controller.enemyWaveDefeated()
        controller.update(0.6f)

        assertEquals(0, controller.currentWaveIndex)
        assertTrue(controller.inClearBeat)

        controller.update(0.5f)
        assertEquals(1, controller.currentWaveIndex)
        assertFalse(controller.inClearBeat)
    }
}
