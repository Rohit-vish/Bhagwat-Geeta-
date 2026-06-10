package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.*

@Composable
fun DivineBackground(
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DeepCosmicBlue,
                        Color(0xFF0C134F),
                        Color(0xFF1D267D)
                    )
                )
            )
    ) {
        // Decorative spiritual light glow at top
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Saffron.copy(alpha = 0.25f),
                            Color.Transparent
                        )
                    )
                )
        )
        // Spiritual gold glow at bottom
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .align(androidx.compose.ui.Alignment.BottomCenter)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            DivineGold.copy(alpha = 0.15f),
                            Color.Transparent
                        )
                    )
                )
        )
        content()
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    borderWidth: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(cornerRadius),
                clip = false,
                ambientColor = DivineGold.copy(alpha = 0.1f),
                spotColor = Saffron.copy(alpha = 0.15f)
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0x24FFFFFF),
                        Color(0x0EFFFFFF)
                    )
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
            .border(
                border = BorderStroke(
                    borderWidth,
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x40FFFFFF),
                            Color(0x13FFFFFF)
                        )
                    )
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .padding(16.dp)
    ) {
        Column {
            content()
        }
    }
}

@Composable
fun GoldGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    borderWidth: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(cornerRadius),
                clip = false,
                ambientColor = DivineGold.copy(alpha = 0.2f),
                spotColor = Saffron.copy(alpha = 0.3f)
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0x2EFFFFFF),
                        Color(0x1BFFFFFF)
                    )
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
            .border(
                border = BorderStroke(
                    borderWidth,
                    Brush.verticalGradient(
                        colors = listOf(
                            DivineGold.copy(alpha = 0.6f),
                            Saffron.copy(alpha = 0.3f)
                        )
                    )
                ),
                shape = RoundedCornerShape(cornerRadius)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .padding(16.dp)
    ) {
        Column {
            content()
        }
    }
}

@Composable
fun GoldDivider(
    modifier: Modifier = Modifier,
    height: Dp = 1.5.dp
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        DivineGold,
                        Saffron,
                        DivineGold,
                        Color.Transparent
                    )
                )
            )
    )
}
