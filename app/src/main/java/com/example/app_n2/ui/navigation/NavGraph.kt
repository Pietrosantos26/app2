package com.example.app_n2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.app_n2.ui.editreservation.EditReservationScreen
import com.example.app_n2.ui.home.HomeScreen
import com.example.app_n2.ui.reservations.ReservationsScreen
import com.example.app_n2.ui.restaurantdetail.RestaurantDetailScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Reservations : Screen("reservations")
    data class RestaurantDetail(val restaurantId: String = "{restaurantId}") : Screen("restaurant_detail/{restaurantId}") {
        fun createRoute(restaurantId: String) = "restaurant_detail/$restaurantId"
    }
    data class EditReservation(val reservationId: String = "{reservationId}") : Screen("edit_reservation/{reservationId}") {
        fun createRoute(reservationId: String) = "edit_reservation/$reservationId"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onRestaurantClick = { restaurantId ->
                    navController.navigate(Screen.RestaurantDetail("").createRoute(restaurantId))
                },
                onReservationsClick = {
                    navController.navigate(Screen.Reservations.route)
                }
            )
        }
        
        composable(Screen.Reservations.route) {
            ReservationsScreen(
                onEditClick = { reservationId ->
                    navController.navigate(Screen.EditReservation("").createRoute(reservationId))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("restaurant_detail/{restaurantId}") { backStackEntry ->
            val restaurantId = backStackEntry.arguments?.getString("restaurantId") ?: ""
            RestaurantDetailScreen(
                restaurantId = restaurantId,
                onReservationCreated = {
                    navController.navigate(Screen.Reservations.route)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("edit_reservation/{reservationId}") { backStackEntry ->
            val reservationId = backStackEntry.arguments?.getString("reservationId") ?: ""
            EditReservationScreen(
                reservationId = reservationId,
                onReservationUpdated = {
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

