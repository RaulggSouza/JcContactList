package com.example.jccontactlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.jccontactlist.ui.composable.MainNavHost
import com.example.jccontactlist.ui.composable.MainTopAppBar
import com.example.jccontactlist.ui.navigation.Screen
import com.example.jccontactlist.ui.theme.JcContactListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainNavHostController: NavHostController = rememberNavController()
            val navBackStackEntry by mainNavHostController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            JcContactListTheme {
                Scaffold(
                    topBar = { MainTopAppBar(showActions = (currentRoute == Screen.List.route)) {
                        mainNavHostController.navigate(Screen.Details.route)
                    } },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MainNavHost(mainNavHostController = mainNavHostController, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}