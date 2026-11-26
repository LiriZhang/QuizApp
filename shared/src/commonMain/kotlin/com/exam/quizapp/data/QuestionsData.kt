package com.exam.quizapp.data

import com.exam.quizapp.model.Question
import com.exam.quizapp.model.*
import com.exam.quizapp.shared.resources.Res
import com.exam.quizapp.shared.resources.*

val quizQuestions3: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài kiểm thử phần mềm 03" to listOf(
            Question(
                mainContent = QuestionContent.Text("Dạng text thông thường, ngay trong code phần mềm nhé"),
                //correctAnswer = 3 // Đáp án đúng là D
                answers = listOf(
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án đúng"),
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án sai")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.ImageRes(Res.drawable.nk_ruou_mo_hinh),
                extraContents = listOf(
                    QuestionContent.Text("Hình phía trên là hình ảnh lấy từ tài nguyên hình ảnh của")
                ),                answers = listOf(
                    AnswerOption.Text("Nhiệt kế y tế"),
                    AnswerOption.Text("Nhiệt kế rượu"),
                    AnswerOption.ImageRes(Res.drawable.placeholder1),
                    AnswerOption.Text("Ảnh phía trên là ảnh lấy từ tài nguyên hình ảnh, " +
                            "dùng để kiểm thử có hiển thị đúng như mong đợi không ?"),
                    ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( // câu 3
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                    QuestionContent.Text("Văn bản phía trên là văn bản lấy từ link đã lưu trên aws3 để kiểm thử, đáp án đúng trong câu này là THU hoặc Hè"),

                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Hè"),

                    ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question( // câu 4
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                    QuestionContent.Text("Xuân trên là texturl nhé"),

                    QuestionContent.TextRes(Res.string.mau_1),
                    QuestionContent.ImageRes(Res.drawable.anhmau),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("黎日长"),
                    AnswerOption.TextRes(Res.string.mau_2),

                    ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                    QuestionContent.ImageRes(Res.drawable.anhmau),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("Hè"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Hè"),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông"),
                    AnswerOption.Text("你好"),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),

                    )// Đáp án đúng là B
            ),
            Question( // câu 7
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C2.txt"),
                answers = listOf(
                    AnswerOption.Text("Xuân"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(//câu10
                mainContent = QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                //correctAnswer = 3 // Đáp án đúng là D
                answers = listOf(
                    AnswerOption.Text("Nhiệt kế y tế"),
                    AnswerOption.Text("Nhiệt kế, lưỡng; kim"),
                    AnswerOption.Text("Nhiệt kế thủy ngân"),
                    AnswerOption.Text("Nhiệt kế rượu"),
                    AnswerOption.ImageUrl("https://lirizhang.github.io/C17.jpg")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( //câu 8
                mainContent = QuestionContent.TextRes(Res.string.mau_1),
                answers = listOf(
                    AnswerOption.Text("Phí dưới là hình ảnh lấy từ tài nguyên và từ đám mây"),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageUrl("https://lirizhang.github.io/C17.jpg"),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
        ),
        "Bài kiểm tra dữ liệu video" to listOf(
            Question(//câu 9
                mainContent = QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                answers = listOf(
                    AnswerOption.Text("Ngưng tụ"),
                    AnswerOption.Text("Thăng hoa"),
                    AnswerOption.Text("Bay hơi"),
                    AnswerOption.Text("Hóa lỏng")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
        ),
        "Kiểm tra dữ liệu audio" to listOf( //audio ok nhé
            Question( // câu 4
                mainContent = QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )// Đáp án đúng là B
            )
        ),
        "Kiểm tra hình ảnh url" to listOf(  // hình ảnh từ url gây ra lỗi nhé
            Question( // câu 4
                mainContent = QuestionContent.ImageUrl("https://lirizhang.github.io/C17.jpg"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )// Đáp án đúng là B
            )
        ),
        "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)" to listOf(
            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.3.txt")
                ),
                correctAnswer = 3
            ),

            Question(
                mainContent = QuestionContent.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.jpg"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.3.txt")
                ),
                correctAnswer = 1
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3.txt"),
                answers = listOf(
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_0.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_1.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_2.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_3.jpg")
                ),
                correctAnswer = 0
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.3.txt")
                ),
                correctAnswer = 1
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.3.txt")
                ),
                correctAnswer = 3
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.3.txt")
                ),
                correctAnswer = 2
            ),
        ),


    )
}
val quizContents3: Map<String, List<Question>> by lazy {
    mapOf(
        "Bài kiểm thử phần mềm 03" to listOf(
            Question(
                mainContent = QuestionContent.Text("Dạng text thông thường, ngay trong code phần mềm nhé"),
                //correctAnswer = 3 // Đáp án đúng là D
                answers = listOf(
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án đúng"),
                    AnswerOption.Text("Dạng text đáp án sai"),
                    AnswerOption.Text("Dạng text đáp án sai")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(
                mainContent = QuestionContent.ImageRes(Res.drawable.nk_ruou_mo_hinh),
                extraContents = listOf(
                    QuestionContent.Text("Hình phía trên là hình ảnh lấy từ tài nguyên hình ảnh của")
                ),                answers = listOf(
                    AnswerOption.Text("Nhiệt kế y tế"),
                    AnswerOption.Text("Nhiệt kế rượu"),
                    AnswerOption.ImageRes(Res.drawable.placeholder1),
                    AnswerOption.Text("Ảnh phía trên là ảnh lấy từ tài nguyên hình ảnh, " +
                            "dùng để kiểm thử có hiển thị đúng như mong đợi không ?"),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( // câu 3
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                    QuestionContent.Text("Văn bản phía trên là văn bản lấy từ link đã lưu trên aws3 để kiểm thử, đáp án đúng trong câu này là THU hoặc Hè"),

                    ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Hè"),

                    ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("你好"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question( // câu 4
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                    QuestionContent.Text("Xuân trên là texturl nhé"),

                    QuestionContent.TextRes(Res.string.mau_1),
                    QuestionContent.ImageRes(Res.drawable.anhmau),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("黎日长"),
                    AnswerOption.TextRes(Res.string.mau_2),

                    ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông"),
                    AnswerOption.Text("Xuân"),
                )
            ),
            Question(// câu 6
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C1.txt"),
                //correctAnswer = 3 // Đáp án đúng là D
                extraContents = listOf(
                    QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                    QuestionContent.ImageRes(Res.drawable.anhmau),
                ),
                correctTextAnswers = listOf(
                    AnswerOption.Text("Hè"),
                ),
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Hè"),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông"),
                    AnswerOption.Text("你好"),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )
            ),
            Question( // câu 5
                mainContent = QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),

                    )// Đáp án đúng là B
            ),
            Question( // câu 7
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/TXTTH/NH6C2.txt"),
                answers = listOf(
                    AnswerOption.Text("Xuân"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.Text("Thu"),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question(//câu10
                mainContent = QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                //correctAnswer = 3 // Đáp án đúng là D
                answers = listOf(
                    AnswerOption.Text("Nhiệt kế y tế"),
                    AnswerOption.Text("Nhiệt kế, lưỡng; kim"),
                    AnswerOption.Text("Nhiệt kế thủy ngân"),
                    AnswerOption.Text("Nhiệt kế rượu"),
                    AnswerOption.ImageUrl("https://lirizhang.github.io/C17.jpg")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
            Question( //câu 8
                mainContent = QuestionContent.TextRes(Res.string.mau_1),
                answers = listOf(
                    AnswerOption.Text("Phí dưới là hình ảnh lấy từ tài nguyên và từ đám mây"),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.ImageUrl("https://lirizhang.github.io/C17.jpg"),
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
        ),
        "Bài kiểm tra dữ liệu video" to listOf(
            Question(//câu 9
                mainContent = QuestionContent.ClipUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/I+%E1%BB%91t+th%C4%83ng+hoa.mp4"),
                answers = listOf(
                    AnswerOption.Text("Ngưng tụ"),
                    AnswerOption.Text("Thăng hoa"),
                    AnswerOption.Text("Bay hơi"),
                    AnswerOption.Text("Hóa lỏng")
                ),
                correctAnswer = 1 // Đáp án đúng là B
            ),
        ),
        "Kiểm tra dữ liệu audio" to listOf( //audio ok nhé
            Question( // câu 4
                mainContent = QuestionContent.AudioUrl("https://drive.google.com/uc?export=download&id=1fhUf0joDFAiGtg2ou3Mks0aD_6YQiHm4"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )// Đáp án đúng là B
            )
        ),
        "Kiểm tra hình ảnh url" to listOf(  // hình ảnh từ url gây ra lỗi nhé
            Question( // câu 4
                mainContent = QuestionContent.ImageUrl("https://lirizhang.github.io/C17.jpg"),
                answers = listOf(
                    AnswerOption.Text("Xuân trên là texturl nhé"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                    AnswerOption.Text("Đông")
                ),
                correctAnswer = 1,
                detailedCorrectAnswers = listOf(
                    AnswerOption.Text("Xuân hè thu"),
                    AnswerOption.TextRes(Res.string.mau_1),
                    AnswerOption.ImageRes(Res.drawable.anhmau),
                )// Đáp án đúng là B
            )
        ),
        "Lực từ tác dụng lên dây dẫn mang dòng điện (lý thuyết)" to listOf(
            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C1.3.txt")
                ),
                correctAnswer = 3
            ),

            Question(
                mainContent = QuestionContent.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.jpg"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C2.3.txt")
                ),
                correctAnswer = 1
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3.txt"),
                answers = listOf(
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_0.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_1.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_2.jpg"),
                    AnswerOption.ImageUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C3_3.jpg")
                ),
                correctAnswer = 0
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C4.3.txt")
                ),
                correctAnswer = 1
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C5.3.txt")
                ),
                correctAnswer = 3
            ),

            Question(
                mainContent = QuestionContent.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.txt"),
                answers = listOf(
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.0.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.1.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.2.txt"),
                    AnswerOption.TextUrl("https://s3.ap-southeast-1.amazonaws.com/com.exam.quizapp/LTDD/C6.3.txt")
                ),
                correctAnswer = 2
            ),
        ),


        )
}


// Map tổng hợp chứa tất cả câu hỏi từ quizQuestions1, quizQuestions2, quizQuestions3 dùng chung cho toàn dự án
val allQuizQuestions: Map<String, List<Question>> by lazy {
    quizQuestions1 + quizQuestions2 + quizQuestions3
}
val allQuizContents: Map<String, List<Question>> by lazy {
    quizContents1 + quizContents2 + quizContents3
}
