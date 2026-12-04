package com.exam.quizapp.platform

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.browser.window
import org.jetbrains.compose.resources.painterResource
import com.exam.quizapp.shared.resources.Res
import com.exam.quizapp.shared.resources.placeholder1
import com.exam.quizapp.shared.resources.error_image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlin.random.Random

private val ktorClient by lazy { HttpClient() }

actual suspend fun uploadQuizResultToDrive(
    url: String,
    phone: String,
    quizName: String,
    score: Int,
    totalQuestions: Int,
    resultId: Int,
    fileContent: String
): String {
    return try {
        val fullUrl = "$url?phone=$phone&content=$fileContent&fileName=KetQua_${quizName}.txt"
        fetchTextFromUrl2(fullUrl)
    } catch (e: Exception) {
        "{\"status\":\"error\",\"message\":\"${e.message}\"}"
    }
}

actual fun getDeviceId(): String {
    var deviceId = window.localStorage.getItem("device_uuid")
    if (deviceId.isNullOrEmpty()) {
        deviceId = "web_" + Random.nextLong().toString(16)
        window.localStorage.setItem("device_uuid", deviceId)
    }
    return deviceId!!
}

actual fun getLoggedInPhone(): String {
    return window.localStorage.getItem("logged_in_phone") ?: ""
}

actual fun setLoggedInPhone(phone: String) {
    window.localStorage.setItem("logged_in_phone", phone)
}

actual fun isUserLoggedIn(): Boolean {
    return !getLoggedInPhone().isBlank()
}

actual fun setUserLoggedIn(loggedIn: Boolean) {
    if (!loggedIn) {
        window.localStorage.removeItem("logged_in_phone")
    }
}

@Composable
actual fun getBannerAdHeight(): Dp = 0.dp

@Composable
actual fun PlatformVideoPlayer(videoUrl: String, modifier: Modifier) {
    val uniqueId = remember(videoUrl) { "video_embed_${Random.nextLong()}" }
    var layoutCoords by remember { mutableStateOf<LayoutCoordinates?>(null) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp)
            .background(Color.Black)
            .onGloballyPositioned { coords ->
                layoutCoords = coords
            },
        contentAlignment = Alignment.Center
    ) {
        DisposableEffect(videoUrl) {
            val element = window.document.createElement("div").apply {
                id = uniqueId
                setAttribute("style", "position: absolute; z-index: 10; background: black; display: flex; align-items: center; justify-content: center; overflow: hidden;")
                if (videoUrl.contains("youtube.com") || videoUrl.contains("youtu.be") || videoUrl.contains("embed")) {
                    val videoId = when {
                        videoUrl.contains("watch?v=") -> videoUrl.substringAfter("watch?v=").substringBefore("&")
                        videoUrl.contains("youtu.be/") -> videoUrl.substringAfter("youtu.be/").substringBefore("?")
                        videoUrl.contains("/embed/") -> videoUrl.substringAfter("/embed/").substringBefore("?")
                        else -> videoUrl
                    }
                    innerHTML = """<iframe src="https://www.youtube.com/embed/$videoId?playsinline=1" style="width:100%; height:100%; border:none; object-fit:cover;" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" allowfullscreen></iframe>"""
                } else {
                    innerHTML = """<video src="$videoUrl" controls playsinline webkit-playsinline style="width:100%; height:100%; object-fit:cover; background:black;"></video>"""
                }
            }
            window.document.body?.appendChild(element)

            onDispose {
                window.document.getElementById(uniqueId)?.remove()
            }
        }

        LaunchedEffect(layoutCoords) {
            layoutCoords?.let { coords ->
                val bounds = coords.boundsInWindow()
                val scrollX = window.scrollX
                val scrollY = window.scrollY
                val el = window.document.getElementById(uniqueId)
                el?.setAttribute("style", "position: absolute; left: ${bounds.left + scrollX}px; top: ${bounds.top + scrollY}px; width: ${bounds.width}px; height: ${bounds.height}px; z-index: 10; background: black; max-height: 250px;")
            }
        }
    }
}



@Composable
actual fun PlatformAudioPlayer(audioUrl: String, modifier: Modifier) {
    val uniqueId = remember(audioUrl) { "audio_embed_${Random.nextLong()}" }
    var layoutCoords by remember { mutableStateOf<LayoutCoordinates?>(null) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color.LightGray)
            .onGloballyPositioned { coords ->
                layoutCoords = coords
            },
        contentAlignment = Alignment.Center
    ) {
        DisposableEffect(audioUrl) {
            val element = window.document.createElement("div").apply {
                id = uniqueId
                setAttribute("style", "position: absolute; z-index: 10; display: flex; align-items: center; justify-content: center; padding: 5px; background: #f1f3f4; border-radius: 4px;")
                innerHTML = """<audio src="$audioUrl" controls style="width:100%; height:40px;"></audio>"""
            }
            window.document.body?.appendChild(element)

            onDispose {
                window.document.getElementById(uniqueId)?.remove()
            }
        }

        LaunchedEffect(layoutCoords) {
            layoutCoords?.let { coords ->
                val bounds = coords.boundsInWindow()
                val scrollX = window.scrollX
                val scrollY = window.scrollY
                val el = window.document.getElementById(uniqueId)
                el?.setAttribute("style", "position: absolute; left: ${bounds.left + scrollX}px; top: ${bounds.top + scrollY}px; width: ${bounds.width}px; height: ${bounds.height}px; z-index: 10; display: flex; align-items: center; justify-content: center; background: #f1f3f4; border-radius: 4px;")
            }
        }
    }
}

@Composable
actual fun ImageFromUrl(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier
) {
    AsyncImage(
        model = imageUrl,
        contentDescription = contentDescription,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 200.dp)
            .background(Color.LightGray.copy(alpha = 0.2f)),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
actual fun ZoomableImageFromUrl(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier
) {
    ImageFromUrl(imageUrl = imageUrl, contentDescription = contentDescription, modifier = modifier)
}

actual fun playSound(isCorrect: Boolean) {}
actual fun playVoice(isCorrect: Boolean) {}
actual fun triggerVibration() {}

actual suspend fun fetchTextFromUrl(url: String): String {
    TextCacheManager.get(url)?.let { return it }
    return try {
        val result = ktorClient.get(url).bodyAsText().trim()
        if (result.isNotBlank()) {
            TextCacheManager.put(url, result)
        }
        result
    } catch (e: Exception) {
        ""
    }
}

actual suspend fun fetchTextFromUrl2(url: String): String {
    return fetchTextFromUrl(url)
}

actual suspend fun fetchTextFromUrl3(url: String): String {
    return fetchTextFromUrl(url)
}
