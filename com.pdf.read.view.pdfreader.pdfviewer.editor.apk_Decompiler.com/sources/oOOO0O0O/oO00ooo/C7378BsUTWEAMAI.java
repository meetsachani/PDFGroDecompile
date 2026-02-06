package oOOO0O0O.oO00Ooo;

import oOOO0O0O.oO00OooO.C7395SJowARcXwM;
import oOOO0O0O.oO00OooO.C7397cWbN6pumKk;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00Ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7378BsUTWEAMAI implements C7398eyd3OXAZgV {
    private C7397cWbN6pumKk mediaBox;
    private final C9556DxDJysLV5r page;
    private C7383OyIbF7L6XB pageResources;
    private C7382OooO0O0 resourceCache;

    public C7378BsUTWEAMAI(C7397cWbN6pumKk cwbn6pumkk) {
        C9556DxDJysLV5r dxDJysLV5r = new C9556DxDJysLV5r();
        this.page = dxDJysLV5r;
        dxDJysLV5r.o000OO(C9559OooO00o.o00OO0, C9559OooO00o.o00O0);
        dxDJysLV5r.o0000O0O(C9559OooO00o.o00, cwbn6pumkk);
    }

    public final void BsUTWEAMAI(C7395SJowARcXwM sJowARcXwM) {
        this.page.o0000O0O(C9559OooO00o.o000O0Oo, sJowARcXwM);
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.page;
    }

    public final C9556DxDJysLV5r HISPj7KHQ7() {
        return this.page;
    }

    public final void R7N8DF4OVS(C7383OyIbF7L6XB oyIbF7L6XB) {
        this.pageResources = oyIbF7L6XB;
        this.page.o0000O0O(C9559OooO00o.o00O0OoO, oyIbF7L6XB);
    }

    public final C7383OyIbF7L6XB Wja3o2vx62() {
        if (this.pageResources == null) {
            C9574Wja3o2vx62 BsUTWEAMAI = C7385SJowARcXwM.BsUTWEAMAI(C9559OooO00o.o00O0OoO, this.page);
            if (BsUTWEAMAI instanceof C9556DxDJysLV5r) {
                this.pageResources = new C7383OyIbF7L6XB((C9556DxDJysLV5r) BsUTWEAMAI, this.resourceCache);
            }
        }
        return this.pageResources;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7378BsUTWEAMAI) && ((C7378BsUTWEAMAI) obj).page == this.page;
    }

    public final boolean eyd3OXAZgV() {
        C9574Wja3o2vx62 o000oOoO = this.page.o000oOoO(C9559OooO00o.o000O0Oo);
        if (o000oOoO instanceof C9566OooO0oo) {
            return ((C9566OooO0oo) o000oOoO).o0000OO0.size() > 0;
        }
        if (o000oOoO instanceof C9557HISPj7KHQ7) {
            return ((C9557HISPj7KHQ7) o000oOoO).size() > 0;
        }
        return false;
    }

    public final int hashCode() {
        return this.page.hashCode();
    }

    public C7378BsUTWEAMAI(C9556DxDJysLV5r dxDJysLV5r) {
        this.page = dxDJysLV5r;
    }

    public C7378BsUTWEAMAI(C9556DxDJysLV5r dxDJysLV5r, C7382OooO0O0 oooO0O0) {
        this.page = dxDJysLV5r;
        this.resourceCache = oooO0O0;
    }
}
