package jp.ac.osaka_u.sdl.nil.usecase.cloneDetection

import jp.ac.osaka_u.sdl.nil.entity.InvertedIndex
import jp.ac.osaka_u.sdl.nil.entity.toNgrams
import kotlin.test.Test
import kotlin.test.assertEquals

internal class NGramBasedLocationTest {
    @Test
    fun `locate counts shared ngrams only for earlier blocks`() {
        val tokenSequences = listOf(
            listOf(1, 2),
            listOf(1, 3),
            listOf(2, 3),
            listOf(1, 2, 3)
        )
        val invertedIndex = InvertedIndex.create(4, 1, tokenSequences, 0)

        val candidates = NGramBasedLocation(invertedIndex)
            .locate(tokenSequences[3].toNgrams(1), 3)
            .toList()
            .blockingGet()
            .associate { it.key.id to it.value }

        assertEquals(mapOf(0 to 2, 1 to 2, 2 to 2), candidates)
    }
}