package com.joseb91.chirp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform