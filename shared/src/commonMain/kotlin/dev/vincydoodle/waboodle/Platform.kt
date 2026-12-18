package dev.vincydoodle.waboodle

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
