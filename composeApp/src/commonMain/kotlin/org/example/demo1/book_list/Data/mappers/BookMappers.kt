package org.example.demo1.book_list.Data.mappers

import org.example.demo1.Book as BookEntity
import org.example.demo1.book_list.Data.dto.SearchedBookDto
import org.example.demo1.book_list.Domain.Model.Book as BookDomain

fun SearchedBookDto.toBook(): BookDomain {
    return BookDomain(
        id = id.substringAfterLast("/"),
        title = title,
        imageUrl =
            if (coverKey != null) {
                "https://covers.openlibrary.org/b/olid/$coverKey-L.jpg"
            } else {
                "https://covers.openlibrary.org/b/olid/$coverAlternativeKey-L.jpg"
            },
        authors = authorNames ?: emptyList(),
        description = null,
        languages = languages ?: emptyList(),
        firstPublishYear = firstPublishYear.toString(),
        averageRating = ratingsAverage,
        ratingCount = ratingsCount,
        numPages = numPagesMedian,
        numEditions = numEditions ?: 0,
    )
}

fun BookDomain.toBookEntity(): BookEntity {
    return BookEntity(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        languages = languages.joinToString(","),
        authors = authors.joinToString(","),
        firstPublishYear = firstPublishYear,
        ratingsAverage = averageRating,
        ratingsCount = ratingCount?.toLong(),
        numPagesMedian = numPages?.toLong(),
        numEditions = numEditions.toLong(),
    )
}

fun BookEntity.toBookDomain(): BookDomain {
    return BookDomain(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl ?: "",
        languages = languages?.split(",") ?: emptyList(),
        authors = authors?.split(",") ?: emptyList(),
        firstPublishYear = firstPublishYear,
        averageRating = ratingsAverage,
        ratingCount = ratingsCount?.toInt(),
        numPages = numPagesMedian?.toInt(),
        numEditions = numEditions.toInt(),
    )
}