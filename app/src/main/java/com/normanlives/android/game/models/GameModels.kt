package com.normanlives.android.game.models

import android.graphics.Color

// Consolidated Models from Swift
data class Weapon(val id: String, val name: String, val damage: Int, val range: Float, val fireRate: Float)
data class Structure(val kind: StructureKind, val rect: Rect, val doorSide: Int)
enum class StructureKind { BUILDING, FOUNDATION }
data class Rect(val x: Int, val y: Int, val width: Int, val height: Int)
data class Chunk(
    val chunkX: Int,
    val chunkY: Int,
    val biome: Biome,
    val tiles: Array<Array<TileType>>,
    val groundColors: Array<Array<Int>>,
    val structures: MutableList<Structure> = mutableListOf(),
    val enemySpawns: MutableList<EnemySpawn> = mutableListOf(),
    val groundItemSpawns: MutableList<ItemSpawn> = mutableListOf(),
    val supplyCrateSpawns: MutableList<Pair<Int, Int>> = mutableListOf(),
    val survivorCageSpawns: MutableList<SurvivorCageSpawn> = mutableListOf(),
    val carSpawns: MutableList<CarSpawn> = mutableListOf()
)

data class EnemySpawn(val worldTileX: Int, val worldTileY: Int, val enemyType: String)
data class ItemSpawn(val worldTileX: Int, val worldTileY: Int, val itemID: String)
data class SurvivorCageSpawn(val worldTileX: Int, val worldTileY: Int, val survivorType: String)
data class CarSpawn(val tileX: Int, val tileY: Int, val textureName: String, val rotation: Float)
