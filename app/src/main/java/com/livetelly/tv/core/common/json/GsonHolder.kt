package com.livetelly.tv.core.common.json

import com.google.gson.Gson

object GsonHolder {
    val DEFAULT: Gson = Gson()
    val gson: Gson get() = DEFAULT
}
