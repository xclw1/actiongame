# Aegis of Embers (Original Myth Pixel Beat'em Up)

A fully original myth-themed side-scrolling beat'em up built with **Kotlin + LibGDX** for Android.

## Original IP statement
All names, characters, encounters, UI labels, and level layouts in this project are original and created for this repo.

## Hero
**Asterion Emberblade** — a divine swordsman exiled from the Ember Choir.

Moveset implemented in gameplay state model:
- Light combo chain (3 hit timing windows)
- Heavy attack (guard-break role in design)
- Dash / roll with i-frames and cooldown
- Fury special (ground slam)
- HP + Fury + combo/stylish rank (D->S design hooks)

## Enemy archetypes in data
1. grunt_skeleton
2. shielded_hoplite
3. fast_satyr
4. harpy_flyer
5. serpent_caster
6. heavy_golem
7. wraith
8. berserker_minotaur_lite
(+ elite_harpy variant)

## Level structure (hard requirement satisfied in level JSON)
Each level follows:
`Start -> Traverse 1 -> Arena A (3 waves) -> Traverse 2 -> Arena B (3 waves) -> Traverse 3 -> Arena C (3 waves) -> Pre-boss corridor -> Boss (3 phases)`

Implemented levels:
- Ruined Agora (boss: Obsidian Hydra)
- Caverns of Ash (boss: Titan of Cinders)
- Underworld Gate (boss: Infernal Judge)

Each arena zone is data-driven via:
- `ArenaZone { id, bounds, waves }`
- `Wave { enemies[{type,count,spawnPoints,delayBetweenSpawns}] }`

## Controls
- Touch input configured via LibGDX input polling (single-touch debug flow in this build)
- Optional gamepad can be layered via `Controllers` extension in future.
- Debug overlay toggle: **F3** (desktop/test), displays current zone + wave + barrier state.

## Asset pipeline (pixel art + atlas workflow)
Use 32x32 or 48x48 pixel sprites.

Expected source folders:
- `art/hero/`
- `art/enemies/`
- `art/bosses/`
- `art/tilesets/`
- `art/bg_layers/`

TexturePacker example:
```bash
TexturePacker --format libgdx --data android/src/main/assets/common/common.atlas --sheet android/src/main/assets/common/common.png art/common
TexturePacker --format libgdx --data android/src/main/assets/level1/level1.atlas --sheet android/src/main/assets/level1/level1.png art/level1
```

## Save / progression
`SaveService` persists:
- unlocked level
- upgrades: HP, Fury gain, Dash cooldown, Combo window, Special damage
- best rank per level

## Build and run
```bash
./gradlew :core:test
./gradlew :android:assembleDebug
```

APK output path:
`android/build/outputs/apk/debug/android-debug.apk`

## How to add levels
1. Add a new JSON in `core/src/main/resources/levels/<new_id>.json`.
2. Follow same arena schema (3+ arenas, 3+ waves each).
3. Add `<new_id>` in `LevelRepository.listLevels()`.
4. Include boss phases with telegraphed attacks.

