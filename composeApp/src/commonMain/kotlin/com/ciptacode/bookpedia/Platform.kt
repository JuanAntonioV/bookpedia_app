package com.ciptacode.bookpedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform