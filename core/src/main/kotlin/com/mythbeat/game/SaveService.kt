package com.mythbeat.game

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Preferences

data class ProgressData(
    val unlockedLevel: Int = 1,
    val hpUpgrade: Int = 0,
    val furyGainUpgrade: Int = 0,
    val dashCooldownUpgrade: Int = 0,
    val comboWindowUpgrade: Int = 0,
    val specialDamageUpgrade: Int = 0,
    val bestRanks: Map<String, String> = emptyMap()
)

class SaveService {
    private val prefs: Preferences = Gdx.app?.getPreferences("aegis_progress") ?: DummyPreferences()

    fun load(): ProgressData {
        val rankMap = mutableMapOf<String, String>()
        listOf("ruined_agora", "caverns_of_ash", "underworld_gate").forEach {
            rankMap[it] = prefs.getString("rank_$it", "D")
        }
        return ProgressData(
            unlockedLevel = prefs.getInteger("unlockedLevel", 1),
            hpUpgrade = prefs.getInteger("hpUpgrade", 0),
            furyGainUpgrade = prefs.getInteger("furyGainUpgrade", 0),
            dashCooldownUpgrade = prefs.getInteger("dashCooldownUpgrade", 0),
            comboWindowUpgrade = prefs.getInteger("comboWindowUpgrade", 0),
            specialDamageUpgrade = prefs.getInteger("specialDamageUpgrade", 0),
            bestRanks = rankMap
        )
    }

    fun save(data: ProgressData) {
        prefs.putInteger("unlockedLevel", data.unlockedLevel)
        prefs.putInteger("hpUpgrade", data.hpUpgrade)
        prefs.putInteger("furyGainUpgrade", data.furyGainUpgrade)
        prefs.putInteger("dashCooldownUpgrade", data.dashCooldownUpgrade)
        prefs.putInteger("comboWindowUpgrade", data.comboWindowUpgrade)
        prefs.putInteger("specialDamageUpgrade", data.specialDamageUpgrade)
        data.bestRanks.forEach { (level, rank) -> prefs.putString("rank_$level", rank) }
        prefs.flush()
    }
}

private class DummyPreferences : Preferences {
    private val map = mutableMapOf<String, Any>()
    override fun putBoolean(key: String?, `val`: Boolean): Preferences { map[key!!] = `val`; return this }
    override fun putInteger(key: String?, `val`: Int): Preferences { map[key!!] = `val`; return this }
    override fun putLong(key: String?, `val`: Long): Preferences { map[key!!] = `val`; return this }
    override fun putFloat(key: String?, `val`: Float): Preferences { map[key!!] = `val`; return this }
    override fun putString(key: String?, `val`: String?): Preferences { map[key!!] = `val` ?: ""; return this }
    override fun put(map: MutableMap<String, *>?): Preferences = this
    override fun getBoolean(key: String?) = map[key] as? Boolean ?: false
    override fun getBoolean(key: String?, defValue: Boolean) = map[key] as? Boolean ?: defValue
    override fun getInteger(key: String?) = map[key] as? Int ?: 0
    override fun getInteger(key: String?, defValue: Int) = map[key] as? Int ?: defValue
    override fun getLong(key: String?) = map[key] as? Long ?: 0L
    override fun getLong(key: String?, defValue: Long) = map[key] as? Long ?: defValue
    override fun getFloat(key: String?) = map[key] as? Float ?: 0f
    override fun getFloat(key: String?, defValue: Float) = map[key] as? Float ?: defValue
    override fun getString(key: String?) = map[key] as? String ?: ""
    override fun getString(key: String?, defValue: String?) = map[key] as? String ?: (defValue ?: "")
    override fun get(): MutableMap<String, *> = map
    override fun contains(key: String?) = map.containsKey(key)
    override fun clear(): Preferences { map.clear(); return this }
    override fun remove(key: String?): Preferences { map.remove(key); return this }
    override fun flush() {}
}
