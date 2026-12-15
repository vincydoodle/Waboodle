package dev.vincydoodle.webdoodle

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
