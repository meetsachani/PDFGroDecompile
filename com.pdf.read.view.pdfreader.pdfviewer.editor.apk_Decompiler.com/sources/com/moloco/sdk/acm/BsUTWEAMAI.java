package com.moloco.sdk.acm;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI {
    @NotNull
    private final String key;
    @NotNull
    private final String value;

    public BsUTWEAMAI(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.key = str;
        this.value = str2;
    }

    public final String HISPj7KHQ7() {
        return this.key;
    }

    public final String Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.key, bsUTWEAMAI.key) && C8255OooO0o0.OooO0o(this.value, bsUTWEAMAI.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventTag(key=");
        sb.append(this.key);
        sb.append(", value=");
        return OooOOO0.OooO0OO(sb, this.value, ')');
    }
}
