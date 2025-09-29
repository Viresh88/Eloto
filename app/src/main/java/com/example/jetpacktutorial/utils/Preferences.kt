package com.example.jetpacktutorial.utils

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import javax.crypto.AEADBadTagException


object Preferences{

    private val preferenceName = "encrypt_preferences_eloto"
    private lateinit var sharedPreferences : SharedPreferences

    fun init(context: Context) {
        try {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()

            sharedPreferences = EncryptedSharedPreferences.create(
                context,
                preferenceName,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        } catch (e: AEADBadTagException) {
            // Corrupted prefs, clear them
            context.deleteSharedPreferences(preferenceName)
            Log.d("Preferences", "EncryptedSharedPreferences corrupted, cleared")

            // Retry once after clear
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()

            sharedPreferences = EncryptedSharedPreferences.create(
                context,
                preferenceName,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        }
    }

    fun clearAll() {
        sharedPreferences.edit().clear().apply()
    }

    /*var hierarchy: List<OrgRes>?
        get() {
            val json = sharedPreferences.getString(Constants.HIERARCHY_LIST, null) ?: return null
            val type = object : TypeToken<List<OrgRes>>() {}.type
            return Gson().fromJson(json, type)
        }
        set(value) {
            val editor = sharedPreferences.edit()
            if (value != null) {
                val json = Gson().toJson(value)
                editor.putString(Constants.HIERARCHY_LIST, json)
            } else {
                editor.remove(Constants.HIERARCHY_LIST)
            }
            editor.apply()
        }*/

    fun deleteSharedValue(key: String?) {
        if (key != null) sharedPreferences.edit().remove(key).apply()
    }

    fun containsKey(key: String?): Boolean {
        return key != null && sharedPreferences.contains(key)
    }

    fun putString(key: String?, value: String?) {
        if (key != null) sharedPreferences.edit().putString(key, value).apply()
    }

    fun putBoolean(key: String?, value: Boolean) {
        if (key != null) sharedPreferences.edit().putBoolean(key, value).apply()
    }

    fun putInt(key: String?, value: Int) {
        if (key != null) sharedPreferences.edit().putInt(key, value).apply()
    }

    fun putDouble(key: String?, value: Double) {
        if (key != null) {
            sharedPreferences.edit()
                .putLong(key, java.lang.Double.doubleToRawLongBits(value))
                .apply()
        }
    }

    fun getString(key: String, defaultValue: String = ""): String {
        return sharedPreferences.getString(key, defaultValue) ?: defaultValue
    }

    fun getBoolean(key: String?, defaultValue: Boolean = false): Boolean {
        return key != null && sharedPreferences.contains(key)
                && sharedPreferences.getBoolean(key, defaultValue)
    }

    fun getInt(key: String?, defaultValue: Int = 0): Int {
        return if (key != null && sharedPreferences.contains(key))
            sharedPreferences.getInt(key, defaultValue) else defaultValue
    }

    fun getDouble(key: String?, defaultValue: Double = 0.0): Double {
        return if (key != null && sharedPreferences.contains(key))
            java.lang.Double.longBitsToDouble(
                sharedPreferences.getLong(
                    key,
                    java.lang.Double.doubleToLongBits(defaultValue)
                )
            ) else defaultValue
    }
}