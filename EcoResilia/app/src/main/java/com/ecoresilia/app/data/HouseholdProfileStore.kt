package com.ecoresilia.app.data

import android.content.Context

class HouseholdProfileStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "ampara_household_profile",
            Context.MODE_PRIVATE
        )

    fun load(): HouseholdProfile {
        val profile = HouseholdProfile(
            adults = preferences.getInt("adults", 1),
            children = preferences.getInt("children", 0),
            babies = preferences.getInt("babies", 0),
            olderAdults = preferences.getInt("olderAdults", 0),
            pets = preferences.getInt("pets", 0)
        )

        return if (profile.isValid()) {
            profile
        } else {
            HouseholdProfile()
        }
    }

    fun save(profile: HouseholdProfile) {
        require(profile.isValid()) {
            "No se puede guardar un perfil invalido"
        }

        preferences.edit()
            .putInt("adults", profile.adults)
            .putInt("children", profile.children)
            .putInt("babies", profile.babies)
            .putInt("olderAdults", profile.olderAdults)
            .putInt("pets", profile.pets)
            .apply()
    }
}