import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.exam.quizapp.ui.screens.QuizApp
import com.exam.quizapp.viewmodel.QuizViewModel
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        val viewModel = remember { QuizViewModel() }
        QuizApp(
            viewModel = viewModel,
            onQuizCompleted = {}
        )
    }
}
