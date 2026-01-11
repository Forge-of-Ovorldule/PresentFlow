package forgeofovorldule.presentflow

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform