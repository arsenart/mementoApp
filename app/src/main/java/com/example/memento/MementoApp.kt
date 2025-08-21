package com.example.memento

import android.app.Application
import androidx.room.Room
import com.example.memento.data.local.db.AppDB
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MementoApp : Application(){}
