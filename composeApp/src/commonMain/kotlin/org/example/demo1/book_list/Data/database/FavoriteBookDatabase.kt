package org.example.demo1.book_list.Data.database

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.example.demo1.book_list.Domain.Model.Book as BookDomain
import org.example.demo1.BookQueries
import org.example.demo1.book_list.Data.mappers.toBookDomain
import org.example.demo1.book_list.Data.mappers.toBookEntity

class FavoriteBookDatabase(private val queries: BookQueries) {

    // Upsert a single book (suspend because it writes to DB)
    suspend fun upsertBook(book: BookDomain) {
        book
            .toBookEntity()
            .let{ bookEntity ->
                queries.upsertBook(
                    id = bookEntity.id,
                    title = bookEntity.title,
                    description = bookEntity.description,
                    imageUrl = bookEntity.imageUrl,
                    languages = bookEntity.languages,
                    authors = bookEntity.authors,
                    firstPublishYear = bookEntity.firstPublishYear,
                    ratingsAverage = bookEntity.ratingsAverage,
                    ratingsCount = bookEntity.ratingsCount,
                    numPagesMedian = bookEntity.numPagesMedian,
                    numEditions = bookEntity.numEditions
                )

            }
    }

    // Upsert multiple books
    suspend fun upsertBooks(books: List<BookDomain>) {
        books.forEach { upsertBook(it) }
    }

    // Get all favorite books as a Flow
    fun getFavoriteBooksFlow(): Flow<List<BookDomain>> {
        return queries.getFavoriteBooks()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities ->
                entities.map { entity ->
                    entity.toBookDomain()
                }
            }
    }

    // Get a single favorite book by id as suspend
    suspend fun getFavoriteBookById(id: String): BookDomain? {
        return queries
            .getFavoriteBook(id)
            .executeAsOneOrNull()
            ?.toBookDomain()
    }

    // Delete a favorite book by id
    suspend fun deleteFavoriteBook(id: String) {
        queries.deleteFavoriteBook(id)
    }
}