package com.thevengeance.frostbite.ui.icons

import androidx.lifecycle.ViewModel
import com.thevengeance.frostbite.data.FrostIconCatalog
import com.thevengeance.frostbite.data.FrostIconCategory
import com.thevengeance.frostbite.data.FrostIconItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class IconsUiState(
    val searchQuery: String = "",
    val selectedCategory: FrostIconCategory = FrostIconCategory.ALL,
    val visibleIcons: List<FrostIconItem> = FrostIconCatalog.icons,
    val totalCount: Int = FrostIconCatalog.icons.size,
    val inspectedIcon: FrostIconItem? = null,
)

class IconsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(IconsUiState())
    val uiState: StateFlow<IconsUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { current ->
            current.copy(
                searchQuery = query,
                visibleIcons = filterIcons(query, current.selectedCategory),
            )
        }
    }

    fun selectCategory(category: FrostIconCategory) {
        _uiState.update { current ->
            current.copy(
                selectedCategory = category,
                visibleIcons = filterIcons(current.searchQuery, category),
            )
        }
    }

    fun inspectIcon(item: FrostIconItem) {
        _uiState.update { it.copy(inspectedIcon = item) }
    }

    fun dismissInspection() {
        _uiState.update { it.copy(inspectedIcon = null) }
    }

    private fun filterIcons(query: String, category: FrostIconCategory): List<FrostIconItem> {
        val q = query.trim().lowercase()
        return FrostIconCatalog.icons.filter { item ->
            val matchesCategory = category == FrostIconCategory.ALL || item.category == category
            val matchesQuery = q.isEmpty() ||
                item.name.lowercase().contains(q) ||
                item.packageName.lowercase().contains(q)
            matchesCategory && matchesQuery
        }
    }
}
