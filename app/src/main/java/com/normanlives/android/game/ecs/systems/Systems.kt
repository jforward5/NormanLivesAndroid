package com.normanlives.android.game.ecs.systems

import com.normanlives.android.game.ecs.components.*
import com.normanlives.android.game.entities.Entity

/**
 * Base System for the ECS.
 */
abstract class GameSystem {
    abstract fun update(entities: List<Entity>, deltaTime: Float)
}

class MovementSystem : GameSystem() {
    override fun update(entities: List<Entity>, deltaTime: Float) {
        entities.filter { it.has<TransformComponent>() && it.has<PhysicsComponent>() }.forEach { entity ->
            val transform = entity.get<TransformComponent>()
            val physics = entity.get<PhysicsComponent>()
            transform.x += physics.vx * deltaTime
            transform.y += physics.vy * deltaTime
        }
    }
}

class CombatSystem : GameSystem() {
    override fun update(entities: List<Entity>, deltaTime: Float) {
        // Ported combat logic: check collisions between attackers and targets
        // Apply damage to HealthComponent
    }
}

class AISystem : GameSystem() {
    override fun update(entities: List<Entity>, deltaTime: Float) {
        entities.filter { it.has<AIComponent>() }.forEach { entity ->
            val ai = entity.get<AIComponent>()
            val transform = entity.get<TransformComponent>()
            // Logic for switching AI states and moving towards player if Aggro
        }
    }
}
