package module1.casestudy1.helloworldlinear

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Home hub: choose Hello World, Tap Game, Quiz or Swipe Cards. */
class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        Ui.setup(this)
        val name = intent.getStringExtra("name") ?: "Friend"
        findViewById<TextView>(R.id.homeGreeting).text = "Hello, $name! 👋"
        fun go(id: Int, target: Class<*>) {
            val b = findViewById<Button>(id); Ui.styleButton(b)
            b.setOnClickListener { startActivity(Intent(this, target).putExtra("name", name)) }
        }
        go(R.id.helloButton, HelloActivity::class.java)
        go(R.id.tapButton, TapGameActivity::class.java)
        go(R.id.quizButton, QuizActivity::class.java)
        go(R.id.swipeButton, SwipeActivity::class.java)
    }
}
