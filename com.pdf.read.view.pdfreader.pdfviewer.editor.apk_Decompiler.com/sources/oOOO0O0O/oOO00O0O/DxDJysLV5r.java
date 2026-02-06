package oOOO0O0O.oOO00O0O;

import java.math.BigInteger;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class DxDJysLV5r extends C8817OooO0o {
    private static final byte[] DEFAULT_DKE = {-87, -42, -21, 69, -15, 60, 112, -126, Byte.MIN_VALUE, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};
    private byte[] dke = DEFAULT_DKE;
    private Wja3o2vx62 ecbinary;
    private C8812OooO namedCurve;

    public DxDJysLV5r(C8812OooO oooO) {
        this.namedCurve = oooO;
    }

    public static byte[] OooO0O0() {
        return C3607eyd3OXAZgV.OooO0o(DEFAULT_DKE);
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oOO00O0O.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v1, types: [java.lang.Object, oOOO0O0O.oOO00O0O.Wja3o2vx62] */
    public static DxDJysLV5r OooO0Oo(C8827OooOOOo oooOOOo) {
        DxDJysLV5r dxDJysLV5r;
        Wja3o2vx62 wja3o2vx62;
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOOo);
        int i = 0;
        if (OooOOO0.OooOOOO(0) instanceof C8812OooO) {
            dxDJysLV5r = new DxDJysLV5r(C8812OooO.OooOOOO(OooOOO0.OooOOOO(0)));
        } else {
            C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(0);
            if (OooOOOO instanceof Wja3o2vx62) {
                wja3o2vx62 = (Wja3o2vx62) OooOOOO;
            } else if (OooOOOO != null) {
                C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOOO);
                ? obj = new Object();
                obj.o0000OO0 = BigInteger.valueOf(0);
                if (OooOOO02.OooOOOO(0) instanceof C8833OooOo00) {
                    C8833OooOo00 oooOo00 = (C8833OooOo00) OooOOO02.OooOOOO(0);
                    if (!oooOo00.OooOOOo() || oooOo00.o0000OOO != 0) {
                        throw new IllegalArgumentException("object parse error");
                    }
                    obj.o0000OO0 = C8816OooO0Oo.OooOO0O(oooOo00).OooOOO0();
                    i = 1;
                }
                obj.o0000OO = HISPj7KHQ7.OooO00o(OooOOO02.OooOOOO(i));
                obj.o0000OOO = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(i + 1));
                obj.o0000OOo = C8821OooOO0.OooOO0O(OooOOO02.OooOOOO(i + 2));
                obj.o0000Oo0 = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(i + 3));
                obj.o0000Oo = C8821OooOO0.OooOO0O(OooOOO02.OooOOOO(i + 4));
                wja3o2vx62 = obj;
            } else {
                wja3o2vx62 = null;
            }
            ? obj2 = new Object();
            obj2.dke = DEFAULT_DKE;
            obj2.ecbinary = wja3o2vx62;
            dxDJysLV5r = obj2;
        }
        if (OooOOO0.size() == 2) {
            byte[] bArr = C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(1)).o0000OO0;
            dxDJysLV5r.dke = bArr;
            if (bArr.length != DEFAULT_DKE.length) {
                throw new IllegalArgumentException("object parse error");
            }
        }
        return dxDJysLV5r;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        C8877cWbN6pumKk cwbn6pumkk = this.namedCurve;
        if (cwbn6pumkk == null) {
            cwbn6pumkk = this.ecbinary;
        }
        sJowARcXwM.HISPj7KHQ7(cwbn6pumkk);
        if (!Arrays.equals(this.dke, DEFAULT_DKE)) {
            sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.dke));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.dke);
    }

    public final Wja3o2vx62 OooO0OO() {
        return this.ecbinary;
    }

    public final boolean OooO0o() {
        return this.namedCurve != null;
    }

    public final C8812OooO OooO0o0() {
        return this.namedCurve;
    }
}
