package com.example.myrecipeapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun RecipeApp(navController: NavHostController){
    val recipeViewModel : MainViewModel = viewModel()
    val viewState by recipeViewModel.categoriesState

    NavHost(navController = navController, startDestination = Screen.RecipeScreen.route){
        composable(route = Screen.RecipeScreen.route){
            RecipeScreen(viewState = viewState, navigateToDetail = { // it: NavBackStackEntry
                //This part is responsible for passing data from the current screen to the detail screen
                // It utilizes the saveStateHandle, which is a component of the compose navigation framework
                //navController.currentBackStackEntry retrieves the current backstack navigation entry which represent the current screen state within the navigation graph
                // all the flow of moving one screen to another is stored in this currentBackStack entry
                //saveStateHandle is a mechanism for passing data between different screens. It provides a way to store and retrieve data that needs to be passed to the next screen
                //"cat" is the key and "it" is the value(category) that we get from the recipeScreen
                navController.currentBackStackEntry?.savedStateHandle?.set("cat", it) // here we are storing the category
                navController.navigate(Screen.DetailScreen.route)
            })
        }

        composable(route = Screen.DetailScreen.route) { // it: NavBackStackEntry
            val category = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<Category>("cat") ?: Category("","","","")
            CategoryDetailedScreen(category)
        }
    }
}