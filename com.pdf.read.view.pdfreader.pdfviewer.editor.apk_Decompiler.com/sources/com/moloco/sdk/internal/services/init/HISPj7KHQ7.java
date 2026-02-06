package com.moloco.sdk.internal.services.init;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;

    public HISPj7KHQ7(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(str2, "mediation");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
    }

    public final String HISPj7KHQ7() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.HISPj7KHQ7);
        sb.append("___");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.Wja3o2vx62, "___v0");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, hISPj7KHQ7.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, hISPj7KHQ7.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheKey(appKey=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", mediation=");
        return OooOOO0.OooO0OO(sb, this.Wja3o2vx62, ')');
    }
}
