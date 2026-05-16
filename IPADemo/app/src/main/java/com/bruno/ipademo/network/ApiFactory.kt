package com.bruno.ipademo.network

import android.content.Context
import com.bruno.ipademo.storage.PreferencesManager
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiFactory {

    fun create(context: Context): EimApi {

        val prefs = PreferencesManager(context)

        var baseUrl =
            prefs.getNgrokUrl()

        require(
            baseUrl.isNotBlank()
        )  {
                "Ngrok Url not configured"
                }

        if (!baseUrl.endsWith("/")) {
            baseUrl += "/"
        }


        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(EimApi::class.java)
    }
}
