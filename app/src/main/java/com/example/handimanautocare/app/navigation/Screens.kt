package com.example.handimanautocare.app.navigation

sealed class Screens(val route: String) {
    object SplashStart : Screens("splash")
    object LoginScreen : Screens("login")
    object SignupScreen : Screens("signup")
    object GuestServiceScreen : Screens("guest_screen")
    object MemberScreen: Screens("member_screen")
    object Members : Screens("members")
    object MemberProfile : Screens("profile")

}