package com.inmobi.media;

import java.util.BitSet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r4  reason: case insensitive filesystem */
public abstract class C5987r4 {
    public final Y1 a;

    public C5987r4(String str) {
        C8255OooO0o0.OooOOO0(str, "b64feature");
        Y1 y1 = new Y1();
        this.a = y1;
        y1.a(str);
    }

    public final boolean a(boolean z) {
        BitSet bitSet = this.a.a;
        return bitSet != null ? bitSet.get(0) : z;
    }
}
