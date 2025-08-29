package com.example.e_book.presentation.screen


import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.e_book.presentation.nav.Routes
import com.example.e_book.viewModel.MyViewModels


@Composable
fun AllBookScreen(viewModels: MyViewModels = hiltViewModel(), navController: NavController) {
    val state = viewModels.GetAllBooksState.collectAsState()
    Log.d("TAG", "AllBookScreen: ${state.value.data}")


    LaunchedEffect(key1 = Unit) {
        viewModels.getAllBooks()
    }
    when {
        state.value.isLoading -> {
            CircularProgressIndicator()
        }

        state.value.error.isNotEmpty() -> {
            Text(text = state.value.error)



        }

        state.value.data.isNotEmpty() -> {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                  items (state.value.data){
                      Text(text = it.bookName, modifier = Modifier.fillMaxSize().clickable{
                          navController.navigate(Routes.PdfViewScreen(BookUrl = it.bookUrl))
                      }



                      )
                  }

                        }
                    }
                }
            }
        }











