package com.example.jetpacktutorial.utils

import android.util.Log
import com.google.android.datatransport.runtime.BuildConfig

class CommonMethod {

    fun logger(tag:String, message:String){
        if (BuildConfig.DEBUG) { // Only log in debug mode
            Log.d(tag, message)
        }
    }
}