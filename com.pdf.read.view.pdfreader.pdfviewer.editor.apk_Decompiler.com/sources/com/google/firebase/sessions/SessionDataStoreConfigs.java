package com.google.firebase.sessions;

import android.util.Base64;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class SessionDataStoreConfigs {
    @NotNull
    public static final SessionDataStoreConfigs INSTANCE = new SessionDataStoreConfigs();
    private static final String PROCESS_NAME;
    @NotNull
    private static final String SESSIONS_CONFIG_NAME;
    @NotNull
    private static final String SETTINGS_CONFIG_NAME;

    static {
        String encodeToString = Base64.encodeToString(C8337OooOOo0.ooOO(ProcessDetailsProvider.INSTANCE.getProcessName$com_google_firebase_firebase_sessions()), 10);
        PROCESS_NAME = encodeToString;
        SESSIONS_CONFIG_NAME = OooOOO0.OooO00o("firebase_session_", encodeToString, "_data");
        SETTINGS_CONFIG_NAME = OooOOO0.OooO00o("firebase_session_", encodeToString, "_settings");
    }

    private SessionDataStoreConfigs() {
    }

    @NotNull
    public final String getSESSIONS_CONFIG_NAME() {
        return SESSIONS_CONFIG_NAME;
    }

    @NotNull
    public final String getSETTINGS_CONFIG_NAME() {
        return SETTINGS_CONFIG_NAME;
    }
}
