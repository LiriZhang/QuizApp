package com.exam.quizapp.data

import com.exam.quizapp.model.Question
import com.exam.quizapp.model.*
import com.exam.quizapp.shared.resources.Res
import com.exam.quizapp.shared.resources.*

val quizQuestions1: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài giới thiệu các dạng dữ liệu bài tập" to listOf(
            Question(
                mainContent = QuestionContent.Text("Đây là dạng văn bản chuỗi (tring) thông thường, ngay trong code phần mềm nhé"),
                answers = listOf(
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu A"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án đúng câu B"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu C"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu D")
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
                extraContents = listOf(
                    QuestionContent.Text("Câu hỏi này thì phần câu hỏi phía trên và 4 đáp án dưới đây đều là hình ảnh " +
                            "lấy từ tài nguyên hình ảnh ngay trong mã code, có thể làm offline không cần kết nối mạng."),
                ),
                answers = listOf(
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.TextUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/test%20v%C4%83n%20b%E1%BA%A3n%20nh%C3%A9.txt"),
                extraContents = listOf(
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/AQN-DNg2aZQkmx7-NWIowrSNk5OmNLCCogsLIbnKp9cMT2gZ-jqZdf69EiWkdRJ60PpswaKuvqfVFkLpTagFoErFKTZ6BiJVsW14maoruQ.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("红楼梦"),
                    AnswerOption.Text("Hồng lâu mộng"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần lời giải chi tiêt, chú thích đáp án, thưởng xuất hiện với các câu khó, dạng dữ liệu có thể là văn bản, hình ảnh... âm thanh"),
                    AnswerOption.Text("Dang dữ liệu có thể online, offline, tùy vào trường hợp mà sử dụng dữ liệu cho phù hợp, tối ưu với hoàn cảnh"),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.AudioUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/GhitarAudio.mp3"),
                extraContents = listOf(
                    QuestionContent.Text("Phía trên là dữ liệu dạng âm thanh, audio phù hợp cho việc dạy học, luyên tập bài tập ngoại ngữ"),
                ),
                answers = listOf(
                    AnswerOption.Text("Đáp án A sai"),
                    AnswerOption.Text("Đáp án B đúng"),
                    AnswerOption.Text("Đáp án C sai"),
                    AnswerOption.Text("Đáp án Đ đúng")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần giải thích cho đáp án, phần này có thể có dữ liệu dạng văn bản, hình ảnh, âm thanh...online hoặc offline"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.Text("Từ \"Xin chào\" trong tiếng trung được viết như thế nào"),
                extraContents = listOf(
                    QuestionContent.Text("Đáp án bằng chữ trung quốc giản thể, phồn thể hoăc là phiên âm đều được chấp nhận nhé. " +
                            "Vì câu hỏi dạng tự luận, điện câu trả lời có thể có nhiều đáp án đúng để so sánh"),
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/Tu%E1%BA%A5n.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Ni hao"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Phiên âm (pin yin) là \"Ni hao\"" ),
                    AnswerOption.Text("Giản thể và phồn thể đều là 你好"),
                )
            ),
            Question(//câu10
                mainContent = QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/rust.mp4"),
                extraContents = listOf(
                    QuestionContent.Text("Ngôn ngữ lập trình Rust thỏa mãn được hai tính chất khó dung hợp tính năng của ngôn ngữ lập trình " +
                            "là \"Nhanh\" và ... ?"),
                ),
                answers = listOf(
                    AnswerOption.Text("An toàn"),
                    AnswerOption.Text("Dễ biên dịch"),
                    AnswerOption.Text("Đa dụng"),
                    AnswerOption.Text("Dễ nâng cấp"),
                ),
                correctAnswer = 0
            ),
        ),
    )
}
val quizContents1: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài giới thiệu các dạng dữ liệu bài tập" to listOf(
            Question( //1
                mainContent = QuestionContent.Text("Đây là dạng văn bản chuỗi (tring) thông thường, ngay trong code phần mềm nhé"),
                answers = listOf(
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu A"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án đúng câu B"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu C"),
                    AnswerOption.Text("Dạng text trặc nghiệm đáp án sai câu D")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( //2
                mainContent = QuestionContent.TextRes(Res.string.test_res_string),
                answers = listOf(
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an1),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an2),
                    AnswerOption.TextRes(Res.string.test_res_string_dap_an3),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( //3
                mainContent = QuestionContent.ImageRes(Res.drawable.anhmau),
                extraContents = listOf(
                    QuestionContent.Text("Câu hỏi này thì phần câu hỏi phía trên và 4 đáp án dưới đây đều là hình ảnh " +
                            "lấy từ tài nguyên hình ảnh ngay trong mã code, có thể làm offline không cần kết nối mạng."),
                ),
                answers = listOf(
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                    AnswerOption.ImageRes(Res.drawable.test_res_ima),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.Text("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/test%20v%C4%83n%20b%E1%BA%A3n%20nh%C3%A9.txt"),
                correctTextAnswers = listOf(
                    AnswerOption.Text("红楼梦"),
                    AnswerOption.Text("Hồng lâu mộng"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần lời giải chi tiêt, chú thích đáp án, thưởng xuất hiện với các câu khó, dạng dữ liệu có thể là văn bản, hình ảnh... âm thanh"),
                    AnswerOption.Text("Dang dữ liệu có thể online, offline, tùy vào trường hợp mà sử dụng dữ liệu cho phù hợp, tối ưu với hoàn cảnh"),
                )
            ),
            Question(
                mainContent = QuestionContent.TextUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/test%20v%C4%83n%20b%E1%BA%A3n%20nh%C3%A9.txt"),
                correctTextAnswers = listOf(
                    AnswerOption.Text("红楼梦"),
                    AnswerOption.Text("Hồng lâu mộng"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần lời giải chi tiêt, chú thích đáp án, thưởng xuất hiện với các câu khó, dạng dữ liệu có thể là văn bản, hình ảnh... âm thanh"),
                    AnswerOption.Text("Dang dữ liệu có thể online, offline, tùy vào trường hợp mà sử dụng dữ liệu cho phù hợp, tối ưu với hoàn cảnh"),
                )
            ),
            Question(
                mainContent = QuestionContent.TextUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/test%20v%C4%83n%20b%E1%BA%A3n%20nh%C3%A9.txt"),
                extraContents = listOf(
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/AQN-DNg2aZQkmx7-NWIowrSNk5OmNLCCogsLIbnKp9cMT2gZ-jqZdf69EiWkdRJ60PpswaKuvqfVFkLpTagFoErFKTZ6BiJVsW14maoruQ.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("红楼梦"),
                    AnswerOption.Text("Hồng lâu mộng"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần lời giải chi tiêt, chú thích đáp án, thưởng xuất hiện với các câu khó, dạng dữ liệu có thể là văn bản, hình ảnh... âm thanh"),
                    AnswerOption.Text("Dang dữ liệu có thể online, offline, tùy vào trường hợp mà sử dụng dữ liệu cho phù hợp, tối ưu với hoàn cảnh"),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.AudioUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/GhitarAudio.mp3"),
                extraContents = listOf(
                    QuestionContent.Text("Phía trên là dữ liệu dạng âm thanh, audio phù hợp cho việc dạy học, luyên tập bài tập ngoại ngữ"),
                ),
                answers = listOf(
                    AnswerOption.Text("Đáp án A sai"),
                    AnswerOption.Text("Đáp án B đúng"),
                    AnswerOption.Text("Đáp án C sai"),
                    AnswerOption.Text("Đáp án Đ đúng")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Đây là phần giải thích cho đáp án, phần này có thể có dữ liệu dạng văn bản, hình ảnh, âm thanh...online hoặc offline"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.Text("Từ \"Xin chào\" trong tiếng trung được viết như thế nào"),
                extraContents = listOf(
                    QuestionContent.Text("Đáp án bằng chữ trung quốc giản thể, phồn thể hoăc là phiên âm đều được chấp nhận nhé. " +
                            "Vì câu hỏi dạng tự luận, điện câu trả lời có thể có nhiều đáp án đúng để so sánh"),
                    QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/Tu%E1%BA%A5n.mp4"),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Ni hao"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Phiên âm (pin yin) là \"Ni hao\"" ),
                    AnswerOption.Text("Giản thể và phồn thể đều là 你好"),
                )
            ),
            Question(//câu10
                mainContent = QuestionContent.ClipUrl("https://pub-7d2e028cc75e44fa97b0149a76a0b459.r2.dev/rust.mp4"),
                extraContents = listOf(
                    QuestionContent.Text("Ngôn ngữ lập trình Rust thỏa mãn được hai tính chất khó dung hợp tính năng của ngôn ngữ lập trình " +
                            "là \"Nhanh\" và ... ?"),
                ),
                answers = listOf(
                    AnswerOption.Text("An toàn"),
                    AnswerOption.Text("Dễ biên dịch"),
                    AnswerOption.Text("Đa dụng"),
                    AnswerOption.Text("Dễ nâng cấp"),
                ),
                correctAnswer = 0
            ),
        ),
    )
}

