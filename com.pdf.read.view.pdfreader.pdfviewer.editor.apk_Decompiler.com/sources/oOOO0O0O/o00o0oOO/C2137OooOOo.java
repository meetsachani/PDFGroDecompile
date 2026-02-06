package oOOO0O0O.o00O0OOo;

import oOOO0O0O.o00O000.C1904Ooooo00;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.o00Oo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OOo.OooOOo  reason: case insensitive filesystem */
public final class C2137OooOOo {
    public final Object BsUTWEAMAI;
    public final C1904Ooooo00 DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final o00Oo0[] Wja3o2vx62;
    public final C2135OooOO0o[] eyd3OXAZgV;

    public C2137OooOOo(o00Oo0[] o00oo0Arr, C2135OooOO0o[] oooOO0oArr, C1904Ooooo00 ooooo00, OooOOO oooOOO) {
        C8253OooO0Oo.OooO0oo(o00oo0Arr.length == oooOO0oArr.length);
        this.Wja3o2vx62 = o00oo0Arr;
        this.eyd3OXAZgV = (C2135OooOO0o[]) oooOO0oArr.clone();
        this.DxDJysLV5r = ooooo00;
        this.BsUTWEAMAI = oooOOO;
        this.HISPj7KHQ7 = o00oo0Arr.length;
    }

    public final boolean HISPj7KHQ7(C2137OooOOo oooOOo, int i) {
        return oooOOo != null && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62[i], oooOOo.Wja3o2vx62[i]) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV[i], oooOOo.eyd3OXAZgV[i]);
    }

    public final boolean Wja3o2vx62(int i) {
        return this.Wja3o2vx62[i] != null;
    }
}
