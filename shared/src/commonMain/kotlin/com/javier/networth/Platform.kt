package com.javier.networth

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform