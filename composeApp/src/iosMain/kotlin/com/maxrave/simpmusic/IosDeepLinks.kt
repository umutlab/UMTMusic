package com.maxrave.simpmusic

import com.eygraber.uri.Uri
import com.maxrave.domain.data.model.intent.GenericIntent
import com.maxrave.simpmusic.viewModel.SharedViewModel
import org.koin.mp.KoinPlatform

fun handleIosUrl(url: String) {
    // A tapped notification can start the app before its first screen has.
    initializeIosApp()
    // Null only while restartIosApp rebuilds the app.
    KoinPlatform.getKoinOrNull()?.get<SharedViewModel>()?.setIntent(GenericIntent(data = Uri.parse(url)))
}
