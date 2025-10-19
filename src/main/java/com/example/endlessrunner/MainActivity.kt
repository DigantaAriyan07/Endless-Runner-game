package com.example.endlessrunner

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.mygame.GameView // <-- ADD THIS LINE

class MainActivity : ComponentActivity() {
    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        gameView = GameView(this)
        setContentView(gameView)
    }
}
