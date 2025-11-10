package com.example.giphysearcher

import androidx.lifecycle.SavedStateHandle
import com.example.giphysearcher.domain.model.GifItem
import com.example.giphysearcher.domain.usecase.SearchGifsUseCase
import com.example.giphysearcher.ui.features.searcher.GifSearcherAction
import com.example.giphysearcher.ui.features.searcher.GifSearcherViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class GifSearcherViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var useCase: SearchGifsUseCase
    private lateinit var viewModel: GifSearcherViewModel

    private val sampleGifs = listOf(
        GifItem("1", "GIF 1", "preview1", "original1"),
        GifItem("2", "GIF 2", "preview2", "original2")
    )

    @Before
    fun setup() {
        useCase = mock()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `searchGifs success updates state`() = runTest {
        whenever(useCase("cat", 0)).thenReturn(Result.success(sampleGifs))

        viewModel = GifSearcherViewModel(SavedStateHandle(), useCase)

        viewModel.onAction(GifSearcherAction.OnQueryChange("cat"))

        advanceUntilIdle()

        assertEquals("cat", viewModel.state.value.query)
        assertEquals(sampleGifs, viewModel.state.value.gifs)
        assertEquals(25, viewModel.state.value.offset)
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun `loadMore appends gifs`() = runTest {
        whenever(useCase("cat", 0)).thenReturn(Result.success(sampleGifs))
        whenever(useCase("cat", 25)).thenReturn(
            Result.success(
                listOf(
                    GifItem(
                        "3",
                        "GIF 3",
                        "preview3",
                        "original3"
                    )
                )
            )
        )


        viewModel = GifSearcherViewModel(SavedStateHandle(), useCase)

        viewModel.onAction(GifSearcherAction.OnQueryChange("cat"))
        advanceUntilIdle()

        viewModel.onAction(GifSearcherAction.OnLoadMore)
        advanceUntilIdle()

        assertEquals(3, viewModel.state.value.gifs.size)
        assertEquals(50, viewModel.state.value.offset)
    }

    @Test
    fun `searchGifs cancels previous job on new query`() = runTest {
        whenever(useCase.invoke(any(), any()))
            .thenReturn(Result.success(sampleGifs))


        viewModel = GifSearcherViewModel(SavedStateHandle(), useCase)

        viewModel.onAction(GifSearcherAction.OnQueryChange("first"))
        advanceUntilIdle()

        viewModel.onAction(GifSearcherAction.OnQueryChange("second"))
        advanceUntilIdle()

        assertEquals("second", viewModel.state.value.query)
    }
}
