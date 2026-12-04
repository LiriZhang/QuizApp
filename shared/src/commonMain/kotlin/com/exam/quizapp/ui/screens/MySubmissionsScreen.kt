package com.exam.quizapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.exam.quizapp.platform.getBannerAdHeight
import com.exam.quizapp.platform.getLoggedInPhone
import com.exam.quizapp.platform.getNavigationBarHeight
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MySubmissionsScreen(
    onBack: () -> Unit
) {
    val topPadding = getBannerAdHeight()
    val bottomPadding = getNavigationBarHeight()
    val repository = remember { StudentSubmissionsRepository() }
    val coroutineScope = rememberCoroutineScope()

    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var filesList by remember { mutableStateOf<List<StudentDriveFile>>(emptyList()) }
    var selectedFile by remember { mutableStateOf<StudentDriveFile?>(null) }
    var fileContent by remember { mutableStateOf("") }
    var isContentLoading by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isLoading = true
        errorMessage = null
        val loggedInPhone = getLoggedInPhone().trim()
        if (loggedInPhone.isBlank()) {
            errorMessage = "Thiếu số điện thoại học sinh. Vui lòng đăng nhập lại!"
            isLoading = false
            return@LaunchedEffect
        }

        try {
            val response = withContext(Dispatchers.Main) {
                repository.getStudents()
            }
            if (response.status == "success") {
                val myFolder = response.students.firstOrNull { student ->
                    val cleanStudentPhone = student.phone.trim()
                    val cleanLoggedIn = loggedInPhone.trim()
                    cleanStudentPhone.isNotEmpty() && cleanLoggedIn.isNotEmpty() &&
                        (cleanStudentPhone == cleanLoggedIn || cleanStudentPhone.contains(cleanLoggedIn) || cleanLoggedIn.contains(cleanStudentPhone))
                }
                if (myFolder != null) {
                    val filesResponse = repository.getStudentFiles(myFolder.folderId)
                    if (filesResponse.status == "success") {
                        filesList = filesResponse.files
                    } else {
                        errorMessage = filesResponse.message ?: "Không thể tải danh sách bài đã nộp."
                    }
                } else {
                    errorMessage = "Chưa tìm thấy dữ liệu bài nộp nào cho số điện thoại này ($loggedInPhone)."
                }
            } else {
                errorMessage = response.message ?: "Không thể kết nối máy chủ."
            }
        } catch (e: Exception) {
            errorMessage = "Lỗi kết nối: ${e.message}"
        } finally {
            isLoading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 8.dp, end = 8.dp, top = topPadding, bottom = bottomPadding)
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Bài Làm Đã Nộp Của Tôi") },
                    navigationIcon = {
                        IconButton(onClick = {
                            if (selectedFile != null) {
                                selectedFile = null
                            } else {
                                onBack()
                            }
                        }) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                when {
                    isLoading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                    errorMessage != null -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = errorMessage ?: "", color = MaterialTheme.colorScheme.error)
                        }
                    }
                    selectedFile != null -> {
                        val file = selectedFile!!
                        val parsed = remember(fileContent) { parseStudentSubmissionContent(fileContent) }

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = "File: ${file.fileName}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            if (isContentLoading) {
                                Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                                    CircularProgressIndicator()
                                }
                            } else if (parsed != null) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(text = "Tên bài: ${parsed.quizName}", style = MaterialTheme.typography.titleLarge)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(text = "Điểm số: ${parsed.score} / ${parsed.totalQuestions}", style = MaterialTheme.typography.bodyLarge)
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                Text(text = "Chi tiết các câu hỏi:", style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(8.dp))

                                parsed.history.forEachIndexed { idx, qr ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (qr.isCorrect) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                                        )
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = "Câu ${idx + 1}: ${if (qr.isCorrect) "ĐÚNG ✓" else "SAI ✕"}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = if (qr.isCorrect) Color(0xFF2E7D32) else Color(0xFFC62828)
                                            )
                                            if (!qr.userInputText.isNullOrBlank()) {
                                                Text(text = "Trả lời: ${qr.userInputText}", style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                    }
                                }
                            } else {
                                Text(text = fileContent, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                    filesList.isEmpty() -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = "Chưa có bài nộp nào trên hệ thống.")
                        }
                    }
                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(filesList) { file ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedFile = file
                                            isContentLoading = true
                                            coroutineScope.launch {
                                                try {
                                                    val contentRes = repository.getFileContent(file.fileId)
                                                    fileContent = contentRes.content
                                                } catch (e: Exception) {
                                                    fileContent = "Lỗi tải nội dung: ${e.message}"
                                                } finally {
                                                    isContentLoading = false
                                                }
                                            }
                                        },
                                    elevation = CardDefaults.cardElevation(2.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Description,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(text = file.fileName, style = MaterialTheme.typography.titleMedium)
                                            Text(text = "Thời gian: ${file.lastUpdated}", style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
