package com.unity3d.ironsourceads;

import com.unity3d.ironsourceads.IronSourceAds;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InitRequest {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<IronSourceAds.AdFormat> f6882b;
    @NotNull
    private final LogLevel c;

    public static final class Builder {
        @NotNull
        private final String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private List<? extends IronSourceAds.AdFormat> f6883b;
        @Nullable
        private LogLevel c;

        public Builder(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "appKey");
            this.a = str;
        }

        @NotNull
        public final InitRequest build() {
            String str = this.a;
            List list = this.f6883b;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            LogLevel logLevel = this.c;
            if (logLevel == null) {
                logLevel = LogLevel.NONE;
            }
            return new InitRequest(str, list, logLevel, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final String getAppKey() {
            return this.a;
        }

        @NotNull
        public final Builder withLegacyAdFormats(@NotNull List<? extends IronSourceAds.AdFormat> list) {
            C8255OooO0o0.OooOOO0(list, "legacyAdFormats");
            this.f6883b = list;
            return this;
        }

        @NotNull
        public final Builder withLogLevel(@NotNull LogLevel logLevel) {
            C8255OooO0o0.OooOOO0(logLevel, "logLevel");
            this.c = logLevel;
            return this;
        }
    }

    private InitRequest(String str, List<? extends IronSourceAds.AdFormat> list, LogLevel logLevel) {
        this.a = str;
        this.f6882b = list;
        this.c = logLevel;
    }

    @NotNull
    public final String getAppKey() {
        return this.a;
    }

    @NotNull
    public final List<IronSourceAds.AdFormat> getLegacyAdFormats() {
        return this.f6882b;
    }

    @NotNull
    public final LogLevel getLogLevel() {
        return this.c;
    }

    public /* synthetic */ InitRequest(String str, List list, LogLevel logLevel, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, list, logLevel);
    }
}
