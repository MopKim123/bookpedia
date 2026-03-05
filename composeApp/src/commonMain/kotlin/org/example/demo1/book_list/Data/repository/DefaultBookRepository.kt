package org.example.demo1.book_list.Data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.example.demo1.Book as BookEntity
import org.example.demo1.BookQueries
import org.example.demo1.Core.domain.DataError
import org.example.demo1.Core.domain.EmptyResult
import org.example.demo1.Core.domain.Result
import org.example.demo1.Core.domain.map
import org.example.demo1.book_list.Data.mappers.toBook
import org.example.demo1.book_list.Data.mappers.toBookDomain
import org.example.demo1.book_list.Data.mappers.toBookEntity
import org.example.demo1.book_list.Data.network.RemoteBookDataSource
import org.example.demo1.book_list.Domain.Model.Book as BookDomain

import org.example.demo1.book_list.Domain.Model.BookRepository
import kotlin.collections.map

class DefaultBookRepository(
    private val remoteBookDataSource: RemoteBookDataSource,
    private val queries: BookQueries,
) : BookRepository {
    override suspend fun searchBooks(query: String): Result<List<BookDomain>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(query)
            .map { dto ->
                dto.results.map { it.toBook() }
            }
    }

    override suspend fun getBookDescription(bookId: String): Result<String?, DataError> {
        val localResult = queries.getFavoriteBook(bookId).executeAsOneOrNull()

        return if(localResult == null){
            remoteBookDataSource
                .getBookDetails(bookId)
                .map { it.description }
        } else {
            Result.Success(localResult.description)
        }
    }

    override fun getFavoriteBooksFlow(): Flow<List<BookDomain>> {
        return queries.getFavoriteBooks()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities ->
                entities.map { entity ->
                    entity.toBookDomain()
                }
            }
    }

    override fun isFavoriteBook(id: String): Flow<Boolean> {
        return queries.getFavoriteBooks()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { entities ->
                entities.any{ it.id == id }
            }
    }

    override suspend fun markAsFavorite(book: BookDomain): EmptyResult<DataError.Local> {
        return try{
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
            Result.Success(Unit)
        } catch (e: Exception){
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteFromFavorites(id: String) {
        queries.deleteFavoriteBook(id)
    }


}
