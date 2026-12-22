# LeviLauncher Unlocked 1.7.8 (feat/unlocked build)

- Build commit: `639e66fb547bf86439b213b8d5f23c5ba86b766c`
- Upstream base: `LiteLDev/LeviLauncher-Android` `main` `b2be0e4`
- Build run: https://github.com/yjysy2004/LeviLauncher-Android/actions/runs/51047204111
- APK: `LeviLauncher-Unlocked-1.7.8.apk` (36,488,794 bytes)
- SHA-256: `4b2e5873f43a2ebe0aa9059e8598b86508e4c3432dac0be114ed5a11d1d866d0`
- Package: `org.levimc.launcher`, versionName `1.7.8`, versionCode `62249873`, label `LeviLauncher`

Changes vs upstream (only 3 source/config files plus this `dist/`):
1. `PlayStoreValidator`: `isMinecraftFromPlayStore`, `isMinecraftInstalled`, and `isLicenseVerified` return `true`, bypassing the launcher's Google Play install-source gate.
2. `discord.properties`: `application_id=0` disables Discord Rich Presence. The proprietary Discord Social SDK AAR is not available; the previous shim crashed in the `DiscordPresence` thread (`JNI_OnLoad` looking up missing `com.discord.socialsdk.AuthenticationClientCallback`). Disabling the integration is upstream's supported way to avoid loading it.
3. `.github/workflows/unlocked.yml` (new; upstream `android.yml` untouched): secret-free build with placeholder `google-services.json`, an inline compile-time `DiscordSocialSdkInit` shell plus the real `libdiscord_partner_sdk.so` extracted from the public upstream v1.7.8 release APK for `libgxcore.so`'s NEEDED dependency, a Maven Central mirror init script to avoid runner 429s, and normal CMake native compilation on the runner.

All other upstream files (app name, release updater, locale strings) are unchanged for easy future merges.

Verified: Actions `Unlocked CI` build passed in 8m18s; `apksigner verify` v3 passed (ephemeral RSA-2048 key, CN=LeviLauncher Unlocked, cert SHA-256 `21a957f1f76ecc19d7480df5b6f39ba745aee5f22a90f681f974c6f7cd578649`); `aapt2 dump badging` checked; jadx confirmed `PlayStoreValidator` always returns `true` and `DiscordPresence.isConfigured()` returns `false`. Not verified: real-device install/launch. A later CI rebuild uses a new signing key, so uninstall before upgrading unless a fixed keystore is configured.
