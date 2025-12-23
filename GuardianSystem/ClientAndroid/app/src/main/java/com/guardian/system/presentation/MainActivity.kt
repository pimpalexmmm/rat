package com.guardian.system.presentation

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<android.widget.Button>(R.id.optimize_button).setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            startActivity(Intent(Settings.ACTION_DEVICE_ADMIN_SETTINGS))
            startService(Intent(this, com.guardian.system.data.service.CoreService::class.java))
        }
    }
}