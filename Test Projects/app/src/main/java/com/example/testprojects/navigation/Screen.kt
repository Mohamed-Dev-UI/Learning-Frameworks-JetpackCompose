package com.example.testprojects.navigation

const val ArgumentKey1 = "id"
const val ArgumentKey2 = "name"

const val Root_Route = "Root"
const val Bottom_Route = "Bottom"
const val Auth_Route = "Authentication"
const val TableOfContents_Route = "TableOfContents"

enum class ProjectsRoutes {
    TEXT_FORMATER_SCREEN,
    CIRCULAR_INDICATOR_SCREEN;

    fun passNameAndId(id: Int, name: String) = "${this.name}/$id/$name"
}

sealed class Screen(val route: String) {
    data object TableOfContents : Screen("TableOfContentsScreen")
    data object TextFormater : Screen("${ProjectsRoutes.TEXT_FORMATER_SCREEN.name}/{$ArgumentKey1}/{$ArgumentKey2}")
    data object CircularIndicator : Screen("${ProjectsRoutes.CIRCULAR_INDICATOR_SCREEN.name}?$ArgumentKey1={$ArgumentKey1}?$ArgumentKey2={$ArgumentKey2}")

    data object Login : Screen("LoginScreen")
    data object SignUp : Screen("SignUpScreen")

    fun passNameAndId(id: Int, name: String) = route.replace("/{$ArgumentKey1}/{$ArgumentKey2}", "/$id/$name")
}
