package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.d3;
import com.ironsource.d9;
import com.ironsource.j1;
import com.ironsource.mediationsdk.l;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayAdSize {
    @NotNull
    public static final LevelPlayAdSize BANNER = new LevelPlayAdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, l.a, false, (LevelPlayAdSize) null, 16, (C8263OyIbF7L6XB) null);
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final LevelPlayAdSize LARGE = new LevelPlayAdSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90, l.f4958b, false, (LevelPlayAdSize) null, 16, (C8263OyIbF7L6XB) null);
    @NotNull
    public static final LevelPlayAdSize LEADERBOARD = new LevelPlayAdSize(l, 90, l.d, false, (LevelPlayAdSize) null, 16, (C8263OyIbF7L6XB) null);
    @NotNull
    public static final LevelPlayAdSize MEDIUM_RECTANGLE = new LevelPlayAdSize(300, k, l.g, false, (LevelPlayAdSize) null, 16, (C8263OyIbF7L6XB) null);
    private static final int f = 320;
    private static final int g = 50;
    private static final int h = 320;
    private static final int i = 90;
    private static final int j = 300;
    private static final int k = 250;
    private static final int l = 728;
    private static final int m = 90;
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private int f6900b;
    @Nullable
    private final String c;
    private final boolean d;
    @Nullable
    private final LevelPlayAdSize e;

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ LevelPlayAdSize createAdaptiveAdSize$default(Companion companion, Context context, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            return companion.createAdaptiveAdSize(context, num);
        }

        @NotNull
        public final LevelPlayAdSize createAdSize$mediationsdk_release(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, d9.h.O);
            int hashCode = str.hashCode();
            if (hashCode != -96588539) {
                if (hashCode != 72205083) {
                    if (hashCode != 446888797) {
                        if (hashCode == 1951953708 && str.equals(l.a)) {
                            return LevelPlayAdSize.BANNER;
                        }
                    } else if (str.equals(l.d)) {
                        return LevelPlayAdSize.LEADERBOARD;
                    }
                } else if (str.equals(l.f4958b)) {
                    return LevelPlayAdSize.LARGE;
                }
            } else if (str.equals(l.g)) {
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            }
            throw new IllegalArgumentException("Wrong Ad Size");
        }

        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
            C8255OooO0o0.OooOOO0(context, "context");
            return createAdaptiveAdSize$default(this, context, (Integer) null, 2, (Object) null);
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final LevelPlayAdSize createCustomBanner(int i, int i2) {
            return createCustomSize(i, i2);
        }

        @NotNull
        public final LevelPlayAdSize createCustomSize(int i, int i2) {
            return new LevelPlayAdSize(i, i2, l.f, false, (LevelPlayAdSize) null, 16, (C8263OyIbF7L6XB) null);
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer num) {
            C8255OooO0o0.OooOOO0(context, "context");
            return new d3(new j1()).a(context, num);
        }
    }

    public LevelPlayAdSize(int i2, int i3, @Nullable String str, boolean z, @Nullable LevelPlayAdSize levelPlayAdSize) {
        this.a = i2;
        this.f6900b = i3;
        this.c = str;
        this.d = z;
        this.e = levelPlayAdSize;
    }

    @NotNull
    public static final LevelPlayAdSize createAdSize$mediationsdk_release(@NotNull String str) {
        return Companion.createAdSize$mediationsdk_release(str);
    }

    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
        return Companion.createAdaptiveAdSize(context);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final LevelPlayAdSize createCustomBanner(int i2, int i3) {
        return Companion.createCustomBanner(i2, i3);
    }

    @NotNull
    public static final LevelPlayAdSize createCustomSize(int i2, int i3) {
        return Companion.createCustomSize(i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LevelPlayAdSize.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.unity3d.mediation.LevelPlayAdSize");
        LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
        return this.a == levelPlayAdSize.a && this.f6900b == levelPlayAdSize.f6900b && C8255OooO0o0.OooO0o(this.c, levelPlayAdSize.c);
    }

    @NotNull
    public final String getDescription() {
        return String.valueOf(this.c);
    }

    @Nullable
    public final LevelPlayAdSize getFallbackAdSize$mediationsdk_release() {
        return this.e;
    }

    public final int getHeight() {
        return this.f6900b;
    }

    public final int getWidth() {
        return this.a;
    }

    public int hashCode() {
        int i2 = ((this.a * 31) + this.f6900b) * 31;
        String str = this.c;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isAdaptive() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return this.c + ' ' + this.a + 'x' + this.f6900b;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LevelPlayAdSize(int i2, int i3, String str, boolean z, LevelPlayAdSize levelPlayAdSize, int i4, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(i2, i3, (i4 & 4) != 0 ? null : str, z, (i4 & 16) != 0 ? null : levelPlayAdSize);
    }

    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer num) {
        return Companion.createAdaptiveAdSize(context, num);
    }
}
