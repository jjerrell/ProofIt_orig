package dev.jjerrell.proofit

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
