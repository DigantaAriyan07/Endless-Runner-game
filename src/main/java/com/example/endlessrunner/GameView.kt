package com.example.endlessrunner

import android.content.Context
import android.graphics.*
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.MotionEvent

class GameView(context: Context) : SurfaceView(context), Runnable {

    private var thread: Thread? = null
    private var isPlaying = false
    private var background: Bitmap = BitmapFactory.decodeResource(resources, R.drawable.bg)
    private var backgroundX1 = 0f
    private var backgroundX2 = 0f
    private var backgroundSpeed = 10f

    private var playerPaint = Paint()
    private var playerX = 200f
    private var playerY = 0f
    private var playerSize = 100f
    private var isJumping = false
    private var jumpSpeed = 0f
    private var groundY = 0f

    private val surfaceHolder: SurfaceHolder = holder  // ✅ Fixed holder initialization

    init {
        playerPaint.color = Color.BLUE
    }

    override fun run() {
        while (isPlaying) {
            update()
            draw()
            control()
        }
    }

    private fun update() {
        // Move background
        backgroundX1 -= backgroundSpeed
        backgroundX2 -= backgroundSpeed

        // Reset for seamless loop
        if (backgroundX1 + background.width < 0) {
            backgroundX1 = backgroundX2 + background.width
        }
        if (backgroundX2 + background.width < 0) {
            backgroundX2 = backgroundX1 + background.width
        }

        // Jump logic
        if (isJumping) {
            playerY += jumpSpeed
            jumpSpeed += 1f // gravity
            if (playerY >= groundY) {
                playerY = groundY
                isJumping = false
                jumpSpeed = 0f
            }
        }
    }

    private fun draw() {
        if (surfaceHolder.surface.isValid) {
            val canvas = surfaceHolder.lockCanvas()

            val scaledBg = Bitmap.createScaledBitmap(background, width, height, false)

            canvas.drawBitmap(scaledBg, backgroundX1, 0f, null)
            canvas.drawBitmap(scaledBg, backgroundX2, 0f, null)

            // Draw player
            canvas.drawRect(
                playerX,
                playerY - playerSize,
                playerX + playerSize,
                playerY,
                playerPaint
            )

            surfaceHolder.unlockCanvasAndPost(canvas)
        }
    }

    private fun control() {
        Thread.sleep(17) // ~60 FPS
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN && !isJumping) {
            isJumping = true
            jumpSpeed = -20f
        }
        return true
    }

    fun resume() {
        isPlaying = true
        thread = Thread(this)
        thread?.start()
    }

    fun pause() {
        isPlaying = false
        try {
            thread?.join()
        } catch (e: InterruptedException) {
            e.printStackTrace()
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        groundY = (h - 100).toFloat()
        playerY = groundY
        backgroundX2 = background.width.toFloat()
    }
}
