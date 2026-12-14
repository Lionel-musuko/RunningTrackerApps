package com.example.runningtrackerapps

object RunData {
    val dates = arrayOf(
        "2026-10-07", "2026-10-08", "2026-10-09", "2026-10-10", "2026-10-11", "2026-10-12", "2026-10-13"
    )
    val morning = arrayOf(2000, 1500, 2500, 3000, 2200, 3500, 2800)
    val afternoon = arrayOf(3000, 4000, 3200, 3500, 2800, 4500, 3700)
    val comments = arrayOf(
        "First day", "Tired in the morning", "Felt better", "Goofd pace", "Rainy day", "Best run so far", "Strong finish"
    )
    fun isValid(): Boolean {
        return morning.size == dates.size &&
                afternoon.size == dates.size &&
                comments.size == dates.size &&
                morning.all { it >= 0 } &&
                afternoon.all { it >= 0 }
    }
}