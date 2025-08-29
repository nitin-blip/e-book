package com.example.e_book.presentation.nav

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer


sealed class  Routes{

  @Serializable
   object  Home

    @Serializable
    data class BookByCategory(
     val  categoryName : String,
    )


    @Serializable
    object AllBooks

    @Serializable
    data class PdfViewScreen(
     val  BookUrl : String,
    )




}