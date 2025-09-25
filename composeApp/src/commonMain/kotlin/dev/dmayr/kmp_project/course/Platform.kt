package dev.dmayr.kmp_project.course

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
