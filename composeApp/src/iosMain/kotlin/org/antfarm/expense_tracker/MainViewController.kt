package org.antfarm.expense_tracker

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App(
    batteryManager = BatteryManager()
) }