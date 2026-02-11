package com.example.flashlight

import android.content.pm.PackageManager
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var cameraManager: CameraManager
    private var cameraId: String? = null
    private var isFlashOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.statusText)
        val toggleButton = findViewById<Button>(R.id.toggleButton)

        cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager

        if (packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH)) {
            cameraId = cameraManager.cameraIdList.firstOrNull()
            statusText.text = getString(R.string.flashlight_off)
            toggleButton.isEnabled = true
        } else {
            statusText.text = getString(R.string.flashlight_not_supported)
            toggleButton.isEnabled = false
        }

        toggleButton.setOnClickListener {
            if (hasCameraPermission()) {
                toggleFlash(statusText, toggleButton)
            } else {
                requestCameraPermission()
            }
        }
    }

    private fun toggleFlash(statusText: TextView, toggleButton: Button) {
        cameraId?.let { id ->
            isFlashOn = !isFlashOn
            cameraManager.setTorchMode(id, isFlashOn)
            if (isFlashOn) {
                statusText.text = getString(R.string.flashlight_on)
                toggleButton.text = getString(R.string.turn_off)
            } else {
                statusText.text = getString(R.string.flashlight_off)
                toggleButton.text = getString(R.string.turn_on)
            }
        }
    }

    private fun hasCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            android.Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestCameraPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(android.Manifest.permission.CAMERA),
            CAMERA_PERMISSION_REQUEST_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE && grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            findViewById<TextView>(R.id.statusText).text = getString(R.string.flashlight_off)
        } else {
            findViewById<TextView>(R.id.statusText).text = getString(R.string.permission_required)
        }
    }

    override fun onPause() {
        super.onPause()
        if (isFlashOn) {
            cameraId?.let { cameraManager.setTorchMode(it, false) }
            isFlashOn = false
            findViewById<Button>(R.id.toggleButton).text = getString(R.string.turn_on)
            findViewById<TextView>(R.id.statusText).text = getString(R.string.flashlight_off)
        }
    }

    companion object {
        private const val CAMERA_PERMISSION_REQUEST_CODE = 1001
    }
}
