package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.s;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class b {
    @NotNull
    private final s.d a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4928b;
    private final boolean c;
    private final boolean d;

    public b(@NotNull s.d dVar, boolean z, boolean z2, boolean z3) {
        C8255OooO0o0.OooOOO0(dVar, "sdkState");
        this.a = dVar;
        this.f4928b = z;
        this.c = z2;
        this.d = z3;
    }

    public static /* synthetic */ b a(b bVar, s.d dVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            dVar = bVar.a;
        }
        if ((i & 2) != 0) {
            z = bVar.f4928b;
        }
        if ((i & 4) != 0) {
            z2 = bVar.c;
        }
        if ((i & 8) != 0) {
            z3 = bVar.d;
        }
        return bVar.a(dVar, z, z2, z3);
    }

    public final boolean b() {
        return this.f4928b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    @NotNull
    public final s.d e() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.f4928b == bVar.f4928b && this.c == bVar.c && this.d == bVar.d;
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.c;
    }

    public final boolean h() {
        return this.f4928b;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z = this.f4928b;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        boolean z3 = this.c;
        if (z3) {
            z3 = true;
        }
        int i2 = (i + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.d;
        if (!z4) {
            z2 = z4;
        }
        return i2 + (z2 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdUnitInitStateInfo(sdkState=");
        sb.append(this.a);
        sb.append(", isRetryForMoreThan15Secs=");
        sb.append(this.f4928b);
        sb.append(", isDemandOnlyInitRequested=");
        sb.append(this.c);
        sb.append(", isAdUnitInitRequested=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.d, ')');
    }

    @NotNull
    public final b a(@NotNull s.d dVar, boolean z, boolean z2, boolean z3) {
        C8255OooO0o0.OooOOO0(dVar, "sdkState");
        return new b(dVar, z, z2, z3);
    }

    @NotNull
    public final s.d a() {
        return this.a;
    }
}
