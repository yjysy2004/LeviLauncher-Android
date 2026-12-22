package com.discord.socialsdk;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.discord.org.webrtc.ContextUtils;

/**
 * Minimal compile-time replacement for Discord's proprietary Social SDK init class.
 * Matches the original class observed in upstream APK builds so the real
 * libdiscord_partner_sdk.so (taken from a public upstream release) can still be
 * loaded by this fork's build.
 */
public class DiscordSocialSdkInit {
    private static Activity engineActivity;

    static {
        Log.d("DiscordSocialSdk", "Loading native library");
        System.loadLibrary("discord_partner_sdk");
    }

    public DiscordSocialSdkInit() {}

    public static Context getApplicationContext() {
        return engineActivity.getApplicationContext();
    }

    public static Activity getEngineActivity() {
        return engineActivity;
    }

    private static native void nativeSetContext(Context context);

    public static void setEngineActivity(Activity activity) {
        engineActivity = activity;
        Context context = activity.getApplicationContext();
        ContextUtils.initialize(context);
        nativeSetContext(context);
    }
}
