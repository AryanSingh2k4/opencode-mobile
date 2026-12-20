package ai.opencode.core.haptics

import android.os.Build
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.Vibrator

/**
 * Plays [effect] as touch feedback. Android 13+ (API 33) tags it with `VibrationAttributes`
 * (`USAGE_TOUCH`) so it follows the touch-feedback setting; Android 12 has no such API and plays
 * the effect with the vibrator's defaults.
 */
object TouchVibration {
    fun vibrate(vibrator: Vibrator, effect: VibrationEffect) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            vibrator.vibrate(effect, VibrationAttributes.createForUsage(VibrationAttributes.USAGE_TOUCH))
        } else {
            vibrator.vibrate(effect)
        }
    }
}
