package com.example.runningtrackerapps

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstaceState)
        startContentView(R.layout.activity_main)

        findViewBYId<Button>(R.id.btnView).setOnClickListener {
            startActivity(Intent(this, CalculateActivity::class.java))
        }
        findViewById<Button>(R.id.btnCalculate).setOnClickListener {
            stratActivity(Intent(this, CalculateActivity::class.java))
        }
        findViewById<Button>(R.id.btnExit).setOnClickListener { finishAffinity() }
    }
}