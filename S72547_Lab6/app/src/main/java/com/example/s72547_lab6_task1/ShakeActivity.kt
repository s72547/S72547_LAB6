package com.example.s72547_lab6_task1

import android.content.Context
import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class ShakeActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var shakeCount = 0
    private var lastShakeTime: Long = 0

    private lateinit var rootLayout: RelativeLayout
    private lateinit var counterLabel: TextView

    private val SHAKE_THRESHOLD = 2.7f
    private val SHAKE_COOLDOWN = 800

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shake)

        rootLayout = findViewById(R.id.shakeRootLayout)
        counterLabel = findViewById(R.id.shakeCounterLabel)
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_ACCELEROMETER) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            val gX = x / 9.81f
            val gY = y / 9.81f
            val gZ = z / 9.81f
            val gForce = sqrt((gX * gX + gY * gY + gZ * gZ).toDouble()).toFloat()

            if (gForce > SHAKE_THRESHOLD) {
                val currentTime = System.currentTimeMillis()
                if (currentTime - lastShakeTime > SHAKE_COOLDOWN) {
                    lastShakeTime = currentTime
                    handleShake()
                }
            }
        }
    }

    private fun handleShake() {
        shakeCount++
        counterLabel.text = "Shake Count: $shakeCount"

        val randomColor = Color.rgb((0..255).random(), (0..255).random(), (0..255).random())
        rootLayout.setBackgroundColor(randomColor)

        Toast.makeText(this, "Shake Detected!", Toast.LENGTH_SHORT).show()
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onResume() {
        super.onResume()
        val accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(this, accel, SensorManager.SENSOR_DELAY_UI)
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}