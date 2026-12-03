package com.exam.quizapp.platform

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText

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
        deviceId = "web_" + kotlin.random.Random.nextLong().toString(16)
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
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.Text("Trình phát Video (Web)", color = Color.White)
    }
}

@Composable
actual fun PlatformAudioPlayer(audioUrl: String, modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.Text("Trình phát Audio (Web)")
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
