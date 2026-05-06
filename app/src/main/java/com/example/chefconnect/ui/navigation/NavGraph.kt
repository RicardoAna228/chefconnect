package com.example.chefconnect.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import com.example.chefconnect.ui.screens.*
import com.example.chefconnect.ui.viewmodel.MealViewModel
import com.example.chefconnect.ui.viewmodel.SearchViewModel

sealed class Screen(val route: String, val label: String, val icon: @Composable () -> Unit) {
    object Home : Screen("home", "Home", { Icon(Icons.Default.Home, contentDescription = null) })
    object Search : Screen("search", "Buscar", { Icon(Icons.Default.Search, contentDescription = null) })
    object Favorites : Screen("favorites", "Favoritos", { Icon(Icons.Default.Favorite, contentDescription = null) })
    object MealGrid : Screen("mealGrid/{category}", "", {})
    object MealDetail : Screen("mealDetail/{mealId}", "", {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val mealViewModel: MealViewModel = viewModel()
    val searchViewModel: SearchViewModel = viewModel()

    // Manejo de deep link externo
    val deepLinkIntent = navController
        .getBackStackEntry("mealDetail/{mealId}")
    // El deep link ya se maneja con la definición de la ruta

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                NavigationBarItem(
                    selected = currentRoute == Screen.Home.route,
                    onClick = { navController.navigate(Screen.Home.route) { popUpTo(Screen.Home.route) { inclusive = true } } },
                    icon = Screen.Home.icon,
                    label = { Text(Screen.Home.label) }
                )
                NavigationBarItem(
                    selected = currentRoute == Screen.Search.route,
                    onClick = { navController.navigate(Screen.Search.route) { popUpTo(Screen.Home.route) } },
                    icon = Screen.Search.icon,
                    label = { Text(Screen.Search.label) }
                )
                NavigationBarItem(
                    selected = currentRoute == Screen.Favorites.route,
                    onClick = { navController.navigate(Screen.Favorites.route) { popUpTo(Screen.Home.route) } },
                    icon = Screen.Favorites.icon,
                    label = { Text(Screen.Favorites.label) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(onFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo("splash") { inclusive = true }
                    }
                })
            }
            composable(Screen.Home.route) {
                CategoriesScreen(
                    viewModel = mealViewModel,
                    onCategoryClick = { category ->
                        navController.navigate("mealGrid/$category")
                    }
                )
            }
            composable(
                Screen.MealGrid.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                MealGridScreen(
                    category = category,
                    viewModel = mealViewModel,
                    onMealClick = { mealId ->
                        navController.navigate("mealDetail/$mealId")
                    }
                )
            }
            composable(
                Screen.MealDetail.route,
                deepLinks = listOf(navDeepLink { uriPattern = "chefconnect://details/{mealId}" }),
                arguments = listOf(navArgument("mealId") { type = NavType.StringType })
            ) { backStackEntry ->
                val mealId = backStackEntry.arguments?.getString("mealId") ?: ""
                MealDetailScreen(
                    mealId = mealId,
                    viewModel = mealViewModel
                )
            }
            composable(Screen.Search.route) {
                SearchScreen(
                    searchViewModel = searchViewModel,
                    onMealClick = { mealId ->
                        navController.navigate("mealDetail/$mealId")
                    }
                )
            }
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    viewModel = mealViewModel,
                    onMealClick = { mealId ->
                        navController.navigate("mealDetail/$mealId")
                    }
                )
            }
        }
    }
}