package com.interview.productbrowserapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform