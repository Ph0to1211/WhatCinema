package come.jadesoft.whatcinema

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform