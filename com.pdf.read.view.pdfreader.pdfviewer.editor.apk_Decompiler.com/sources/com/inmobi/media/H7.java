package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.json.JSONObject;

public final class H7 extends D7 implements Iterable, C8271HISPj7KHQ7 {
    public final ArrayList A;
    public int B;
    public final boolean C;
    public final boolean D;
    public final int x;
    public long y;
    public final byte z;

    public /* synthetic */ H7(String str, String str2, E7 e7, String str3, JSONObject jSONObject, byte b2) {
        this(str, str2, e7, new ArrayList(), str3, jSONObject, b2);
    }

    public final void a(D7 d7) {
        C8255OooO0o0.OooOOO0(d7, "child");
        int i = this.B;
        if (i < this.x) {
            this.B = i + 1;
            this.A.add(d7);
        }
    }

    public final Iterator iterator() {
        return new G7(this);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public H7(String str, String str2, E7 e7, List list, String str3, JSONObject jSONObject, byte b2) {
        super(str, str2, "CONTAINER", e7, list);
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(e7, "assetStyle");
        C8255OooO0o0.OooOOO0(list, "trackers");
        C8255OooO0o0.OooOOO0(str3, "interactionMode");
        C8255OooO0o0.OooOOO0(jSONObject, "rawAssetJson");
        this.x = 16;
        this.z = b2;
        this.A = new ArrayList();
        this.g = str3;
        this.C = "root".equalsIgnoreCase(str2);
        this.D = "card_scrollable".equalsIgnoreCase(str2);
    }
}
