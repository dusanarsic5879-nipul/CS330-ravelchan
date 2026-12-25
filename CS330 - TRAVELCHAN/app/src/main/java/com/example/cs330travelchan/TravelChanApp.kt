package com.example.cs330travelchan

import android.app.Application
import com.example.cs330travelchan.core.data.TravelRepository
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class TravelChanApp:Application(){
    @Inject lateinit var repository: TravelRepository

    private val appScope= CoroutineScope(SupervisorJob()+Dispatchers.IO)

    override fun onCreate(){
        super.onCreate()
        appScope.launch {
            repository.seedInitalDataIfEmpty()
        }
    }


}
