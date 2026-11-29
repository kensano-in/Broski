package com.verlyn.audio.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.roundToInt

private val Black = Color(0xFF000000)
private val Grid = Color(0xFF1F2430)
private val Blue = Color(0xFF2563EB)
private val BlueLight = Color(0xFF60A5FA)
private val White = Color(0xFFF8FAFC)

/** Local pointer state only; the caller receives a DSP commit when a drag completes. */
@Composable
fun EqSpline(
    gains: List<Float>,
    onPreview: (Int, Float) -> Unit = { _, _ -> },
    onChange: (Int, Float) -> Unit
) {
    val preview by rememberUpdatedState(onPreview)
    val commit by rememberUpdatedState(onChange)
    val haptics = LocalHapticFeedback.current
    var draft by remember(gains.size) { mutableStateOf(gains.toList()) }
    var activeIndex by remember { mutableIntStateOf(-1) }
    var activeGain by remember { mutableFloatStateOf(0f) }
    var lastHapticGain by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(gains) {
        if (activeIndex < 0) draft = gains.toList()
    }

    Box(Modifier.fillMaxWidth().height(218.dp)) {
        Canvas(
        Modifier.fillMaxWidth().height(218.dp).padding(horizontal = 8.dp)
            .pointerInput(gains.size) {
                detectDragGestures(
                    onDragStart = { point ->
                        if (draft.isNotEmpty() && size.width > 0f && size.height > 0f) {
                            activeIndex = ((point.x / size.width) * draft.lastIndex).roundToInt().coerceIn(0, draft.lastIndex)
                            activeGain = (12f - point.y / size.height * 24f).coerceIn(-12f, 12f)
                            lastHapticGain = activeGain
                            draft = draft.toMutableList().also { it[activeIndex] = activeGain }
                            preview(activeIndex, activeGain)
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        val index = activeIndex
                        if (index in draft.indices && size.height > 0f) {
                            val value = (12f - change.position.y / size.height * 24f).coerceIn(-12f, 12f)
                            activeGain = value
                            draft = draft.toMutableList().also { it[index] = value }
                            preview(index, value)
                            if (abs(value - lastHapticGain) >= 1f) {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                lastHapticGain = value
                            }
                        }
                    },
                    onDragEnd = {
                        if (activeIndex in draft.indices) commit(activeIndex, activeGain)
                        activeIndex = -1
                    },
                    onDragCancel = { activeIndex = -1 }
                )
            }
    ) {
        if (draft.isEmpty()) return@Canvas
        val points = draft.mapIndexed { index, gain ->
            Offset(
                size.width * index / draft.lastIndex.coerceAtLeast(1).toFloat(),
                size.height * (12f - gain.coerceIn(-12f, 12f)) / 24f
            )
        }
        repeat(5) { line ->
            val y = size.height * line / 4f
            drawLine(Grid, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
        }
        val curve = Path().apply {
            moveTo(points.first().x, points.first().y)
            for (index in 0 until points.lastIndex) {
                val first = points[index]
                val second = points[index + 1]
                val dx = (second.x - first.x) / 3f
                cubicTo(first.x + dx, first.y, second.x - dx, second.y, second.x, second.y)
            }
        }
        val area = Path().apply {
            addPath(curve)
            lineTo(points.last().x, size.height)
            lineTo(points.first().x, size.height)
            close()
        }
        drawPath(area, Brush.verticalGradient(listOf(Blue.copy(alpha = .32f), Blue.copy(alpha = .01f))))
        drawPath(curve, Blue.copy(alpha = .19f), style = androidx.compose.ui.graphics.drawscope.Stroke(9.dp.toPx(), cap = StrokeCap.Round))
        drawPath(curve, Brush.horizontalGradient(listOf(Blue, BlueLight)), style = androidx.compose.ui.graphics.drawscope.Stroke(2.7.dp.toPx(), cap = StrokeCap.Round))
        points.forEachIndexed { index, point ->
            drawCircle(Blue.copy(alpha = if (index == activeIndex) .28f else .17f), if (index == activeIndex) 13.dp.toPx() else 9.dp.toPx(), point)
            drawCircle(Black, 5.dp.toPx(), point)
            drawCircle(White, 2.5.dp.toPx(), point)
        }
        }
        if (activeIndex >= 0) {
            Text(
                String.format(java.util.Locale.US, "%+.1f dB", activeGain),
                color = White,
                modifier = Modifier.align(Alignment.TopEnd)
                    .background(Blue.copy(alpha = .22f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }
    }
}
