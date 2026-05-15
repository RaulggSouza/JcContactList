package com.example.jccontactlist.ui.navigation

sealed class Screen(val route: String) {
    object List: Screen("list")
    object Details: Screen("details")
}