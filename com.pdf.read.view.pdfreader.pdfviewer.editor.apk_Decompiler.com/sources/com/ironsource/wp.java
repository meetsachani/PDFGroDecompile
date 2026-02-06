package com.ironsource;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class wp {
    private final boolean a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5327b;

    public wp() {
        this(false, 0, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ wp a(wp wpVar, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = wpVar.a;
        }
        if ((i2 & 2) != 0) {
            i = wpVar.f5327b;
        }
        return wpVar.a(z, i);
    }

    public final int b() {
        return this.f5327b;
    }

    public final int c() {
        return this.f5327b;
    }

    public final boolean d() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) obj;
        return this.a == wpVar.a && this.f5327b == wpVar.f5327b;
    }

    public int hashCode() {
        boolean z = this.a;
        if (z) {
            z = true;
        }
        return Integer.hashCode(this.f5327b) + ((z ? 1 : 0) * true);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("OpenUrlConfigurations(isImmersive=");
        sb.append(this.a);
        sb.append(", flags=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f5327b, ')');
    }

    public wp(boolean z, int i) {
        this.a = z;
        this.f5327b = i;
    }

    @NotNull
    public final wp a(boolean z, int i) {
        return new wp(z, i);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wp(boolean z, int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 805306368 : i);
    }

    public final boolean a() {
        return this.a;
    }
}
