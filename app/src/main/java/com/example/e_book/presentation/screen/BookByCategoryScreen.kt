package com.example.e_book.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

import androidx.navigation.NavController
import com.example.e_book.presentation.nav.Routes
import com.example.e_book.viewModel.MyViewModels

@Composable
fun BookByCategoryScreen(
    categoryName: String,
   viewModel: MyViewModels = hiltViewModel(),
    navController: NavController,

) {
    val  state = viewModel.GetAllBooksByCategoryState.collectAsState()
    LaunchedEffect(key1 = Unit) {
        viewModel.getAllBooksByCategory(categoryName)

    }
    when {
        state.value.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){}
            CircularProgressIndicator()
        }

        state.value.error.isNotEmpty() -> {
            Text(text = state.value.error)



        }

        state.value.data.isNotEmpty() -> {

            Column(
                modifier = Modifier.fillMaxSize().padding(40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items (state.value.data){
                        Text(text = it.bookName, modifier = Modifier.fillMaxSize().clickable{
                            navController.navigate(Routes.PdfViewScreen(BookUrl = it.bookUrl))
                        })
                    }

                }
            }
        }
    }


}