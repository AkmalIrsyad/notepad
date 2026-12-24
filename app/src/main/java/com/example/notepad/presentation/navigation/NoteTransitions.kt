package com.example.notepad.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith

object NoteMotionSpec {
    private const val DURATION_MS = 300

    fun enterForward(): EnterTransition =
        slideInHorizontally(
            initialOffsetX = { fullWidth -> fullWidth / 3 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeIn(
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        )

    fun exitForward(): ExitTransition =
        slideOutHorizontally(
            targetOffsetX = { fullWidth -> -fullWidth / 4 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeOut(
            animationSpec = tween(durationMillis = DURATION_MS / 2, easing = FastOutSlowInEasing)
        )

    fun popEnterBackward(): EnterTransition =
        slideInHorizontally(
            initialOffsetX = { fullWidth -> -fullWidth / 4 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeIn(
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        )

    fun popExitBackward(): ExitTransition =
        slideOutHorizontally(
            targetOffsetX = { fullWidth -> fullWidth / 3 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeOut(
            animationSpec = tween(durationMillis = DURATION_MS / 2, easing = FastOutSlowInEasing)
        )

    fun <S> animatedContentForwardBackward(): AnimatedContentTransitionScope<S>.() -> ContentTransform = {
        (slideInHorizontally(
            initialOffsetX = { fullWidth -> fullWidth / 3 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeIn(
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        )) togetherWith (slideOutHorizontally(
            targetOffsetX = { fullWidth -> -fullWidth / 4 },
            animationSpec = tween(durationMillis = DURATION_MS, easing = FastOutSlowInEasing)
        ) + fadeOut(
            animationSpec = tween(durationMillis = DURATION_MS / 2, easing = FastOutSlowInEasing)
        ))
    }
}
