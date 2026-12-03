package com.exam.quizapp.platform

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import kotlinx.serialization.json.*

object TextCacheManager {
    private val memoryCache = mutableMapOf<String, String>()

    fun get(url: String): String? = memoryCache[url]

    fun put(url: String, text: String) {
        if (text.isNotBlank()) {
            memoryCache[url] = text
        }
    }

    fun clear() {
        memoryCache.clear()
    }
}

expect suspend fun uploadQuizResultToDrive(
    url: String,
    phone: String,
    quizName: String,
    score: Int,
    totalQuestions: Int,
    resultId: Int,
    fileContent: String
): String

expect fun getDeviceId(): String

expect fun getLoggedInPhone(): String

expect fun setLoggedInPhone(phone: String)

enum class AccountCheckResult {
    AUTHORIZED,   // SĐT nằm trong danh sách cho phép (hoặc VIP)
    EXPIRED,      // SĐT KHÔNG nằm trong danh sách (Hết hạn)
    NO_NETWORK    // Mất kết nối mạng Internet
}

// Danh sách số điện thoại Tài khoản VIP (Không cần mạng & Bỏ qua kiểm tra Google Sheet)
val VIP_PHONE_NUMBERS = setOf(
    "0972712415",
    "0555555555",
    "0797037777",
)

fun isVipAccount(phone: String = getLoggedInPhone()): Boolean {
    val cleanPhone = phone.trim()
    return cleanPhone.isNotEmpty() && VIP_PHONE_NUMBERS.contains(cleanPhone)
}
// Hàm kiểm tra tài khoản có được phép làm bài tập hay không
suspend fun checkAccountAccessStatus(
    phone: String = getLoggedInPhone(),
    scriptUrl: String = "https://script.google.com/macros/s/AKfycbxGbdrTZeC41zepftxa2JFXEZaqRw4ED7Mx67Qbb3l1y4UxOTM7za2Tm6IzvRUPndcI/exec"
): AccountCheckResult {
    // 1. Kiểm tra nếu là tài khoản VIP -> Cho phép vào ngay không cần kết nối mạng
    if (isVipAccount(phone)) {
        return AccountCheckResult.AUTHORIZED
    }

    if (phone.isBlank()) return AccountCheckResult.EXPIRED
    return try {
        val encodedPhone = buildString {
            for (c in phone.trim()) {
                if (c.isLetterOrDigit() || c in "-_.~") append(c)
                else {
                    val hex = c.code.toString(16).uppercase()
                    append("%")
                    if (hex.length < 2) append("0")
                    append(hex)
                }
            }
        }
        val url = if (scriptUrl.contains("?")) "$scriptUrl&action=checkPhone&phone=$encodedPhone" else "$scriptUrl?action=checkPhone&phone=$encodedPhone"
        val responseText = fetchTextFromUrl(url)
        if (responseText.isBlank() || responseText.contains("Không thể tải") || responseText.contains("NETWORK ERROR")) {
            return AccountCheckResult.NO_NETWORK
        }
        val json = Json.parseToJsonElement(responseText).jsonObject
        val status = json["status"]?.jsonPrimitive?.content ?: ""
        val isAuthorized = json["isAuthorized"]?.jsonPrimitive?.booleanOrNull 
            ?: (status == "active" || status == "authorized" || status == "success")
        val isExpired = json["isExpired"]?.jsonPrimitive?.booleanOrNull ?: false

        if (isAuthorized && !isExpired) {
            AccountCheckResult.AUTHORIZED
        } else {
            AccountCheckResult.EXPIRED
        }
    } catch (e: Exception) {
        AccountCheckResult.NO_NETWORK
    }
}
// Danh sách số điện thoại Giáo viên cố định trên mã code (Ưu tiên kiểm tra trước Google Sheet)
val TEACHER_PHONE_NUMBERS = setOf(
    "0972712415",
    "0987057417",
    "0797037777",
)

// Hàm kiểm tra tài khoản có phải là tài khoản giáo viên hay không
suspend fun checkIsTeacherAccount(
    phone: String = getLoggedInPhone(),
    teacherScriptUrl: String = "https://script.google.com/macros/s/AKfycbzmMJ18Yzq_Tl5Mp2vvDCmsmw9OSDMIVfQ8AGDkb8cS6qB89slkMIiWKWKChWGYcUmC/exec"
): Boolean {
    val cleanPhone = phone.trim()
    if (cleanPhone.isBlank()) return false

    // 1. Ưu tiên kiểm tra danh sách số điện thoại giáo viên trên mã code trước
    if (TEACHER_PHONE_NUMBERS.contains(cleanPhone)) {
        return true
    }

    // 2. Nếu không nằm trong mã code, tiếp tục kiểm tra trên Google Sheet
    return try {
        val encodedPhone = buildString {
            for (c in cleanPhone) {
                if (c.isLetterOrDigit() || c in "-_.~") append(c)
                else {
                    val hex = c.code.toString(16).uppercase()
                    append("%")
                    if (hex.length < 2) append("0")
                    append(hex)
                }
            }
        }
        val url = if (teacherScriptUrl.contains("?")) "$teacherScriptUrl&action=checkTeacherPhone&phone=$encodedPhone" else "$teacherScriptUrl?action=checkTeacherPhone&phone=$encodedPhone"
        val responseText = fetchTextFromUrl(url)
        if (responseText.isBlank() || responseText.contains("Không thể tải") || responseText.contains("NETWORK ERROR")) {
            return false
        }
        val json = Json.parseToJsonElement(responseText).jsonObject
        val status = json["status"]?.jsonPrimitive?.content ?: ""
        val isTeacher = json["isTeacher"]?.jsonPrimitive?.booleanOrNull 
            ?: (status == "teacher")
        isTeacher
    } catch (e: Exception) {
        false
    }
}


@Composable
fun getStatusBarHeight(): Dp {
    val density = LocalDensity.current
    return with(density) {
        WindowInsets.statusBars.getTop(this).toDp()
    }
}

@Composable
fun getNavigationBarHeight(): Dp {
    val density = LocalDensity.current
    return with(density) {
        WindowInsets.navigationBars.getBottom(this).toDp()
    }
}

@Composable
expect fun getBannerAdHeight(): Dp

expect fun isUserLoggedIn(): Boolean

expect fun setUserLoggedIn(loggedIn: Boolean)

@Composable
expect fun PlatformVideoPlayer(videoUrl: String, modifier: Modifier = Modifier)

@Composable
expect fun PlatformAudioPlayer(audioUrl: String, modifier: Modifier = Modifier)

@Composable
expect fun ImageFromUrl(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier = Modifier
)

@Composable
expect fun ZoomableImageFromUrl(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier = Modifier
)

expect fun playSound(isCorrect: Boolean)

/*expect fun playPlatformSound(isCorrect: Boolean)*/

expect fun playVoice(isCorrect: Boolean)

expect fun triggerVibration()
//Hàm phục vụ cho cả hai lúc đầu
expect suspend fun fetchTextFromUrl(url: String): String
// Hàm phục vụ cho ios có sự thay đổi so với android
expect suspend fun fetchTextFromUrl2(url: String): String
// Hàm phục vụ cho android có sự thay đổi so với ios
expect suspend fun fetchTextFromUrl3(url: String): String