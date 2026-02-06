package com.ironsource;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class dj {
    @NotNull
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4703b;
    @Nullable
    private final String c;

    public dj() {
        this((String) null, 0, (String) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ dj a(dj djVar, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = djVar.a;
        }
        if ((i2 & 2) != 0) {
            i = djVar.f4703b;
        }
        if ((i2 & 4) != 0) {
            str2 = djVar.c;
        }
        return djVar.a(str, i, str2);
    }

    public final int b() {
        return this.f4703b;
    }

    @Nullable
    public final String c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj)) {
            return false;
        }
        dj djVar = (dj) obj;
        return C8255OooO0o0.OooO0o(this.a, djVar.a) && this.f4703b == djVar.f4703b && C8255OooO0o0.OooO0o(this.c, djVar.c);
    }

    public final int f() {
        return this.f4703b;
    }

    public int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.f4703b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return Wja3o2vx62 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("InstanceInformation(instanceId=");
        sb.append(this.a);
        sb.append(", instanceType=");
        sb.append(this.f4703b);
        sb.append(", dynamicDemandSourceId=");
        return OooOOO0.OooO0OO(sb, this.c, ')');
    }

    public dj(@NotNull String str, int i, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "instanceId");
        this.a = str;
        this.f4703b = i;
        this.c = str2;
    }

    @NotNull
    public final dj a(@NotNull String str, int i, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "instanceId");
        return new dj(str, i, str2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj(String str, int i, String str2, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
