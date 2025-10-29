package com.example.enjelpostPmob4

import java.util.concurrent.Executor
import java.util.concurrent.Executors

class AppExecutor private constructor(
    val diskIO: Executor = Executors.newSingleThreadExecutor()
) {
    companion object {
        @Volatile private var instance: AppExecutor? = null
        fun getInstance(): AppExecutor =
            instance ?: synchronized(this) {
                instance ?: AppExecutor().also { instance = it }
            }
    }
}
