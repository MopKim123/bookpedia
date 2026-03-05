package org.example.demo1.book_list.Data.network

import org.example.demo1.Core.domain.DataError
import org.example.demo1.Core.domain.Result
import org.example.demo1.book_list.Data.dto.BookWorkDto
import org.example.demo1.book_list.Data.dto.SearchResponseDto

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultsLimit: Int? = null,
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}
