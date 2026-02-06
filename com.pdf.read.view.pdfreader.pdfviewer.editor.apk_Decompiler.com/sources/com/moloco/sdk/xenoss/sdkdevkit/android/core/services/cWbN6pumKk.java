package com.moloco.sdk.xenoss.sdkdevkit.android.core.services;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class cWbN6pumKk {
    public final float HISPj7KHQ7;
    public final float Wja3o2vx62;

    public cWbN6pumKk(float f, float f2) {
        this.HISPj7KHQ7 = f;
        this.Wja3o2vx62 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        return Float.compare(this.HISPj7KHQ7, cwbn6pumkk.HISPj7KHQ7) == 0 && Float.compare(this.Wja3o2vx62, cwbn6pumkk.Wja3o2vx62) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.Wja3o2vx62) + (Float.hashCode(this.HISPj7KHQ7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Size(widthDp=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", heightDp=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.Wja3o2vx62, ')');
    }
}
