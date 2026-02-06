package com.ironsource.mediationsdk;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ISContainerParams {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4915b;

    public ISContainerParams(int i, int i2) {
        this.a = i;
        this.f4915b = i2;
    }

    public static /* synthetic */ ISContainerParams copy$default(ISContainerParams iSContainerParams, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = iSContainerParams.a;
        }
        if ((i3 & 2) != 0) {
            i2 = iSContainerParams.f4915b;
        }
        return iSContainerParams.copy(i, i2);
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.f4915b;
    }

    @NotNull
    public final ISContainerParams copy(int i, int i2) {
        return new ISContainerParams(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ISContainerParams)) {
            return false;
        }
        ISContainerParams iSContainerParams = (ISContainerParams) obj;
        return this.a == iSContainerParams.a && this.f4915b == iSContainerParams.f4915b;
    }

    public final int getHeight() {
        return this.f4915b;
    }

    public final int getWidth() {
        return this.a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f4915b) + (Integer.hashCode(this.a) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ISContainerParams(width=");
        sb.append(this.a);
        sb.append(", height=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f4915b, ')');
    }
}
