package com.ads.control.config

class TaichiConfig {
    var isEnableTaichi: Boolean = true
    var day2ImpressionThreshold: Int = 10
    var revenueThresholdUsd: Double = 0.01

    constructor()

    constructor(enableTaichi: Boolean) {
        this.isEnableTaichi = enableTaichi
    }
}
