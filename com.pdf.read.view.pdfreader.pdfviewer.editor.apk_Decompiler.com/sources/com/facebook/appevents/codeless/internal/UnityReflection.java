package com.facebook.appevents.codeless.internal;

import android.util.Log;
import java.lang.reflect.Method;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UnityReflection {
    @NotNull
    private static final String CAPTURE_VIEW_HIERARCHY_METHOD = "CaptureViewHierarchy";
    @NotNull
    private static final String EVENT_MAPPING_METHOD = "OnReceiveMapping";
    @NotNull
    private static final String FB_UNITY_GAME_OBJECT = "UnityFacebookSDKPlugin";
    @NotNull
    public static final UnityReflection INSTANCE = new Object();
    private static final String TAG = "com.facebook.appevents.codeless.internal.UnityReflection";
    @NotNull
    private static final String UNITY_PLAYER_CLASS = "com.unity3d.player.UnityPlayer";
    @NotNull
    private static final String UNITY_SEND_MESSAGE_METHOD = "UnitySendMessage";
    private static Class<?> unityPlayer;

    public static final void captureViewHierarchy() {
        sendMessage(FB_UNITY_GAME_OBJECT, CAPTURE_VIEW_HIERARCHY_METHOD, "");
    }

    public static final void sendEventMapping(@Nullable String str) {
        sendMessage(FB_UNITY_GAME_OBJECT, EVENT_MAPPING_METHOD, str);
    }

    public static final void sendMessage(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        Class<String> cls = String.class;
        try {
            if (unityPlayer == null) {
                INSTANCE.getClass();
                unityPlayer = Class.forName(UNITY_PLAYER_CLASS);
            }
            Class<?> cls2 = unityPlayer;
            if (cls2 != null) {
                Method method = cls2.getMethod(UNITY_SEND_MESSAGE_METHOD, new Class[]{cls, cls, cls});
                Class<?> cls3 = unityPlayer;
                if (cls3 != null) {
                    method.invoke(cls3, new Object[]{str, str2, str3});
                } else {
                    C8255OooO0o0.Ooooo00("unityPlayer");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("unityPlayer");
                throw null;
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to send message to Unity", e);
        }
    }
}
