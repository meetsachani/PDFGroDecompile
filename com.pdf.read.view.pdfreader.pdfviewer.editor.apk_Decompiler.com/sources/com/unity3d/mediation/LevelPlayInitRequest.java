package com.unity3d.mediation;

import com.unity3d.mediation.LevelPlay;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayInitRequest {
    @NotNull
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f6902b;
    @NotNull
    private final List<LevelPlay.AdFormat> c;

    public static final class Builder {
        @NotNull
        private final String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private String f6903b;
        @Nullable
        private List<? extends LevelPlay.AdFormat> c;

        public Builder(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "appKey");
            this.a = str;
        }

        @NotNull
        public final LevelPlayInitRequest build() {
            String str = this.a;
            String str2 = this.f6903b;
            List list = this.c;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            return new LevelPlayInitRequest(str, str2, list, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final String getAppKey() {
            return this.a;
        }

        @NotNull
        public final Builder withLegacyAdFormats(@NotNull List<? extends LevelPlay.AdFormat> list) {
            C8255OooO0o0.OooOOO0(list, "legacyAdFormats");
            this.c = list;
            return this;
        }

        @NotNull
        public final Builder withUserId(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "userId");
            this.f6903b = str;
            return this;
        }
    }

    private LevelPlayInitRequest(String str, String str2, List<? extends LevelPlay.AdFormat> list) {
        this.a = str;
        this.f6902b = str2;
        this.c = list;
    }

    @NotNull
    public final String getAppKey() {
        return this.a;
    }

    @NotNull
    public final List<LevelPlay.AdFormat> getLegacyAdFormats() {
        return this.c;
    }

    @Nullable
    public final String getUserId() {
        return this.f6902b;
    }

    public /* synthetic */ LevelPlayInitRequest(String str, String str2, List list, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, list);
    }
}
