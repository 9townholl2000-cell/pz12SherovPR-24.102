package com.sherov.pz12.logic

import com.sherov.pz12.data.Movie

enum class SortOrder(val label: String) {
    TITLE("По названию"),
    YEAR("По году"),
    RATING("По рейтингу")
}

fun filterAndSort(movies: List<Movie>, query: String, order: SortOrder): List<Movie> {
    val text = query.trim()
    val found = movies.filter {
        it.title.contains(text, ignoreCase = true) || it.genre.contains(text, ignoreCase = true)
    }
    return when (order) {
        SortOrder.TITLE -> found.sortedBy { it.title }
        SortOrder.YEAR -> found.sortedByDescending { it.year }
        SortOrder.RATING -> found.sortedByDescending { it.rating }
    }
}
