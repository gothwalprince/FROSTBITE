package com.thevengeance.frostbite.ui.icons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thevengeance.frostbite.data.FrostIconCategory
import com.thevengeance.frostbite.data.FrostIconItem
import com.thevengeance.frostbite.ui.components.FrostButton
import com.thevengeance.frostbite.ui.components.FrostCategoryChip
import com.thevengeance.frostbite.ui.components.FrostEmptyState
import com.thevengeance.frostbite.ui.components.FrostGlassCard
import com.thevengeance.frostbite.ui.components.FrostIconTile
import com.thevengeance.frostbite.ui.components.FrostSearchBar
import com.thevengeance.frostbite.ui.components.FrostSectionHeader
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme

@Composable
fun IconsRoute(
    modifier: Modifier = Modifier,
    viewModel: IconsViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    IconsScreen(
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onSelectCategory = viewModel::selectCategory,
        onInspectIcon = viewModel::inspectIcon,
        onDismissInspection = viewModel::dismissInspection,
        modifier = modifier,
    )
}

@Composable
fun IconsScreen(
    uiState: IconsUiState,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (FrostIconCategory) -> Unit,
    onInspectIcon: (FrostIconItem) -> Unit,
    onDismissInspection: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = FrostbiteTheme.spacing

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(
            start = spacing.screenHorizontal,
            end = spacing.screenHorizontal,
            top = spacing.md,
            bottom = 136.dp,
        ),
        horizontalArrangement = Arrangement.spacedBy(spacing.sm),
        verticalArrangement = Arrangement.spacedBy(spacing.md),
    ) {
        item(span = { GridItemSpan(3) }) {
            FrostSectionHeader(
                title = "FROSTBITE Icons",
                subtitle = "${uiState.visibleIcons.size} of ${uiState.totalCount} approved icons",
            )
        }

        item(span = { GridItemSpan(3) }) {
            FrostSearchBar(
                query = uiState.searchQuery,
                onQueryChange = onSearchQueryChange,
                placeholder = "Search approved icons...",
            )
        }

        item(span = { GridItemSpan(3) }) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(spacing.xs)) {
                items(FrostIconCategory.entries) { category ->
                    FrostCategoryChip(
                        label = category.label,
                        selected = category == uiState.selectedCategory,
                        onClick = { onSelectCategory(category) },
                    )
                }
            }
        }

        if (uiState.visibleIcons.isEmpty()) {
            item(span = { GridItemSpan(3) }) {
                FrostEmptyState(
                    title = "No matching icons",
                    message = "Try clearing your search or selecting All to view all ${uiState.totalCount} approved FROSTBITE icons.",
                )
            }
        } else {
            items(uiState.visibleIcons, key = { it.id }) { icon ->
                FrostIconTile(
                    item = icon,
                    onClick = { onInspectIcon(icon) },
                )
            }
        }
    }

    uiState.inspectedIcon?.let { icon ->
        FrostIconDetailDialog(
            item = icon,
            onDismiss = onDismissInspection,
        )
    }
}

@Composable
private fun FrostIconDetailDialog(
    item: FrostIconItem,
    onDismiss: () -> Unit,
) {
    val colors = FrostbiteTheme.colors
    val spacing = FrostbiteTheme.spacing

    Dialog(onDismissRequest = onDismiss) {
        FrostGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(
                    painter = painterResource(id = item.iconRes),
                    contentDescription = item.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(132.dp),
                )
                Spacer(modifier = Modifier.height(spacing.md))
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.crystalWhite,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(spacing.xs))
                Text(
                    text = "Category: ${item.category.label}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.iceBlue,
                )
                Spacer(modifier = Modifier.height(spacing.xs))
                Text(
                    text = item.componentName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.mutedIce,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(spacing.md))
                Row(modifier = Modifier.fillMaxWidth()) {
                    FrostButton(
                        label = "Close",
                        onClick = onDismiss,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
