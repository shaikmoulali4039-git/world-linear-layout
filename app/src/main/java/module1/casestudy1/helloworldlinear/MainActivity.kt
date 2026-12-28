package module1.casestudy1.helloworldlinear

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Start screen: enter your name, then jump into the activities. */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Ui.setup(this)
        val input = findViewById<EditText>(R.id.nameInput)
        Ui.styleInput(input)
        val prefs = getSharedPreferences("settings", MODE_PRIVATE)
        input.setText(prefs.getString("name", ""))
        val start = findViewById<Button>(R.id.startButton)
        Ui.styleButton(start)
        start.setOnClickListener {
            val name = input.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name 🙂", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            prefs.edit().putString("name", name).apply()
            startActivity(Intent(this, HomeActivity::class.java).putExtra("name", name))
        }
    }
}
