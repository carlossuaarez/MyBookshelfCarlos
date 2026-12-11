package com.example.mybookshelfcarlos.screens.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mybookshelfcarlos.domain.model.Book
import com.example.mybookshelfcarlos.domain.repository.BooksRepository

class HomeViewModel(private val repository: BooksRepository): ViewModel() {
    private val _bookListFull = MutableLiveData<List<Book>>()
    private val _bookList = MutableLiveData<List<Book>>()
    val bookList:LiveData<List<Book>> = _bookList

    init {
        _bookListFull.value = repository.getAllBooks()
        _bookList.value = _bookListFull.value?.let { filterBookList(it, 0) }
    }
}