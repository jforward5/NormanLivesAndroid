package com.normanlives.android.game.ecs.components

import com.normanlives.android.game.models.Rect

// Base Component Interface
interface Component

// Core Components
data class TransformComponent(var x: Float, var y: Float, var rotation: Float = 0f) : Component
data class SpriteComponent(val textureName: String, var scale: Float = 1f) : Component
data class PhysicsComponent(var vx: Float = 0f, var vy: Float = 0f, val mass: Float = 1f) : Component
data class MovementComponent(var speed: Float = 0f) : Component
data class AnimationComponent(var currentFrame: Int = 0, var frameTimer: Float = 0f) : Component

// Combat Components
data class HealthComponent(var current: Int, var max: Int) : Component
data class CombatComponent(var attackPower: Int, var attackRange: Float) : Component
data class WeaponComponent(var weaponId: String) : Component
data class ProjectileComponent(var damage: Int, var speed: Float) : Component
data class ShieldComponent(var current: Int, var max: Int) : Component
data class ImmunityComponent(var immunityId: String?) : Component
data class LootDropComponent(val lootTableId: String) : Component

// AI Components
data class AIComponent(var state: AIState = AIState.IDLE) : Component
enum class AIState { IDLE, PATROL, AGGRO, CHASE, ATTACK }
data class PatrolComponent(val points: List<Pair<Float, Float>>, var currentPointIndex: Int = 0) : Component
data class AggroComponent(var aggroRadius: Float = 100f) : Component
data class FollowComponent(var targetId: String? = null) : Component
data class BossComponent(var phase: Int = 1) : Component

// Player Components
data class InventoryComponent(val slots: Int) : Component
data class ExperienceComponent(var currentXP: Int, var level: Int) : Component
data class DodgeComponent(var cooldown: Float = 0f) : Component

// Multiplayer Components
data class NetworkIdentityComponent(val networkId: String) : Component
data class NetworkSyncComponent(var lastSyncTime: Long = 0) : Component
data class NetworkEnemyComponent(val enemyType: String) : Component
