package com.example.giphysearcher.ui.features.searcher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.imageLoader
import com.example.giphysearcher.domain.model.GifItem
import com.example.giphysearcher.ui.common.exts.showToastException
import com.example.giphysearcher.ui.common.utils.ObserveAsEvent
import com.example.giphysearcher.ui.navigation.Screen
import kotlinx.coroutines.flow.Flow

@Composable
fun GifSearcherScreenRoot(
    navController: NavController,
    viewModel: GifSearcherViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    GifSearcherScreen(
        state = state,
        event = viewModel.event,
        onAction = viewModel::onAction,
        onNavigateToDetail = { navController.navigate(Screen.GifDetailScreen(it)) }
    )
}

@Composable
fun GifSearcherScreen(
    state: GifSearcherState,
    event: Flow<GifSearcherEvent>,
    onAction: (GifSearcherAction) -> Unit,
    onNavigateToDetail: (String) -> Unit
) {

    val context = LocalContext.current

    ObserveAsEvent(event) {
        when (it) {
            is GifSearcherEvent.NetworkError -> context.showToastException(it.throwable)
        }
    }

    Scaffold { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            SearchBar(
                query = state.query,
                onQueryChange = { onAction(GifSearcherAction.OnQueryChange(it)) })

            if (state.isLoading && state.offset == 0) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            GifGrid(
                state = state,
                onLoadMore = { onAction(GifSearcherAction.OnLoadMore) },
                onItemClick = onNavigateToDetail
            )
        }
    }
}

@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("Search GIFs") },
            singleLine = true
        )
    }
}

@Composable
fun GifGrid(state: GifSearcherState, onLoadMore: () -> Unit, onItemClick: (String) -> Unit) {
    val gridState = rememberLazyGridState()

    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize(),
        state = gridState,
        columns = GridCells.Adaptive(120.dp),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = state.gifs,
            key = { it.id }) {
            GifItem(item = it, onClick = { onItemClick(it.id) })
        }

        if (state.isLoading && state.offset > 0) {
            item(span = {
                GridItemSpan(maxLineSpan)
            }) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        }
    }

    LaunchedEffect(gridState, state.gifs.size) {
        snapshotFlow { gridState.canScrollForward }
            .collect { canScrollForward ->
                if (!canScrollForward && !state.isLoading && state.gifs.isNotEmpty()) {
                    onLoadMore()
                }
            }
    }
}

@Composable
fun GifItem(item: GifItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }) {
        AsyncImage(
            modifier = Modifier.size(120.dp),
            imageLoader = LocalContext.current.imageLoader,
            model = item.previewUrl,
            contentDescription = item.name,
            contentScale = ContentScale.Crop
        )
    }
}

