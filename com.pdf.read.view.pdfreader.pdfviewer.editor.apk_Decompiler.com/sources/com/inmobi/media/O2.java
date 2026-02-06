package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class O2 {
    public final Config a;

    /* renamed from: b  reason: collision with root package name */
    public final J2 f4396b;

    public O2(Config config, J2 j2) {
        C8255OooO0o0.OooOOO0(config, "config");
        this.a = config;
        this.f4396b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O2)) {
            return false;
        }
        O2 o2 = (O2) obj;
        return C8255OooO0o0.OooO0o(this.a, o2.a) && C8255OooO0o0.OooO0o(this.f4396b, o2.f4396b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        J2 j2 = this.f4396b;
        return hashCode + (j2 == null ? 0 : j2.hashCode());
    }

    public final String toString() {
        return "ConfigFetchInputs(config=" + this.a + ", listener=" + this.f4396b + ')';
    }
}
