package com.example.e_book.repo
import android.util.Log
import com.example.e_book.common.BOOK_CATEGORY_PATH
import com.example.e_book.common.BOOK_PATH
import com.example.e_book.common.ResultState
import com.example.e_book.data.BookCategoryModels
import com.example.e_book.data.BookModels
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import jakarta.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class  repo @Inject constructor(val  firebaseDatabase: FirebaseDatabase) {
    fun getAllBooks(): Flow<ResultState<List<BookModels>>> = callbackFlow {
        trySend(ResultState.Loading)

        val postListener = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                var items: List<BookModels> = emptyList()

                items = dataSnapshot.children.map { values ->
                    values.getValue<BookModels>()!!


                }
                Log.d("TAG", "onDataChange: $items")

                trySend(ResultState.Success(items))
            }

            override fun onCancelled(databaseError: DatabaseError) {
                trySend(ResultState.Error(databaseError.message))


            }
        }



        firebaseDatabase.reference.child(BOOK_PATH).addValueEventListener(postListener)
        awaitClose {
            close()
        }


    }

    fun getAllCategories(): Flow<ResultState<List<BookCategoryModels>>> = callbackFlow {
        trySend(ResultState.Loading)

        val postListener = object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                var items: List<BookCategoryModels> = emptyList()

                items = dataSnapshot.children.map { values ->
                    values.getValue<BookCategoryModels>()!!


                }
                Log.d("TAG", "onDataChange: $items")

                trySend(ResultState.Success(items))
            }

            override fun onCancelled(databaseError: DatabaseError) {
                trySend(ResultState.Error(databaseError.message))


            }
        }



        firebaseDatabase.reference.child(BOOK_CATEGORY_PATH).addValueEventListener(postListener)
        awaitClose {
            close()
        }


    }


    fun getAllBooksByCategory(categoryName: String): Flow<ResultState<List<BookModels>>> =
        callbackFlow {

            trySend(ResultState.Loading)

            val postListener = object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    var items: List<BookModels> = emptyList()
                    items = dataSnapshot.children.filter {
                        it.getValue<BookModels>()!!.bookCategory == categoryName
                    }.map {
                        it.getValue<BookModels>()!!
                    }
                    trySend(ResultState.Success(data = items))

                }

                override fun onCancelled(databaseError: DatabaseError) {
                    trySend(ResultState.Error(databaseError.message))
                }
            }

            firebaseDatabase.reference.child(BOOK_PATH).addValueEventListener(postListener)
            awaitClose {
                close()
            }

        }
}