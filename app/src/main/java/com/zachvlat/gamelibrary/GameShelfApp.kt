package com.zachvlat.gamelibrary

import android.app.Application
import com.zachvlat.gamelibrary.library.GameLibrary

class GameShelfApp : Application() {
    val library by lazy { GameLibrary.create(this) }
}
