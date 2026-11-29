package com.cetquiz.nativeapp.ui

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight
import com.kyant.backdrop.shadow.Shadow

/** Animated, colourful background that is also the source layer for glass refraction. */
@Composable
fun LiquidBackground(content: @Composable (backdrop: Backdrop) -> Unit) {
    val c = QuizTheme.colors
    val backdrop = rememberLayerBackdrop(onDraw = {
        drawRect(c.background)
        drawContent()
    })

    val drift = rememberInfiniteTransition()
    val a by drift.animateFloat(0f, 1f, infiniteRepeatable(tween(14000), RepeatMode.Reverse))
    val b by drift.animateFloat(1f, 0f, infiniteRepeatable(tween(18000), RepeatMode.Reverse))

    Box(Modifier.fillMaxSize().layerBackdrop(backdrop)) {
        // Radial gradients instead of GPU blur layers: same look, far less
        // pressure on vendor render threads.
        Box(
            Modifier
                .align(Alignment.TopStart)
                .offset(x = (a * 60).dp, y = (a * 30).dp)
                .size(280.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFFA78BFA).copy(if (QuizTheme.isLight) 0.42f else 0.24f),
                            Color.Transparent
                        )
                    )
                )
        )
        Box(
            Modifier
                .align(Alignment.TopEnd)
                .offset(x = (b * -50).dp, y = (b * 80).dp)
                .size(260.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF67E8F9).copy(if (QuizTheme.isLight) 0.38f else 0.20f),
                            Color.Transparent
                        )
                    )
                )
        )
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .offset(x = (a * -40).dp)
                .size(300.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFFFB7185).copy(if (QuizTheme.isLight) 0.30f else 0.18f),
                            Color.Transparent
                        )
                    )
                )
        )
        content(backdrop)
    }
}

/** Frosted glass + refraction panel used throughout the app. */
@Composable
fun GlassCard(
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    surfaceColor: Color? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = QuizTheme.colors
    val density = LocalDensity.current
    val glass = Modifier.drawBackdrop(
        backdrop = backdrop,
        shape = { shape },
        effects = {
            blur(with(density) { 12.dp.toPx() })
            vibrancy()
            if (QuizTheme.refractionEnabled) {
                lens(
                    with(density) { 14.dp.toPx() },
                    with(density) { 14.dp.toPx() },
                    true,
                    true
                )
            }
        },
        highlight = { Highlight.Default.copy(alpha = if (QuizTheme.isLight) 0.95f else 0.55f) },
        shadow = {
            Shadow.Default.copy(
                color = Color.Black.copy(if (QuizTheme.isLight) 0.12f else 0.32f)
            )
        },
        onDrawSurface = {
            drawRect((surfaceColor ?: c.surfaceContainer).copy(if (QuizTheme.isLight) 0.55f else 0.62f))
        }
    )
    Column(
        modifier
            .then(glass)
            .clip(shape)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(14.dp),
        content = content
    )
}
