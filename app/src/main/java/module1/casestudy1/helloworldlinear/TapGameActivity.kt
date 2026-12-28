package module1.casestudy1.helloworldlinear

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Tap Game: N taps in 10 seconds — the status text changes as you climb. */
class TapGameActivity : AppCompatActivity() {
    private var taps = 0
    private var running = false
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tap)
        Ui.setup(this)
        val name = intent.getStringExtra("name") ?: "Friend"
        val count = findViewById<TextView>(R.id.tapCount)
        val status = findViewById<TextView>(R.id.tapStatus)
        val progress = findViewById<ProgressBar>(R.id.tapProgress)
        val pad = findViewById<Button>(R.id.tapPad)
        val reset = findViewById<Button>(R.id.tapReset)
        Ui.styleButton(pad); Ui.styleButton(reset)

        fun rank(): String = when {
            taps >= 60 -> "LEGENDARY, $name! 🏆"
            taps >= 45 -> "Super fast fingers! 🔥"
            taps >= 30 -> "Great speed! ⚡"
            taps >= 15 -> "Nice tapping! 👍"
            else -> "Keep going, $name! 💪"
        }

        pad.setOnClickListener {
            if (!running) {
                running = true
                timer = object : CountDownTimer(10_000, 100) {
                    override fun onTick(ms: Long) {
                        status.text = "⏱ ${ms / 1000 + 1}s left — ${rank()}"
                    }
                    override fun onFinish() {
                        running = false
                        status.text = "Time up! $taps taps — ${rank()}"
                        pad.isEnabled = false
                    }
                }.start()
            }
            taps++
            count.text = taps.toString()
            progress.progress = taps.coerceAtMost(50)
            count.animate().scaleX(1.12f).scaleY(1.12f).setDuration(60)
                .withEndAction { count.animate().scaleX(1f).scaleY(1f).setDuration(60).start() }.start()
        }
        reset.setOnClickListener {
            timer?.cancel(); running = false; taps = 0
            count.text = "0"; progress.progress = 0; pad.isEnabled = true
            status.text = "Tap the big button as many times as you can in 10 seconds!"
        }
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }
}
