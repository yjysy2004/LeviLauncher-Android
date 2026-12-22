# LeviLauncher Unlocked 1.7.8 (feat/unlocked build)

- Source commit: `8a49f9da4ec0b3054e7f78da40cf149b64dda2dd`
- Upstream base: `LiteLDev/LeviLauncher-Android` `main` `b2be0e4`
- Build run: https://github.com/yjysy2004/LeviLauncher-Android/actions/runs/51037872750
- APK: `LeviLauncher-Unlocked-1.7.8.apk` (36,488,794 bytes)
- SHA-256: `1fd07aa52261fdd03ee9d207218dbbe2badbe99b690ba6bacc1e834621758dee`
- Package: `org.levimc.launcher`, versionName `1.7.8`, versionCode `62247049`, label `LeviLauncher Unlocked`

Changes vs upstream:

1. `PlayStoreValidator` returns `true` for `isMinecraftFromPlayStore`, `isMinecraftInstalled`, and `isLicenseVerified`, bypassing the launcher's Google Play install-source gate.
2. Update checks point at `yjysy2004/LeviLauncher-Android` instead of the official repo.
3. App label changed to `LeviLauncher Unlocked` in all locales.
4. CI is self-contained (no repo secrets): placeholder `google-services.json`, a compile-time Discord SDK shim in `tools/discord-sdk-shim`, and the real `libdiscord_partner_sdk.so` extracted from the public upstream v1.7.8 release APK during CI. Native libraries are compiled normally on the Actions runner.

Verified: Actions validate/build passed; `apksigner verify` v3 signature passed; `aapt2 dump badging` checked; jadx confirmed `PlayStoreValidator` always returns `true`. Not verified: real-device install/launch and Discord Rich Presence.

Note: the APK is signed by an ephemeral CI key; a later rebuild gets a new signature, so uninstall before upgrading unless a fixed keystore is configured.
