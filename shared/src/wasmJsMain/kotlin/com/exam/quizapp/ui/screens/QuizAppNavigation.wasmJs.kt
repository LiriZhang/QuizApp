package com.exam.quizapp.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.exam.quizapp.viewmodel.*
import com.exam.quizapp.platform.*

sealed interface WebScreen {
    object Login : WebScreen
    object TheoryAndExercise : WebScreen
    object ChapterSelection : WebScreen
    data class LessonSelection(val chapter: String) : WebScreen
    data class Question(val quiz: String) : WebScreen
    data class ReviewQuiz(val quiz: String) : WebScreen
    data class AllQuestions(val quiz: String) : WebScreen
    object TheoryChapterSelection : WebScreen
    data class TheoryLessonSelection(val chapter: String) : WebScreen
    data class TheoryReview(val quiz: String) : WebScreen
    object StudentSubmissions : WebScreen
    object MySubmissions : WebScreen
    object ResultList : WebScreen
    data class ResultDetail(val resultId: Int) : WebScreen
    data class Result(val score: Int, val totalQuestions: Int, val quizName: String) : WebScreen
}

@Composable
actual fun QuizApp(
    viewModel: QuizViewModel,
    onQuizCompleted: () -> Unit
) {
    var currentScreen by remember {
        mutableStateOf<WebScreen>(if (isUserLoggedIn()) WebScreen.TheoryAndExercise else WebScreen.Login)
    }
    val resultViewModel = remember { ResultViewModel() }

    when (val screen = currentScreen) {
        is WebScreen.Login -> {
            LoginScreen(
                onLoginSuccess = {
                    currentScreen = WebScreen.TheoryAndExercise
                }
            )
        }
        is WebScreen.TheoryAndExercise -> {
            TheoryAndExerciseScreen(
                onTheorySelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.TheoryChapterSelection
                },
                onExerciseSelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.ChapterSelection
                },
                onSavedResultsSelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.ResultList
                },
                onMySubmissionsSelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.MySubmissions
                },
                onStudentSubmissionsSelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.StudentSubmissions
                },
                showSavedResultsButton = true
            )
        }
        is WebScreen.ResultList -> {
            ResultListScreen(
                onResultClick = { resultId ->
                    currentScreen = WebScreen.ResultDetail(resultId)
                },
                onBack = { currentScreen = WebScreen.TheoryAndExercise },
                onHomePage = { currentScreen = WebScreen.TheoryAndExercise }
            )
        }
        is WebScreen.ResultDetail -> {
            ResultDetailScreen(
                resultId = screen.resultId,
                onBackTest = { quizName ->
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(quizName)
                    currentScreen = WebScreen.Question(quizName)
                },
                onHomePage = { currentScreen = WebScreen.TheoryAndExercise },
                onBack = { currentScreen = WebScreen.ResultList }
            )
        }
        is WebScreen.MySubmissions -> {
            StudentSubmissionsScreen(
                onBack = { currentScreen = WebScreen.TheoryAndExercise },
                filterPhone = getLoggedInPhone()
            )
        }
        is WebScreen.StudentSubmissions -> {
            StudentSubmissionsScreen(
                onBack = { currentScreen = WebScreen.TheoryAndExercise }
            )
        }
        is WebScreen.ChapterSelection -> {
            ChapterSelectionScreen(
                onChapterSelected = { chapter ->
                    playVoice(isCorrect = true)
                    viewModel.startChapter(chapter)
                    currentScreen = WebScreen.LessonSelection(chapter)
                },
                onList = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.ResultList
                },
                onStudentSubmissions = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.StudentSubmissions
                },
                onBackApp = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    currentScreen = WebScreen.TheoryAndExercise
                }
            )
        }
        is WebScreen.LessonSelection -> {
            LessonSelectionScreen(
                chapter = screen.chapter,
                onQuizSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(quiz)
                    currentScreen = WebScreen.Question(quiz)
                },
                onQuizSelectedAllQuestions = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(quiz)
                    currentScreen = WebScreen.AllQuestions(quiz)
                },
                onQuizReviewSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.selectLesson(quiz)
                    currentScreen = WebScreen.ReviewQuiz(quiz)
                },
                onBack = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    currentScreen = WebScreen.ChapterSelection
                }
            )
        }
        is WebScreen.Question -> {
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
                            resultViewModel.saveResult(
                                quizName = viewModel.selectedLesson ?: "Bài thi",
                                score = viewModel.score,
                                totalQuestions = questions.size,
                                history = viewModel.history
                            )
                            currentScreen = WebScreen.Result(viewModel.score, questions.size, viewModel.selectedLesson ?: "")
                        }
                    },
                    onTextAnswerSubmitted = { userInput, isCorrect ->
                        viewModel.submitTextAnswer(userInput, isCorrect)
                        playSound(isCorrect)

                        if (!isCorrect) {
                            triggerVibration()
                        }

                        if (viewModel.showResult) {
                            resultViewModel.saveResult(
                                quizName = viewModel.selectedLesson ?: "Bài thi",
                                score = viewModel.score,
                                totalQuestions = questions.size,
                                history = viewModel.history
                            )
                            currentScreen = WebScreen.Result(viewModel.score, questions.size, viewModel.selectedLesson ?: "")
                        }
                    },
                    onBackQuestion = {
                        playVoice(isCorrect = false)
                        viewModel.onBackQuestion()
                    },
                    onHomePage = {
                        playVoice(isCorrect = false)
                        viewModel.goToHome()
                        currentScreen = WebScreen.ChapterSelection
                    },
                    onBackQuiz = {
                        playVoice(isCorrect = false)
                        viewModel.resetLesson()
                        currentScreen = WebScreen.LessonSelection(viewModel.selectedChapter ?: "")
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
        is WebScreen.Result -> {
            ResultScreen(
                score = screen.score,
                totalQuestions = screen.totalQuestions,
                history = viewModel.history,
                quizName = screen.quizName,
                onBackTest = {
                    playVoice(isCorrect = false)
                    viewModel.resetTest()
                    currentScreen = WebScreen.Question(viewModel.selectedLesson ?: "")
                },
                onBackTest2 = {
                    playVoice(isCorrect = false)
                    viewModel.resetTest()
                    currentScreen = WebScreen.Question(screen.quizName)
                },
                onSaveResult = {
                    resultViewModel.saveResult(
                        quizName = screen.quizName,
                        score = screen.score,
                        totalQuestions = screen.totalQuestions,
                        history = viewModel.history
                    )
                    currentScreen = WebScreen.ResultList
                },
                onHomePage = {
                    playVoice(isCorrect = false)
                    currentScreen = WebScreen.ChapterSelection
                },
                onQuizReviewSelected = {
                    playVoice(isCorrect = true)
                    currentScreen = WebScreen.ReviewQuiz(screen.quizName)
                },
                onQuizReviewSelected2 = {
                    playVoice(isCorrect = true)
                    viewModel.selectLesson(screen.quizName)
                    currentScreen = WebScreen.ReviewQuiz(screen.quizName)
                },
                onBackQuiz = {
                    playVoice(isCorrect = false)
                    viewModel.resetLesson()
                    currentScreen = WebScreen.LessonSelection(viewModel.selectedChapter ?: "")
                }
            )
        }
        is WebScreen.AllQuestions -> {
            viewModel.selectLesson(screen.quiz)
            AllQuestionsScreen(
                questions = viewModel.questions,
                quizName = viewModel.selectedLesson ?: screen.quiz,
                onSubmitQuiz = { calculatedScore, calculatedHistory ->
                    viewModel.score = calculatedScore
                    viewModel.history = calculatedHistory
                    viewModel.showResult = true
                    resultViewModel.saveResult(
                        quizName = viewModel.selectedLesson ?: screen.quiz,
                        score = calculatedScore,
                        totalQuestions = viewModel.questions.size,
                        history = calculatedHistory
                    )
                    currentScreen = WebScreen.Result(viewModel.score, viewModel.questions.size, viewModel.selectedLesson ?: "")
                    onQuizCompleted()
                },
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    currentScreen = WebScreen.ChapterSelection
                },
                onBackQuiz = {
                    playVoice(isCorrect = false)
                    currentScreen = WebScreen.LessonSelection(viewModel.selectedChapter ?: "")
                }
            )
        }
        is WebScreen.ReviewQuiz -> {
            ReviewQuizScreen(
                lessonName = viewModel.selectedLesson ?: "Bài thi",
                questions = viewModel.questions,
                onStartQuiz = {
                    playVoice(isCorrect = true)
                    viewModel.resetTest()
                    currentScreen = WebScreen.Question(viewModel.selectedLesson ?: "")
                },
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    currentScreen = WebScreen.ChapterSelection
                },
                onBack = {
                    playVoice(isCorrect = false)
                    currentScreen = WebScreen.LessonSelection(viewModel.selectedChapter ?: "")
                }
            )
        }
        is WebScreen.TheoryChapterSelection -> {
            TheoryChapterSelectionScreen(
                onChapterSelected = { chapter ->
                    playVoice(isCorrect = true)
                    viewModel.startChapter(chapter)
                    currentScreen = WebScreen.TheoryLessonSelection(chapter)
                },
                onBackApp = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    currentScreen = WebScreen.TheoryAndExercise
                }
            )
        }
        is WebScreen.TheoryLessonSelection -> {
            TheoryLessonSelectionScreen(
                chapter = screen.chapter,
                onTheoryReviewSelected = { quiz ->
                    playVoice(isCorrect = true)
                    viewModel.selectLesson(quiz)
                    currentScreen = WebScreen.TheoryReview(quiz)
                },
                onBack = {
                    playVoice(isCorrect = false)
                    viewModel.resetChapter()
                    currentScreen = WebScreen.TheoryChapterSelection
                }
            )
        }
        is WebScreen.TheoryReview -> {
            TheoryReviewScreen(
                lessonName = viewModel.selectedLesson ?: "Bài lý thuyết",
                questions = viewModel.theoryQuestions,
                onHomePage = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    currentScreen = WebScreen.TheoryChapterSelection
                },
                onBack = {
                    playVoice(isCorrect = false)
                    viewModel.goToHome()
                    currentScreen = WebScreen.TheoryLessonSelection(viewModel.selectedChapter ?: "")
                },
                onStartQuiz = {
                    playVoice(isCorrect = true)
                    viewModel.startQuiz(viewModel.selectedLesson ?: screen.quiz)
                    currentScreen = WebScreen.Question(viewModel.selectedLesson ?: screen.quiz)
                }
            )
        }
    }
}
