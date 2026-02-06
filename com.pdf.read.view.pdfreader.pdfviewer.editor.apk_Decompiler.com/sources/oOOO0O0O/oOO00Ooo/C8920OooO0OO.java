package oOOO0O0O.oOO00OOo;

import java.math.BigInteger;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;

/* renamed from: oOOO0O0O.oOO00OOo.OooO0OO  reason: case insensitive filesystem */
public final class C8920OooO0OO extends C8817OooO0o {
    private static C8923OooO0o0 converter = new Object();
    public final C8982OooO0Oo o0000OO0;

    public C8920OooO0OO(C8982OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0Oo;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        byte[] bArr;
        converter.getClass();
        C8982OooO0Oo oooO0Oo = this.o0000OO0;
        int R7N8DF4OVS = (oooO0Oo.R7N8DF4OVS() + 7) / 8;
        C8923OooO0o0 oooO0o0 = converter;
        BigInteger OooOO0O = oooO0Oo.OooOO0O();
        oooO0o0.getClass();
        byte[] byteArray = OooOO0O.toByteArray();
        if (R7N8DF4OVS < byteArray.length) {
            bArr = new byte[R7N8DF4OVS];
            System.arraycopy(byteArray, byteArray.length - R7N8DF4OVS, bArr, 0, R7N8DF4OVS);
        } else {
            if (R7N8DF4OVS > byteArray.length) {
                bArr = new byte[R7N8DF4OVS];
                System.arraycopy(byteArray, 0, bArr, R7N8DF4OVS - byteArray.length, byteArray.length);
            }
            return new C8821OooOO0(byteArray);
        }
        byteArray = bArr;
        return new C8821OooOO0(byteArray);
    }
}
