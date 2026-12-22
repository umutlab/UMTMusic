package com.maxrave.simpmusic.ui.widget

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * One endless collector per widget kind. Glance calls provideGlance again for every new session, and a
 * collector started there each time was never cancelled, so they piled up for as long as the process
 * lived and each track change refreshed the widgets once per leftover.
 */
internal class WidgetObserver {
    private var job: Job? = null

    @Synchronized
    fun startOnce(
        scope: CoroutineScope,
        block: suspend CoroutineScope.() -> Unit,
    ) {
        if (job?.isActive != true) job = scope.launch(block = block)
    }
}
