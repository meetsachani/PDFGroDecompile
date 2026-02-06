package com.facebook.appevents.cloudbridge;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum AppEventType {
    MOBILE_APP_INSTALL,
    CUSTOM,
    OTHER;
    
    @NotNull
    public static final Companion Companion = null;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final AppEventType invoke(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "rawValue");
            return str.equals("MOBILE_APP_INSTALL") ? AppEventType.MOBILE_APP_INSTALL : str.equals("CUSTOM_APP_EVENTS") ? AppEventType.CUSTOM : AppEventType.OTHER;
        }
    }

    static {
        Companion = new Companion((C8263OyIbF7L6XB) null);
    }
}
