package com.example.e_book.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Category
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch



@Composable
fun TabScreen(navController: NavHostController) {

    val  tabs = listOf(
        TabItem("Categories ", Icons.Default.Category,Icons.Filled.Category),
        TabItem("Categories ", Icons.Default.Book,Icons.Filled.Book),
        )
    val  pageState = rememberPagerState(pageCount = {tabs.size})
    val  scope = rememberCoroutineScope()


    Column(
        modifier = Modifier.fillMaxSize().padding(15.dp)

    ) {
        TabRow(
            selectedTabIndex =  pageState.currentPage,
            modifier = Modifier.fillMaxWidth()
        ) {
           tabs.forEachIndexed { index, tabItem ->
               Tab(
                   modifier = Modifier.fillMaxWidth(),
                   selected = pageState.currentPage == index,
                   onClick = {
                       scope .launch {
                           pageState.animateScrollToPage(index)
                       }

                   },

                   text ={
                       Row (
                           verticalAlignment = Alignment.CenterVertically,
                       ){
                           Icon(
                               if (pageState.currentPage == index) tabItem.fillIcon else tabItem.icon,
                               contentDescription = tabItem.title
                           )

                           Text(text = tabItem.title)
                       }
                   },
                   selectedContentColor = MaterialTheme.colorScheme.primary,
                   unselectedContentColor = MaterialTheme.colorScheme.onSurface,
               )
           }
        }
        HorizontalPager(state = pageState){
            when(it){
                0 -> CategoryScreen(navController = navController)
                1 -> AllBookScreen(navController = navController,)

            }
        }


    }

    
}

data class  TabItem(
    val  title:String,
    val  icon: ImageVector,
    val  fillIcon:ImageVector,
)