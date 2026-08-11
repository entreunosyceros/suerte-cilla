package com.entreunosyceros.suertecilla.util

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlin.math.abs
import kotlin.math.sqrt

/**
 * Detects phone shaking via accelerometer.
 * [onShakeActive] is called on each shake peak (keeps the shake session alive).
 * [onShakeEnded] fires once after [settleMs] without peaks.
 */
class ShakeDetector(
    context: Context,
    private val threshold: Float = 2.8f,
    private val settleMs: Long = 350L,
    private val onShakeActive: () -> Unit,
    private val onShakeEnded: () -> Unit
) : SensorEventListener {

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer =
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private var lastShakeAt = 0L
    private var shaking = false

    fun start() {
        accelerometer?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    fun stop() {
        sensorManager.unregisterListener(this)
        shaking = false
    }

    override fun onSensorChanged(event: SensorEvent) {
        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]
        val now = System.currentTimeMillis()

        // Aceleración total menos gravedad ≈ fuerza de la sacudida
        val magnitude = sqrt(x * x + y * y + z * z)
        val force = abs(magnitude - SensorManager.GRAVITY_EARTH)

        if (force > threshold) {
            lastShakeAt = now
            if (!shaking) {
                shaking = true
            }
            onShakeActive()
        } else if (shaking && now - lastShakeAt > settleMs) {
            shaking = false
            onShakeEnded()
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}
