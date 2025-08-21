package com.johnnsantana.nutrisport

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform