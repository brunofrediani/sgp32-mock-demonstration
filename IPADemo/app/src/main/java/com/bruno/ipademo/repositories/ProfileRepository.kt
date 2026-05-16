package com.bruno.ipademo.repositories

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import com.bruno.ipademo.models.DeleteResult
import com.bruno.ipademo.models.Profile
import com.bruno.ipademo.parsers.ActivationCodeParser
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ProfileRepository {

    val profiles =
        mutableStateListOf<Profile>()

    private val gson = Gson()

    fun load(context: Context) {
        val prefs =
            context.getSharedPreferences("profiles", Context.MODE_PRIVATE)

        val json = prefs.getString(
            "profiles","[]") ?: "[]"
        val type =
            object : TypeToken<List<Profile>>(){}.type
        profiles.clear()
        profiles.addAll(
            gson.fromJson(json, type)
        )
    }

    fun save(context: Context){
        val prefs =
            context.getSharedPreferences("profiles", Context.MODE_PRIVATE)
        prefs.edit()
            .putString(
                "profiles",
                gson.toJson(profiles)
            )
            .apply()
    }

    fun installProfile(
        context: Context,
        profile: Profile
    ): Boolean{
        val alreadyExists = profiles.any {
            it.iccid == profile.iccid
        }
        if (alreadyExists) return false

        val shouldActivate = profiles.isEmpty()
        profiles.add(
            profile.copy(active = shouldActivate))
        save(context)
        return true
    }

    fun switch(
        context: Context,
        iccid: String
    ) {
        val updated = profiles.map {
            it.copy(
                active = it.iccid == iccid
            )
        }
        profiles.clear()
        profiles.addAll(updated)
        save(context)
    }

    fun delete(context: Context,
               iccid: String
    ): DeleteResult {

        val profile = profiles.find { it.iccid == iccid }
        if (profile == null) return DeleteResult.NotFound
        if (profile.active) return DeleteResult.ActiveProfile

        profiles.removeAll {
            it.iccid == iccid
        }
        save(context)
        return DeleteResult.Success
    }
}
