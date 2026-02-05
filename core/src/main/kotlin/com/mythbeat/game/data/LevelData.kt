package com.mythbeat.game.data

data class SpawnPoint(val x: Float, val y: Float)

data class EnemySpawn(val type: String, val count: Int, val spawnPoints: List<SpawnPoint>, val delayBetweenSpawns: Float)

data class Wave(val enemies: List<EnemySpawn>)

data class ArenaZone(val id: String, val bounds: RectBounds, val waves: List<Wave>)

data class RectBounds(val x: Float, val y: Float, val width: Float, val height: Float)

data class BossPhase(val phase: Int, val hpMultiplier: Float, val telegraphedAttacks: List<String>)

data class BossData(val id: String, val phases: List<BossPhase>)

data class LevelData(
    val id: String,
    val name: String,
    val traversals: List<Float>,
    val arenas: List<ArenaZone>,
    val preBossCorridorSeconds: Float,
    val boss: BossData,
    val enemyTypesIntroduced: List<String>
)
