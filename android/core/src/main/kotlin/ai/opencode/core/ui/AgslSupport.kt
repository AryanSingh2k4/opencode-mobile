package ai.opencode.core.ui

import android.os.Build

/**
 * AGSL (`android.graphics.RuntimeShader`) exists from Android 13 (API 33). The app's minSdk is 31
 * (Android 12), where the shader-driven decorations (orbs, scopes, onboarding field, reveal glow)
 * are skipped rather than drawn. Every `RuntimeShader` construction must sit behind this check.
 */
object AgslSupport {
    val isAvailable: Boolean get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
}
