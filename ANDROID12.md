# Android 12 port

This fork lowers the Android app's `minSdk` from 33 to 31 (Android 12 and 12L), so it installs on API 31 and 32 devices.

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

The APK has not been run on an Android 12 device or emulator. Lint and unit tests pass, but runtime behaviour on API 31 is untested.
