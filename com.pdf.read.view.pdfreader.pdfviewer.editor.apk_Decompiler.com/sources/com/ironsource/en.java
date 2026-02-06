package com.ironsource;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class en {
    @NotNull
    private final ej a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4735b;
    private final long c;
    private final boolean d;
    private final boolean e;

    public en(@NotNull ej ejVar, @NotNull String str, long j, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(ejVar, "instanceType");
        C8255OooO0o0.OooOOO0(str, "adSourceNameForEvents");
        this.a = ejVar;
        this.f4735b = str;
        this.c = j;
        this.d = z;
        this.e = z2;
    }

    @NotNull
    public final ej a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f4735b;
    }

    public final long c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en)) {
            return false;
        }
        en enVar = (en) obj;
        return this.a == enVar.a && C8255OooO0o0.OooO0o(this.f4735b, enVar.f4735b) && this.c == enVar.c && this.d == enVar.d && this.e == enVar.e;
    }

    @NotNull
    public final String f() {
        return this.f4735b;
    }

    @NotNull
    public final ej g() {
        return this.a;
    }

    public final long h() {
        return this.c;
    }

    public int hashCode() {
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f4735b), 31, this.c);
        boolean z = this.d;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (DxDJysLV5r + (z ? 1 : 0)) * 31;
        boolean z3 = this.e;
        if (!z3) {
            z2 = z3;
        }
        return i + (z2 ? 1 : 0);
    }

    public final boolean i() {
        return this.e;
    }

    public final boolean j() {
        return this.d;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LoadTaskConfig(instanceType=");
        sb.append(this.a);
        sb.append(", adSourceNameForEvents=");
        sb.append(this.f4735b);
        sb.append(", loadTimeoutInMills=");
        sb.append(this.c);
        sb.append(", isOneFlow=");
        sb.append(this.d);
        sb.append(", isMultipleAdObjects=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.e, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en(ej ejVar, String str, long j, boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ejVar, str, j, z, (i & 16) != 0 ? true : z2);
    }

    @NotNull
    public final en a(@NotNull ej ejVar, @NotNull String str, long j, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(ejVar, "instanceType");
        C8255OooO0o0.OooOOO0(str, "adSourceNameForEvents");
        return new en(ejVar, str, j, z, z2);
    }

    public static /* synthetic */ en a(en enVar, ej ejVar, String str, long j, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            ejVar = enVar.a;
        }
        if ((i & 2) != 0) {
            str = enVar.f4735b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j = enVar.c;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = enVar.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = enVar.e;
        }
        return enVar.a(ejVar, str2, j2, z3, z2);
    }
}
