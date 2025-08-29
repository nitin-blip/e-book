package com.example.e_book.presentation.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.e_book.presentation.screen.BookByCategoryScreen
import com.example.e_book.presentation.screen.PdfViewScreen
import com.example.e_book.presentation.screen.TabScreen


@Composable
fun App() {
    val  navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Home,
        modifier = Modifier){

        composable<Routes.Home>{
            TabScreen(navController)


        }
        composable<Routes.PdfViewScreen>{
            val  data =it.toRoute<Routes.PdfViewScreen>()
            PdfViewScreen(BoookUrl = data.BookUrl)


        }
        composable<Routes.BookByCategory>{
            val  data =it.toRoute<Routes.BookByCategory>()
            BookByCategoryScreen(navController =navController , categoryName = data.categoryName)


        }


    }

}