package module1.casestudy1.helloworldlinear

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/**
 * Case Study 1 core screen: "Hello World" in LinearLayout.
 * The Button changes the TextView text on every tap.
 */
class HelloActivity : AppCompatActivity() {
    private val greetings = listOf(
        R.string.greeting_1, R.string.greeting_2, R.string.greeting_3,
        R.string.greeting_4, R.string.greeting_5
    )
    private var index = 0
    private var taps = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_hello)
        Ui.setup(this)
        val name = intent.getStringExtra("name") ?: "Vishal"
        val hello = findViewById<TextView>(R.id.helloText)
        val counter = findViewById<TextView>(R.id.counterText)
        val button = findViewById<Button>(R.id.changeButton)
        Ui.styleButton(button)
        button.setOnClickListener {
            index = (index + 1) % greetings.size
            taps++
            hello.animate().alpha(0f).translationY(-14f).setDuration(140).withEndAction {
                hello.text = getString(greetings[index]).replace("Vishal", name)
                hello.translationY = 14f
                hello.animate().alpha(1f).translationY(0f).setDuration(220).start()
            }.start()
            counter.text = getString(R.string.counter_text, taps)
            Toast.makeText(this, hello.text, Toast.LENGTH_SHORT).show()
        }
    }
}
