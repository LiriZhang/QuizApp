package com.exam.quizapp.data

import com.exam.quizapp.model.Question
import com.exam.quizapp.model.*
import com.exam.quizapp.shared.resources.Res
import com.exam.quizapp.shared.resources.*

val quizQuestions1: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài kiểm tra các dạng dữ liệu bài tập" to listOf(
            Question(
                mainContent = QuestionContent.Text("Dạng text thông thường, ngay trong code phần mềm nhé"),
                answers = listOf(
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án đúng"),
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án sai")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.TextRes(Res.string.test_res_string),
                answers = listOf(
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an1),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an2),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an3),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.ImageRes(Res.drawable.anhmau),
                answers = listOf(
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                extraContents = listOf(
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/I%20%E1%BB%91t%20th%C4%83ng%20hoa.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Hè"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/AQN-DNg2aZQkmx7-NWIowrSNk5OmNLCCogsLIbnKp9cMT2gZ-jqZdf69EiWkdRJ60PpswaKuvqfVFkLpTagFoErFKTZ6BiJVsW14maoruQ.mp4"),
                extraContents = listOf(
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/I%20%E1%BB%91t%20th%C4%83ng%20hoa.mp4"),
                    QuestionContent.Text("Video trên đã xảy ra hai hiện tượng dễ thấy nhất của I-ốt là hai hiên tượng nào?"),
                ),
                answers = listOf(
                    AnswerOption.Text("Hiện tượng tan chảy và hóa hơi"),
                    AnswerOption.Text("Hiện tượng thăng hoa và ngưng kết"),
                    AnswerOption.Text("Hiện tượng bay hơi và ngưng tụ"),
                    AnswerOption.Text("Hiện tượng nóng chảy và đông đặc")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Clip ở phía trên là clip thăng hoa và ngưng kết của I-ốt. " +
                            "Sự chuyển thể của I-ốt từ thể rắn sang thể hơi là hiện tượng thăng hoa, " +
                            "còn từ thể hơi sang thể rắn là hiện tượng ngưng kết. " +
                            "Hiện tượng thăng hoa và ngưng kết của I-ốt có thể xảy ra ở áp suất khí quyển thông thường"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.Text("Từ \"Xin chào\" trong tiếng trung được viết như thế nào"),
                extraContents = listOf(
                    QuestionContent.Text("Đáp án bằng chữ trung quốc giản thể, phồn thể hoăc là phiên âm đều được chấp nhận nhé"),
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/Tu%E1%BA%A5n.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Ní hăo"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Phiên âm (pin yin) là \"Ní hăo\""),
                    AnswerOption.Text("Giản thể và phồn thể đều là 你好"),
                )
            ),
            Question(//câu10
                mainContent = QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/rust.mp4"),
                extraContents = listOf(
                    QuestionContent.Text("Bài hát trên là bài dùng cho dữ liệu âm thanh lưu ở cloud, bài hát trên là bài hát của nước nào"),
                ),
                answers = listOf(
                    AnswerOption.Text("Hàn Quốc"),
                    AnswerOption.Text("Nhật Bản"),
                    AnswerOption.Text("Trung Quốc"),
                    AnswerOption.Text("Việt Nam"),
                ),
                correctAnswer = 0
            ),
        ),
    )
}
val quizContents1: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài kiểm tra các dạng dữ liệu bài tập" to listOf(
            Question(
                mainContent = QuestionContent.Text("Dạng text thông thường, ngay trong code phần mềm nhé"),
                answers = listOf(
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án đúng"),
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án sai")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.TextRes(Res.string.test_res_string),
                answers = listOf(
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an1),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an2),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an3),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.ImageRes(Res.drawable.anhmau),
                answers = listOf(
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(//c4
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                extraContents = listOf(
                    QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Hè"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                extraContents = listOf(
                    QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                    QuestionContent.Text("Video trên đã xảy ra hai hiện tượng dễ thấy nhất của I-ốt là hai hiên tượng nào?"),
                ),
                answers = listOf(
                    AnswerOption.Text("Hiện tượng tan chảy và hóa hơi"),
                    AnswerOption.Text("Hiện tượng thăng hoa và ngưng kết"),
                    AnswerOption.Text("Hiện tượng bay hơi và ngưng tụ"),
                    AnswerOption.Text("Hiện tượng nóng chảy và đông đặc")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Clip ở phía trên là clip thăng hoa và ngưng kết của I-ốt. " +
                            "Sự chuyển thể của I-ốt từ thể rắn sang thể hơi là hiện tượng thăng hoa, " +
                            "còn từ thể hơi sang thể rắn là hiện tượng ngưng kết. " +
                            "Hiện tượng thăng hoa và ngưng kết của I-ốt có thể xảy ra ở áp suất khí quyển thông thường"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.Text("Từ \"Xin chào\" trong tiếng trung được viết như thế nào"),
                extraContents = listOf(
                    QuestionContent.Text("Đáp án bằng chữ trung quốc giản thể, phồn thể hoăc là phiên âm đều được chấp nhận nhé"),
                    QuestionContent.ImageRes(Res.drawable.anhmau),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Ní hăo"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Phiên âm (pin yin) là \"Ní hăo\""),
                    AnswerOption.Text("Giản thể và phồn thể đều là 你好"),
                )
            ),
            Question(//câu10
                mainContent = QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                extraContents = listOf(
                    QuestionContent.Text("Bài hát trên là bài dùng cho dữ liệu âm thanh lưu ở cloud, bài hát trên là bài hát của nước nào"),
                ),
                answers = listOf(
                    AnswerOption.Text("Hàn Quốc"),
                    AnswerOption.Text("Nhật Bản"),
                    AnswerOption.Text("Trung Quốc"),
                    AnswerOption.Text("Việt Nam"),
                ),
                correctAnswer = 0
            ),
        ),
    )
}

