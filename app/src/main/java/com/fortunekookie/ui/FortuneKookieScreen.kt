package com.fortunekookie.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FortuneKookieScreen(
    uiState: FortuneKookieUiState,
    onCookieTap: () -> Unit,
    onNewFortune: () -> Unit,
    onBreakCookie: () -> Unit,
    onExit: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Fortune Kookie") },
                actions = {
                    TextButton(onClick = { menuExpanded = true }) {
                        Text(text = "Menu")
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("New fortune") },
                            onClick = {
                                menuExpanded = false
                                onNewFortune()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Break the cookie") },
                            onClick = {
                                menuExpanded = false
                                onBreakCookie()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Exit app") },
                            onClick = {
                                menuExpanded = false
                                onExit()
                            }
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CookieDrawing(
                state = uiState.cookieState,
                modifier = Modifier
                    .width(220.dp)
                    .height(170.dp)
                    .clickable(onClick = onCookieTap)
            )

            if (uiState.isPaperVisible) {
                Box(
                    modifier = Modifier
                        .padding(top = 24.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFFFFDF4))
                        .padding(16.dp)
                ) {
                    Text(
                        text = if (uiState.isFortuneVisible) uiState.currentFortune else "Tap the cookie again to reveal your fortune",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun CookieDrawing(
    state: CookieState,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val centerX = size.width / 2
        val centerY = size.height / 2
        val radius = size.minDimension * 0.32f
        val cookieColor = Color(0xFFD8A25C)
        val strokeColor = Color(0xFF8C6239)

        when (state) {
            CookieState.WHOLE -> {
                drawCircle(color = cookieColor, radius = radius, center = Offset(centerX, centerY))
                drawCircle(
                    color = strokeColor,
                    radius = radius,
                    center = Offset(centerX, centerY),
                    style = Stroke(width = 6f)
                )
            }
            CookieState.BROKEN, CookieState.REVEALED -> {
                drawArc(
                    color = cookieColor,
                    startAngle = 120f,
                    sweepAngle = 300f,
                    useCenter = true,
                    topLeft = Offset(centerX - radius - 40f, centerY - radius),
                    size = androidx.compose.ui.geometry.Size(radius * 1.6f, radius * 2f)
                )
                drawArc(
                    color = cookieColor,
                    startAngle = -120f,
                    sweepAngle = 300f,
                    useCenter = true,
                    topLeft = Offset(centerX - radius + 40f, centerY - radius),
                    size = androidx.compose.ui.geometry.Size(radius * 1.6f, radius * 2f)
                )
                drawLine(
                    color = strokeColor,
                    start = Offset(centerX - 26f, centerY - 42f),
                    end = Offset(centerX - 6f, centerY + 40f),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = strokeColor,
                    start = Offset(centerX + 6f, centerY - 40f),
                    end = Offset(centerX + 26f, centerY + 42f),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
