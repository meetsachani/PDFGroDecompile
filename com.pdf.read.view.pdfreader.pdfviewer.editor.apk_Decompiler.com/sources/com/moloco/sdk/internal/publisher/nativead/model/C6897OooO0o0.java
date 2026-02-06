package com.moloco.sdk.internal.publisher.nativead.model;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.publisher.nativead.model.OooO0o0  reason: case insensitive filesystem */
public final class C6897OooO0o0 {
    public final List BsUTWEAMAI;
    public final Map DxDJysLV5r;
    public final Map HISPj7KHQ7;
    public final Map Wja3o2vx62;
    public final Map eyd3OXAZgV;

    public C6897OooO0o0(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4, ArrayList arrayList) {
        this.HISPj7KHQ7 = linkedHashMap;
        this.Wja3o2vx62 = linkedHashMap2;
        this.eyd3OXAZgV = linkedHashMap3;
        this.DxDJysLV5r = linkedHashMap4;
        this.BsUTWEAMAI = arrayList;
        HISPj7KHQ7.Wja3o2vx62(new d$a(this));
    }

    public final String HISPj7KHQ7(int i) {
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.HISPj7KHQ7.get(Integer.valueOf(i));
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.Wja3o2vx62;
        }
        return null;
    }

    public final Uri Wja3o2vx62(int i) {
        OooO00o oooO00o = (OooO00o) this.Wja3o2vx62.get(Integer.valueOf(i));
        if (oooO00o != null) {
            return oooO00o.Wja3o2vx62;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6897OooO0o0)) {
            return false;
        }
        C6897OooO0o0 oooO0o0 = (C6897OooO0o0) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0o0.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooO0o0.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooO0o0.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooO0o0.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oooO0o0.BsUTWEAMAI);
    }

    public final int hashCode() {
        int hashCode = this.Wja3o2vx62.hashCode();
        int hashCode2 = this.eyd3OXAZgV.hashCode();
        int hashCode3 = this.DxDJysLV5r.hashCode();
        return this.BsUTWEAMAI.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.HISPj7KHQ7.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PreparedNativeAssets(data=" + this.HISPj7KHQ7 + ", images=" + this.Wja3o2vx62 + ", titles=" + this.eyd3OXAZgV + ", videos=" + this.DxDJysLV5r + ", failedAssets=" + this.BsUTWEAMAI + ')';
    }
}
