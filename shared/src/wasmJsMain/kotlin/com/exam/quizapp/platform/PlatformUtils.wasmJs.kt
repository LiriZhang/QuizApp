package com.exam.quizapp.platform

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.browser.window
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.*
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

private val inMemoryStorage = mutableMapOf<String, String>()

actual fun getDeviceId(): String {
    return try {
        var deviceId = window.localStorage.getItem("device_uuid")
        if (deviceId.isNullOrEmpty()) {
            deviceId = "web_" + Random.nextLong().toString(16)
            window.localStorage.setItem("device_uuid", deviceId)
        }
        deviceId ?: ("web_fallback_" + Random.nextLong().toString(16))
    } catch (e: Throwable) {
        inMemoryStorage.getOrPut("device_uuid") { "web_fallback_" + Random.nextLong().toString(16) }
    }
}

actual fun getLoggedInPhone(): String {
    return try {
        window.localStorage.getItem("logged_in_phone") ?: ""
    } catch (e: Throwable) {
        inMemoryStorage["logged_in_phone"] ?: ""
    }
}

actual fun setLoggedInPhone(phone: String) {
    try {
        window.localStorage.setItem("logged_in_phone", phone)
    } catch (e: Throwable) {
        inMemoryStorage["logged_in_phone"] = phone
    }
}

actual fun isUserLoggedIn(): Boolean {
    return getLoggedInPhone().isNotBlank()
}

actual fun setUserLoggedIn(loggedIn: Boolean) {
    if (!loggedIn) {
        try {
            window.localStorage.removeItem("logged_in_phone")
        } catch (e: Throwable) {
            inMemoryStorage.remove("logged_in_phone")
        }
    }
}



@Composable
actual fun getBannerAdHeight(): Dp = 0.dp

@Composable
actual fun PlatformVideoPlayer(videoUrl: String, modifier: Modifier) {
    var isPlayingModal by remember(videoUrl) { mutableStateOf(false) }
    val uniqueId = remember(videoUrl) { "video_modal_${Random.nextLong()}" }

    Surface(
        onClick = { isPlayingModal = true },
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 2.dp
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(56.dp),
                    shadowElevation = 4.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Play Video",
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "PLAY VIDEO",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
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
    var currentSpeed by remember(audioUrl) { mutableFloatStateOf(1.0f) }
    var progress by remember(audioUrl) { mutableFloatStateOf(0f) }
    var durationMs by remember(audioUrl) { mutableLongStateOf(0L) }
    var currentPositionMs by remember(audioUrl) { mutableLongStateOf(0L) }

    val audioElement = remember(audioUrl) {
        window.document.createElement("audio").unsafeCast<HTMLAudioElement>().apply {
            src = audioUrl
            preload = "auto"
        }
    }

    DisposableEffect(audioElement) {
        val timeUpdateHandler: (Event) -> Unit = {
            if (!audioElement.paused) {
                currentPositionMs = (audioElement.currentTime * 1000).toLong()
                if (!audioElement.duration.isNaN() && audioElement.duration > 0) {
                    durationMs = (audioElement.duration * 1000).toLong()
                    progress = (currentPositionMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
                }
            }
        }
        val endedHandler: (Event) -> Unit = {
            isPlaying = false
            progress = 1f
            currentPositionMs = durationMs
        }
        audioElement.addEventListener("timeupdate", timeUpdateHandler)
        audioElement.addEventListener("ended", endedHandler)

        onDispose {
            audioElement.removeEventListener("timeupdate", timeUpdateHandler)
            audioElement.removeEventListener("ended", endedHandler)
            audioElement.pause()
            audioElement.currentTime = 0.0
        }
    }

    val speeds = listOf(0.8f, 1.0f, 1.25f, 1.5f)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 3.dp,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Nút Play / Pause
            IconButton(
                onClick = {
                    if (isPlaying) {
                        audioElement.pause()
                        isPlaying = false
                    } else {
                        audioElement.play()
                        isPlaying = true
                    }
                },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Pause" else "Play",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
            }

            // Nút Replay
            IconButton(
                onClick = {
                    audioElement.currentTime = 0.0
                    audioElement.play()
                    isPlaying = true
                },
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Replay,
                    contentDescription = "Replay",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }

            // Thanh tiến trình & thời gian phát
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.outlineVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = formatAudioTime(currentPositionMs),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = formatAudioTime(durationMs),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Nút điều chỉnh tốc độ
            Surface(
                onClick = {
                    val currentIndex = speeds.indexOf(currentSpeed)
                    val nextIndex = (if (currentIndex != -1) currentIndex + 1 else 0) % speeds.size
                    val nextSpeed = speeds[nextIndex]
                    currentSpeed = nextSpeed
                    audioElement.playbackRate = nextSpeed.toDouble()
                },
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.padding(start = 2.dp)
            ) {
                Text(
                    text = "${if (currentSpeed % 1.0f == 0f) currentSpeed.toInt().toString() else currentSpeed.toString()}x",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                )
            }
        }
    }
}

private fun formatAudioTime(millis: Long): String {
    val totalSeconds = (millis / 1000).coerceAtLeast(0)
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}"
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
