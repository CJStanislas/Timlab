package re.scdev.timlab

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
