package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.u9  reason: case insensitive filesystem */
public final class C6034u9 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4577b;
    public final SignalsConfig.NovatiqConfig c;

    public C6034u9(String str, String str2, SignalsConfig.NovatiqConfig novatiqConfig) {
        C8255OooO0o0.OooOOO0(str, "hyperId");
        C8255OooO0o0.OooOOO0(str2, "spHost");
        C8255OooO0o0.OooOOO0(novatiqConfig, "novatiqConfig");
        this.a = str;
        this.f4577b = str2;
        this.c = novatiqConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6034u9)) {
            return false;
        }
        C6034u9 u9Var = (C6034u9) obj;
        return C8255OooO0o0.OooO0o(this.a, u9Var.a) && "i6i".equals("i6i") && C8255OooO0o0.OooO0o(this.f4577b, u9Var.f4577b) && "inmobi".equals("inmobi") && C8255OooO0o0.OooO0o(this.c, u9Var.c);
    }

    public final int hashCode() {
        int hashCode = this.f4577b.hashCode();
        return this.c.hashCode() + ((((hashCode + (((this.a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098) * 31);
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.a + ", sspId=i6i, spHost=" + this.f4577b + ", pubId=inmobi, novatiqConfig=" + this.c + ')';
    }
}
