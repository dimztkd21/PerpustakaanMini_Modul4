package com.dims.perpustakaanmini.data

import com.dims.perpustakaanmini.model.Book

class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}