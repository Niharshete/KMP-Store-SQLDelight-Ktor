package com.learn.learnsqldelightwithktor

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform