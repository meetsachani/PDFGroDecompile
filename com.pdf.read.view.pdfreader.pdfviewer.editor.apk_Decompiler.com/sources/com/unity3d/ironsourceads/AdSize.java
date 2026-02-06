package com.unity3d.ironsourceads;

import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class AdSize {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6881b;
    @NotNull
    private final String c;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AdSize banner() {
            return new AdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, l.a, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final AdSize large() {
            return new AdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90, l.f4958b, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final AdSize leaderboard() {
            return new AdSize(728, 90, l.d, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final AdSize mediumRectangle() {
            return new AdSize(LogSeverity.NOTICE_VALUE, 250, l.g, (C8263OyIbF7L6XB) null);
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    private AdSize(int i, int i2, String str) {
        this.a = i;
        this.f6881b = i2;
        this.c = str;
    }

    @NotNull
    public static final AdSize banner() {
        return Companion.banner();
    }

    @NotNull
    public static final AdSize large() {
        return Companion.large();
    }

    @NotNull
    public static final AdSize leaderboard() {
        return Companion.leaderboard();
    }

    @NotNull
    public static final AdSize mediumRectangle() {
        return Companion.mediumRectangle();
    }

    public final int getHeight() {
        return this.f6881b;
    }

    @NotNull
    public final String getSizeDescription() {
        return this.c;
    }

    public final int getWidth() {
        return this.a;
    }

    public /* synthetic */ AdSize(int i, int i2, String str, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(i, i2, str);
    }
}
