package org.example.demo1.book_list.Domain.Model

import kotlinx.coroutines.flow.Flow
import org.example.demo1.Core.domain.DataError
import org.example.demo1.Core.domain.EmptyResult
import org.example.demo1.Core.domain.Result

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote>
    suspend fun getBookDescription(bookId: String): Result<String?, DataError>

    fun getFavoriteBooksFlow(): Flow<List<Book>>
    fun isFavoriteBook(id: String): Flow<Boolean>
    suspend fun markAsFavorite(book: Book): EmptyResult<DataError.Local>
    suspend fun deleteFromFavorites(id: String)
}
