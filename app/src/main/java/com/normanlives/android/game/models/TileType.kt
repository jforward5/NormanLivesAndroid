package com.normanlives.android.game.models

import android.graphics.Color

enum class TileType(val isObstacle: Boolean) {
    GROUND(false),
    ROCK(true),
    TREE(true),
    BUSH(true),
    GRASSPATCH(false),
    RUINWALL(true),
    RUINFLOOR(false),
    SCORCHMARK(false),
    TOXICPOOL(true),
    SANDSTONE(true),
    DUNE(false),
    CACTUS(true),
    DRYSCRUB(true),
    OASIS(false),
    DEEPOCEAN(true),
    SHALLOWWATER(true),
    TIDEPOOL(false),
    CORAL(true),
    DRIFTWOOD(true),
    ICEWALL(true),
    SNOWDRIFT(true),
    FROZENTREE(true),
    ICE(true),
    OBSIDIAN(true),
    VOLCANICROCK(true),
    LAVA(true),
    MAGMAVENT(true),
    DOORMARKER(false),
    OVERGOWNROAD(false),
    SUBURBANFLOOR(false),
    VINEWALL(true),
    DOORFRAME(false),
    DAMAGEDROAD(false),
    ROADLINE(false),
    ROADBARRIER(true)
}

enum class Biome(
    val groundColor: Int,
    val wallTileType: TileType,
    val floorTileType: TileType,
    val barrierDensity: Int
) {
    DENSE_FOREST(Color.parseColor("#2D5A27"), TileType.ROCK, TileType.GROUND, 3),
    MIXED_FOREST_RUINS(Color.parseColor("#3E4F35"), TileType.RUINWALL, TileType.RUINFLOOR, 5),
    RUINS(Color.parseColor("#5C5C5C"), TileType.RUINWALL, TileType.RUINFLOOR, 8),
    RUINED_CITY(Color.parseColor("#4A4A4A"), TileType.RUINWALL, TileType.RUINFLOOR, 10),
    DESERT(Color.parseColor("#D2B48C"), TileType.SANDSTONE, TileType.GROUND, 4),
    SEASIDE(Color.parseColor("#C2B280"), TileType.CORAL, TileType.GROUND, 2),
    WINTER(Color.parseColor("#E0FFFF"), TileType.ICEWALL, TileType.GROUND, 6),
    VOLCANIC(Color.parseColor("#4B0000"), TileType.OBSIDIAN, TileType.GROUND, 7);

    companion object {
        fun from(noiseValue: Float, isOuterZone: Boolean): Biome {
            return if (isOuterZone) {
                when {
                    noiseValue < -0.3f -> DESERT
                    noiseValue < 0.0f -> SEASIDE
                    noiseValue < 0.4f -> WINTER
                    else -> VOLCANIC
                }
            } else {
                when {
                    noiseValue < -0.3f -> DENSE_FOREST
                    noiseValue < 0.0f -> MIXED_FOREST_RUINS
                    noiseValue < 0.4f -> RUINS
                    else -> RUINED_CITY
                }
            }
        }
    }
}
