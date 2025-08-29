package com.example.e_book.presentation.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import com.example.e_book.presentation.nav.Routes

import com.example.e_book.viewModel.MyViewModels
import java.nio.file.WatchEvent

@Composable
fun CategoryScreen(
    viewModels: MyViewModels = hiltViewModel(),
    navController: NavController,
) {

    val state = viewModels.GetAllCategoriesState.collectAsState()
    LaunchedEffect(key1 = Unit){
        viewModels.getAllCategories()

    }
    val  context = LocalContext.current
    when {
        state.value.isLoading -> {

                Box (
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){ CircularProgressIndicator() }

        }

        state.value.error.isNotEmpty() -> {
            Text(text = state.value.error.toString())
            Toast.makeText(context, "${state.value.error}", Toast.LENGTH_SHORT).show()

        }

        state.value.data.isNotEmpty() -> {
            Column(
                modifier = Modifier.fillMaxSize(),

            ) {
                LazyVerticalGrid(
                    GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.value.data){
                        EachCategoryItem(
                            imageUrl = it.CategoryImageUrl,
                            categoryName = it.CategoryName,
                            navController = navController
                        )

                    }
                }
            }
        }
    }


}


@Composable
fun  EachCategoryItem(
    imageUrl : String ,
    categoryName : String = "Category Name",
    navController: NavController
) {
    Card(modifier = Modifier.padding(8.dp).clickable {
        navController.navigate(Routes.BookByCategory(categoryName = categoryName))

    }) {
        Column (
            modifier = Modifier.size(200.dp).padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            SubcomposeAsyncImage(
                model = imageUrl,
                modifier = Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(8.dp)),
                loading = {
                   Box(modifier = Modifier.fillMaxSize(),
                       contentAlignment = Alignment.Center
                      ) {
                       CircularProgressIndicator()
                   }
                },
                contentDescription = "",
                error = {Text(text = "error to  load  image")}
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = categoryName, fontSize = 16.sp, fontWeight = FontWeight.Bold)



        }

    }


}

