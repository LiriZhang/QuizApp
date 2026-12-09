package com.exam.quizapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.exam.quizapp.model.*
import com.exam.quizapp.data.allQuizQuestions
import com.exam.quizapp.platform.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

//Màn hình lý thuyết và bài tập dùng chung được nhé
@Composable
fun TheoryAndExerciseScreen(
    onExerciseSelected: () -> Unit,
    onTheorySelected: () -> Unit,
    onSavedResultsSelected: () -> Unit = {},
    onStudentSubmissionsSelected: () -> Unit = {},
    onMySubmissionsSelected: () -> Unit = {},
    showSavedResultsButton: Boolean = true,
    expiredCheckScriptUrl: String = "https://script.google.com/macros/s/AKfycbxGbdrTZeC41zepftxa2JFXEZaqRw4ED7Mx67Qbb3l1y4UxOTM7za2Tm6IzvRUPndcI/exec",
    teacherCheckScriptUrl: String = "https://script.google.com/macros/s/AKfycbzmMJ18Yzq_Tl5Mp2vvDCmsmw9OSDMIVfQ8AGDkb8cS6qB89slkMIiWKWKChWGYcUmC/exec"
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val coroutineScope = rememberCoroutineScope()

    var isChecking by remember { mutableStateOf(false) }
    var isTeacherRole by remember { mutableStateOf(false) }
    var expiredDialogMessage by remember { mutableStateOf<String?>(null) }
    val phone = remember { getLoggedInPhone() }

    // Kiểm tra quyền Giáo Viên khi mở màn hình (Ưu tiên danh sách SĐT Giáo viên trong mã code, sau đó kiểm tra Google Sheet)
    LaunchedEffect(Unit) {
        if (phone.isNotBlank()) {
            isTeacherRole = checkIsTeacherAccount(phone, teacherCheckScriptUrl)
        }
    }

    // Color Palette với màu chủ đạo là màu xanh (Primary App Icon Blue: #00668C)
    val brandBlue = Color(0xFF00668C)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 12.dp, end = 12.dp, top = topPadding, bottom = bottomPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. TIÊU ĐỀ & TIÊU NGỮ (HEADER - RÕ RÀNG KHÔNG PHẢI NÚT BẤM)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 4.dp)
            ) {
                // Badge Cập Nhật Ngày (Dạng Chip nhẹ nhàng)
                Surface(
                    color = brandBlue.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, brandBlue.copy(alpha = 0.2f))
                ) {
                    Text(
                        text = "✨ CẬP NHẬT NGÀY 25/06/25",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        ),
                        color = brandBlue,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Tiêu Đề Chính (Chữ màu xanh chủ đạo nổi bật)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(brandBlue.copy(alpha = 0.12f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = null,
                            tint = brandBlue,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "ÔN THI & LUYỆN TẬP",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        ),
                        color = brandBlue
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Nắm vững lý thuyết • Bứt phá điểm số",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (phone.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "📱 SĐT: $phone",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            // 2. CARD LÝ THUYẾT
            PrimaryBlueMenuOptionCard(
                title = "Lý Thuyết",
                subtitle = "Hệ thống kiến thức trọng tâm & công thức",
                icon = Icons.Default.Book,
                onClick = { onTheorySelected() }
            )

            // 3. CARD LÀM BÀI TẬP (MAIN ACTION)
            ElevatedCard(
                onClick = {
                    if (isVipAccount(phone)) {
                        onExerciseSelected()
                        return@ElevatedCard
                    }
                    if (isChecking) return@ElevatedCard
                    isChecking = true
                    coroutineScope.launch {
                        try {
                            val checkResult = checkAccountAccessStatus(phone, expiredCheckScriptUrl)
                            when (checkResult) {
                                AccountCheckResult.AUTHORIZED -> {
                                    onExerciseSelected()
                                }
                                AccountCheckResult.EXPIRED -> {
                                    expiredDialogMessage = "Tài khoản của bạn đã hết hạn, liên hệ 0972712415 để được gia hạn"
                                }
                                AccountCheckResult.NO_NETWORK -> {
                                    expiredDialogMessage = "Không thể kết nối mạng. Vui lòng kiểm tra kết nối Internet để tiếp tục!"
                                }
                            }
                        } catch (e: Exception) {
                            expiredDialogMessage = "Không thể kết nối mạng. Vui lòng kiểm tra kết nối Internet để tiếp tục!"
                        } finally {
                            isChecking = false
                        }
                    }
                },
                enabled = !isChecking,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(5.dp, shape = RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = brandBlue,
                    disabledContainerColor = brandBlue.copy(alpha = 0.7f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(Color.White.copy(alpha = 0.25f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isChecking) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.5.dp,
                                color = Color.White
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isChecking) "Đang kiểm tra..." else "Làm Bài Tập",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = if (isChecking) "Vui lòng chờ trong giây lát" else "Rèn luyện câu hỏi trắc nghiệm & đề thi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.85f),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            // 4. CARD BÀI ĐÃ LƯU
            if (showSavedResultsButton) {
                PrimaryBlueMenuOptionCard(
                    title = "Bài Đã Lưu",
                    subtitle = "Xem lại kết quả & danh sách bài đã lưu",
                    icon = Icons.Outlined.Folder,
                    onClick = { onSavedResultsSelected() }
                )
            }

            // 5. CARD BÀI ĐÃ NỘP
            PrimaryBlueMenuOptionCard(
                title = "Bài Đã Nộp",
                subtitle = if (phone.isNotBlank()) "Lịch sử nộp bài • SĐT: $phone" else "Xem lịch sử bài làm đã nộp",
                icon = Icons.Default.List,
                onClick = { onMySubmissionsSelected() }
            )

            // 6. CARD BÀI LÀM HỌC SINH (GIÁO VIÊN)
            if (isTeacherRole) {
                PrimaryBlueMenuOptionCard(
                    title = "Bài Làm Học Sinh",
                    subtitle = if (phone.isNotBlank()) "Quản lý bài làm học sinh • SĐT GV: $phone" else "Dành cho Giáo viên quản lý",
                    icon = Icons.Outlined.Edit,
                    badgeText = "Giáo Viên",
                    onClick = { onStudentSubmissionsSelected() }
                )
            }
        }
    }

    if (expiredDialogMessage != null) {
        AlertDialog(
            onDismissRequest = { expiredDialogMessage = null },
            title = { Text("Thông báo", fontWeight = FontWeight.Bold) },
            text = { Text(expiredDialogMessage ?: "") },
            confirmButton = {
                TextButton(
                    onClick = { expiredDialogMessage = null }
                ) {
                    Text("OK", fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}
// Card được thiết kế cho màn hình lý thuyết và bài tập
@Composable
private fun PrimaryBlueMenuOptionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeText: String? = null,
    onClick: () -> Unit
) {
    val brandBlue = Color(0xFF00668C)
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(5.dp, shape = RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = brandBlue
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(Color.White.copy(alpha = 0.25f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    if (badgeText != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            color = Color.White.copy(alpha = 0.25f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.88f)
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.85f),
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

// Layout dùng chung hiện đại cho màn hình chọn chương (Hỗ trợ Tông Đậm & Tông Nhạt)
@Composable
private fun ModernChapterListLayout(
    title: String,
    subtitle: String,
    updateTag: String,
    headerIcon: ImageVector,
    isDarkTone: Boolean,
    primaryColor: Color,
    headerGradientColors: List<Color>?,
    chapters: List<String>,
    onChapterSelected: (String) -> Unit,
    onBackApp: () -> Unit
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = topPadding, bottom = bottomPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. TIÊU ĐỀ & TIÊU NGỮ (HEADER - RÕ RÀNG KHÔNG PHẢI NÚT BẤM)
                item {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, bottom = 6.dp)
                    ) {
                        // Badge Cập Nhật (Chip nhẹ nhàng)
                        Surface(
                            color = primaryColor.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.2f))
                        ) {
                            Text(
                                text = updateTag,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = primaryColor,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Tiêu Đề Chính (Chữ màu chủ đạo nổi bật)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(primaryColor.copy(alpha = 0.12f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = headerIcon,
                                    contentDescription = null,
                                    tint = primaryColor,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = title,
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = primaryColor
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // 2. CHAPTER ITEMS
                itemsIndexed(chapters) { index, chapter ->
                    val isUpdating = chapter.contains("đang cập nhật")
                    val chapterNumberStr = if (index + 1 < 10) "0${index + 1}" else "${index + 1}"

                    if (!isUpdating) {
                        Card(
                            onClick = { onChapterSelected(chapter) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(if (isDarkTone) 3.dp else 1.dp, shape = RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isDarkTone) {
                                    primaryColor
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            ),
                            border = if (!isDarkTone) {
                                BorderStroke(1.dp, primaryColor.copy(alpha = 0.25f))
                            } else null
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Số chương Badge
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(
                                            if (isDarkTone) Color.White.copy(alpha = 0.22f) else primaryColor.copy(alpha = 0.12f),
                                            RoundedCornerShape(12.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = chapterNumberStr,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (isDarkTone) Color.White else primaryColor
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Text(
                                    text = chapter,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (isDarkTone) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )

                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = if (isDarkTone) Color.White.copy(alpha = 0.85f) else primaryColor.copy(alpha = 0.7f),
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    } else {
                        // Thẻ chương "đang cập nhật" (Chưa khả dụng)
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Build,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Text(
                                    text = chapter.replace(" (đang cập nhật)", ""),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                    modifier = Modifier.weight(1f)
                                )

                                Surface(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "Sắp ra mắt",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. BOTTOM BAR (Trang Chủ)
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 4.dp,
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBackApp) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Home,
                                contentDescription = "Trang chủ",
                                tint = primaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Trang chủ",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = primaryColor
                            )
                        }
                    }
                }
            }
        }
    }
}

// Màn hình chọn chương dùng cho bài tập (Tông màu ĐẬM)
@Composable
fun ChapterSelectionScreen(
    onChapterSelected: (String) -> Unit,
    onList: () -> Unit,
    onStudentSubmissions: () -> Unit,
    onBackApp: () -> Unit,
) {
    val chapters = listOf(
        "VẬT LÍ NHIỆT",
        "ÔN TẬP CHƯƠNG I",
        "KHÍ LÍ TƯỞNG",
        "ÔN TẬP HỌC KÌ I",
        "TỪ TRƯỜNG",
        "ÔN TẬP CHƯƠNG III (đang cập nhật)",
        "VẬT LÍ HẠT NHÂN (đang cập nhật)",
        "ÔN TẬP CHƯƠNG IV (đang cập nhật)",
        "ÔN TẬP HỌC KÌ II (đang cập nhật)",
        "TỔNG ÔN TẬP (đang cập nhật)"
    )

    ModernChapterListLayout(
        title = "DANH SÁCH BÀI TẬP",
        subtitle = "Chọn chương để rèn luyện câu hỏi trắc nghiệm",
        updateTag = "✨ CẬP NHẬT 25/01/2025",
        headerIcon = Icons.Default.PlayArrow,
        isDarkTone = true,
        primaryColor = Color(0xFF00668C),
        headerGradientColors = listOf(
            Color(0xFF004D6D),
            Color(0xFF00668C),
            Color(0xFF0089BA)
        ),
        chapters = chapters,
        onChapterSelected = onChapterSelected,
        onBackApp = onBackApp
    )
}

// Bottom Bar dùng chung cho các màn hình chọn bài
@Composable
private fun LessonBottomBar(
    onBack: () -> Unit,
    primaryColor: Color
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = "Trang chủ",
                        tint = primaryColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Trang chủ",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = primaryColor
                    )
                }
            }

            TextButton(onClick = onBack) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Quay lại",
                        tint = primaryColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Quay lại",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = primaryColor
                    )
                }
            }
        }
    }
}

// MÀN HÌNH CHỌN BÀI THI THEO TỪNG CHƯƠNG dùng cho bài tập (Tông màu ĐẬM)
@Composable
fun LessonSelectionScreen(
    chapter: String,
    onQuizSelected: (String) -> Unit,
    onQuizSelectedAllQuestions: (String) -> Unit,
    onQuizReviewSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val brandBlue = Color(0xFF00668C)
    val headerGradient = listOf(
        Color(0xFF004D6D),
        Color(0xFF00668C),
        Color(0xFF0089BA)
    )

    val quizzes = when (chapter) {
        "VẬT LÍ NHIỆT" -> listOf(
            "Bài giới thiệu các dạng dữ liệu bài tập",
            "Bài kiểm tra dữ liệu video",
            "Kiểm tra dữ liệu audio",
            "Kiểm tra hình ảnh url",
            "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)"
        )
        "ÔN TẬP CHƯƠNG I" -> listOf(
            "Bài kiểm tra 1.1", "Bài kiểm tra 1.2", "Bài kiểm tra 1.3",
            "Bài kiểm tra 1.4"
        )
        "KHÍ LÍ TƯỞNG" -> listOf(
            "Ôn lại Nhiệt học 6", "Ôn lại chất khí",
            "Định luật Boyle (lý thuyết)", "Định luật Boyle (bài tập)",
            "Định luật Charles (lý thuyết)", "Định luật Charles (bài tập)",
            "Định luật Gay-Lussac", "Phương trình trạng thái khí lý tưởng (lý thuyết)",
            "Phương trình trạng thái khí lý tưởng (bài tập)",
            "Mối liên hệ áp suất và động năng tịnh tiến phân tử khí (lý thuyết)",
            "Mối liên hệ áp suất và động năng tịnh tiến phân tử khí (bài tập)",
        )
        "ÔN TẬP CHƯƠNG II" -> listOf(
            "Ôn lại Nhiệt học 6",
            "Ôn lại chất khí"
        )
        "ÔN TẬP HỌC KÌ I" -> listOf(
            "HKI-01", "HKI-02", "HKI-03"
        )
        "TỪ TRƯỜNG" -> listOf(
            "Ôn lại Điện học 9", "Ôn lại Từ học 9", "Tương tác từ, từ trường, từ phổ và đường sức từ",
            "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)"
        )
        "ÔN TẬP CHƯƠNG III" -> listOf(
            "Sẽ cập nhật sau"
        )
        "VẬT LÍ HẠT NHÂN" -> listOf()
        "ÔN TẬP CHƯƠNG IV" -> listOf()
        "ÔN TẬP HỌC KÌ II" -> listOf()
        "TỔNG ÔN TẬP" -> listOf()
        else -> emptyList()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = topPadding, bottom = bottomPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. TIÊU ĐỀ CHƯƠNG & BÀI HỌC (HEADER - RÕ RÀNG KHÔNG PHẢI NÚT BẤM)
                item {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, bottom = 6.dp)
                    ) {
                        Surface(
                            color = brandBlue.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, brandBlue.copy(alpha = 0.2f))
                        ) {
                            Text(
                                text = chapter,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = brandBlue,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(brandBlue.copy(alpha = 0.12f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = brandBlue,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "CHỌN BÀI TRẮC NGHIỆM",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.ExtraBold,
                                    letterSpacing = 0.5.sp
                                ),
                                color = brandBlue
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Rèn luyện từng câu hoặc làm toàn bộ câu hỏi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // 2. DANH SÁCH BÀI TẬP
                if (quizzes.isEmpty() || (quizzes.size == 1 && quizzes[0] == "Sẽ cập nhật sau")) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Build,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Nội dung bài tập chương này đang được cập nhật...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(quizzes) { index, quiz ->
                        val isUpdating = quiz == "Sẽ cập nhật sau"
                        val quizNumberStr = if (index + 1 < 10) "0${index + 1}" else "${index + 1}"

                        if (!isUpdating) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(3.dp, shape = RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = brandBlue)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Left: Number Badge
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(Color.White.copy(alpha = 0.22f), RoundedCornerShape(12.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = quizNumberStr,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    // Center: Options for "làm từng câu" and "làm nhiều câu"
                                    Column(modifier = Modifier.weight(1f)) {
                                        // Option 1: Làm từng câu
                                        Surface(
                                            color = Color.White.copy(alpha = 0.15f),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { onQuizSelected(quiz) }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.PlayArrow,
                                                    contentDescription = null,
                                                    tint = Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "$quiz (làm từng câu)",
                                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                                    color = Color.White
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(6.dp))

                                        // Option 2: Làm toàn bộ câu
                                        Surface(
                                            color = Color.White.copy(alpha = 0.1f),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { onQuizSelectedAllQuestions(quiz) }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.List,
                                                    contentDescription = null,
                                                    tint = Color.White.copy(alpha = 0.9f),
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = "$quiz (làm toàn bộ câu)",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = Color.White.copy(alpha = 0.88f)
                                                )
                                            }
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    // Right: Eye icon for review
                                    Surface(
                                        onClick = { onQuizReviewSelected(quiz) },
                                        color = Color.White.copy(alpha = 0.25f),
                                        shape = CircleShape
                                    ) {
                                        Box(
                                            modifier = Modifier.size(38.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Outlined.Visibility,
                                                contentDescription = "Xem review $quiz",
                                                tint = Color.White,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 3. BOTTOM BAR (Trang chủ & Quay lại)
            LessonBottomBar(onBack = onBack, primaryColor = brandBlue)
        }
    }
}

//MÀN HÌNH HIỂN THỊ LẦN LƯỢT TỪNG CÂU HỎI TRẮC NGHIỆM VÀ TỰ LUẬN ĐỂ LÀM BÀI TẬP
@Composable
fun QuestionScreen(
    question: Question,
    currentQuestionIndex: Int,
    totalQuestions: Int,
    onTextAnswerSubmitted: (userInput: String, isCorrect: Boolean) -> Unit,
    onAnswerSelected: (Int) -> Unit,
    onBackQuiz: () -> Unit,
    onHomePage: () -> Unit,
    onBackQuestion: () -> Unit,
) {// Lấy khoảng đệm theo chiều cao thành trạng thái và thanh điều khiển
    val bottomPadding = getNavigationBarHeight()
    val topPadding = getBannerAdHeight()
    // Tạo LazyListState
    val lazyListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    // Biến trạng thái để kiểm soát hiển thị tiêu đề và nút
    val isToolbarVisible = remember { mutableStateOf(true) }
    //val context = LocalContext.current // <-- THÊM DÒNG NÀY
    // Sử dụng nestedScroll để phát hiện khi người dùng cuộn
    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (available.y < 0) {
                    isToolbarVisible.value = false // Cuộn xuống
                } else if (available.y > 0) {
                    isToolbarVisible.value = true // Cuộn lên
                }
                return Offset.Zero
            }
        }
    }

    // Sử dụng LaunchedEffect với currentQuestion Index để đưa câu hỏi mới về đầu câu
    LaunchedEffect(currentQuestionIndex) {
        coroutineScope.launch {
            lazyListState.scrollToItem(0)
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            //.background(Color.White)
            .padding(top = topPadding, bottom = bottomPadding)
            .imePadding()
    ) {
        val horizontalPadding = if (question.mainContent !is QuestionContent.ClipUrl) {
            8.dp
        } else {
            0.dp
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(nestedScrollConnection) // Theo dõi sự kiện cuộn
                .padding(horizontal = horizontalPadding)
        ) {
            if (question.mainContent !is QuestionContent.ClipUrl) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                    //.background(Color.White.copy(alpha = 1.0f))
                ) {
                    val progress = if (totalQuestions > 0) (currentQuestionIndex + 1) / totalQuestions
                        .toFloat() else 0f
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 0.dp, horizontal = 4.dp),
                        color = Color(0xFF00668C).copy(alpha = 1.0f)
                    )
                    Text(
                        text = "${currentQuestionIndex + 1} / $totalQuestions",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black, // Màu chữ đen
                        modifier = Modifier
                            .align(Alignment.BottomEnd),
                        //color = Color.Blue.copy(alpha = 1.0f)
                    )
                }
            }
            val questionBackground = Color(0xFFE8F1F8) // xanh rất nhạt
            val questionTextColor = Color(0xFF172B3A)   // xanh đen, dễ đọc
            val questionErrorColor = Color(0xFF8A4B00)  // cam nâu đậm
            LazyColumn(
                state = lazyListState, // Sử dụng LazyListState ở đây
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                //.padding(bottom = 0.dp)
            ) {
                item {
                    when (val content = question.mainContent) {

                        is QuestionContent.AudioUrl -> {
                            AudioPlayerFromUrl(
                                audioUrl = content.audioUrl, // hoặc it.audioUrl tùy tên biến trong khối when của bạn
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        is QuestionContent.ClipUrl -> {
                            VideoPlayerFromUrl(
                                videoUrl = content.clipUrl,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        is QuestionContent.TextRes -> Text(
                            text = stringResource(content.textRes),
                            color = questionTextColor,
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Justify,
                            //color = Color.Black, // Màu chữ đen
                            modifier = Modifier
                                .background(questionBackground)
                                .padding(horizontal = 4.dp)
                                .fillMaxWidth(),
                        )
                        is QuestionContent.Text -> Text(
                            text = content.text,
                            color = questionTextColor,
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Justify,
                            //color = Color.Black, // Màu chữ đen
                            modifier = Modifier
                                .background(questionBackground)
                                .padding(horizontal = 4.dp)
                                .fillMaxWidth()
                        )
                        is QuestionContent.ImageRes -> Image(
                            painter = painterResource(content.imageRes),
                            contentDescription = "Hình ảnh câu hỏi", // Thêm mô tả cho hình ảnh câu hỏi
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentScale = ContentScale.FillWidth
                            //.background(Color.Unspecified.copy(alpha = 1.0f))
                        )
                        is QuestionContent.ImageUrl -> {//đoạn code này khác các đoạn kia nhưng không sao nhé
                            if (content.imageUrl.contains("long") || content.imageUrl.contains("big")) {
                                // Nếu url chứa từ "long" hoặc "big", gọi hàm ImageFromUrl để tải và hiển thị ảnh không có phóng to
                                ImageFromUrl(
                                    imageUrl = content.imageUrl,
                                    contentDescription = "Hình ảnh câu hỏi"
                                )
                            } else
                            {
                                // Các trường hợp còn lại, dùng ZoomableImageFromUrl để tải và hiển thị ảnh có thể phóng to
                                ZoomableImageFromUrl(
                                    imageUrl = content.imageUrl,
                                    contentDescription = "Hình ảnh câu hỏi"
                                )
                            }
                        }

                        is QuestionContent.TextUrl -> {

                            var textContent by remember(content.textUrl) {
                                mutableStateOf("Đang tải...")
                            }

                            var isError by remember(content.textUrl) {
                                mutableStateOf(false)
                            }

                            LaunchedEffect(content.textUrl) {

                                textContent = "Đang tải..."
                                isError = false

                                try {
                                    println("COMPOSE_TEST_A: BAT DAU FETCH")

                                    val result = fetchTextFromUrl(content.textUrl)

                                    println("COMPOSE_TEST_B: FETCH HOAN TAT")
                                    println("COMPOSE_TEST_B_LENGTH: ${result.length}")

                                    textContent = result
                                    isError = false

                                    println("COMPOSE_TEST_C: CAP NHAT GIAO DIEN")

                                } catch (e: CancellationException) {

                                    // Không xử lý như lỗi tải dữ liệu
                                    throw e

                                } catch (e: Exception) {

                                    println("COMPOSE_TEST_ERROR: ${e.message}")
                                    e.printStackTrace()

                                    textContent =
                                        "Không thể tải nội dung, vui lòng kiểm tra kết nối mạng. " +
                                                "Nếu nội dung bị lỗi, phản hồi qua Zalo: 0972712415."

                                    isError = true
                                }
                            }

                            Text(
                                text = textContent,
                                color = if (isError) questionErrorColor else questionTextColor,
                                style = if (isError)
                                    MaterialTheme.typography.bodyLarge
                                else
                                    MaterialTheme.typography.titleLarge,
                                textAlign = if (isError)
                                    TextAlign.Center
                                else
                                    TextAlign.Justify,
                                modifier = Modifier
                                    .background(
                                        if (isError) Color.LightGray
                                        else questionBackground
                                    )
                                    .padding(horizontal = 4.dp)
                                    .fillMaxWidth()
                            )
                        }

                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
                // hiển thị câu hỏi thêm
                items(question.extraContents.size) { index ->
                    val extraText = question.extraContents[index]
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(vertical = 2.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        when (extraText) {
                            is QuestionContent.AudioUrl -> {
                                AudioPlayerFromUrl(
                                    audioUrl = extraText.audioUrl, // hoặc it.audioUrl tùy tên biến trong khối when của bạn
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }

                            is QuestionContent.ClipUrl -> {
                                VideoPlayerFromUrl(
                                    videoUrl = extraText.clipUrl,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } //Luu y


                            is QuestionContent.TextRes -> Text(
                                text = stringResource(extraText.textRes),
                                color = questionTextColor,
                                style = MaterialTheme.typography.titleLarge,
                                textAlign = TextAlign.Justify,
                                //color = Color.Black, // Màu chữ đen
                                modifier = Modifier
                                    .background(questionBackground)
                                    .padding(horizontal = 4.dp)
                                    .fillMaxWidth(),
                            )
                            is QuestionContent.Text -> Text(
                                text = extraText.text,
                                color = questionTextColor,
                                style = MaterialTheme.typography.titleLarge,
                                textAlign = TextAlign.Justify,
                                //color = Color.Black, // Màu chữ đen
                                modifier = Modifier
                                    .background(questionBackground)
                                    .padding(horizontal = 4.dp)
                                    .fillMaxWidth()
                            )
                            is QuestionContent.ImageRes -> Image(
                                painter = painterResource(extraText.imageRes),
                                contentDescription = "Hình ảnh câu hỏi", // Thêm mô tả cho hình ảnh câu hỏi
                                modifier = Modifier
                                    .fillMaxWidth(),
                                contentScale = ContentScale.FillWidth
                                //.background(Color.Unspecified.copy(alpha = 1.0f))
                            )
                            is QuestionContent.ImageUrl -> {
                                if (extraText.imageUrl.contains("long") || extraText.imageUrl.contains("big")) {
                                    // Nếu url chứa từ "long" hoặc "big", gọi hàm ImageFromUrl để tải và hiển thị ảnh không có phóng to
                                    ImageFromUrl(
                                        imageUrl = extraText.imageUrl,
                                        contentDescription = "Hình ảnh câu hỏi"
                                    )
                                } else
                                {
                                    // Các trường hợp còn lại, dùng ZoomableImageFromUrl để tải và hiển thị ảnh có thể phóng to
                                    ZoomableImageFromUrl(
                                        imageUrl = extraText.imageUrl,
                                        contentDescription = "Hình ảnh câu hỏi"
                                    )
                                }
                            }
                            is QuestionContent.TextUrl -> {
                                var textContent by remember { mutableStateOf("Đang tải...") }
                                var isError by remember { mutableStateOf(false) }

                                LaunchedEffect(extraText.textUrl) {
                                    try {
                                        textContent = fetchTextFromUrl(extraText.textUrl)
                                        isError = false
                                    } catch (e: Exception) {
                                        textContent = "Không thể tải nội dung, chưa được kết nối mạng hoặc " +
                                                "nội dung bị lỗi. Nếu nội dụng bị lỗi phản hồi qua Zalo: 0972712415 để khắc phục"
                                        isError = true
                                    }
                                }

                                if (!isError) {
                                    Text(
                                        text = textContent,
                                        color = questionTextColor,
                                        style = MaterialTheme.typography.titleLarge,
                                        textAlign = TextAlign.Justify,
                                        //color = Color.Black, // Màu chữ đen
                                        modifier = Modifier
                                            .background(questionBackground)
                                            .padding(horizontal = 4.dp)
                                            .fillMaxWidth()
                                    )
                                } else {
                                    Text(
                                        text = "Lỗi khi tải nội dung, chưa được kết nối mạng hoặc nội dung bị " +
                                                "lỗi. Nếu nội dụng bị lỗi phản hồi qua Zalo: 0972712415 để khắc phục",
                                        style = MaterialTheme.typography.bodyLarge.copy(color = questionErrorColor),
                                        textAlign = TextAlign.Center,
                                        //color = Color.Black, // Màu chữ đen
                                        modifier = Modifier
                                            .background(questionBackground)
                                            .padding(horizontal = 4.dp)
                                            .fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }

                if (question.correctAnswer == null && question.correctTextAnswers.isNotEmpty()) {
                    item {
                        var userInput by remember(currentQuestionIndex, question) { mutableStateOf("") }

                        // 1. Lấy ngay các đáp án tĩnh (Text và TextRes) vì gọi được stringResource trực tiếp tại đây
                        val staticCorrectTexts = question.correctTextAnswers.mapNotNull {
                            when (it) {
                                is AnswerOption.Text -> it.text
                                is AnswerOption.TextRes -> stringResource(it.textRes) // Hỗ trợ TextRes
                                else -> null
                            }
                        }

                        // 2. Khai báo state để chứa các đáp án tải từ URL
                        var urlCorrectTexts by remember(currentQuestionIndex, question) { mutableStateOf<List<String>>(emptyList()) }
                        var isUrlLoading by remember(currentQuestionIndex, question) { mutableStateOf(false) }

                        // 3. Dùng LaunchedEffect để tải ngầm các TextUrl (nếu có)
                        LaunchedEffect(question) {
                            val urlTexts = mutableListOf<String>()
                            val textUrlOptions = question.correctTextAnswers.filterIsInstance<AnswerOption.TextUrl>()

                            if (textUrlOptions.isNotEmpty()) {
                                isUrlLoading = true
                                for (option in textUrlOptions) {
                                    try {
                                        val textContent = fetchTextFromUrl(option.textUrl)
                                        urlTexts.add(textContent)
                                    } catch (e: Exception) {
                                        e.printStackTrace()
                                    }
                                }
                                isUrlLoading = false
                            }
                            urlCorrectTexts = urlTexts
                        }

                        // 4. Gộp cả đáp án tĩnh và đáp án từ URL lại, sau đó chuẩn hóa
                        val allCorrectAnswers = (staticCorrectTexts + urlCorrectTexts).map {
                            normalizeText(
                                it
                            )
                        }
                        val isLoading = isUrlLoading
                        val keyboardController = LocalSoftwareKeyboardController.current
                        val focusManager = LocalFocusManager.current
                        // 5. Nút Gửi kiểm tra đáp án
                        Button(
                            onClick = {
                                if (userInput.isNotBlank() && !isLoading) {
                                    keyboardController?.hide()
                                    focusManager.clearFocus(force = true)

                                    val userTextNormalized =
                                        normalizeText(userInput)

                                    // So sánh user nhập với toàn bộ danh sách đáp án (bao gồm cả Text, TextRes và TextUrl)
                                    val isCorrect = allCorrectAnswers.any { it.isNotBlank() && it == userTextNormalized }

                                    onTextAnswerSubmitted(userInput, isCorrect)
                                }
                            },
                            enabled = !isLoading,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(4.dp)
                        ) {
                            Text(if (isLoading) "Đang chuẩn bị..." else "Gửi")
                        }
                        // 6. Ô nhập liệu tự luận
                        OutlinedTextField(
                            value = userInput,
                            onValueChange = { userInput = it },
                            placeholder = { Text(if (isLoading) "Đang tải dữ liệu đáp án..." else "Nhập câu trả lời...") },
                            enabled = !isLoading,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    focusManager.clearFocus(force = true)
                                    keyboardController?.hide()
                                }
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        )

                    }
                }
                else {
                    // CÂU TRẮC NGHIỆM
                    items(question.answers.size) { index ->
                        val answer = question.answers[index]
                        Button(
                            onClick = {
                                onAnswerSelected(index)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                                .semantics { contentDescription = "Answer option ${index + 1}" }, // Thêm mô tả trợ năng
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF00668C),//00668C màu xanh ô đáp án trắc nghiệm
                                //contentColor = Color.White
                            ),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Start
                            ) {
                                when (answer) {
                                    is AnswerOption.ImageUrl -> {
                                        if (answer.imageUrl.contains("long") || answer.imageUrl.contains("big")) {
                                            // Nếu url chứa từ "long" hoặc "big", gọi hàm ImageFromUrl để tải và hiển thị ảnh không có phóng to
                                            ImageFromUrl(
                                                imageUrl = answer.imageUrl,
                                                contentDescription = "Hình ảnh câu hỏi"
                                            )
                                        } else
                                        {
                                            // Các trường hợp còn lại, dùng ZoomableImageFromUrl để tải và hiển thị ảnh có thể phóng to
                                            ZoomableImageFromUrl(
                                                imageUrl = answer.imageUrl,
                                                contentDescription = "Hình ảnh câu hỏi"
                                            )
                                        }
                                    }
                                    is AnswerOption.TextRes -> Text(
                                        text = stringResource(answer.textRes),
                                        //style = MaterialTheme.typography.titleLarge,
                                        textAlign = TextAlign.Justify,
                                        //modifier = Modifier.padding(horizontal = 4.dp).fillMaxWidth()
                                    )
                                    is AnswerOption.Text -> Text(text = answer.text,
                                        textAlign = TextAlign.Justify)
                                    is AnswerOption.TextUrl -> {
                                        var textContent by remember { mutableStateOf("Đang tải...") }
                                        var isError by remember { mutableStateOf(false) }

                                        LaunchedEffect(answer.textUrl) {
                                            try {
                                                textContent = fetchTextFromUrl(answer.textUrl)
                                                isError = false
                                            } catch (e: Exception) {
                                                textContent = "Không thể tải nội dung, kiểm tra kết nối mạng hoặc phản hồi nội dung lỗi qua Zalo: 0972721415"
                                                isError = true
                                            }
                                        }

                                        if (!isError) {
                                            Text(
                                                text = textContent,
                                                textAlign = TextAlign.Justify,
                                                //modifier = Modifier.padding(horizontal = 4.dp).fillMaxWidth()
                                            )
                                        } else {
                                            Text(
                                                text = "Lỗi khi tải nội dung, kiểm tra kết nối mạng hoặc phản hồi lỗi nội dụng qua Zalo: 0972712415",
                                                textAlign = TextAlign.Justify,
                                                //modifier = Modifier.padding(horizontal = 4.dp).fillMaxWidth()
                                            )
                                        }
                                    }
                                    is AnswerOption.ImageRes -> Box(
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Image(
                                            painter = painterResource(answer.imageRes),
                                            contentDescription = "Hình ảnh đáp án", // Thêm mô tả cho hình ảnh đáp án
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .align(Alignment.Center),
                                            contentScale = ContentScale.FillWidth
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        val brandBlue = Color(0xFF00668C)
        AnimatedVisibility(
            visible = isToolbarVisible.value,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                shadowElevation = 6.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentQuestionIndex != 0) {
                        TextButton(onClick = { onBackQuestion() }) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.ChevronLeft,
                                    contentDescription = "Câu trước",
                                    tint = brandBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Câu trước",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = brandBlue
                                )
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { onHomePage() }) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Home,
                                    contentDescription = "Trang chủ",
                                    tint = brandBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Trang chủ",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = brandBlue
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(4.dp))

                        TextButton(onClick = { onBackQuiz() }) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Quay lại",
                                    tint = brandBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Quay lại",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = brandBlue
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
// Component hiển thị nội dung câu hỏi dùng chung
@Composable
private fun RenderQuestionContent(
    content: QuestionContent,
    primaryColor: Color
) {
    when (content) {
        is QuestionContent.AudioUrl -> {
            AudioPlayerFromUrl(
                audioUrl = content.audioUrl,
                modifier = Modifier.fillMaxWidth()
            )
        }
        is QuestionContent.ClipUrl -> {
            VideoPlayerFromUrl(
                videoUrl = content.clipUrl,
                modifier = Modifier.fillMaxWidth()
            )
        }
        is QuestionContent.TextRes -> {
            Surface(
                color = primaryColor.copy(alpha = 0.06f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(content.textRes),
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    textAlign = TextAlign.Justify,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        is QuestionContent.Text -> {
            Surface(
                color = primaryColor.copy(alpha = 0.06f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = content.text,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    textAlign = TextAlign.Justify,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        is QuestionContent.ImageRes -> {
            Image(
                painter = painterResource(content.imageRes),
                contentDescription = "Hình ảnh câu hỏi",
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.FillWidth
            )
        }
        is QuestionContent.ImageUrl -> {
            if (content.imageUrl.contains("long") || content.imageUrl.contains("big")) {
                ImageFromUrl(
                    imageUrl = content.imageUrl,
                    contentDescription = "Hình ảnh câu hỏi"
                )
            } else {
                ZoomableImageFromUrl(
                    imageUrl = content.imageUrl,
                    contentDescription = "Hình ảnh câu hỏi"
                )
            }
        }
        is QuestionContent.TextUrl -> {
            var textContent by remember { mutableStateOf("Đang tải nội dung...") }
            var isError by remember { mutableStateOf(false) }

            LaunchedEffect(content.textUrl) {
                try {
                    textContent = fetchTextFromUrl(content.textUrl)
                    isError = false
                } catch (e: Exception) {
                    textContent = "Không thể tải nội dung, chưa được kết nối mạng hoặc nội dung bị lỗi."
                    isError = true
                }
            }

            Surface(
                color = if (!isError) primaryColor.copy(alpha = 0.06f) else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = textContent,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Justify,
                    color = if (!isError) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

// Component hiển thị lựa chọn đáp án dùng chung
@Composable
private fun RenderAnswerOption(answer: AnswerOption) {
    when (answer) {
        is AnswerOption.Text -> {
            Text(
                text = answer.text,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        is AnswerOption.TextRes -> {
            Text(
                text = stringResource(answer.textRes),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        is AnswerOption.ImageUrl -> {
            ImageFromUrl(
                imageUrl = answer.imageUrl,
                contentDescription = "Đáp án dạng ảnh",
                modifier = Modifier.fillMaxWidth()
            )
        }
        is AnswerOption.ImageRes -> {
            Image(
                painter = painterResource(answer.imageRes),
                contentDescription = "Hình ảnh đáp án",
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.FillWidth
            )
        }
        is AnswerOption.TextUrl -> {
            var textContent by remember { mutableStateOf("Đang tải...") }
            var isError by remember { mutableStateOf(false) }

            LaunchedEffect(answer.textUrl) {
                try {
                    textContent = fetchTextFromUrl(answer.textUrl)
                    isError = false
                } catch (e: Exception) {
                    textContent = "Không thể tải nội dung đáp án."
                    isError = true
                }
            }

            Text(
                text = textContent,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify,
                color = if (!isError) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.error
            )
        }
    }
}

// Component Bottom Bar cho màn hình Review
@Composable
private fun ReviewBottomBar(
    onStartQuiz: (() -> Unit)?,
    startQuizLabel: String,
    startQuizIcon: ImageVector,
    onHomePage: () -> Unit,
    onBack: () -> Unit,
    primaryColor: Color
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onStartQuiz != null) {
                Button(
                    onClick = onStartQuiz,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = startQuizIcon,
                            contentDescription = startQuizLabel,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = startQuizLabel,
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            } else {
                Spacer(modifier = Modifier.width(1.dp))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onHomePage) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Home,
                            contentDescription = "Trang chủ",
                            tint = primaryColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Trang chủ",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = primaryColor
                        )
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                TextButton(onClick = onBack) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Quay lại",
                            tint = primaryColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Quay lại",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = primaryColor
                        )
                    }
                }
            }
        }
    }
}

// MÀN HÌNH HIỂN THỊ DANH SÁCH MỘT LƯỢT THEO DẠNG REVIEW BÀI TẬP (TÔNG ĐẬM)
@Composable
fun ReviewQuizScreen(
    lessonName: String,
    questions: List<Question>,
    onStartQuiz: () -> Unit,
    onHomePage: () -> Unit,
    onBack: () -> Unit,
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val brandBlue = Color(0xFF00668C)
    val headerGradient = listOf(
        Color(0xFF004D6D),
        Color(0xFF00668C),
        Color(0xFF0089BA)
    )

    val isToolbarVisible = remember { mutableStateOf(true) }
    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (available.y < -5) {
                    isToolbarVisible.value = false
                } else if (available.y > 5) {
                    isToolbarVisible.value = true
                }
                return Offset.Zero
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = topPadding, bottom = bottomPadding)
            .nestedScroll(nestedScrollConnection)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
        ) {
            // 1. TIÊU ĐỀ BÀI TẬP REVIEW (HEADER - RÕ RÀNG KHÔNG PHẢI NÚT BẤM)
            AnimatedVisibility(
                visible = isToolbarVisible.value,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 4.dp)
                ) {
                    Surface(
                        color = brandBlue.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, brandBlue.copy(alpha = 0.2f))
                    ) {
                        Text(
                            text = "📝 REVIEW BÀI TẬP & ĐÁP ÁN",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            ),
                            color = brandBlue,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = lessonName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        ),
                        color = brandBlue,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // 2. QUESTION CARDS LIST
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(questions) { index, question ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(3.dp, shape = RoundedCornerShape(18.dp)),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, brandBlue.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Badge Số Câu
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    color = brandBlue,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "Câu ${index + 1}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Nội dung câu hỏi chính
                            RenderQuestionContent(content = question.mainContent, primaryColor = brandBlue)

                            // Nội dung bổ sung câu hỏi
                            question.extraContents.forEach { extra ->
                                Spacer(modifier = Modifier.height(6.dp))
                                RenderQuestionContent(content = extra, primaryColor = brandBlue)
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(10.dp))

                            // Đáp án
                            question.answers.forEachIndexed { answerIndex, answer ->
                                val optionLetter = (('A'.code + answerIndex).toChar()).toString()
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = brandBlue.copy(alpha = 0.12f),
                                        shape = CircleShape,
                                        modifier = Modifier.size(26.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = optionLetter,
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = brandBlue
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Box(modifier = Modifier.weight(1f)) {
                                        RenderAnswerOption(answer = answer)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 3. BOTTOM BAR
            AnimatedVisibility(
                visible = isToolbarVisible.value,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                ReviewBottomBar(
                    onStartQuiz = if (lessonName != "Bài thi") onStartQuiz else null,
                    startQuizLabel = "Làm bài",
                    startQuizIcon = Icons.Default.PlayArrow,
                    onHomePage = onHomePage,
                    onBack = onBack,
                    primaryColor = brandBlue
                )
            }
        }
    }
}

// MÀN HÌNH CHỌN CHƯƠNG DÙNG CHO LÝ THUYẾT (Tông màu NHẠT)
@Composable
fun TheoryChapterSelectionScreen(
    onChapterSelected: (String) -> Unit,
    onBackApp: () -> Unit,
) {
    val chapters = listOf(
        "VẬT LÍ NHIỆT",
        "ÔN TẬP CHƯƠNG I",
        "KHÍ LÍ TƯỞNG",
        "ÔN TẬP HỌC KÌ I",
        "TỪ TRƯỜNG",
        "ÔN TẬP CHƯƠNG III (đang cập nhật)",
        "VẬT LÍ HẠT NHÂN (đang cập nhật)",
        "ÔN TẬP CHƯƠNG IV (đang cập nhật)",
        "ÔN TẬP HỌC KÌ II (đang cập nhật)",
        "TỔNG ÔN TẬP (đang cập nhật)"
    )

    ModernChapterListLayout(
        title = "LÝ THUYẾT TRỌNG TÂM",
        subtitle = "Chọn chương để xem hệ thống lý thuyết & kiến thức",
        updateTag = "📖 CẬP NHẬT 2025",
        headerIcon = Icons.Default.Book,
        isDarkTone = false,
        primaryColor = Color(0xFF0288D1),
        headerGradientColors = null,
        chapters = chapters,
        onChapterSelected = onChapterSelected,
        onBackApp = onBackApp
    )
}

// MÀN HÌNH CHỌN BÀI LÝ THUYẾT THEO TỪNG CHƯƠNG DÙNG CHO LÝ THUYẾT (Tông màu NHẠT)
@Composable
fun TheoryLessonSelectionScreen(
    chapter: String,
    onTheoryReviewSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val primaryColor = Color(0xFF0288D1)

    val theoryQuizzes = when (chapter) {
        "VẬT LÍ NHIỆT" -> listOf(
            "Bài giới thiệu các dạng dữ liệu bài tập",
            "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)",
            "Nhiệt kế",
            "Thang nhiệt độ",
            "Cấu tạo vật chất",
            "Mô hình động học phân tử",
            "Cấu trúc chất rắn, lỏng, khí",
            "Hiện tượng chuyển thể",
            "Điểm ba và hiện tượng chuyển thể của nước",
            "Nội năng và biến thiên nội năng",
            "Nhiệt dung riêng, nhiệt nóng chảy riêng và nhiệt hóa hơi riêng"
        )
        "ÔN TẬP CHƯƠNG I" -> listOf(
            "Bài kiểm tra 1.1 (lý thuyết)",
            "Bài kiểm tra 1.2 (lý thuyết)"
        )
        "KHÍ LÍ TƯỞNG" -> listOf(
            "Ôn lại chất khí (lý thuyết)",
            "Định luật Boyle (lý thuyết)",
            "Định luật Charles (lý thuyết)",
            "Định luật Gay-Lussac (lý thuyết)",
            "Phương trình trạng thái khí lý tưởng (lý thuyết)",
            "Mối liên hệ áp suất và động năng tịnh tiến phân tử khí (lý thuyết)"
        )
        "ÔN TẬP CHƯƠNG II" -> listOf(
            "Ôn lại chất khí (lý thuyết)"
        )
        "ÔN TẬP HỌC KÌ I" -> listOf(
            "HKI-01 (lý thuyết)"
        )
        "TỪ TRƯỜNG" -> listOf(
            "Tương tác từ, từ trường, từ phổ và đường sức từ",
            "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)"
        )
        "ÔN TẬP CHƯƠNG III" -> listOf(
            "Sẽ cập nhật sau"
        )
        "VẬT LÍ HẠT NHÂN" -> listOf()
        "ÔN TẬP CHƯƠNG IV" -> listOf()
        "ÔN TẬP HỌC KÌ II" -> listOf()
        "TỔNG ÔN TẬP" -> listOf()
        else -> emptyList()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = topPadding, bottom = bottomPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. BANNER TIÊU ĐỀ CHƯƠNG (LÝ THUYẾT - TÔNG NHẠT)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 6.dp)
                            .shadow(2.dp, shape = RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2FE)),
                        border = BorderStroke(1.dp, Color(0xFFBAE6FD))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Surface(
                                    color = primaryColor.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = chapter,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.5.sp
                                        ),
                                        color = primaryColor,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .background(primaryColor.copy(alpha = 0.15f), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Book,
                                            contentDescription = null,
                                            tint = primaryColor,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "CHỌN BÀI LÝ THUYẾT",
                                        style = MaterialTheme.typography.titleLarge.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            letterSpacing = 0.5.sp
                                        ),
                                        color = primaryColor
                                    )
                                }

                                Text(
                                    text = "Xem chi tiết hệ thống kiến thức & bài giảng",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }

                // 2. DANH SÁCH BÀI LÝ THUYẾT
                if (theoryQuizzes.isEmpty() || (theoryQuizzes.size == 1 && theoryQuizzes[0] == "Sẽ cập nhật sau")) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Build,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Nội dung lý thuyết chương này đang được cập nhật...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(theoryQuizzes) { index, quiz ->
                        val isUpdating = quiz == "Sẽ cập nhật sau"
                        val quizNumberStr = if (index + 1 < 10) "0${index + 1}" else "${index + 1}"

                        if (!isUpdating) {
                            Card(
                                onClick = { onTheoryReviewSelected(quiz) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .shadow(1.dp, shape = RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.25f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Number Badge
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .background(primaryColor.copy(alpha = 0.12f), RoundedCornerShape(12.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = quizNumberStr,
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = primaryColor
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = quiz,
                                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Bấm để xem nội dung bài đọc lý thuyết",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(primaryColor.copy(alpha = 0.1f), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Visibility,
                                            contentDescription = "Xem lý thuyết $quiz",
                                            tint = primaryColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 3. BOTTOM BAR (Trang chủ & Quay lại)
            LessonBottomBar(onBack = onBack, primaryColor = primaryColor)
        }
    }
}

// MÀN HÌNH XEM NỘI DUNG LÝ THUYẾT DẠNG REVIEW (TÔNG NHẠT)
@Composable
fun TheoryReviewScreen(
    lessonName: String,
    questions: List<Question>,
    onHomePage: () -> Unit,
    onBack: () -> Unit,
    onStartQuiz: (() -> Unit)? = null
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val primaryColor = Color(0xFF0288D1)

    val isToolbarVisible = remember { mutableStateOf(true) }
    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (available.y < -5) {
                    isToolbarVisible.value = false
                } else if (available.y > 5) {
                    isToolbarVisible.value = true
                }
                return Offset.Zero
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = topPadding, bottom = bottomPadding)
            .nestedScroll(nestedScrollConnection)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.Center)
        ) {
            // 1. TIÊU ĐỀ LÝ THUYẾT REVIEW (HEADER - RÕ RÀNG KHÔNG PHẢI NÚT BẤM)
            AnimatedVisibility(
                visible = isToolbarVisible.value,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 4.dp)
                ) {
                    Surface(
                        color = primaryColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.2f))
                    ) {
                        Text(
                            text = "📖 NỘI DUNG BÀI ĐỌC LÝ THUYẾT",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            ),
                            color = primaryColor,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = lessonName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        ),
                        color = primaryColor,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // 2. CONTENT LIST
            if (questions.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = "Nội dung bài lý thuyết này đang được cập nhật...",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    itemsIndexed(questions) { index, question ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(1.dp, shape = RoundedCornerShape(18.dp)),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, primaryColor.copy(alpha = 0.2f))
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                // Badge Mục Lý Thuyết
                                Surface(
                                    color = primaryColor.copy(alpha = 0.12f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "Mục ${index + 1}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = primaryColor,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Main Content
                                RenderQuestionContent(content = question.mainContent, primaryColor = primaryColor)

                                // Extra Contents
                                question.extraContents.forEach { extra ->
                                    Spacer(modifier = Modifier.height(6.dp))
                                    RenderQuestionContent(content = extra, primaryColor = primaryColor)
                                }

                                // Detailed Correct Answers / Ghi Chú Lý Thuyết
                                if (question.detailedCorrectAnswers.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Surface(
                                        color = Color(0xFFE8F5E9),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, Color(0xFFA5D6A7)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = "💡 Ghi chú & Tóm tắt lý thuyết:",
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = Color(0xFF2E7D32)
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            question.detailedCorrectAnswers.forEach { detail ->
                                                RenderAnswerOption(answer = detail)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 3. BOTTOM BAR
            AnimatedVisibility(
                visible = isToolbarVisible.value,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                val hasExercise = allQuizQuestions.containsKey(lessonName) && allQuizQuestions[lessonName]?.isNotEmpty() == true
                ReviewBottomBar(
                    onStartQuiz = if (hasExercise && onStartQuiz != null) onStartQuiz else null,
                    startQuizLabel = "Bài tập",
                    startQuizIcon = Icons.Default.PlayArrow,
                    onHomePage = onHomePage,
                    onBack = onBack,
                    primaryColor = primaryColor
                )
            }
        }
    }
}


// Các hàm phụ và hoàn toàn không liên quan đến việc hiển thị màn hình và điều hướng
@Composable
fun VideoPlayerFromUrl(videoUrl: String, modifier: Modifier = Modifier) {
    PlatformVideoPlayer(videoUrl = videoUrl, modifier = modifier)
}
// Hàm không phân biệt chữ hoa, chữ thưởng
// dấu, nhiều dấu cách dùng chung đa nền tảng
fun normalizeText(input: String): String {
    val srcM = "áàảãạăắằẳẵặâấầẩẫậéèẻẽẹêếềểễệíìỉĩịóòỏõọôốồổỗộơớờởỡợúùủũụưứừửữựýỳỷỹỵđ"
    val desM = "aaaaaaaaaaaaaaaaaee@Serializable\n"+
            "data class SubmissionResponse(val status: String, val message: String)\n"+
            "\n"+
            "// MÀN HÌNH CHI TIẾT BÀI LÀM ĐÃ LƯU THEO TỪNG BÀI LÀM\n"+
            "@Composable\n"+
            "fun ResultDetailScreen(\n"+
            "    resultId: Int,\n"+
            "    viewModel: ResultViewModel = viewModel(),\n"+
            "    onHomePage: () -> Unit,\n"+
            "    onBack: () -> Unit,\n"+
            "    onBackTest: (String) -> Unit\n"+
            ") {\n"+
            "    // Lấy khoảng đệm theo chiều cao thành trạng thái và thanh điều khiển\n"+
            "    val bottomPadding = getNavigationBarHeight()\n"+
            "    val topPadding = getBannerAdHeight()\n"+
            "    // Lấy dữ liệu kết quả từ ViewModel\n"+
            "    val result = viewModel.getResultById(resultId)\n"+
            "    val questionResults =\n"+
            "        result?.let { viewModel.getQuestionResultsForResult(it.id) } ?: emptyList()\n"+
            "    // Biến trạng thái để kiểm soát hiển thị tiêu đề và nút\n"+
            "    val isToolbarVisible = remember { mutableStateOf(true) }\n"+
            "    val listState = rememberLazyListState()\n"+
            "    val coroutineScope = rememberCoroutineScope()\n"+
            "\n"+
            "    // Sử dụng nestedScroll để phát hiện khi người dùng cuộn\n"+
            "    val nestedScrollConnection = remember {\n"+
            "        object : NestedScrollConnection {\n"+
            "            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {\n"+
            "                if (available.y < 0) {\n"+
            "                    isToolbarVisible.value = false // Cuộn xuống\n"+
            "                } else if (available.y > 0) {\n"+
            "                    isToolbarVisible.value = true // Cuộn lên\n"+
            "                }\n"+
            "                return Offset.Zero\n"+
            "            }\n"+
            "        }\n"+
            "    }\n"+
            "\n"+
            "    Column(\n"+
            "        modifier = Modifier\n"+
            "            .fillMaxSize()\n"+
            "            .padding(\n"+
            "                top = topPadding,\n"+
            "                bottom = bottomPadding)\n"+
            "            .nestedScroll(nestedScrollConnection), // Theo dõi sự kiện cuộn\n"+
            "        verticalArrangement = Arrangement.Center,\n"+
            "        horizontalAlignment = Alignment.CenterHorizontally\n"+
            "    ) {\n"+
            "        // Hiển thị tiêu đề và điểm số nếu isToolbarVisible là true\n"+
            "        if (isToolbarVisible.value) {\n"+
            "            Row(\n"+
            "                modifier = Modifier\n"+
            "                    .fillMaxWidth()\n"+
            "                    .background(Color.LightGray.copy(alpha = 0.5f))\n"+
            "                    .padding(vertical = 4.dp),\n"+
            "                verticalAlignment = Alignment.CenterVertically,\n"+
            "                horizontalArrangement = Arrangement.SpaceBetween\n"+
            "            ) {\n"+
            "                Text(\n"+
            "                    text = buildAnnotatedString {\n"+
            "                        withStyle(style = SpanStyle(color = Color.Black)) {\n"+
            "                            append(\"\${result?.quizName}\") // Phần quizName có màu đen\n"+
            "                        }\n"+
            "                        withStyle(style = SpanStyle(color = Color.Blue)) {\n"+
            "                            append(\" (đúng: \${result?.score} / \${result?.totalQuestions})\") // Phần kết quả có màu xanh/đỏ\n"+
            "                        }\n"+
            "                    },\n"+
            "                    style = MaterialTheme\n"+
            "                        .typography\n"+
            "                        .headlineSmall\n"+
            "                        .copy(fontWeight = FontWeight.Bold),\n"+
            "                    modifier = Modifier\n"+
            "                        .weight(1f)\n"+
            "                        .padding(start = 8.dp, end = 4.dp)\n"+
            "                )\n"+
            "\n"+
            "                IconButton(\n"+
            "                    onClick = {\n"+
            "                        coroutineScope.launch {\n"+
            "                            listState.animateScrollToItem(0)\n"+
            "                        }\n"+
            "                    },\n"+
            "                    modifier = Modifier.padding(end = 4.dp)\n"+
            "                ) {\n"+
            "                    Column(horizontalAlignment = Alignment.CenterHorizontally) {\n"+
            "                        Text(text = \"Top\", fontSize = 10.sp, fontWeight = FontWeight.Light)\n"+
            "                        Icon(\n"+
            "                            imageVector = Icons.Default.KeyboardArrowUp,\n"+
            "                            contentDescription = \"Lên đầu trang\",\n"+
            "                            tint = Color.Black\n"+
            "                        )\n"+
            "                    }\n"+
            "                }\n"+
            "            }\n"+
            "        }\n"+
            "\n"+
            "        // Hiển thị lịch sử câu hỏi\n"+
            "        LazyColumn(state = listState) {\n"+
            "            if (questionResults.isNotEmpty()) {\n"+
            "                item {\n"+
            "                    QuestionGridButtons(\n"+
            "                        questionResults = questionResults,\n"+
            "                        onQuestionClick = { index ->\n"+
            "                            coroutineScope.launch {\n"+
            "                                listState.animateScrollToItem(index + 1)\n"+
            "                            }\n"+
            "                        }\n"+
            "                    )\n"+
            "                }\n"+
            "            }\n"+
            "            items(questionResults) { result ->\n"+
            "                Column(modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 8.dp)) {\n"+
            "                    val currentQuestionIndex = questionResults.indexOf(result)\n"+
            "                    // Hiển thị câu hỏi\n"+
            "                    Text(\n"+
            "                        text = \"Câu \${currentQuestionIndex + 1}\",\n"+
            "                        color = Color(0xFF0D47A1),\n"+
            "                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)\n"+
            "                    )\n"+
            "                    val questionBackground = Color(0xFFE8F1F8) // Xanh rất nhạt\n"+
            "                    val questionTextColor = Color(0xFF172B3A)   // Xanh đen\n"+
            "                    val questionErrorColor = Color(0xFF8A4B00)  // Cam nâu đậm\n"+
            "\n"+
            "                    when (val question = result.mainQuestion) {\n"+
            "                        is QuestionContent.AudioUrl -> {}\n"+
            "                        is QuestionContent.Text -> {\n"+
            "\n"+
            "                            when {\n"+
            "                                // Văn bản thường\n"+
            "                                question.text.startsWith(\"TEXTXT\") -> {\n"+
            "\n"+
            "                                    val text = question.text.removePrefix(\"TEXTXT\")\n"+
            "\n"+
            "                                    Text(\n"+
            "                                        text = text,\n"+
            "                                        color = questionTextColor,\n"+
            "                                        textAlign = TextAlign.Justify,\n"+
            "                                        modifier = Modifier\n"+
            "                                            .background(questionBackground),\n"+
            "                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                            fontWeight = if (result.isCorrect)\n"+
            "                                                FontWeight.Normal\n"+
            "                                            else\n"+
            "                                                FontWeight.Bold\n"+
            "                                        )\n"+
            "                                    )\n"+
            "                                }\n"+
            "                                // Text Resource\n"+
            "                                question.text.startsWith(\"RESTEX\") -> {\n"+
            "                                    val textId = question.text.removePrefix(\"RESTEX\")\n"+
            "                                    val stringRes = Res.allStringResources[textId]\n"+
            "                                    if (stringRes != null) {\n"+
            "                                        Text(\n"+
            "                                            text = org.jetbrains.compose.resources.stringResource(stringRes),\n"+
            "                                            color = questionTextColor,\n"+
            "                                            modifier = Modifier\n"+
            "                                                .background(questionBackground),\n"+
            "                                            style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                fontWeight = if (result.isCorrect)\n"+
            "                                                    FontWeight.Normal\n"+
            "                                                else\n"+
            "                                                    FontWeight.Bold\n"+
            "                                            )\n"+
            "                                        )\n"+
            "                                    }\n"+
            "                                }\n"+
            "\n"+
            "                                // ==============================\n"+
            "                                // Image Resource\n"+
            "                                // ==============================\n"+
            "                                question.text.startsWith(\"RESIMA\") -> {\n"+
            "                                    val imageKey = question.text.removePrefix(\"RESIMA\")\n"+
            "                                    val drawableRes = Res.allDrawableResources[imageKey]\n"+
            "                                    if (drawableRes != null) {\n"+
            "                                        Image(\n"+
            "                                            painter = painterResource(drawableRes),\n"+
            "                                            contentDescription = null,\n"+
            "                                            modifier = Modifier.fillMaxWidth(),\n"+
            "                                            contentScale = ContentScale.FillWidth\n"+
            "                                        )\n"+
            "                                    }\n"+
            "                                }\n"+
            "\n"+
            "                                // ==============================\n"+
            "                                // Text URL\n"+
            "                                // ==============================\n"+
            "                                question.text.startsWith(\"URLTEX\") -> {\n"+
            "\n"+
            "                                    val textUrl = question.text\n"+
            "                                        .removePrefix(\"URLTEX\")\n"+
            "\n"+
            "                                    var textContent by remember {\n"+
            "                                        mutableStateOf(\"Đang tải...\")\n"+
            "                                    }\n"+
            "\n"+
            "                                    var isError by remember {\n"+
            "                                        mutableStateOf(false)\n"+
            "                                    }\n"+
            "\n"+
            "                                    LaunchedEffect(textUrl) {\n"+
            "\n"+
            "                                        try {\n"+
            "                                            textContent = fetchTextFromUrl(textUrl)\n"+
            "                                            isError = false\n"+
            "\n"+
            "                                        } catch (e: Exception) {\n"+
            "\n"+
            "                                            textContent = \"Không thể tải nội dung\"\n"+
            "                                            isError = true\n"+
            "                                        }\n"+
            "                                    }\n"+
            "\n"+
            "                                    if (!isError) {\n"+
            "\n"+
            "                                        Text(\n"+
            "                                            text = textContent,\n"+
            "                                            color = questionTextColor,\n"+
            "                                            textAlign = TextAlign.Justify,\n"+
            "                                            modifier = Modifier\n"+
            "                                                .background(questionBackground),\n"+
            "                                            style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                fontWeight = if (result.isCorrect)\n"+
            "                                                    FontWeight.Normal\n"+
            "                                                else\n"+
            "                                                    FontWeight.Bold\n"+
            "                                            )\n"+
            "                                        )\n"+
            "\n"+
            "                                    } else {\n"+
            "\n"+
            "                                        Text(\n"+
            "                                            text = \"Lỗi khi tải nội dung từ URL, kiểm tra kết nối mạng!\",\n"+
            "                                            color = questionErrorColor,\n"+
            "                                            style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                fontWeight = if (result.isCorrect)\n"+
            "                                                    FontWeight.Normal\n"+
            "                                                else\n"+
            "                                                    FontWeight.Bold\n"+
            "                                            ),\n"+
            "                                            textAlign = TextAlign.Center\n"+
            "                                        )\n"+
            "                                    }\n"+
            "                                }\n"+
            "\n"+
            "                                // ==============================\n"+
            "                                // Image URL\n"+
            "                                // ==============================\n"+
            "                                question.text.startsWith(\"URLIMA\") -> {\n"+
            "\n"+
            "                                    val imageUrl = question.text\n"+
            "                                        .removePrefix(\"URLIMA\")\n"+
            "\n"+
            "                                    ImageFromUrl(\n"+
            "                                        imageUrl = imageUrl,\n"+
            "                                        contentDescription = \"Hình ảnh từ URL\",\n"+
            "                                        modifier = Modifier.fillMaxWidth()\n"+
            "                                    )\n"+
            "                                }\n"+
            "\n"+
            "                                // ==============================\n"+
            "                                // Clip / Video URL\n"+
            "                                // ==============================\n"+
            "                                question.text.startsWith(\"URLCLI\") -> {\n"+
            "\n"+
            "                                    val clipUrl = question.text\n"+
            "                                        .removePrefix(\"URLCLI\")\n"+
            "\n"+
            "                                    VideoPlayerFromUrl(\n"+
            "                                        videoUrl = clipUrl,\n"+
            "                                        modifier = Modifier.fillMaxWidth()\n"+
            "                                    )\n"+
            "                                }\n"+
            "                                // ==============================\n"+
            "                                // AUDIO / AUDIO URL\n"+
            "                                // ==============================\n"+
            "                                question.text.startsWith(\"URLAUD\") -> {\n"+
            "\n"+
            "                                    val audioUrl = question.text\n"+
            "                                        .removePrefix(\"URLAUD\")\n"+
            "\n"+
            "                                    AudioPlayerFromUrl(\n"+
            "                                        audioUrl = audioUrl, // hoặc it.audioUrl tùy tên biến trong khối when của bạn\n"+
            "                                        modifier = Modifier.fillMaxWidth()\n"+
            "                                    )\n"+
            "                                }\n"+
            "\n"+
            "                                // ==============================\n"+
            "                                // Dữ liệu không xác định\n"+
            "                                // ==============================\n"+
            "                                else -> {\n"+
            "\n"+
            "                                    Text(\n"+
            "                                        text = question.text,\n"+
            "                                        textAlign = TextAlign.Justify,\n"+
            "                                        modifier = Modifier\n"+
            "                                            .background(Color.LightGray),\n"+
            "                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                            fontWeight = if (result.isCorrect)\n"+
            "                                                FontWeight.Normal\n"+
            "                                            else\n"+
            "                                                FontWeight.Bold\n"+
            "                                        )\n"+
            "                                    )\n"+
            "                                }\n"+
            "                            }\n"+
            "                        }\n"+
            "                        else -> {}\n"+
            "                    }\n"+
            "                    // Hiển thi phần câu hỏi thêm extraQuestions\n"+
            "                    result.extraQuestions.forEachIndexed { extraTextIndex, extraText ->\n"+
            "                        Row(\n"+
            "                            modifier = Modifier\n"+
            "                                .fillMaxWidth()\n"+
            "                                .padding(vertical = 2.dp),\n"+
            "                            verticalAlignment = Alignment.CenterVertically\n"+
            "                        ) {\n"+
            "                            /*Text(\n"+
            "                                text = \"\${'A' + answerIndex}: \",\n"+
            "                                style = MaterialTheme.typography.bodyLarge,\n"+
            "                                modifier = Modifier.padding(end = 4.dp)\n"+
            "                            )*/\n"+
            "                            when (extraText) {\n"+
            "\n"+
            "                                is QuestionContent.Text -> {\n"+
            "\n"+
            "                                    when {\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 1. TEXT THƯỜNG\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"TEXTXT\") -> {\n"+
            "\n"+
            "                                            val text = extraText.text.removePrefix(\"TEXTXT\")\n"+
            "\n"+
            "                                            Text(\n"+
            "                                                text = text,\n"+
            "                                                color = questionTextColor,\n"+
            "                                                textAlign = TextAlign.Justify,\n"+
            "                                                modifier = Modifier\n"+
            "                                                    .background(questionBackground),\n"+
            "                                                style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                    fontWeight = if (result.isCorrect)\n"+
            "                                                        FontWeight.Normal\n"+
            "                                                    else\n"+
            "                                                        FontWeight.Bold\n"+
            "                                                )\n"+
            "                                            )\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 2. TEXT RESOURCE\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"RESTEX\") -> {\n"+
            "                                            val textId = extraText.text.removePrefix(\"RESTEX\")\n"+
            "                                            val stringRes = Res.allStringResources[textId]\n"+
            "                                            if (stringRes != null) {\n"+
            "                                                Text(\n"+
            "                                                    text = org.jetbrains.compose.resources.stringResource(stringRes),\n"+
            "                                                    color = questionTextColor,\n"+
            "                                                    modifier = Modifier\n"+
            "                                                        .background(questionBackground),\n"+
            "                                                    style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                        fontWeight = if (result.isCorrect)\n"+
            "                                                            FontWeight.Normal\n"+
            "                                                        else\n"+
            "                                                            FontWeight.Bold\n"+
            "                                                    )\n"+
            "                                                )\n"+
            "                                            }\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 3. IMAGE RESOURCE\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"RESIMA\") -> {\n"+
            "                                            val imageKey = extraText.text.removePrefix(\"RESIMA\")\n"+
            "                                            val drawableRes = Res.allDrawableResources[imageKey]\n"+
            "                                            if (drawableRes != null) {\n"+
            "                                                Image(\n"+
            "                                                    painter = painterResource(drawableRes),\n"+
            "                                                    contentDescription = null,\n"+
            "                                                    modifier = Modifier.fillMaxWidth(),\n"+
            "                                                    contentScale = ContentScale.FillWidth\n"+
            "                                                )\n"+
            "                                            }\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 4. TEXT URL\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"URLTEX\") -> {\n"+
            "\n"+
            "                                            val textUrl = extraText.text\n"+
            "                                                .removePrefix(\"URLTEX\")\n"+
            "\n"+
            "                                            var textContent by remember {\n"+
            "                                                mutableStateOf(\"Đang tải...\")\n"+
            "                                            }\n"+
            "\n"+
            "                                            var isError by remember {\n"+
            "                                                mutableStateOf(false)\n"+
            "                                            }\n"+
            "\n"+
            "                                            LaunchedEffect(textUrl) {\n"+
            "\n"+
            "                                                try {\n"+
            "                                                    textContent = fetchTextFromUrl(textUrl)\n"+
            "                                                    isError = false\n"+
            "\n"+
            "                                                } catch (e: Exception) {\n"+
            "\n"+
            "                                                    textContent = \"Không thể tải nội dung\"\n"+
            "                                                    isError = true\n"+
            "                                                }\n"+
            "                                            }\n"+
            "\n"+
            "                                            if (!isError) {\n"+
            "\n"+
            "                                                Text(\n"+
            "                                                    text = textContent,\n"+
            "                                                    color = questionTextColor,\n"+
            "                                                    textAlign = TextAlign.Justify,\n"+
            "                                                    modifier = Modifier\n"+
            "                                                        .background(questionBackground),\n"+
            "                                                    style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                        fontWeight = if (result.isCorrect)\n"+
            "                                                            FontWeight.Normal\n"+
            "                                                        else\n"+
            "                                                            FontWeight.Bold\n"+
            "                                                    )\n"+
            "                                                )\n"+
            "\n"+
            "                                            } else {\n"+
            "\n"+
            "                                                Text(\n"+
            "                                                    text = \"Lỗi khi tải nội dung từ URL, kiểm tra kết nối mạng!\",\n"+
            "                                                    color = questionErrorColor,\n"+
            "                                                    style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                        fontWeight = if (result.isCorrect)\n"+
            "                                                            FontWeight.Normal\n"+
            "                                                        else\n"+
            "                                                            FontWeight.Bold\n"+
            "                                                    ),\n"+
            "                                                    textAlign = TextAlign.Center\n"+
            "                                                )\n"+
            "                                            }\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 5. IMAGE URL\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"URLIMA\") -> {\n"+
            "\n"+
            "                                            val imageUrl = extraText.text\n"+
            "                                                .removePrefix(\"URLIMA\")\n"+
            "\n"+
            "                                            ImageFromUrl(\n"+
            "                                                imageUrl = imageUrl,\n"+
            "                                                contentDescription = \"Hình ảnh từ URL\",\n"+
            "                                                modifier = Modifier.fillMaxWidth()\n"+
            "                                            )\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 6. VIDEO / CLIP URL\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"URLCLI\") -> {\n"+
            "\n"+
            "                                            val clipUrl = extraText.text\n"+
            "                                                .removePrefix(\"URLCLI\")\n"+
            "\n"+
            "                                            VideoPlayerFromUrl(\n"+
            "                                                videoUrl = clipUrl,\n"+
            "                                                modifier = Modifier.fillMaxWidth()\n"+
            "                                            )\n"+
            "                                        }\n"+
            "                                        // ==============================\n"+
            "                                        // 7. AUDIO / AUDIO URL\n"+
            "                                        // ==============================\n"+
            "                                        extraText.text.startsWith(\"URLAUD\") -> {\n"+
            "\n"+
            "                                            val audioUrl = extraText.text\n"+
            "                                                .removePrefix(\"URLAUD\")\n"+
            "\n"+
            "                                            AudioPlayerFromUrl(\n"+
            "                                                audioUrl = audioUrl, // hoặc it.audioUrl tùy tên biến trong khối when của bạn\n"+
            "                                                modifier = Modifier.fillMaxWidth()\n"+
            "                                            )\n"+
            "                                        }\n"+
            "\n"+
            "                                        // ==============================\n"+
            "                                        // 7. DỮ LIỆU KHÔNG CÓ TIỀN TỐ\n"+
            "                                        // ==============================\n"+
            "                                        else -> {\n"+
            "\n"+
            "                                            Text(\n"+
            "                                                text = extraText.text,\n"+
            "                                                textAlign = TextAlign.Justify,\n"+
            "                                                modifier = Modifier\n"+
            "                                                    .background(Color.LightGray),\n"+
            "                                                style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                    fontWeight = if (result.isCorrect)\n"+
            "                                                        FontWeight.Normal\n"+
            "                                                    else\n"+
            "                                                        FontWeight.Bold\n"+
            "                                                )\n"+
            "                                            )\n"+
            "                                        }\n"+
            "                                    }\n"+
            "                                }\n"+
            "                                else -> {}\n"+
            "                            }\n"+
            "                        }\n"+
            "                    }\n"+
            "\n"+
            "                    // Hiển thị danh sách đáp án trắc nghiệm\n"+
            "                    if (result.answers.isNotEmpty()) {\n"+
            "                        val selectedAnswer = result.selectedAnswer\n"+
            "                        val correctAnswer = result.correctAnswer\n"+
            "\n"+
            "                        result.answers.forEach { answer ->\n"+
            "\n"+
            "                            val isCorrectAnswer = answer == correctAnswer\n"+
            "                            val isSelected = answer == selectedAnswer\n"+
            "\n"+
            "                            // 4 trạng thái:\n"+
            "                            // 1. Đúng + đã chọn\n"+
            "                            // 2. Sai + đã chọn\n"+
            "                            // 3. Đúng nhưng không chọn\n"+
            "                            // 4. Không đúng + không chọn\n"+
            "\n"+
            "                            val backgroundColor = when {\n"+
            "                                // 1. Người dùng chọn đúng\n"+
            "                                isSelected && isCorrectAnswer ->\n"+
            "                                    Color(0xFF1565C0) // Xanh dương đậm\n"+
            "\n"+
            "                                // 2. Người dùng chọn sai\n"+
            "                                isSelected && !isCorrectAnswer ->\n"+
            "                                    Color(0xFFA04B00) // Cam/nâu đậm\n"+
            "\n"+
            "                                // 3. Đáp án đúng nhưng người dùng không chọn\n"+
            "                                !isSelected && isCorrectAnswer ->\n"+
            "                                    Color(0xFFD6E8FF) // Xanh dương rất nhạt\n"+
            "\n"+
            "                                // 4. Không đúng và cũng không chọn\n"+
            "                                else ->\n"+
            "                                    Color(0xFFF2F2F2) // Xám rất nhạt\n"+
            "                            }\n"+
            "\n"+
            "                            val textColor = when {\n"+
            "                                // Nền đậm → chữ trắng\n"+
            "                                isSelected && isCorrectAnswer ->\n"+
            "                                    Color.White\n"+
            "\n"+
            "                                isSelected && !isCorrectAnswer ->\n"+
            "                                    Color.White\n"+
            "\n"+
            "                                // Nền sáng → chữ tối\n"+
            "                                !isSelected && isCorrectAnswer ->\n"+
            "                                    Color(0xFF0D47A1)\n"+
            "\n"+
            "                                else ->\n"+
            "                                    Color(0xFF333333)\n"+
            "                            }\n"+
            "\n"+
            "                            val statusIcon = when {\n"+
            "                                // Đúng + đã chọn\n"+
            "                                isSelected && isCorrectAnswer -> \"✓\"\n"+
            "\n"+
            "                                // Sai + đã chọn\n"+
            "                                isSelected && !isCorrectAnswer -> \"✕\"\n"+
            "\n"+
            "                                // Đúng nhưng không chọn\n"+
            "                                !isSelected && isCorrectAnswer -> \"✓\"\n"+
            "\n"+
            "                                // Không đúng + không chọn\n"+
            "                                else -> \"—\"\n"+
            "                            }\n"+
            "\n"+
            "                            Row(\n"+
            "                                modifier = Modifier\n"+
            "                                    .fillMaxWidth()\n"+
            "                                    .padding(vertical = 2.dp)\n"+
            "                                    .background(backgroundColor)\n"+
            "                                    .padding(horizontal = 8.dp, vertical = 8.dp),\n"+
            "                                verticalAlignment = Alignment.CenterVertically\n"+
            "                            ) {\n"+
            "\n"+
            "                                // Biểu tượng trạng thái\n"+
            "                                Text(\n"+
            "                                    text = statusIcon,\n"+
            "                                    color = textColor,\n"+
            "                                    fontWeight = FontWeight.Bold,\n"+
            "                                    modifier = Modifier.padding(end = 8.dp)\n"+
            "                                )\n"+
            "\n"+
            "                                when (answer) {\n"+
            "\n"+
            "                                    is AnswerOption.Text -> {\n"+
            "                                        when {\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 1. TEXT THƯỜNG\n"+
            "                                            // ==============================\n"+
            "                                            answer.text.startsWith(\"TEXTXT\") -> {\n"+
            "\n"+
            "                                                val text = answer.text.removePrefix(\"TEXTXT\")\n"+
            "\n"+
            "                                                Text(\n"+
            "                                                    text = text,\n"+
            "                                                    color = textColor,\n"+
            "                                                    textAlign = TextAlign.Justify,\n"+
            "                                                    modifier = Modifier\n"+
            "                                                        .background(backgroundColor),\n"+
            "                                                    style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                        fontWeight = if (result.isCorrect)\n"+
            "                                                            FontWeight.Normal\n"+
            "                                                        else\n"+
            "                                                            FontWeight.Bold\n"+
            "                                                    )\n"+
            "                                                )\n"+
            "                                            }\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 2. TEXT RESOURCE\n"+
            "                                            // ==============================\n"+
            "                                            answer.text.startsWith(\"RESTEX\") -> {\n"+
            "                                                val textId = answer.text.removePrefix(\"RESTEX\")\n"+
            "                                                val stringRes = Res.allStringResources[textId]\n"+
            "                                                if (stringRes != null) {\n"+
            "                                                    Text(\n"+
            "                                                        text = org.jetbrains.compose.resources.stringResource(stringRes),\n"+
            "                                                        color = textColor,\n"+
            "                                                        modifier = Modifier\n"+
            "                                                            .background(backgroundColor),\n"+
            "                                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                            fontWeight = if (result.isCorrect)\n"+
            "                                                                FontWeight.Normal\n"+
            "                                                            else\n"+
            "                                                                FontWeight.Bold\n"+
            "                                                        )\n"+
            "                                                    )\n"+
            "                                                }\n"+
            "                                            }\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 3. IMAGE RESOURCE\n"+
            "                                            // ==============================\n"+
            "                                            answer.text.startsWith(\"RESIMA\") -> {\n"+
            "                                                val imageKey = answer.text.removePrefix(\"RESIMA\")\n"+
            "                                                val drawableRes = Res.allDrawableResources[imageKey]\n"+
            "                                                if (drawableRes != null) {\n"+
            "                                                    Image(\n"+
            "                                                        painter = painterResource(drawableRes),\n"+
            "                                                        contentDescription = null,\n"+
            "                                                        modifier = Modifier\n"+
            "                                                            .background(backgroundColor)\n"+
            "                                                            .fillMaxWidth(),\n"+
            "                                                        contentScale = ContentScale.FillWidth\n"+
            "                                                    )\n"+
            "                                                }\n"+
            "                                            }\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 4. TEXT URL\n"+
            "                                            // ==============================\n"+
            "                                            answer.text.startsWith(\"URLTEX\") -> {\n"+
            "\n"+
            "                                                val textUrl = answer.text\n"+
            "                                                    .removePrefix(\"URLTEX\")\n"+
            "\n"+
            "                                                var textContent by remember {\n"+
            "                                                    mutableStateOf(\"Đang tải...\")\n"+
            "                                                }\n"+
            "\n"+
            "                                                var isError by remember {\n"+
            "                                                    mutableStateOf(false)\n"+
            "                                                }\n"+
            "\n"+
            "                                                LaunchedEffect(textUrl) {\n"+
            "\n"+
            "                                                    try {\n"+
            "                                                        textContent = fetchTextFromUrl(textUrl)\n"+
            "                                                        isError = false\n"+
            "\n"+
            "                                                    } catch (e: Exception) {\n"+
            "\n"+
            "                                                        textContent = \"Không thể tải nội dung\"\n"+
            "                                                        isError = true\n"+
            "                                                    }\n"+
            "                                                }\n"+
            "\n"+
            "                                                if (!isError) {\n"+
            "\n"+
            "                                                    Text(\n"+
            "                                                        text = textContent,\n"+
            "                                                        color = textColor,\n"+
            "                                                        textAlign = TextAlign.Justify,\n"+
            "                                                        modifier = Modifier\n"+
            "                                                            .background(backgroundColor),\n"+
            "                                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                            fontWeight = if (result.isCorrect)\n"+
            "                                                                FontWeight.Normal\n"+
            "                                                            else\n"+
            "                                                                FontWeight.Bold\n"+
            "                                                        )\n"+
            "                                                    )\n"+
            "\n"+
            "                                                } else {\n"+
            "\n"+
            "                                                    Text(\n"+
            "                                                        text = \"Lỗi khi tải nội dung từ URL, kiểm tra kết nối mạng!\",\n"+
            "                                                        color = questionErrorColor,\n"+
            "                                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                            fontWeight = if (result.isCorrect)\n"+
            "                                                                FontWeight.Normal\n"+
            "                                                            else\n"+
            "                                                                FontWeight.Bold\n"+
            "                                                        ),\n"+
            "                                                        textAlign = TextAlign.Center\n"+
            "                                                    )\n"+
            "                                                }\n"+
            "                                            }\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 5. IMAGE URL\n"+
            "                                            // ==============================\n"+
            "                                            answer.text.startsWith(\"URLIMA\") -> {\n"+
            "\n"+
            "                                                val imageUrl = answer.text\n"+
            "                                                    .removePrefix(\"URLIMA\")\n"+
            "\n"+
            "                                                ImageFromUrl(\n"+
            "                                                    imageUrl = imageUrl,\n"+
            "                                                    contentDescription = \"Hình ảnh từ URL\",\n"+
            "                                                    modifier = Modifier\n"+
            "                                                        .background(backgroundColor)\n"+
            "                                                        .fillMaxWidth()\n"+
            "                                                )\n"+
            "                                            }\n"+
            "\n"+
            "                                            // ==============================\n"+
            "                                            // 7. DỮ LIỆU KHÔNG CÓ TIỀN TỐ\n"+
            "                                            // ==============================\n"+
            "                                            else -> {\n"+
            "\n"+
            "                                                Text(\n"+
            "                                                    text = answer.text,\n"+
            "                                                    textAlign = TextAlign.Justify,\n"+
            "                                                    modifier = Modifier\n"+
            "                                                        .background(Color.LightGray),\n"+
            "                                                    style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                        fontWeight = if (result.isCorrect)\n"+
            "                                                            FontWeight.Normal\n"+
            "                                                        else\n"+
            "                                                            FontWeight.Bold\n"+
            "                                                    )\n"+
            "                                                )\n"+
            "                                            }\n"+
            "                                        }\n"+
            "                                    }\n"+
            "                                    else -> {\n"+
            "                                        // viết như vậy cho gọn\n"+
            "                                        Text(\n"+
            "                                            text = \"Logic đã bị lỗi, báo cáo Zalo 0972712415 để khắc phục nhé\",\n"+
            "                                            style = MaterialTheme.typography.bodyMedium,\n"+
            "                                            color = Color.Gray\n"+
            "                                        )\n"+
            "                                    }\n"+
            "                                }\n"+
            "                            }\n"+
            "                        }\n"+
            "                    } else if (result.correctTextAnswers.isNotEmpty()) {\n"+
            "\n"+
            "                        // hiện đáp án và tính đúng sai của câu tự luận\n"+
            "                        val userInput = result.userInputText\n"+
            "                        val isCorrect = result.isCorrect\n"+
            "                        if (isCorrect) {\n"+
            "                            // ==========================================\n"+
            "                            // TRƯỜNG HỢP ĐÚNG: Chỉ hiện đáp án của người dùng\n"+
            "                            // ==========================================\n"+
            "                            Surface(\n"+
            "                                color = Color(0xFF1565C0), // Xanh dương đậm\n"+
            "                                shape = RoundedCornerShape(8.dp),\n"+
            "                                modifier = Modifier\n"+
            "                                    .fillMaxWidth()\n"+
            "                                    .padding(vertical = 4.dp)\n"+
            "                            ) {\n"+
            "                                Row(\n"+
            "                                    modifier = Modifier\n"+
            "                                        .fillMaxWidth()\n"+
            "                                        .padding(vertical = 2.dp)\n"+
            "                                        //.background(backgroundColor)\n"+
            "                                        .padding(horizontal = 8.dp, vertical = 8.dp),\n"+
            "                                    verticalAlignment = Alignment.CenterVertically\n"+
            "                                ) {\n"+
            "\n"+
            "                                    // Biểu tượng trạng thái\n"+
            "                                    Text(\n"+
            "                                        text = \"✓\",\n"+
            "                                        color = Color.White,\n"+
            "                                        fontWeight = FontWeight.Bold,\n"+
            "                                        modifier = Modifier.padding(end = 8.dp)\n"+
            "                                    )\n"+
            "                                    Text(\n"+
            "                                        text = \"Đáp án của bạn: \$userInput\",\n"+
            "                                        style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                            color = Color.White\n"+
            "                                        ),\n"+
            "                                        modifier = Modifier.padding(12.dp)\n"+
            "                                    )\n"+
            "                                }\n"+
            "                            }\n"+
            "                        } else {\n"+
            "                            // ==========================================\n"+
            "                            // TRƯỜNG HỢP SAI: Hiện đáp án người chơi VÀ CHỈ 1 GỢI Ý ĐÁP ÁN ĐÚNG NGẪU NHIÊN\n"+
            "                            // ==========================================\n"+
            "                            // Dùng remember(result) để khi recompose không bị đổi ngẫu nhiên liên tục\n"+
            "                            val randomCorrect = remember(result) { // nếu ưu tiên lấy đáp án đầu tiên thì đổi thành firstCorrect\n"+
            "                                result.correctTextAnswers.randomOrNull() // nếu ưu tiên lấy đáp án đầu tiên thì lấy firstOrNull()\n"+
            "                            }\n"+
            "\n"+
            "                            if (randomCorrect != null) {\n"+
            "                                val backgroundColor = Color(0xFFA04B00) // Nâu xám\n"+
            "\n"+
            "                                Surface(\n"+
            "                                    color = backgroundColor,\n"+
            "                                    shape = RoundedCornerShape(8.dp),\n"+
            "                                    modifier = Modifier\n"+
            "                                        .fillMaxWidth()\n"+
            "                                        .padding(vertical = 4.dp)\n"+
            "                                ) {\n"+
            "                                    Row(\n"+
            "                                        modifier = Modifier\n"+
            "                                            .fillMaxWidth()\n"+
            "                                            .padding(vertical = 2.dp)\n"+
            "                                            //.background(backgroundColor)\n"+
            "                                            .padding(horizontal = 8.dp, vertical = 8.dp),\n"+
            "                                        verticalAlignment = Alignment.CenterVertically\n"+
            "                                    ) {\n"+
            "\n"+
            "                                        // Biểu tượng trạng thái\n"+
            "                                        Text(\n"+
            "                                            text = \"✕\",\n"+
            "                                            color = Color.White,\n"+
            "                                            fontWeight = FontWeight.Bold,\n"+
            "                                            modifier = Modifier.padding(end = 8.dp)\n"+
            "                                        )\n"+
            "                                        when (randomCorrect) {\n"+
            "                                            is AnswerOption.Text -> {\n"+
            "                                                when {\n"+
            "                                                    // 1. TEXT THƯỜNG (có tiền tố TEXTXT)\n"+
            "                                                    randomCorrect.text.startsWith(\"TEXTXT\") -> {\n"+
            "                                                        val text =\n"+
            "                                                            randomCorrect.text.removePrefix(\"TEXTXT\")\n"+
            "                                                        Text(\n"+
            "                                                            text = \"Bạn điền: '\$userInput' (Gợi ý đáp án đúng: \${text})\",\n"+
            "                                                            style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                                color = Color.White\n"+
            "                                                            ),\n"+
            "                                                            textAlign = TextAlign.Justify,\n"+
            "                                                            modifier = Modifier.padding(12.dp)\n"+
            "                                                        )\n"+
            "                                                    }\n"+
            "\n"+
            "                                                    // 2. TEXT RESOURCE (có tiền tố RESTEX)\n"+
            "                                                    randomCorrect.text.startsWith(\"RESTEX\") -> {\n"+
            "                                                        val textId = randomCorrect.text.removePrefix(\"RESTEX\")\n"+
            "                                                        val stringRes = Res.allStringResources[textId]\n"+
            "                                                        if (stringRes != null) {\n"+
            "                                                            Text(\n"+
            "                                                                text = \"Bạn điền: '\$userInput' (Gợi ý đáp án đúng: \${\n                                                                    org.jetbrains.compose.resources.stringResource(stringRes)\n                                                                })\",\n"+
            "                                                                style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                                    color = Color.White\n"+
            "                                                                ),\n"+
            "                                                                textAlign = TextAlign.Justify,\n"+
            "                                                                modifier = Modifier.padding(12.dp)\n"+
            "                                                            )\n"+
            "                                                        }\n"+
            "                                                    }\n"+
            "\n"+
            "                                                    // 3. TEXT URL (có tiền tố URLTEX)\n"+
            "                                                    randomCorrect.text.startsWith(\"URLTEX\") -> {\n"+
            "                                                        val textUrl =\n"+
            "                                                            randomCorrect.text.removePrefix(\"URLTEX\")\n"+
            "                                                        var textContent by remember(textUrl) {\n"+
            "                                                            mutableStateOf(\n"+
            "                                                                \"Đang tải...\"\n"+
            "                                                            )\n"+
            "                                                        }\n"+
            "                                                        var isError by remember(textUrl) {\n"+
            "                                                            mutableStateOf(\n"+
            "                                                                false\n"+
            "                                                            )\n"+
            "                                                        }\n"+
            "\n"+
            "                                                        LaunchedEffect(textUrl) {\n"+
            "                                                            try {\n"+
            "                                                                textContent =\n"+
            "                                                                    fetchTextFromUrl(textUrl)\n"+
            "                                                                isError = false\n"+
            "                                                            } catch (e: Exception) {\n"+
            "                                                                textContent =\n"+
            "                                                                    \"Không thể tải nội dung\"\n"+
            "                                                                isError = true\n"+
            "                                                            }\n"+
            "                                                        }\n"+
            "\n"+
            "                                                        if (!isError) {\n"+
            "                                                            Text(\n"+
            "                                                                text = \"Bạn điền: '\$userInput' (Gợi ý đáp án đúng: \${textContent})\",\n"+
            "                                                                style = MaterialTheme.typography.bodyLarge.copy(\n"+
            "                                                                    color = Color.White\n"+
            "                                                                ),\n"+
            "                                                                textAlign = TextAlign.Justify,\n"+
            "                                                                modifier = Modifier.padding(12.dp)\n"+
            "                                                            )\n"+
            "                                                        } else {\n"+
            "                                                            Text(\n"+
            "                                                                text = \"Bạn điền: '\$userInput' (Lỗi tải nội dung từ URL)\",\n"+
            "                                                                color = Color.Red,\n"+
            "                                                                style = MaterialTheme.typography.bodyLarge,\n"+
            "                                                                modifier = Modifier.padding(12.dp)\n"+
            "                                                            )\n"+
            "                                                        }\n"+
            "                                                    }\n"+
            "\n"+
            "                                                    // 4. MẶC ĐỊNH KHÔNG CÓ TIỀN TỐ\n"+
            "                                                    else -> {\n"+
            "                                                        Text(\n" +
            "                                                            text = \"Bạn điền: '\$userInput' (Gợi ý đáp án đúng: \${randomCorrect.text})\",\n" +
            "                                                            style = MaterialTheme.typography.bodyLarge.copy(\n" +
            "                                                                color = Color.White\n" +
            "                                                            ),\n" +
            "                                                            modifier = Modifier.padding(12.dp)\n" +
            "                                                        )\n" +
            "                                                    }\n" +
            "                                                }\n" +
            "                                            }\n" +
            "\n" +
            "                                            else -> {\n" +
            "                                                Row(\n" +
            "                                                    modifier = Modifier\n" +
            "                                                        .fillMaxWidth()\n" +
            "                                                        .padding(vertical = 2.dp)\n" +
            "                                                        .background(backgroundColor)\n" +
            "                                                        .padding(\n" +
            "                                                            horizontal = 8.dp,\n" +
            "                                                            vertical = 8.dp\n" +
            "                                                        ),\n" +
            "                                                    verticalAlignment = Alignment.CenterVertically\n" +
            "                                                ) {\n" +
            "\n" +
            "                                                    // Biểu tượng trạng thái\n" +
            "                                                    Text(\n" +
            "                                                        text = \"✕\",\n" +
            "                                                        color = Color.White,\n" +
            "                                                        fontWeight = FontWeight.Bold,\n" +
            "                                                        modifier = Modifier.padding(end = 8.dp)\n" +
            "                                                    )\n" +
            "                                                    Text(\n" +
            "                                                        text = \"Dạng đáp án tự luận không hỗ trợ kiểu này.\",\n" +
            "                                                        style = MaterialTheme.typography.bodyMedium.copy(\n" +
            "                                                            color = Color.Red\n" +
            "                                                        ),\n" +
            "                                                        modifier = Modifier.padding(12.dp)\n" +
            "                                                    )\n" +
            "                                                }\n" +
            "                                            }\n" +
            "                                        }\n" +
            "                                    }\n" +
            "                                }\n" +
            "                            }\n" +
            "                        }\n" +
            "\n" +
            "                    }\n" +
            "\n" +
            "                    var showDetail by remember { mutableStateOf(false) }\n" +
            "                    if (result.detailedCorrectAnswers.isNotEmpty()) {\n" +
            "                        Column {\n" +
            "                            // Nút bấm hiển thị/ẩn đáp án chi tiết\n" +
            "                            TextButton(onClick = { showDetail = !showDetail }) {\n" +
            "                                Text(\n" +
            "                                    text = if (showDetail) \"Ẩn đáp án chi tiết\" else \"Đáp án chi tiết\",\n" +
            "                                    style = MaterialTheme.typography.bodyLarge\n" +
            "                                )\n" +
            "                            }\n" +
            "\n" +
            "                            // Hiển thị danh sách đáp án chi tiết nếu đang bật\n" +
            "                            if (showDetail) {\n" +
            "                                result.detailedCorrectAnswers.forEachIndexed { index, detailedCorrectAnswer ->\n" +
            "                                    Row(\n" +
            "                                        modifier = Modifier\n" +
            "                                            .fillMaxWidth()\n" +
            "                                            .padding(vertical = 4.dp),\n" +
            "                                        verticalAlignment = Alignment.Top\n" +
            "                                    ) {\n" +
            "                                        when (detailedCorrectAnswer) {\n" +
            "\n" +
            "                                            is AnswerOption.Text -> {\n" +
            "\n" +
            "                                                when {\n" +
            "\n" +
            "                                                    // 1. VĂN BẢN THƯỜNG\n" +
            "                                                    detailedCorrectAnswer.text.startsWith(\"TEXTXT\") -> {\n" +
            "                                                        val text = detailedCorrectAnswer.text.removePrefix(\"TEXTXT\")\n" +
            "\n" +
            "                                                        Text(\n" +
            "                                                            text = text,\n" +
            "                                                            style = MaterialTheme.typography.bodyLarge,\n" +
            "                                                            textAlign = TextAlign.Justify\n" +
            "                                                        )\n" +
            "                                                    }\n" +
            "\n" +
            "                                                    // 2. TEXT RESOURCE\n" +
            "                                                    detailedCorrectAnswer.text.startsWith(\"RESTEX\") -> {\n" +
            "                                                        val textId = detailedCorrectAnswer.text.removePrefix(\"RESTEX\")\n" +
            "\n" +
            "                                                        // Thao tác trung gian: Lấy StringResource từ Res.allStringResources dựa vào key (textId)\n" +
            "                                                        val stringRes = Res.allStringResources[textId]\n" +
            "\n" +
            "                                                        if (stringRes != null) {\n" +
            "                                                            Text(\n" +
            "                                                                text = org.jetbrains.compose.resources.stringResource(stringRes),\n" +
            "                                                                style = MaterialTheme.typography.bodyLarge\n" +
            "                                                            )\n" +
            "                                                        }\n" +
            "                                                    }\n" +
            "\n" +
            "                                                    // 3. IMAGE RESOURCE\n" +
            "                                                    detailedCorrectAnswer.text.startsWith(\"RESIMA\") -> {\n" +
            "                                                        val imageKey = detailedCorrectAnswer.text.removePrefix(\"RESIMA\")\n" +
            "                                                        val drawableRes = Res.allDrawableResources[imageKey]\n" +
            "                                                        if (drawableRes != null) {\n" +
            "                                                            Image(\n" +
            "                                                                painter = painterResource(drawableRes),\n" +
            "                                                                contentDescription = null,\n" +
            "                                                                modifier = Modifier\n" +
            "                                                                    .fillMaxWidth(),\n" +
            "                                                                contentScale = ContentScale.FillWidth\n" +
            "                                                            )\n" +
            "                                                        }\n" +
            "                                                    }\n" +
            "\n" +
            "                                                    // 4. TEXT URL\n" +
            "                                                    detailedCorrectAnswer.text.startsWith(\"URLTEX\") -> {\n" +
            "                                                        val textUrl = detailedCorrectAnswer.text\n" +
            "                                                            .removePrefix(\"URLTEX\")\n" +
            "\n" +
            "                                                        var textContent by remember {\n" +
            "                                                            mutableStateOf(\"Đang tải...\")\n" +
            "                                                        }\n" +
            "\n" +
            "                                                        var isError by remember {\n" +
            "                                                            mutableStateOf(false)\n" +
            "                                                        }\n" +
            "\n" +
            "                                                        LaunchedEffect(textUrl) {\n" +
            "                                                            try {\n" +
            "                                                                textContent = fetchTextFromUrl(textUrl)\n" +
            "                                                                isError = false\n" +
            "                                                            } catch (e: Exception) {\n" +
            "                                                                textContent = \"Không thể tải nội dung\"\n" +
            "                                                                isError = true\n" +
            "                                                            }\n" +
            "                                                        }\n" +
            "\n" +
            "                                                        if (!isError) {\n" +
            "                                                            Text(\n" +
            "                                                                text = textContent,\n" +
            "                                                                style = MaterialTheme.typography.bodyLarge,\n" +
            "                                                                textAlign = TextAlign.Justify,\n" +
            "                                                                modifier = Modifier\n" +
            "                                                                    .padding(horizontal = 4.dp)\n" +
            "                                                                    .fillMaxWidth()\n" +
            "                                                            )\n" +
            "                                                        } else {\n" +
            "                                                            Text(\n" +
            "                                                                text = \"Lỗi khi tải nội dung từ URL, kiểm tra kết nối mạng!\",\n" +
            "                                                                style = MaterialTheme.typography.bodyMedium,\n" +
            "                                                                textAlign = TextAlign.Center,\n" +
            "                                                                modifier = Modifier\n" +
            "                                                                    .padding(horizontal = 4.dp)\n" +
            "                                                                    .fillMaxWidth()\n" +
            "                                                            )\n" +
            "                                                        }\n" +
            "                                                    }\n" +
            "\n" +
            "                                                    // 5. IMAGE URL\n" +
            "                                                    detailedCorrectAnswer.text.startsWith(\"URLIMA\") -> {\n" +
            "                                                        val imageUrl = detailedCorrectAnswer.text\n" +
            "                                                            .removePrefix(\"URLIMA\")\n" +
            "\n" +
            "                                                        ImageFromUrl(\n" +
            "                                                            imageUrl = imageUrl,\n" +
            "                                                            contentDescription = \"Hình ảnh từ URL\",\n" +
            "                                                            modifier = Modifier.fillMaxWidth()\n" +
            "                                                        )\n" +
            "                                                    }\n" +
            "\n" +
            "                                                    // 6. KHÔNG XÁC ĐỊNH\n" +
            "                                                    else -> {\n" +
            "                                                        Text(\n" +
            "                                                            text = detailedCorrectAnswer.text,\n" +
            "                                                            style = MaterialTheme.typography.bodyLarge,\n" +
            "                                                            textAlign = TextAlign.Justify\n" +
            "                                                        )\n" +
            "                                                    }\n" +
            "                                                }\n" +
            "                                            }\n" +
            "                                            else -> {}\n" +
            "                                        }\n" +
            "                                    }\n" +
            "                                }\n" +
            "                            }\n" +
            "                        }\n" +
            "                    }\n" +
            "                }\n" +
            "            }\n" +
            "        }\n" +
            "    }\n" +
            "    // Hiển thị nút khi cuộn lên (isToolbarVisible == true)\n" +
            "    if (isToolbarVisible.value) {\n" +
            "        Box(\n" +
            "            modifier = Modifier\n" +
            "                .padding(bottom = bottomPadding)\n" +
            "                .fillMaxSize()\n" +
            "        ) {\n" +
            "            Box (\n" +
            "                modifier = Modifier\n" +
            "                    .fillMaxWidth()\n" +
            "                    .background(Color.White)\n" +
            "                    .padding(horizontal = 0.dp)\n" +
            "                    .align(Alignment.BottomCenter),\n" +
            "            ) {\n" +
            "                Button(\n" +
            "                    onClick = {\n" +
            "                        result?.quizName?.let { quizName ->\n" +
            "                            onBackTest(quizName)\n" +
            "                        }\n" +
            "                    },\n" +
            "                    modifier = Modifier\n" +
            "                        .align(Alignment.BottomStart)\n" +
            "                        .wrapContentSize(),\n" +
            "                    contentPadding = PaddingValues(0.dp), // Loại bỏ padding mặc định\n" +
            "                    shape = RoundedCornerShape(4.dp), // Bo góc nhẹ\n" +
            "                    colors = ButtonDefaults.buttonColors(\n" +
            "                        containerColor = Color.LightGray.copy(0.3f), // Màu nền của nút\n" +
            "                        contentColor = Color.Black // Màu của icon và chữ\n" +
            "                    ),\n" +
            "                ) {\n" +
            "                    Column (horizontalAlignment = Alignment.CenterHorizontally) {\n" +
            "                        Icon(imageVector = Icons.Outlined.Edit, contentDescription = \"Thi lại\", modifier = Modifier.size(20.dp))\n" +
            "                        Text(text = \"Thi lại\", fontSize = 10.sp, fontWeight = FontWeight.Light)\n" +
            "                    }\n" +
            "                }\n" +
            "                Button(\n" +
            "                    onClick = { onHomePage() },\n" +
            "                    modifier = Modifier\n" +
            "                        .align(Alignment.BottomCenter)\n" +
            "                        .wrapContentSize(),\n" +
            "                    contentPadding = PaddingValues(0.dp), // Loại bỏ padding mặc định\n" +
            "                    shape = RoundedCornerShape(4.dp), // Bo góc nhẹ\n" +
            "                    colors = ButtonDefaults.buttonColors(\n" +
            "                        containerColor = Color.LightGray.copy(0.3f), // Màu nền của nút\n" +
            "                        contentColor = Color.Black // Màu của icon và chữ\n" +
            "                    ),\n" +
            "                ) {\n" +
            "                    Column (horizontalAlignment = Alignment.CenterHorizontally) {\n" +
            "                        Icon(imageVector = Icons.Outlined.Home, contentDescription = \"Trang đầu\", modifier = Modifier.size(20.dp))\n" +
            "                        Text(text = \"Trang đầu\", fontSize = 10.sp, fontWeight = FontWeight.Light,\n" +
            "                            color = Color.Black)\n" +
            "                    }\n" +
            "                }\n" +
            "                Button(\n" +
            "                    onClick = { onBack() },\n" +
            "                    modifier = Modifier\n" +
            "                        .align(Alignment.BottomEnd)\n" +
            "                        .wrapContentSize(),\n" +
            "                    colors = ButtonDefaults.buttonColors(\n" +
            "                        containerColor = Color.LightGray.copy(0.3f), // Màu nền của nút\n" +
            "                        contentColor = Color.Black // Màu của icon và chữ\n" +
            "                    ),\n" +
            "                ) {\n" +
            "                    Icon(\n" +
            "                        imageVector = Icons.AutoMirrored.Filled.ArrowBack, // Sử dụng phiên bản AutoMirrored\n" +
            "                        contentDescription = \"Quay lại\"\n" +
            "                    )\n" +
            "                }\n" +
            "            }\n" +
            "        }\n" +
            "    }\n" +
            "}\n" +
            "// Các hàm phụ và hoàn toàn không liên quan đến việc hiển thị màn hình và điều hướng\n" +
            "@Composable\n" +
            "fun VideoPlayerFromUrl(videoUrl: String, modifier: Modifier = Modifier) {\n" +
            "    PlatformVideoPlayer(videoUrl = videoUrl, modifier = modifier)\n" +
            "}\n" +
            "\n" +
            "// Hàm chuẩn hóa văeeeeeeeeeiiiiiooooooooooooooooouuuuuuuuuuuyyyyyyd"
    var result = input.lowercase()
    for (i in srcM.indices) {
        result = result.replace(srcM[i], desM[i])
        result = result.replace(srcM[i].uppercaseChar(), desM[i])
    }
    return result.replace(Regex("\\s+"), " ").trim()
}

// Hàm mở audio thông qua url
@Composable
fun AudioPlayerFromUrl(audioUrl: String, modifier: Modifier = Modifier) {
    PlatformAudioPlayer(audioUrl = audioUrl, modifier = modifier)
}
