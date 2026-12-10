package com.dfalling.tareas.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback

/**
 * The app's small haptic vocabulary. Every mutation here is optimistic — it
 * lands in Room instantly and syncs later — so a haptic should confirm the
 * *gesture*, never the sync result (a buzz with no visible trigger reads as a
 * bug).
 *
 * Two effects, chosen to be felt rather than noticed:
 * - [rememberSaveTick]: a gentle tick when a sheet commits an edit.
 * - [rememberCompleteTick]: a slightly firmer click when a todo gets
 *   completed — the app's signature action, shared by the row checkbox and
 *   the edit sheet's complete/reopen button so both feel the same.
 */

/** Returns a callback firing a gentle haptic tick (a sheet committing an edit). */
@Composable
fun rememberSaveTick(): () -> Unit = rememberTick(HapticFeedbackType.TextHandleMove)

/** Returns a callback firing the firmer complete-todo click. */
@Composable
fun rememberCompleteTick(): () -> Unit = rememberTick(HapticFeedbackType.LongPress)

@Composable
private fun rememberTick(type: HapticFeedbackType): () -> Unit {
    val haptics = LocalHapticFeedback.current
    return remember(haptics, type) {
        { haptics.performHapticFeedback(type) }
    }
}