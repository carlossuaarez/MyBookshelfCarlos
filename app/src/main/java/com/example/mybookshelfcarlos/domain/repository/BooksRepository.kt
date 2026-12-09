package com.example.mybookshelfcarlos.domain.repository

import com.example.mybookshelfcarlos.domain.model.Book

interface BooksRepository {
    fun getAllBooks():List<Book>
}