package com.alqamar.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
