package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.u6  reason: case insensitive filesystem */
public final class C6031u6 {
    public final long a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4575b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final String i;

    public C6031u6(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        C8255OooO0o0.OooOOO0(str, "impressionId");
        C8255OooO0o0.OooOOO0(str2, "placementType");
        C8255OooO0o0.OooOOO0(str3, "adType");
        C8255OooO0o0.OooOOO0(str4, "markupType");
        C8255OooO0o0.OooOOO0(str5, "creativeType");
        C8255OooO0o0.OooOOO0(str6, "metaDataBlob");
        C8255OooO0o0.OooOOO0(str7, "landingScheme");
        this.a = j;
        this.f4575b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = z;
        this.i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6031u6)) {
            return false;
        }
        C6031u6 u6Var = (C6031u6) obj;
        return this.a == u6Var.a && C8255OooO0o0.OooO0o(this.f4575b, u6Var.f4575b) && C8255OooO0o0.OooO0o(this.c, u6Var.c) && C8255OooO0o0.OooO0o(this.d, u6Var.d) && C8255OooO0o0.OooO0o(this.e, u6Var.e) && C8255OooO0o0.OooO0o(this.f, u6Var.f) && C8255OooO0o0.OooO0o(this.g, u6Var.g) && this.h == u6Var.h && C8255OooO0o0.OooO0o(this.i, u6Var.i);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(Long.hashCode(this.a) * 31, 31, this.f4575b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        boolean z = this.h;
        if (z) {
            z = true;
        }
        return this.i.hashCode() + ((HISPj7KHQ7 + (z ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LandingPageTelemetryMetaData(placementId=");
        sb.append(this.a);
        sb.append(", impressionId=");
        sb.append(this.f4575b);
        sb.append(", placementType=");
        sb.append(this.c);
        sb.append(", adType=");
        sb.append(this.d);
        sb.append(", markupType=");
        sb.append(this.e);
        sb.append(", creativeType=");
        sb.append(this.f);
        sb.append(", metaDataBlob=");
        sb.append(this.g);
        sb.append(", isRewarded=");
        sb.append(this.h);
        sb.append(", landingScheme=");
        return OooOOO0.OooO0OO(sb, this.i, ')');
    }
}
