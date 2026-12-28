package module1.casestudy1.helloworldlinear

import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.abs

/** Swipe Cards: swipe left/right to change the card. */
class SwipeActivity : AppCompatActivity() {
    private data class Card(val emoji: String, val title: String, val text: String)
    private val cards = listOf(
        Card("🚀", "Swipe me!", "Swipe left or right on this card to see the next one."),
        Card("📐", "LinearLayout", "Stacks views in a row or column. Gravity and weights arrange them."),
        Card("🧭", "RelativeLayout", "Places views relative to the parent and to each other."),
        Card("🕸️", "ConstraintLayout", "Constraints on every side — flat, fast and flexible."),
        Card("🏆", "You did it!", "Three layouts, one Hello World. Case Study 1 complete!")
    )
    private var index = 0
    private var downX = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_swipe)
        Ui.setup(this)
        val card = findViewById<View>(R.id.contentCard)
        val emoji = findViewById<TextView>(R.id.swipeEmoji)
        val title = findViewById<TextView>(R.id.swipeTitle)
        val text = findViewById<TextView>(R.id.swipeText)
        val dots = findViewById<TextView>(R.id.swipeDots)

        fun show(dir: Int) {
            val c = cards[index]
            card.animate().translationX(dir * 60f).alpha(0.4f).setDuration(120).withEndAction {
                emoji.text = c.emoji; title.text = c.title; text.text = c.text
                dots.text = cards.indices.joinToString(" ") { if (it == index) "●" else "○" }
                card.translationX = -dir * 60f
                card.animate().translationX(0f).alpha(1f).setDuration(200).start()
            }.start()
        }
        card.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> downX = e.x
                MotionEvent.ACTION_UP -> {
                    val dx = e.x - downX
                    if (abs(dx) > 80) {
                        index = if (dx < 0) (index + 1) % cards.size
                                else (index - 1 + cards.size) % cards.size
                        show(if (dx < 0) 1 else -1)
                    }
                }
            }
            true
        }
    }
}
