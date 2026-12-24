package app.aaps.ui.compose.overview.graphs

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test

/** Scaling the Home graphs into the height left on a phone (UI-Jona v4). */
class FitGraphHeightsTest {

    // BG 200 dp plus three graphs below at 90 dp drawn height: the v4 default set.
    private val configured = listOf(200, 90, 90, 90)

    @Test
    fun `keeps the configured heights when they fit`() {
        assertThat(fitGraphHeights(availableDp = 470, configuredDp = configured))
            .containsExactlyElementsIn(configured).inOrder()
        // A taller window does not stretch the graphs past what the user set.
        assertThat(fitGraphHeights(availableDp = 700, configuredDp = configured))
            .containsExactlyElementsIn(configured).inOrder()
    }

    @Test
    fun `scales every graph down to fit a phone`() {
        val fitted = fitGraphHeights(availableDp = 308, configuredDp = configured)
        assertThat(fitted.sum()).isAtMost(308)
        // BG stays the largest, the three below stay equal and above their floor.
        assertThat(fitted[0]).isGreaterThan(fitted[1])
        assertThat(fitted.drop(1).distinct()).hasSize(1)
        assertThat(fitted[1]).isAtLeast(FIT_MIN_SECONDARY_HEIGHT_DP)
    }

    @Test
    fun `floors win when even they do not fit`() {
        val fitted = fitGraphHeights(availableDp = 200, configuredDp = configured)
        assertThat(fitted).containsExactly(
            FIT_MIN_BG_HEIGHT_DP,
            FIT_MIN_SECONDARY_HEIGHT_DP,
            FIT_MIN_SECONDARY_HEIGHT_DP,
            FIT_MIN_SECONDARY_HEIGHT_DP
        ).inOrder()
    }

    @Test
    fun `no graphs, no heights`() {
        assertThat(fitGraphHeights(availableDp = 300, configuredDp = emptyList())).isEmpty()
    }
}
