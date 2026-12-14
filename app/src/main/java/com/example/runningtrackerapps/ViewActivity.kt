package com.example.runningtrackerapps

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view)
        val txtOutput = findViewById<TextView>(R.id.txtOutput)

        if (RunData.isValid()) {
            val Output = StringBuilder()
            for (i in RunnData.dates.indices) {
                output.append("Date: ${RunData.dates[i]}\n")
                output.append("Morning steps: ${RunData.morning[i]}\n")
                output.append("Afternoon steps: ${RunData.afternoon[i]}\n")
                output.append("Comment: ${RunData.comments[i]}\n\n")
            }
            txtOutput.text = output.toString()
        } else {
            txtOutput.text = "Error: check that every day has valid data."
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}