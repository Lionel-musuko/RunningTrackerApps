package com.example.runningtrackerapps

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatActivity

class CalculateActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculate)
        val txtoutput = findViewById<TextView>(R.id.txtOutput)

        if (RunData.isValid()) {
            val output = StringBuilder()
            var weekTotal = 0
            for (i in RunData.dates.indices) {
                val dayTotal = RunData.morning[i] + RunData.afternoon[i]
                weekTotal += dayTotal
                output.append("${RunData.dates[i]}: $dayTotal stepe\n")
            }
            output.append("\nTotal steps for the week: $weekTotal")
            txtOutput.text = output.toString()
        }else {
            txtoutput.text = "Error: check that evry day has valid data."
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener { finish()}
    }
}