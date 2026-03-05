package org.example.demo1.book_list.Data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDto(
    @SerialName("docs")
    val results: List<SearchedBookDto>,
)
