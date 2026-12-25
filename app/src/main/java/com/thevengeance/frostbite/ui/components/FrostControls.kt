package com.thevengeance.frostbite.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.thevengeance.frostbite.data.FrostIconItem
import com.thevengeance.frostbite.ui.theme.FrostbiteTheme
import com.thevengeance.frostbite.ui.theme.frostGlassSurface

@Composable
fun FrostSectionHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = colors.crystalWhite,
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.mutedIce,
            )
        }
    }
}

@Composable
fun FrostButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val glass = FrostbiteTheme.glass
    val shape = FrostbiteTheme.shapes.button

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .clip(shape)
            .frostGlassSurface(
                cornerRadius = 16.dp,
                colors = colors,
                glass = glass,
                showCornerFrost = false,
            )
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = colors.crystalWhite,
        )
    }
}

@Composable
fun FrostCategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val glass = FrostbiteTheme.glass
    val chipColors = if (selected) {
        colors.copy(
            borderHighlight = colors.iceBlue.copy(alpha = 0.95f),
            borderMid = colors.iceBlue.copy(alpha = 0.55f),
            frostAccent = colors.iceBlue.copy(alpha = 0.35f),
        )
    } else {
        colors
    }

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = 40.dp)
            .clip(FrostbiteTheme.shapes.chip)
            .frostGlassSurface(
                cornerRadius = 14.dp,
                colors = chipColors,
                glass = glass,
                showCornerFrost = false,
            )
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) colors.iceBlue else colors.frostSilver,
        )
    }
}

@Composable
fun FrostSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    val glass = FrostbiteTheme.glass
    var isFocused by remember { mutableStateOf(false) }

    val surfaceColors = if (isFocused) {
        colors.copy(
            borderHighlight = colors.iceBlue.copy(alpha = 0.90f),
            borderMid = colors.iceBlue.copy(alpha = 0.45f),
        )
    } else {
        colors
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .clip(FrostbiteTheme.shapes.searchBar)
            .frostGlassSurface(
                cornerRadius = 16.dp,
                colors = surfaceColors,
                glass = glass,
                showCornerFrost = false,
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Canvas(modifier = Modifier.size(18.dp)) {
            val r = size.minDimension * 0.34f
            val center = Offset(size.width * 0.42f, size.height * 0.42f)
            val strokeColor = if (isFocused) colors.iceBlue else colors.mutedIce
            drawCircle(
                color = strokeColor,
                radius = r,
                center = center,
                style = Stroke(width = 1.6.dp.toPx()),
            )
            drawLine(
                color = strokeColor,
                start = Offset(center.x + r * 0.72f, center.y + r * 0.72f),
                end = Offset(size.width * 0.88f, size.height * 0.88f),
                strokeWidth = 1.6.dp.toPx(),
                cap = StrokeCap.Round,
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Box(modifier = Modifier.weight(1f)) {
            if (query.isEmpty()) {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.mutedIce,
                )
            }
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.crystalWhite),
                cursorBrush = SolidColor(colors.iceBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { isFocused = it.isFocused },
            )
        }
        if (query.isNotEmpty()) {
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Clear",
                style = MaterialTheme.typography.labelSmall,
                color = colors.iceBlue,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onQueryChange("") }
                    .padding(horizontal = 6.dp, vertical = 4.dp),
            )
        }
    }
}

/**
 * Displays an approved FROSTBITE icon asset without cropping, stretching, or extra borders.
 */
@Composable
fun FrostIconTile(
    item: FrostIconItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors

    Column(
        modifier = modifier
            .clip(FrostbiteTheme.shapes.iconTile)
            .clickable(onClick = onClick)
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Image(
            painter = painterResource(id = item.iconRes),
            contentDescription = item.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = item.name,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.frostSilver,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun FrostEmptyState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
) {
    val colors = FrostbiteTheme.colors
    FrostGlassCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = colors.crystalWhite,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.mutedIce,
                textAlign = TextAlign.Center,
            )
        }
    }
}
