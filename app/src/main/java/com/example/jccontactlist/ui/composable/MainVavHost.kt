package com.example.jccontactlist.ui.composable

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.jccontactlist.repository.ContactRepository
import com.example.jccontactlist.ui.navigation.Screen

@Composable
fun MainNavHost(mainNavHostController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = mainNavHostController,
        startDestination = Screen.List.route
    ) {
        composable(route = Screen.List.route) {
            ListScreen(
                ContactRepository.getContacts(), modifier = modifier
            )
        }

        composable(route = Screen.Details.route) {

        }
    }
}