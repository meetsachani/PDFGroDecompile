package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.za  reason: case insensitive filesystem */
public final class C6105za {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4600b;

    public C6105za(byte b2, String str) {
        C8255OooO0o0.OooOOO0(str, "assetUrl");
        this.a = b2;
        this.f4600b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6105za)) {
            return false;
        }
        C6105za zaVar = (C6105za) obj;
        return this.a == zaVar.a && C8255OooO0o0.OooO0o(this.f4600b, zaVar.f4600b);
    }

    public final int hashCode() {
        return this.f4600b.hashCode() + (Byte.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RawAsset(mRawAssetType=");
        sb.append(this.a);
        sb.append(", assetUrl=");
        return OooOOO0.OooO0OO(sb, this.f4600b, ')');
    }
}
