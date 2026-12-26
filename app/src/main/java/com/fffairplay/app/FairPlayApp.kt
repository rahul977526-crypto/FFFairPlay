package com.fffairplay.app

import android.app.Application
import com.fffairplay.app.data.SuspectRepository

class FairPlayApp : Application() {
    lateinit var suspectRepo: SuspectRepository
        private set

    override fun onCreate() {
        super.onCreate()
        suspectRepo = SuspectRepository(this)
    }
}
