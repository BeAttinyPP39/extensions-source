package eu.kanade.tachiyomi.extension.zh.bilimanga

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class PageOrderTest {
    @Test
    fun keepsShortChaptersUnchanged() {
        for (count in 0..6) {
            val pages = (0 until count).toList()
            assertSame(pages, pages.toReaderOrder(72034L))
        }
    }

    @Test
    fun keepsFirstFivePagesUnchanged() {
        val pages = (0 until 100).toList()
        assertEquals(pages.take(5), pages.toReaderOrder(72034L).take(5))
    }

    @Test
    fun matchesCurrentReaderRevision() {
        // Synthetic image IDs from reader revision ab-4f0c72ac850f7efe436249ae.
        val cases = listOf(
            Triple(
                72034L,
                10,
                listOf(0, 1, 2, 3, 4, 8, 5, 6, 9, 7),
            ),
            Triple(
                72034L,
                25,
                listOf(0, 1, 2, 3, 4, 5, 23, 19, 21, 22, 9, 17, 11, 6, 14, 16, 10, 7, 13, 18, 24, 12, 15, 20, 8),
            ),
            Triple(
                72035L,
                20,
                listOf(0, 1, 2, 3, 4, 12, 14, 9, 19, 16, 8, 13, 17, 15, 7, 5, 11, 6, 18, 10),
            ),
        )
        for ((chapterId, count, expected) in cases) {
            assertEquals(expected, (0 until count).toList().toReaderOrder(chapterId))
        }
    }
}
