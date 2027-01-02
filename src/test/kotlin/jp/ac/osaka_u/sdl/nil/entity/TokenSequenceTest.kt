package jp.ac.osaka_u.sdl.nil.entity

import kotlin.test.Test
import kotlin.test.assertEquals

internal class TokenSequenceTest {
    @Test
    fun `toNgrams preserves list hash semantics and distinct order`() {
        val sequences = listOf(
            emptyList(),
            listOf(1, 2, 3, 4, 5, 6),
            listOf(1, 1, 1, 1, 1),
            listOf(Int.MIN_VALUE, Int.MAX_VALUE, 0, -1, 31, Int.MIN_VALUE)
        )

        sequences.forEach { sequence ->
            for (gramSize in 0..sequence.size + 2) {
                val expected = (0..(sequence.size - gramSize))
                    .map { sequence.subList(it, it + gramSize).hashCode() }
                    .distinct()

                assertEquals(expected, sequence.toNgrams(gramSize))
            }
        }
    }
}