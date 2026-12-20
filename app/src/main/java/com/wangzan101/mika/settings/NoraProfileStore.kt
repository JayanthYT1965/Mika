package com.wangzan101.mika.settings

import android.content.Context
import android.content.SharedPreferences

/**
 * Blank-by-default universal Owner Profile for NORA.
 * Stored locally on-device with zero pre-seeded personal names or demo data.
 */
data class NoraOwnerProfile(
    val onboarded: Boolean = false,
    val name: String = "",
    val location: String = "",
    val role: String = "",
    val age: String = "",
    val weight: String = "",
    val height: String = "",
    val greetingTone: String = "Warm", // "Warm" or "Crisp"
    val autonomyMode: String = "Ask",  // "Ask" (default safe) or "Autonomous"
) {
    /** Builds concise context injected into NORA's system prompt automatically. */
    fun toSystemPromptContext(): String {
        val parts = buildList {
            if (name.isNotBlank()) add("Name: $name")
            if (location.isNotBlank()) add("Location: $location")
            if (role.isNotBlank()) add("Role: $role")
            if (age.isNotBlank()) add("Age: $age")
            if (weight.isNotBlank()) add("Weight: $weight")
            if (height.isNotBlank()) add("Height: $height")
            add("Greeting tone: $greetingTone")
            add("Autonomy mode: $autonomyMode (${if (autonomyMode == "Ask") "always pause for confirmation before sensitive actions" else "proceed smoothly on approved tasks"})")
        }
        return "Owner Profile (NORA):\n" + parts.joinToString("\n")
    }
}

object NoraProfileStore {
    private const val PREFS_NAME = "nora_owner_profile"

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(context: Context): NoraOwnerProfile {
        val p = prefs(context)
        return NoraOwnerProfile(
            onboarded = p.getBoolean("onboarded", false),
            name = p.getString("name", "") ?: "",
            location = p.getString("location", "") ?: "",
            role = p.getString("role", "") ?: "",
            age = p.getString("age", "") ?: "",
            weight = p.getString("weight", "") ?: "",
            height = p.getString("height", "") ?: "",
            greetingTone = p.getString("greeting_tone", "Warm") ?: "Warm",
            autonomyMode = p.getString("autonomy_mode", "Ask") ?: "Ask",
        )
    }

    fun save(context: Context, profile: NoraOwnerProfile) {
        prefs(context).edit()
            .putBoolean("onboarded", profile.onboarded)
            .putString("name", profile.name.trim())
            .putString("location", profile.location.trim())
            .putString("role", profile.role.trim())
            .putString("age", profile.age.trim())
            .putString("weight", profile.weight.trim())
            .putString("height", profile.height.trim())
            .putString("greeting_tone", profile.greetingTone)
            .putString("autonomy_mode", profile.autonomyMode)
            .apply()
    }

    fun clearAll(context: Context) {
        prefs(context).edit().clear().apply()
    }
}
