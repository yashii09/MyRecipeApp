package com.example.myrecipeapp

import okhttp3.Route

sealed class Screen(val route: String) { //take care of individual routes
    object RecipeScreen : Screen(route = "recipeScreen")
    object DetailScreen : Screen(route = "detailScreen")
}