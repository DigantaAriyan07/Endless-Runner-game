package com.example.endlessrunner

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

class Player(var x: Float, var y: Float) {
    private var velocityY = 0f
    private val gravity = 1f
    private val jumpPower = -20f
    private val ground = 1000f  // ground level (adjust based on screen)

    fun update() {
        y += velocityY
        velocityY += gravity

        if (y > ground) {
            y = ground
            velocityY = 0f
        }
    }

    fun jump() {
        if (y >= ground) { // only jump if on ground
            velocityY = jumpPower
        }
    }

    fun draw(canvas: Canvas, paint: Paint) {
        paint.color = Color.BLUE
        canvas.drawRect(x, y - 100, x + 100, y, paint) // simple square player
    }
}
