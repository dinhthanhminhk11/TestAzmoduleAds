package com.ads.control.admob

enum class UmpError {
    INTERNAL_ERROR,
    INTERNET_ERROR,
    INVALID_OPERATION,
    TIME_OUT
}

typealias UmpErrorCode = Int

fun UmpErrorCode.toUmpError(): UmpError {
    return when (this) {
        1 -> UmpError.INTERNAL_ERROR
        2 -> UmpError.INTERNET_ERROR
        3 -> UmpError.INVALID_OPERATION
        4 -> UmpError.TIME_OUT
        else -> throw IllegalArgumentException("Unknown umpErrorCode $this")
    }
}
