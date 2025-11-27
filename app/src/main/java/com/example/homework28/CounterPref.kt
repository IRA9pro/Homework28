package com.example.homework28

import android.content.Context
import androidx.core.content.edit

class CounterPref(context: Context) {

    val pref = context.getSharedPreferences("Counter", Context.MODE_PRIVATE)

    fun count() {
        if (getCountSign())
            pref.edit() { putInt("counter", getCount() + 1) }
        else pref.edit() { putInt("counter", getCount() - 1) }
    }

    fun getCount() = pref.getInt("counter", 0)

    fun countSignIncrease() {
        pref.edit() { putBoolean("counter_sign", true) }
    }

    fun countSignDecrease() {
        pref.edit() { putBoolean("counter_sign", false) }
    }

    fun getCountSign() = pref.getBoolean("counter_sign", true)

}