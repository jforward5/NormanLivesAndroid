package com.normanlives.android.core

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Global game state shared between UI (Compose) and Game Engine.
 * Ported from Swift GameState.swift.
 */
object GameState {
    // Player vitals
    var currentHP = MutableStateFlow(100)
    var maxHP = MutableStateFlow(100)
    var shieldHP = MutableStateFlow(30)
    var shieldMaxHP = MutableStateFlow(30)
    var level = MutableStateFlow(1)
    var currentXP = MutableStateFlow(0)
    var xpToNextLevel = MutableStateFlow(200)
    var coins = MutableStateFlow(0)

    // Game flow
    var isPaused = MutableStateFlow(false)
    var isGameOver = MutableStateFlow(false)
    var isDead = MutableStateFlow(false)
    var showLevelUp = MutableStateFlow(false)
    var showPermadeathWarning = MutableStateFlow(false)

    // Stats
    var enemiesKilled = MutableStateFlow(0)
    var bossesKilled = MutableStateFlow(0)
    var playTime = MutableStateFlow(0L) // Milliseconds
    var distanceTraveled = MutableStateFlow(0f)
    var cratesOpened = MutableStateFlow(0)
    var machinesKilled = MutableStateFlow(0)
    var potionsUsed = MutableStateFlow(0)
    var totalDamageDealt = MutableStateFlow(0)
    var showMissionStory = MutableStateFlow(false)

    // UI State
    var showInventory = MutableStateFlow(false)
    var showArmory = MutableStateFlow(false)
    var showWeaponLab = MutableStateFlow(false)
    var showWeaponSwitch = MutableStateFlow(false)
    var showJournal = MutableStateFlow(false)

    // Survivor Escort
    var isEscortingSurvivor = MutableStateFlow(false)
    var survivorHP = MutableStateFlow(0)
    var survivorMaxHP = MutableStateFlow(0)
    var showSurvivorRescued = MutableStateFlow(false)
    var rescuedSurvivorName = MutableStateFlow("")
    var rescuedSurvivorBonus = MutableStateFlow("")
    var showSurvivorLost = MutableStateFlow(false)

    var inventoryItems = MutableStateFlow<List<Item>>(emptyList())
    var equippedWeaponName = MutableStateFlow("Fists")
    var inventorySlots = MutableStateFlow(10)

    var equippedImmunityGearID = MutableStateFlow<String?>(null)
    var specificEnemyKills = MutableStateFlow<Map<String, Int>>(emptyMap())
    var inventorySlotsBought = MutableStateFlow(0)
    var weaponsMerged = MutableStateFlow(0)

    var ammo = MutableStateFlow(0)
    var maxAmmo = MutableStateFlow(500)

    var hasRangedWeapon = MutableStateFlow(false)
    var isTargetingMode = MutableStateFlow(false)

    var didPerformAttack = MutableStateFlow(false)
    var isTutorialActive = MutableStateFlow(false)
    var didTakeDamage = MutableStateFlow(false)

    var currentBiomeName = MutableStateFlow("Dense Forest")

    var enemyPositions = MutableStateFlow<List<Pair<Float, Float>>>(emptyList())
    var playerWorldPosition = MutableStateFlow(Pair(0f, 0f))

    var equippedSkinID = MutableStateFlow("default")
    var ownedSkinIDs = MutableStateFlow(listOf("default"))

    var isMultiplayer = MutableStateFlow(false)
    var connectedPlayers = MutableStateFlow(0)

    var isSpectating = MutableStateFlow(false)
    var showDeathChoice = MutableStateFlow(false)
    var spectatingPlayerName = MutableStateFlow("")

    var isCasualMode = MutableStateFlow(false)
    var casualSaveSlot = MutableStateFlow(-1)
    var casualRescuedSurvivorIDs = MutableStateFlow<List<String>>(emptyList())

    var showCasualDeathDialog = MutableStateFlow(false)
    var showDeathDropGuide = MutableStateFlow(false)
    var deathDropPosition = MutableStateFlow(Pair(0f, 0f))
    var deathDropTimeRemaining = MutableStateFlow(0L)
    var deathDropItems = MutableStateFlow<List<DeathDropItem>>(emptyList())

    var hasAutoTargeting = MutableStateFlow(false)
    var isAutoTargetingEnabled = MutableStateFlow(false)
    var hasRapidFire = MutableStateFlow(false)
    var activeMilestone = MutableStateFlow<String?>(null)
    var startOfRunImmunityActive = MutableStateFlow(false)

    fun reset() {
        currentHP.value = 100
        maxHP.value = 100
        shieldHP.value = 30
        shieldMaxHP.value = 30
        level.value = 1
        currentXP.value = 0
        xpToNextLevel.value = 200
        coins.value = 0
        isPaused.value = false
        isGameOver.value = false
        isDead.value = false
        showLevelUp.value = false
        enemiesKilled.value = 0
        bossesKilled.value = 0
        playTime.value = 0L
        distanceTraveled.value = 0f
        cratesOpened.value = 0
        machinesKilled.value = 0
        potionsUsed.value = 0
        totalDamageDealt.value = 0
        showMissionStory.value = false
        showInventory.value = false
        showArmory.value = false
        showWeaponLab.value = false
        showWeaponSwitch.value = false
        showJournal.value = false
        isEscortingSurvivor.value = false
        survivorHP.value = 0
        survivorMaxHP.value = 0
        showSurvivorRescued.value = false
        rescuedSurvivorName.value = ""
        rescuedSurvivorBonus.value = ""
        showSurvivorLost.value = false
        inventoryItems.value = emptyList()
        equippedWeaponName.value = "Fists"
        inventorySlots.value = 10
        currentBiomeName.value = "Dense Forest"
        ammo.value = 0
        maxAmmo.value = 500
        equippedImmunityGearID.value = null
        specificEnemyKills.value = emptyMap()
        inventorySlotsBought.value = 0
        weaponsMerged.value = 0
        hasRangedWeapon.value = false
        isTargetingMode.value = false
        didPerformAttack.value = false
        isTutorialActive.value = false
        didTakeDamage.value = false
        enemyPositions.value = emptyList()
        playerWorldPosition.value = Pair(0f, 0f)
        isMultiplayer.value = false
        connectedPlayers.value = 0
        isSpectating.value = false
        showDeathChoice.value = false
        spectatingPlayerName.value = ""
        isCasualMode.value = false
        casualSaveSlot.value = -1
        casualRescuedSurvivorIDs.value = emptyList()
        showCasualDeathDialog.value = false
        showDeathDropGuide.value = false
        deathDropPosition.value = Pair(0f, 0f)
        deathDropTimeRemaining.value = 0L
        deathDropItems.value = emptyList()
        hasAutoTargeting.value = false
        isAutoTargetingEnabled.value = false
        hasRapidFire.value = false
        activeMilestone.value = null
        startOfRunImmunityActive.value = false
    }
}

data class Item(val id: String, val type: ItemType, var quantity: Int)
enum class ItemType { WEAPON, CONSUMABLE, GEAR, MATERIAL }
data class DeathDropItem(val id: String, val x: Float, val y: Float)
