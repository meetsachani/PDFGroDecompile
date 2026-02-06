package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo0o  reason: case insensitive filesystem */
public class C8850Oooo0o extends C8878eyd3OXAZgV {
    public static C8850Oooo0o OooOOOO(Object obj) {
        if (obj == null || (obj instanceof C8850Oooo0o)) {
            return (C8850Oooo0o) obj;
        }
        if (obj instanceof C8878eyd3OXAZgV) {
            return (C8850Oooo0o) ((C8878eyd3OXAZgV) obj).OooO();
        }
        if (obj instanceof byte[]) {
            try {
                return (C8850Oooo0o) ((C8878eyd3OXAZgV) C8825OooOOO0.OooO0oo((byte[]) obj)).OooO();
            } catch (Exception e) {
                throw new IllegalArgumentException("encoding error in getInstance: " + e.toString());
            }
        } else {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOo.eyd3OXAZgV, oOOO0O0O.oO0oooOo.Oooo0o] */
    public static C8850Oooo0o OooOOOo(C8833OooOo00 oooOo00) {
        C8825OooOOO0 OooOOO = oooOo00.OooOOO();
        return OooOOO instanceof C8850Oooo0o ? OooOOOO(OooOOO) : new C8878eyd3OXAZgV(true, C8821OooOO0.OooOO0O(OooOOO).o0000OO0);
    }

    public final C8825OooOOO0 OooO() {
        return this;
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        byte[] bArr = this.o0000OO0;
        byte b2 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int length = bArr.length;
        int i = length - 1;
        byte b3 = bArr[i];
        byte b4 = (byte) ((255 << b2) & b3);
        if (b3 == b4) {
            oooOO0o.OooO00o(bArr, 3, z);
            return;
        }
        oooOO0o.OooO0Oo(3, z);
        oooOO0o.SJowARcXwM(length);
        oooOO0o.cWbN6pumKk(bArr, 0, i);
        oooOO0o.R7N8DF4OVS(b4);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final C8825OooOOO0 OooOO0() {
        return this;
    }
}
