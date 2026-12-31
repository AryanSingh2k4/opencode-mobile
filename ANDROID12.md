# Android 12 port of OpenCode Mobile v0.9.20

Based on upstream tag `android/v0.9.20` (commit `c0e28951`, version code `2110`). Debug builds retain the **OpenCode Dev** label and `.debug092` suffix from the v0.9.2 port. Installing over that build requires the same signing key.

This fork lowers the Android app's `minSdk` from 33 to 31 (Android 12 and 12L), so it installs on API 31 and 32 devices. The Samsung M31 build packages only `arm64-v8a`.

## What changed

| Area | Android 13+ | Android 12 |
|---|---|---|
| `minSdk` (`OpenCodePlugins.kt`) | 33 | 31 |
| AGSL shader visuals (voice orbs, connection scope, onboarding field, Catch Up field, reveal glow, working orb) | drawn | skipped (`AgslSupport.isAvailable`) |
| In-app Back handling for overlays | `OnBackInvokedDispatcher` | `OnBackPressedDispatcher` (`ActivityBack`) |
| Touch vibration attributes | `VibrationAttributes` | the vibrator's defaults (`TouchVibration`) |
| Per-app language | `LocaleManager` | follows the system language |
| Dictation language packs | on-device model install | system recognizer, current language |
| Reverse geocoding | `GeocodeListener` | blocking `getFromLocation` on IO |
| `readNBytes`, `URLEncoder/URLDecoder(Charset)` | used | replaced with API 1 equivalents |

## Checks

`.github/workflows/android12-build.yml` builds the debug APK, then runs `lintDebug` (which fails on any API 33+ call) and the unit tests.
It's the only workflow meant to run in this fork; upstream's `ci.yml` needs a Blacksmith runner.

## Not verified

The v0.9.20-based APK still needs a physical-device test. The earlier pre-v0.9.0 M31 APK was tested by the user, who reported that the app launches and most main features work, but performance is slow. This rebuild may behave differently. Voice calls, push notifications, and less-used paths have not been exhaustively verified.
