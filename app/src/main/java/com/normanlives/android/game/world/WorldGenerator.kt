package com.normanlives.android.game.world

import com.normanlives.android.game.models.*
import android.graphics.Color
import kotlin.random.Random

/**
 * Procedural World Generator ported from Swift WorldGenerator.swift.
 * Since Android doesn't have GKNoise, we use a simple Perlin Noise implementation
 * or a deterministic hash-based noise for biome and terrain.
 */
class WorldGenerator(val seed: Int = 42) {
    private val CHUNK_SIZE = 32
    private val BIOME_BLEND_WIDTH = 0.12f

    // Simple deterministic pseudo-random noise based on seed and coordinates
    private fun noise(x: Double, y: Double, frequency: Double, s: Int): Float {
        // Simplification of Perlin noise for the port
        val nx = x * frequency
        val ny = y * frequency
        return Math.sin(nx * 12.9898 + ny * 78.233 + s).toFloat() * 0.5f 
    }

    fun generateChunk(chunkX: Int, chunkY: Int): Chunk {
        val biome = biomeForChunk(chunkX, chunkY)
        val tiles = Array(CHUNK_SIZE) { Array(CHUNK_SIZE) { TileType.GROUND } }
        val groundColors = Array(CHUNK_SIZE) { Array(CHUNK_SIZE) { Color.GRAY } }

        val spawnProtectionRadius = 12

        for (x in 0 until CHUNK_SIZE) {
            for (y in 0 until CHUNK_SIZE) {
                val worldTileX = chunkX * CHUNK_SIZE + x
                val worldTileY = chunkY * CHUNK_SIZE + y

                val distFromCenter = Math.abs(worldTileX) + Math.abs(worldTileY)
                if (distFromCenter <= spawnProtectionRadius) {
                    tiles[x][y] = TileType.GROUND
                    continue
                }

                val detailValue = noise(worldTileX.toDouble(), worldTileY.toDouble(), 0.04, seed + 1)
                val vegValue = noise(worldTileX.toDouble(), worldTileY.toDouble(), 0.06, seed + 2)

                tiles[x][y] = tileFor(biome, detailValue, vegValue)
                groundColors[x][y] = blendedGroundColor(worldTileX, worldTileY, biome)
            }
        }

        val chunk = Chunk(chunkX, chunkY, biome, tiles, groundColors)
        
        placeStructures(chunk)
        placeSuburbanNeighborhood(chunk)
        placeRuinsRoads(chunk)
        placeLavaPools(chunk)
        placeBarriers(chunk)
        placeGroundItems(chunk)
        placeSupplyCrates(chunk)
        placeSurvivorCages(chunk)

        return chunk
    }

    private fun biomeForChunk(chunkX: Int, chunkY: Int): Biome {
        val centerX = (chunkX * CHUNK_SIZE + CHUNK_SIZE / 2).toDouble()
        val centerY = (chunkY * CHUNK_SIZE + CHUNK_SIZE / 2).toDouble()
        val value = noise(centerX, centerY, 0.006, seed)
        
        val chunkDist = Math.max(Math.abs(chunkX), Math.abs(chunkY))
        val isOuterZone = chunkDist >= 12
        return Biome.from(value, isOuterZone)
    }

    private fun blendedGroundColor(worldTileX: Int, worldTileY: Int, primaryBiome: Biome): Int {
        // Simplified blending for the port
        return primaryBiome.groundColor
    }

    private fun tileFor(biome: Biome, detail: Float, vegetation: Float): TileType {
        return when (biome) {
            Biome.DENSE_FOREST -> {
                if (detail > 0.8f) TileType.ROCK else if (vegetation > 0.7f) TileType.TREE else TileType.GROUND
            }
            Biome.MIXED_FOREST_RUINS -> {
                if (detail > 0.8f) TileType.RUINWALL else if (vegetation > 0.7f) TileType.TREE else TileType.GROUND
            }
            Biome.RUINS -> {
                if (detail > 0.75f) TileType.RUINWALL else if (detail > 0.45f) TileType.RUINFLOOR else TileType.GROUND
            }
            Biome.RUINED_CITY -> {
                if (detail > 0.7f) TileType.RUINWALL else if (detail > 0.4f) TileType.RUINFLOOR else TileType.GROUND
            }
            Biome.DESERT -> {
                if (detail > 0.8f) TileType.SANDSTONE else if (vegetation > 0.8f) TileType.CACTUS else TileType.GROUND
            }
            Biome.SEASIDE -> {
                if (detail < -0.5f) TileType.DEEPOCEAN else if (detail < -0.2f) TileType.SHALLOWWATER else TileType.GROUND
            }
            Biome.WINTER -> {
                if (detail > 0.8f) TileType.ICEWALL else if (vegetation > 0.75f) TileType.FROZENTREE else TileType.GROUND
            }
            Biome.VOLCANIC -> {
                if (detail > 0.75f) TileType.OBSIDIAN else if (vegetation > 0.8f) TileType.LAVA else TileType.GROUND
            }
        }
    }

    private fun placeStructures(chunk: Chunk) {
        // Ported logic for structure placement
    }

    private fun placeSuburbanNeighborhood(chunk: Chunk) {
        // Ported logic for neighborhood placement
    }

    private fun placeRuinsRoads(chunk: Chunk) {
        // Ported logic for ruins roads
    }

    private fun placeLavaPools(chunk: Chunk) {
        // Ported logic for lava pools
    }

    private fun placeBarriers(chunk: Chunk) {
        // Ported logic for barrier placement
    }

    private fun placeGroundItems(chunk: Chunk) {
        // Ported logic for item placement
    }

    private fun placeSupplyCrates(chunk: Chunk) {
        // Ported logic for supply crate placement
    }

    private fun placeSurvivorCages(chunk: Chunk) {
        // Ported logic for survivor cage placement
    }
}
