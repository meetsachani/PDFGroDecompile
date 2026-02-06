package oOOO0O0O.oO0ooO00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0ooO00.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8702OyIbF7L6XB extends C8694Ooooo0o {
    public static final C8702OyIbF7L6XB HISPj7KHQ7 = new C8694Ooooo0o(C8646OooO00o.HISPj7KHQ7);

    public final int DxDJysLV5r(Object obj) {
        byte[] bArr = (byte[]) obj;
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        return bArr.length;
    }

    public final Object OooO00o() {
        return new byte[0];
    }

    public final void OooO0O0(C8535Wja3o2vx62 wja3o2vx62, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "encoder");
        C8255OooO0o0.OooOOO0(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            wja3o2vx62.OooO(getDescriptor(), i2, bArr[i2]);
        }
    }

    public final void R7N8DF4OVS(C8534HISPj7KHQ7 hISPj7KHQ7, int i, Object obj, boolean z) {
        C8704SJowARcXwM sJowARcXwM = (C8704SJowARcXwM) obj;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "builder");
        sJowARcXwM.BsUTWEAMAI(hISPj7KHQ7.OooOOo0(getDescriptor(), i));
    }

    public final Object cWbN6pumKk(Object obj) {
        byte[] bArr = (byte[]) obj;
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        return new C8704SJowARcXwM(bArr);
    }
}
