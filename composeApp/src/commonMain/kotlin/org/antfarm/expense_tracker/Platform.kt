package org.antfarm.expense_tracker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform