package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.FacebookSdk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum LoginTargetApp {
    FACEBOOK(AccessToken.DEFAULT_GRAPH_DOMAIN),
    INSTAGRAM(FacebookSdk.INSTAGRAM);
    
    @NotNull
    public static final Companion Companion = null;
    @NotNull
    private final String targetApp;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final LoginTargetApp fromString(@Nullable String str) {
            for (LoginTargetApp loginTargetApp : LoginTargetApp.values()) {
                if (C8255OooO0o0.OooO0o(loginTargetApp.toString(), str)) {
                    return loginTargetApp;
                }
            }
            return LoginTargetApp.FACEBOOK;
        }
    }

    static {
        Companion = new Companion((C8263OyIbF7L6XB) null);
    }

    private LoginTargetApp(String str) {
        this.targetApp = str;
    }

    @NotNull
    public static final LoginTargetApp fromString(@Nullable String str) {
        return Companion.fromString(str);
    }

    @NotNull
    public String toString() {
        return this.targetApp;
    }
}
