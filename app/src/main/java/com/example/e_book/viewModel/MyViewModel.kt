package com.example.e_book.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_book.common.ResultState
import com.example.e_book.data.BookCategoryModels
import com.example.e_book.data.BookModels
import com.example.e_book.repo.repo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MyViewModels  @Inject constructor(val  repo: repo) : ViewModel() {

    private val _GetAllBooksState = MutableStateFlow(GetAllBookState())
    val GetAllBooksState = _GetAllBooksState.asStateFlow()


    private val _GetAllCategoriesState = MutableStateFlow( GetAllCategoryState())
    val GetAllCategoriesState = _GetAllCategoriesState.asStateFlow()

  private  val _GetAllBooksByCategoryState = MutableStateFlow( GetAllBookByCategoryState())
    val GetAllBooksByCategoryState = _GetAllBooksByCategoryState.asStateFlow()


    fun  getAllBooksByCategory(categoryName : String){
        viewModelScope.launch(Dispatchers.IO) {
            repo.getAllBooksByCategory(categoryName).collect{
                when (it) {
                    is ResultState.Success -> {
                        _GetAllBooksByCategoryState.value = GetAllBookByCategoryState(data = it.data)
                    }
                    is ResultState.Error -> {
                        _GetAllBooksByCategoryState.value = GetAllBookByCategoryState(error = it.exception)
                    }
                    is ResultState.Loading -> {
                        _GetAllBooksByCategoryState.value = GetAllBookByCategoryState(isLoading = true)
                    }
                }
            }
    }}

    fun getAllBooks() {
        viewModelScope.launch(Dispatchers.IO) {
            repo.getAllBooks().collect {
                when (it) {
                    is ResultState.Success -> {
                        _GetAllBooksState.value = GetAllBookState(data = it.data)
                    }

                    is ResultState.Error -> {
                        _GetAllBooksState.value = GetAllBookState(error = it.exception)
                    }

                    is ResultState.Loading -> {
                        _GetAllBooksState.value = GetAllBookState(isLoading = true)
                    }

                }
            }

        }
    }


    fun  getAllCategories(){
             viewModelScope.launch(Dispatchers.IO) {
                 repo.getAllCategories().collect {
                     when (it) {
                         is ResultState.Success -> {
                             _GetAllCategoriesState.value = GetAllCategoryState(data = it.data)
                         }

                         is ResultState.Error -> {
                             _GetAllCategoriesState.value =
                                 GetAllCategoryState(error = it.exception)
                         }

                         is ResultState.Loading -> {
                             _GetAllCategoriesState.value = GetAllCategoryState(isLoading = true)
                         }

                     }
                 }
        }




    }

    data class GetAllBookState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: List<BookModels> = emptyList()
    )

    data class GetAllCategoryState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: List<BookCategoryModels> = emptyList()
    )
    data class GetAllBookByCategoryState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: List<BookModels> = emptyList()
    )

}