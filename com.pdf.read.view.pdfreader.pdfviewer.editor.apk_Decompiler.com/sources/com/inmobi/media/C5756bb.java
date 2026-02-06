package com.inmobi.media;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.bb  reason: case insensitive filesystem */
public final class C5756bb {
    public final Y a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4466b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final boolean g;
    public final int h;
    public final R0 i;
    public final C5801eb j;

    public C5756bb(Y y, String str, String str2, int i2, String str3, String str4, boolean z, int i3, R0 r0, C5801eb ebVar) {
        C8255OooO0o0.OooOOO0(y, "placement");
        C8255OooO0o0.OooOOO0(str, "markupType");
        C8255OooO0o0.OooOOO0(str2, "telemetryMetadataBlob");
        C8255OooO0o0.OooOOO0(str3, "creativeType");
        C8255OooO0o0.OooOOO0(str4, "creativeId");
        C8255OooO0o0.OooOOO0(r0, "adUnitTelemetryData");
        C8255OooO0o0.OooOOO0(ebVar, "renderViewTelemetryData");
        this.a = y;
        this.f4466b = str;
        this.c = str2;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = i3;
        this.i = r0;
        this.j = ebVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5756bb)) {
            return false;
        }
        C5756bb bbVar = (C5756bb) obj;
        return C8255OooO0o0.OooO0o(this.a, bbVar.a) && C8255OooO0o0.OooO0o(this.f4466b, bbVar.f4466b) && C8255OooO0o0.OooO0o(this.c, bbVar.c) && this.d == bbVar.d && C8255OooO0o0.OooO0o(this.e, bbVar.e) && C8255OooO0o0.OooO0o(this.f, bbVar.f) && this.g == bbVar.g && this.h == bbVar.h && C8255OooO0o0.OooO0o(this.i, bbVar.i) && C8255OooO0o0.OooO0o(this.j, bbVar.j);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.d, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f4466b), 31, this.c), 31), 31, this.e), 31, this.f);
        boolean z = this.g;
        if (z) {
            z = true;
        }
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.h, (HISPj7KHQ7 + (z ? 1 : 0)) * 31, 31);
        return Integer.hashCode(this.j.a) + ((this.i.hashCode() + Wja3o2vx62) * 31);
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.a + ", markupType=" + this.f4466b + ", telemetryMetadataBlob=" + this.c + ", internetAvailabilityAdRetryCount=" + this.d + ", creativeType=" + this.e + ", creativeId=" + this.f + ", isRewarded=" + this.g + ", adIndex=" + this.h + ", adUnitTelemetryData=" + this.i + ", renderViewTelemetryData=" + this.j + ')';
    }
}
