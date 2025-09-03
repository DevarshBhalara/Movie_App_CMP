package org.movie_app_cmp.project.ui.utils

import kotlin.math.round

class Utils {


    companion object {
        fun formatMinutes(minutes: Int): String {
            val hours = minutes / 60
            val remainingMinutes = minutes % 60
            return if (hours > 0) {
                "$hours" + "h" + " $remainingMinutes" + "m"
            } else {
                "$remainingMinutes" + "m"
            }
        }
    }

}

fun formatOneDecimal(value: Double): String {
    return "${(round(value * 10) / 10)}" + "/10"

}
