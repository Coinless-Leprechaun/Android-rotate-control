package com.example.rotatecontrol

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        status = findViewById(R.id.status)
        findViewById<Button>(R.id.autoButton).setOnClickListener { choose(RotationMode.AUTO) }
        findViewById<Button>(R.id.portraitButton).setOnClickListener { choose(RotationMode.PORTRAIT) }
        findViewById<Button>(R.id.landscapeButton).setOnClickListener { choose(RotationMode.LANDSCAPE) }
        if (!Settings.System.canWrite(this)) status.text = "Devam etmek için sistem ayarı izni gerekli"
    }

    override fun onResume() {
        super.onResume()
        if (Settings.System.canWrite(this)) {
            val pending = getSharedPreferences("rotate", MODE_PRIVATE).getString(RotationMode.PENDING, null)
            if (pending != null) {
                getSharedPreferences("rotate", MODE_PRIVATE).edit().remove(RotationMode.PENDING).apply()
                applyMode(pending)
            }
        }
    }

    private fun choose(mode: String) {
        if (!Settings.System.canWrite(this)) {
            getSharedPreferences("rotate", MODE_PRIVATE).edit().putString(RotationMode.PENDING, mode).apply()
            status.text = "Açılan ekranda Rotate Control için izni etkinleştir"
            startActivity(Intent(Settings.ACTION_MANAGE_WRITE_SETTINGS, Uri.parse("package:$packageName")))
        } else applyMode(mode)
    }

    private fun applyMode(mode: String) {
        if (RotationMode.apply(this, mode)) {
            status.text = RotationMode.label(mode)
            Toast.makeText(this, RotationMode.label(mode), Toast.LENGTH_SHORT).show()
            RotationWidget.refreshAll(this)
        } else status.text = "Ayar değiştirilemedi. İzni kontrol et."
    }
}
