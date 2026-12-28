package module1.casestudy1.helloworldlinear

import android.animation.ArgbEvaluator
import android.animation.ValueAnimator
import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/** Shared styling for every screen of the LinearLayout app. */
object Ui {
    const val C1 = "#4F46E5"
    const val C2 = "#9333EA"

    fun setup(activity: Activity) {
        ViewCompat.setOnApplyWindowInsetsListener(activity.findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val p = dp(activity, 20)
            v.setPadding(bars.left + p, bars.top + p, bars.right + p, bars.bottom + p)
            insets
        }
        styleHeader(activity)
        styleCard(activity)
        animateIn(activity)
    }

    private fun styleHeader(activity: Activity) {
        val header = activity.findViewById<View>(R.id.headerCard) ?: return
        val grad = GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.parseColor(C1), Color.parseColor(C2))
        ).apply { cornerRadius = dp(activity, 28).toFloat() }
        header.background = grad
        ValueAnimator.ofObject(ArgbEvaluator(), Color.parseColor(C2), Color.parseColor(C1)).apply {
            duration = 3200; repeatCount = ValueAnimator.INFINITE; repeatMode = ValueAnimator.REVERSE
            addUpdateListener { grad.colors = intArrayOf(Color.parseColor(C1), it.animatedValue as Int) }
            start()
        }
        activity.findViewById<TextView>(R.id.chipText)?.background = GradientDrawable().apply {
            setColor(Color.argb(64, 255, 255, 255)); cornerRadius = dp(activity, 20).toFloat()
            setStroke(dp(activity, 1), Color.argb(120, 255, 255, 255))
        }
    }

    private fun styleCard(activity: Activity) {
        activity.findViewById<View>(R.id.contentCard)?.background = GradientDrawable().apply {
            setColor(Color.WHITE); cornerRadius = dp(activity, 28).toFloat()
            setStroke(dp(activity, 1), Color.parseColor("#E3E8F7"))
        }
    }

    fun styleButton(button: Button) {
        button.background = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            intArrayOf(Color.parseColor(C1), Color.parseColor(C2))
        ).apply { cornerRadius = dp(button.context, 16).toFloat() }
        button.setOnTouchListener { v, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(90).start()
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                    v.animate().scaleX(1f).scaleY(1f).setDuration(140).start()
            }
            false
        }
    }

    fun styleInput(view: View) {
        view.background = GradientDrawable().apply {
            setColor(Color.parseColor("#F8FAFF")); cornerRadius = dp(view.context, 16).toFloat()
            setStroke(dp(view.context, 1), Color.parseColor("#D0D5DD"))
        }
    }

    private fun animateIn(activity: Activity) {
        listOf(R.id.headerCard, R.id.contentCard).forEachIndexed { i, id ->
            val v = activity.findViewById<View>(id) ?: return@forEachIndexed
            v.alpha = 0f; v.translationY = 42f
            v.animate().alpha(1f).translationY(0f).setStartDelay(120L * i)
                .setDuration(520).setInterpolator(DecelerateInterpolator()).start()
        }
    }

    fun dp(context: android.content.Context, v: Int): Int = (v * context.resources.displayMetrics.density).toInt()
}
