package com.exam.quizapp.platform

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.browser.window
import com.exam.quizapp.shared.resources.Res
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import org.w3c.dom.HTMLAudioElement
import org.w3c.dom.events.Event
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
    var isPlayingModal by remember(videoUrl) { mutableStateOf(false) }
    val uniqueId = remember(videoUrl) { "video_modal_${Random.nextLong()}" }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = { isPlayingModal = true }) {
            Text("▶ Phát Video (Xem toàn màn hình)")
        }

        if (isPlayingModal) {
            DisposableEffect(videoUrl) {
                val modalOverlay = window.document.createElement("div").apply {
                    id = uniqueId
                    setAttribute("style", "position: fixed; top: 0; left: 0; width: 100vw; height: 100vh; background: rgba(0,0,0,0.95); z-index: 999999; display: flex; flex-direction: column; align-items: center; justify-content: center;")

                    val contentHtml = if (videoUrl.contains("youtube.com") || videoUrl.contains("youtu.be") || videoUrl.contains("embed")) {
                        val videoId = when {
                            videoUrl.contains("watch?v=") -> videoUrl.substringAfter("watch?v=").substringBefore("&")
                            videoUrl.contains("youtu.be/") -> videoUrl.substringAfter("youtu.be/").substringBefore("?")
                            videoUrl.contains("/embed/") -> videoUrl.substringAfter("/embed/").substringBefore("?")
                            else -> videoUrl
                        }
                        """<iframe src="https://www.youtube.com/embed/$videoId?autoplay=1&playsinline=1" style="width:90%; height:80%; border:none;" allow="autoplay; encrypted-media" allowfullscreen></iframe>"""
                    } else {
                        """<video src="$videoUrl" controls autoplay playsinline webkit-playsinline style="width:90%; height:80%; object-fit:contain; background:black;"></video>"""
                    }

                    innerHTML = """
                        <div style="position: absolute; top: 20px; right: 20px; color: white; font-size: 20px; font-weight: bold; cursor: pointer; z-index: 1000000; background: rgba(255,255,255,0.2); padding: 8px 16px; border-radius: 4px;" id="close_${uniqueId}">✕ Đóng video</div>
                        $contentHtml
                    """
                }

                window.document.body?.appendChild(modalOverlay)

                val closeBtn = window.document.getElementById("close_$uniqueId")
                val closeHandler: (Event) -> Unit = {
                    isPlayingModal = false
                    modalOverlay.remove()
                }
                closeBtn?.addEventListener("click", closeHandler)

                onDispose {
                    window.document.getElementById(uniqueId)?.remove()
                }
            }
        }
    }
}

@OptIn(ExperimentalWasmJsInterop::class)
@Composable
actual fun PlatformAudioPlayer(audioUrl: String, modifier: Modifier) {
    var isPlaying by remember(audioUrl) { mutableStateOf(false) }

    val audioElement = remember(audioUrl) {
        window.document.createElement("audio").unsafeCast<HTMLAudioElement>().apply {
            src = audioUrl
            preload = "auto"
        }
    }

    DisposableEffect(audioUrl) {
        onDispose {
            audioElement.pause()
            audioElement.currentTime = 0.0
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color(0xFFEFEFEF)),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                if (isPlaying) {
                    audioElement.pause()
                    isPlaying = false
                } else {
                    audioElement.play()
                    isPlaying = true
                }
            }
        ) {
            Text(if (isPlaying) "⏸ Dừng phát âm thanh" else "▶ Phát âm thanh (Audio)")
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
