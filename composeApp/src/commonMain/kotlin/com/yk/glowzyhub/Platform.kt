package com.yk.glowzyhub

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform