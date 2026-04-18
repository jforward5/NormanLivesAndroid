package com.normanlives.android.game.entities

import com.normanlives.android.game.ecs.components.*

/**
 * Base Entity in the ECS.
 */
class Entity(val id: String) {
    private val components = mutableMapOf<Class<out Component>, Component>()

    inline fun <reified T : Component> add(component: T) {
        components[T::class.java] = component
    }

    inline fun <reified T : Component> get(): T {
        return components[T::class.java] as T
    }

    inline fun <reified T : Component> has(): Boolean {
        return components.containsKey(T::class.java)
    }

    inline fun <reified T : Component> remove() {
        components.remove(T::class.java)
    }
}
