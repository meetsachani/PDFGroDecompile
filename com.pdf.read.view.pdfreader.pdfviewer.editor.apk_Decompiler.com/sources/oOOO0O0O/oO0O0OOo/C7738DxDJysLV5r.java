package oOOO0O0O.oO0O0ooO;

import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oO0O0ooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7738DxDJysLV5r extends C7743SJowARcXwM {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C7738DxDJysLV5r() {
        /*
            r2 = this;
            int r0 = oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV.HISPj7KHQ7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = oOOO0O0O.oO0O0ooO.C7744Wja3o2vx62.HISPj7KHQ7()
            java.lang.String r1 = "pool"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r2.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r.<init>():void");
    }

    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            append(0, 4, "null");
        } else {
            append(0, charSequence.length(), charSequence);
        }
        return this;
    }

    public final C7737BsUTWEAMAI o000000() {
        int OooOoOO = OooOoOO();
        C7750eyd3OXAZgV Oooo0o0 = Oooo0o0();
        if (Oooo0o0 != null) {
            return new C7737BsUTWEAMAI(Oooo0o0, (long) OooOoOO, OooOOO());
        }
        int i = C7737BsUTWEAMAI.o0000OO0;
        return C7737BsUTWEAMAI.Empty;
    }

    /* renamed from: o0O0O00 */
    public final C7738DxDJysLV5r append(int i, int i2, CharSequence charSequence) {
        if (charSequence == null) {
            return o0Oo0oo(i, i2);
        }
        C9591OooOO0o.OoooO0O(this, charSequence, i, i2, eyd3OXAZgV.HISPj7KHQ7);
        return this;
    }

    public final /* bridge */ /* synthetic */ C7738DxDJysLV5r o0Oo0oo(int i, int i2) {
        return append(i, i2, "null");
    }

    public final String toString() {
        return "BytePacketBuilder[0x" + hashCode() + ']';
    }

    public final Appendable append(char c) {
        DxDJysLV5r(c);
        return this;
    }
}
