package com.asteam.toolbox.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.asteam.toolbox.data.ToolCategory
import com.asteam.toolbox.data.ToolItem

@Composable
fun HomeScreen(
    tools: List<ToolItem>,
    favorites: Set<String>,
    recentTools: List<String> = emptyList(),
    layoutMode: String = "grid",
    sortMode: String = "catalog",
    cardSize: String = "normal",
    onOpenTool: (ToolItem) -> Unit,
    onToggleFavorite: (ToolItem) -> Unit,
    onHideTool: (ToolItem) -> Unit = {},
) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<ToolCategory?>(null) }

    val filtered = tools.filter { tool ->
        val categoryMatches = selectedCategory == null || tool.category == selectedCategory
        val queryMatches = query.isBlank() || tool.title.contains(query, true) || tool.subtitle.contains(query, true)
        categoryMatches && queryMatches
    }
    val recentIndex = remember(recentTools) { recentTools.withIndex().associate { it.value to it.index } }
    val visibleTools = when (sortMode) {
        "title" -> filtered.sortedBy { it.title }
        "recent" -> filtered.sortedWith(compareBy<ToolItem> { recentIndex[it.id] ?: Int.MAX_VALUE }.thenBy { it.title })
        else -> filtered
    }
    val minCardWidth = when (cardSize) {
        "compact" -> 132.dp
        "large" -> 190.dp
        else -> 156.dp
    }
    val cardPadding = when (cardSize) {
        "compact" -> 10.dp
        "large" -> 16.dp
        else -> 13.dp
    }
    val cardHeight = when (cardSize) {
        "compact" -> 156.dp
        "large" -> 194.dp
        else -> 174.dp
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.82f),
                        ),
                    ),
                )
                .padding(horizontal = 18.dp, vertical = 16.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("ابزارهای روزمره، یک‌جا", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    "ابزار موردنظر را جستجو کنید یا از دسته‌بندی‌ها انتخاب کنید.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("جستجوی ابزار") },
            placeholder = { Text("مثلاً درصد، قطب‌نما، QR...") },
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth(),
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("همه") },
                )
            }
            items(ToolCategory.entries.size) { index ->
                val category = ToolCategory.entries[index]
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category.title) },
                )
            }
        }

        Text(
            text = "${visibleTools.size} ابزار",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        LazyVerticalGrid(
            columns = if (layoutMode == "list") GridCells.Fixed(1) else GridCells.Adaptive(minSize = minCardWidth),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(visibleTools, key = { it.id }) { tool ->
                ToolCard(
                    tool = tool,
                    favorite = tool.id in favorites,
                    padding = cardPadding,
                    height = cardHeight,
                    onClick = { onOpenTool(tool) },
                    onToggleFavorite = { onToggleFavorite(tool) },
                    onHide = { onHideTool(tool) },
                )
            }
        }
    }
}

@Composable
private fun ToolCard(
    tool: ToolItem,
    favorite: Boolean,
    padding: Dp,
    height: Dp,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onHide: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth().height(height).clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder(),
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(padding),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    MaterialTheme.colorScheme.secondaryContainer,
                                ),
                            ),
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = tool.symbol,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Clip,
                    )
                }
                Text(
                    tool.category.title,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                )
                Text(
                    tool.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    tool.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (favorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = if (favorite) "حذف از علاقه‌مندی" else "افزودن به علاقه‌مندی",
                        tint = if (favorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onHide) {
                    Icon(
                        Icons.Outlined.VisibilityOff,
                        contentDescription = "مخفی کردن ابزار",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}


@androidx.compose.runtime.Composable
private fun categoryIcon(category: ToolCategory): ImageVector = when (category) {
    ToolCategory.MEASUREMENT -> Icons.Outlined.Straighten
    ToolCategory.CALCULATION -> Icons.Outlined.Calculate
    ToolCategory.CONVERSION -> Icons.Outlined.SwapHoriz
    ToolCategory.TIME_DATE -> Icons.Outlined.CalendarMonth
    ToolCategory.DIGITAL -> Icons.Outlined.QrCode2
    ToolCategory.SYSTEM -> Icons.Outlined.Devices
}
