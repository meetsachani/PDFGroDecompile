package oOOO0O0O.oOO00OOo;

import java.math.BigInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0Oo.C8997HISPj7KHQ7;
import oOOO0O0O.oOO0Oo.DxDJysLV5r;

/* renamed from: oOOO0O0O.oOO00OOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8924OyIbF7L6XB extends C8817OooO0o implements C8922OooO0o {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private SJowARcXwM curve;
    private C8921OooO0Oo fieldID;
    private C8919OooO0O0 g;
    private BigInteger h;
    private BigInteger n;
    private byte[] seed;

    public C8924OyIbF7L6XB(SJowARcXwM sJowARcXwM, C8919OooO0O0 oooO0O0, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        C8921OooO0Oo oooO0Oo;
        this.curve = sJowARcXwM;
        this.g = oooO0O0;
        this.n = bigInteger;
        this.h = bigInteger2;
        this.seed = C3607eyd3OXAZgV.OooO0o(bArr);
        boolean z = sJowARcXwM.HISPj7KHQ7.HISPj7KHQ7() == 1;
        C8997HISPj7KHQ7 hISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7;
        if (z) {
            oooO0Oo = new C8921OooO0Oo(hISPj7KHQ7.Wja3o2vx62());
        } else if (hISPj7KHQ7.HISPj7KHQ7() <= 1 || !hISPj7KHQ7.Wja3o2vx62().equals(C8981HISPj7KHQ7.eyd3OXAZgV) || !(hISPj7KHQ7 instanceof DxDJysLV5r)) {
            throw new IllegalArgumentException("'curve' is of an unsupported type");
        } else {
            int[] iArr = ((DxDJysLV5r) hISPj7KHQ7).Wja3o2vx62.HISPj7KHQ7;
            int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
            if (iArr2.length == 3) {
                oooO0Oo = new C8921OooO0Oo(iArr2[2], iArr2[1], 0, 0);
            } else if (iArr2.length == 5) {
                oooO0Oo = new C8921OooO0Oo(iArr2[4], iArr2[1], iArr2[2], iArr2[3]);
            } else {
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        }
        this.fieldID = oooO0Oo;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOO00OOo.OyIbF7L6XB] */
    public static C8924OyIbF7L6XB OooO0Oo(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        if (!(OooOOO0.OooOOOO(0) instanceof C8816OooO0Oo) || !((C8816OooO0Oo) OooOOO0.OooOOOO(0)).OooOOO(1)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        obj.n = ((C8816OooO0Oo) OooOOO0.OooOOOO(4)).OooOOO0();
        if (OooOOO0.size() == 6) {
            obj.h = ((C8816OooO0Oo) OooOOO0.OooOOOO(5)).OooOOO0();
        }
        C8926SJowARcXwM sJowARcXwM = new C8926SJowARcXwM(C8921OooO0Oo.OooO0O0(OooOOO0.OooOOOO(1)), obj.n, obj.h, C8827OooOOOo.OooOOO0(OooOOO0.OooOOOO(2)));
        obj.curve = sJowARcXwM.OooO00o();
        C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(3);
        if (OooOOOO instanceof C8919OooO0O0) {
            obj.g = (C8919OooO0O0) OooOOOO;
        } else {
            obj.g = new C8919OooO0O0(obj.curve, (C8821OooOO0) OooOOOO);
        }
        obj.seed = sJowARcXwM.OooO0O0();
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(6);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(ONE));
        sJowARcXwM.HISPj7KHQ7(this.fieldID);
        sJowARcXwM.HISPj7KHQ7(new C8926SJowARcXwM(this.curve, this.seed));
        sJowARcXwM.HISPj7KHQ7(this.g);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(this.n));
        BigInteger bigInteger = this.h;
        if (bigInteger != null) {
            sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(bigInteger));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final SJowARcXwM OooO00o() {
        return this.curve;
    }

    public final OooO OooO0O0() {
        return this.g.OooO00o();
    }

    public final BigInteger OooO0OO() {
        return this.h;
    }

    public final byte[] OooO0o() {
        return C3607eyd3OXAZgV.OooO0o(this.seed);
    }

    public final BigInteger OooO0o0() {
        return this.n;
    }
}
