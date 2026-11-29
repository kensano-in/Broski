package com.verlyn.audio.audio

import kotlin.math.abs
import kotlin.math.ln

object EqBandProfile {
    fun clampIndex(index: Int, bandCount: Int): Int =
        if (bandCount <= 0) -1 else index.coerceIn(0, bandCount - 1)

    fun nearestAnchorIndex(frequencyHz: Int, anchorsHz: IntArray): Int {
        if (frequencyHz <= 0 || anchorsHz.isEmpty()) return -1
        val target = ln(frequencyHz.toDouble())
        val nearest = anchorsHz.indices.minByOrNull { index ->
            abs(ln(anchorsHz[index].coerceAtLeast(1).toDouble()) - target)
        } ?: return -1
        return clampIndex(nearest, anchorsHz.size)
    }

    fun normalize(gains: List<Float>, bandCount: Int): List<Float> =
        List(bandCount.coerceAtLeast(0)) { gains.getOrElse(it) { 0f }.coerceIn(-12f, 12f) }
}
