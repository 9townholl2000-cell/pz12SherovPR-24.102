package com.sherov.pz12

import com.sherov.pz12.data.MovieRepository
import com.sherov.pz12.logic.SortOrder
import com.sherov.pz12.logic.filterAndSort
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieFilterTest {
    private val movies = MovieRepository.movies

    @Test
    fun searchIgnoresCaseAndLooksAtGenre() {
        assertEquals(listOf("Матрица"), filterAndSort(movies, "матр", SortOrder.TITLE).map { it.title })
        assertTrue(filterAndSort(movies, "МУЛЬТ", SortOrder.TITLE).all { it.genre == "Мультфильм" })
    }

    @Test
    fun sortByYearAndRating() {
        assertEquals(2019, filterAndSort(movies, "", SortOrder.YEAR).first().year)
        assertEquals(9.1, filterAndSort(movies, "", SortOrder.RATING).first().rating, 0.0)
    }

    @Test
    fun favoritesToggle() {
        MovieRepository.toggleFavorite(1)
        assertTrue(MovieRepository.isFavorite(1))
        MovieRepository.toggleFavorite(1)
        assertTrue(!MovieRepository.isFavorite(1))
    }
}
