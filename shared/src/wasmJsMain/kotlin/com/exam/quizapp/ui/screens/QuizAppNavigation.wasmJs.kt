package com.exam.quizapp.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.exam.quizapp.viewmodel.*
import com.exam.quizapp.platform.*

@Composable
actual fun QuizApp(
    viewModel: QuizViewModel,
    onQuizCompleted: () -> Unit
) {
    val navController = rememberNavController()
    val startDestination = if (isUserLoggedIn()) "theory_and_exercise" else "login"
    NavHost(navController = navController, startDestination = startDestination) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("theory_and_exercise") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("theory_and_exercise") {
            TheoryAndExerciseScreen(
                onTheorySelected = {
                    playVoice(isCorrect = true)
                    navController.navigate("theory_chapter_selection")
                },
                onExerciseSelected = {
                    playVoice(isCorrect = true)
                    navController.navigate("chapter_selection")
                },
                onSavedResultsSelected = {
                    // Nút trống trên webapp, không trỏ đi đâu cả
                },
                onStudentSubmissionsSelected = {
                    playVoice(isCorrect = true)
                    navController.navigate("student_submissions")
                }
            )
        }
        composable("student_submissions") {
            StudentSubmissionsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable("chapter_selection") {
            ChapterSelectionScreen(
                onChapterSelected = { chapter ->
                    playVoice(isCorrect = true)
                    viewModel.startChapter(chapter)
                    navController.navigate("quiz_selection/$chapter")
                },
                onList = {
                    // Không dùng trên web
                },
                onStudentSubmissions = {
                    playVoice(isCorrect = true)
                    navController.navigate("student_submissions")
                },
                onBackApp = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    navController.navigate("theory_and_exercise") {
                        popUpTo("theory_and_exercise") { inclusive = true }
                    }
                }
            )
        }
        composable("quiz_selection/{chapter}") { backStackEntry ->
            val chapter = backStackEntry.arguments?.getString("chapter") ?: ""
            viewModel.selectChapter(chapter)
            LessonSelectionScreen(
                chapter = chapter,
                onQuizSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(quiz)
                    navController.navigate("question/$quiz")
                },
                onQuizSelectedAllQuestions = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(quiz)
                    navController.navigate("all_questions/$quiz")
                },
                onQuizReviewSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.selectLesson(quiz)
                    navController.navigate("review_quiz/$quiz")
                },
                onBack = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    navController.navigate("chapter_selection") {
                        popUpTo("chapter_selection") { inclusive = true }
                    }
                }
            )
        }
        composable("question/{quiz}") { backStackEntry ->
            val quiz = backStackEntry.arguments?.getString("quiz") ?: ""
            viewModel.selectLesson(quiz)

            val questions = viewModel.questions
            val currentIdx = viewModel.currentQuestion
            if (questions.isNotEmpty() && currentIdx in questions.indices) {
                QuestionScreen(
                    question = questions[currentIdx],
                    currentQuestionIndex = currentIdx,
                    totalQuestions = questions.size,
                    onAnswerSelected = { answerIndex ->
                        val isCorrect = questions.getOrNull(currentIdx)?.correctAnswer == answerIndex
                        playSound(isCorrect)

                        if (!isCorrect) {
                            triggerVibration()
                        }

                        viewModel.selectAnswer(answerIndex)
                        if (viewModel.showResult) {
                            navController.navigate("result/${viewModel.score}/${questions.size}/${viewModel.selectedLesson}")
                        }
                    },
                    onTextAnswerSubmitted = { userInput, isCorrect ->
                        viewModel.submitTextAnswer(userInput, isCorrect)
                        playSound(isCorrect)

                        if (!isCorrect) {
                            triggerVibration()
                        }

                        if (viewModel.showResult) {
                            navController.navigate("result/${viewModel.score}/${questions.size}/${viewModel.selectedLesson}")
                        }
                    },
                    onBackQuestion = {
                        playVoice(isCorrect = false)
                        viewModel.onBackQuestion()
                    },
                    onHomePage = {
                        playVoice(isCorrect = false)
                        viewModel.resetChapter()
                        navController.navigate("chapter_selection")
                    },
                    onBackQuiz = {
                        playVoice(isCorrect = false)
                        viewModel.resetLesson()
                        navController.navigate("quiz_selection/${viewModel.selectedChapter}")
                    }
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Chưa có dữ liệu câu hỏi cho bài học này.")
                }
            }
        }
        composable("all_questions/{quiz}") { backStackEntry ->
            val quiz = backStackEntry.arguments?.getString("quiz") ?: ""
            viewModel.selectLesson(quiz)

            AllQuestionsScreen(
                questions = viewModel.questions,
                quizName = viewModel.selectedLesson ?: quiz,
                onSubmitQuiz = { calculatedScore, calculatedHistory ->
                    viewModel.score = calculatedScore
                    viewModel.history = calculatedHistory
                    viewModel.showResult = true
                    navController.navigate("result/${viewModel.score}/${viewModel.questions.size}/${viewModel.selectedLesson}")
                    onQuizCompleted()
                },
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    navController.navigate("chapter_selection") {
                        popUpTo("chapter_selection") { inclusive = true }
                    }
                },
                onBackQuiz = {
                    playVoice(isCorrect = false)
                    navController.navigateUp()
                }
            )
        }
        composable("review_quiz/{quiz}") {
            ReviewQuizScreen(
                lessonName = viewModel.selectedLesson ?: "Bài thi",
                questions = viewModel.questions,
                onStartQuiz = {
                    playVoice(isCorrect = true)
                    viewModel.resetTest()
                    navController.navigate("question/${viewModel.selectedLesson}")
                },
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    navController.navigate("chapter_selection")
                },
                onBack = {
                    playVoice(isCorrect = false)
                    navController.navigateUp()
                }
            )
        }
        composable("theory_chapter_selection") {
            TheoryChapterSelectionScreen(
                onChapterSelected = { chapter ->
                    playVoice(isCorrect = true)
                    viewModel.startChapter(chapter)
                    navController.navigate("theory_lesson_selection/$chapter")
                },
                onBackApp = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    navController.navigate("theory_and_exercise") {
                        popUpTo("theory_and_exercise") { inclusive = true }
                    }
                }
            )
        }
        composable("theory_lesson_selection/{chapter}") { backStackEntry ->
            val chapter = backStackEntry.arguments?.getString("chapter") ?: ""
            viewModel.selectChapter(chapter)
            TheoryLessonSelectionScreen(
                chapter = chapter,
                onTheoryReviewSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.selectLesson(quiz)
                    navController.navigate("theory_review/$quiz")
                },
                onBack = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    navController.navigate("theory_chapter_selection")
                }
            )
        }
        composable("theory_review/{quiz}") { backStackEntry ->
            val quiz = backStackEntry.arguments?.getString("quiz") ?: ""
            TheoryReviewScreen(
                lessonName = viewModel.selectedLesson ?: "Bài lý thuyết",
                questions = viewModel.theoryQuestions,
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    navController.navigate("theory_chapter_selection")
                },
                onBack = {
                    playVoice(isCorrect = false)
                    navController.navigateUp()
                },
                onStartQuiz = {
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(viewModel.selectedLesson ?: quiz)
                    navController.navigate("question/${viewModel.selectedLesson ?: quiz}")
                }
            )
        }
    }
}
