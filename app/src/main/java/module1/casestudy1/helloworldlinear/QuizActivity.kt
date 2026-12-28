package module1.casestudy1.helloworldlinear

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Quiz: five Android questions with score. */
class QuizActivity : AppCompatActivity() {
    private data class Q(val text: String, val options: List<String>, val answer: Int)
    private val questions = listOf(
        Q("Which layout stacks views vertically or horizontally?",
            listOf("LinearLayout", "RelativeLayout", "FrameLayout"), 0),
        Q("Which attribute shares extra space in LinearLayout?",
            listOf("layout_gravity", "layout_weight", "layout_margin"), 1),
        Q("In RelativeLayout, layout_below places a view…",
            listOf("Above a sibling", "Inside the parent", "Below a sibling"), 2),
        Q("ConstraintLayout positions views using…",
            listOf("Constraints", "Weights only", "Gravity only"), 0),
        Q("Where should app text live for easy translation?",
            listOf("Hard-coded in Kotlin", "strings.xml", "In the layout name"), 1)
    )
    private var index = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        Ui.setup(this)
        val name = intent.getStringExtra("name") ?: "Friend"
        val progress = findViewById<TextView>(R.id.quizProgress)
        val question = findViewById<TextView>(R.id.quizQuestion)
        val scoreView = findViewById<TextView>(R.id.quizScore)
        val options = listOf(
            findViewById<Button>(R.id.option1),
            findViewById<Button>(R.id.option2),
            findViewById<Button>(R.id.option3)
        )
        options.forEach { Ui.styleButton(it) }

        fun show() {
            if (index >= questions.size) {
                progress.text = "Quiz complete 🎉"
                question.text = "$name, you scored $score / ${questions.size}!"
                options.forEachIndexed { i, b ->
                    b.text = if (i == 0) "↺ Play Again" else "—"
                    b.isEnabled = i == 0
                }
                return
            }
            val q = questions[index]
            progress.text = "Question ${index + 1} of ${questions.size}"
            question.text = q.text
            options.forEachIndexed { i, b -> b.text = q.options[i]; b.isEnabled = true }
            scoreView.text = "Score: $score"
        }
        options.forEachIndexed { i, b ->
            b.setOnClickListener {
                if (index >= questions.size) { index = 0; score = 0; show(); return@setOnClickListener }
                if (i == questions[index].answer) {
                    score++; Toast.makeText(this, "Correct! ✅", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Oops! ❌", Toast.LENGTH_SHORT).show()
                }
                index++; show()
            }
        }
        show()
    }
}
