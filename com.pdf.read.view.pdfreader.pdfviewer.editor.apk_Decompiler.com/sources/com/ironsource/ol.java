package com.ironsource;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ol {
    private final long a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5043b;
    private final boolean c;

    public ol(long j, long j2, boolean z) {
        this.a = j;
        this.f5043b = j2;
        this.c = z;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.f5043b;
    }

    public final boolean c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.f5043b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol)) {
            return false;
        }
        ol olVar = (ol) obj;
        return this.a == olVar.a && this.f5043b == olVar.f5043b && this.c == olVar.c;
    }

    public final boolean f() {
        return this.c;
    }

    public int hashCode() {
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(Long.hashCode(this.a) * 31, 31, this.f5043b);
        boolean z = this.c;
        if (z) {
            z = true;
        }
        return DxDJysLV5r + (z ? 1 : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LevelPlayBannerReloadAdUnitStrategyConfig(refreshInterval=");
        sb.append(this.a);
        sb.append(", visibilityCheckerInterval=");
        sb.append(this.f5043b);
        sb.append(", isAutoRefreshEnabled=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.c, ')');
    }

    @NotNull
    public final ol a(long j, long j2, boolean z) {
        return new ol(j, j2, z);
    }

    public static /* synthetic */ ol a(ol olVar, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = olVar.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = olVar.f5043b;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            z = olVar.c;
        }
        return olVar.a(j3, j4, z);
    }
}
