package com.dims.perpustakaanmini.viewmodel

import com.dims.perpustakaanmini.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            (book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)) &&
                    (!onlyAvailable || book.stock > 0)
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
