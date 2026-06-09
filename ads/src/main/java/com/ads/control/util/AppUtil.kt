package com.ads.control.util

object AppUtil {
    @JvmField
    var VARIANT_DEV: Boolean? = true

    @JvmField
    var currentTotalRevenue001Ad: Float = 0f

    @JvmStatic
    fun countCharInStr(str: String, targetChar: Char): Int {
        var count = 0
        for (c in str.toCharArray()) {
            if (c == targetChar) {
                count++
            }
        }
        return count
    }
}
