package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOOO00oO.C9195eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0o0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9067HISPj7KHQ7 extends C8817OooO0o {
    private byte[] C;
    private C9071Wja3o2vx62 PublicKey;
    private byte[] alpha;
    private byte[] delta;
    private byte[] g;
    private byte[] s;
    private int version = 0;

    public C9067HISPj7KHQ7(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, C9071Wja3o2vx62 wja3o2vx62) {
        this.delta = C3607eyd3OXAZgV.OooO0o(bArr);
        this.C = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.g = C3607eyd3OXAZgV.OooO0o(bArr3);
        this.alpha = C3607eyd3OXAZgV.OooO0o(bArr4);
        this.s = C3607eyd3OXAZgV.OooO0o(bArr5);
        this.PublicKey = wja3o2vx62;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO0o0Oo.HISPj7KHQ7, java.lang.Object] */
    public static C9067HISPj7KHQ7 OooO0o0(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        int BsUTWEAMAI = C9195eyd3OXAZgV.BsUTWEAMAI(C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0)).OooOOO0());
        obj.version = BsUTWEAMAI;
        if (BsUTWEAMAI == 0) {
            obj.delta = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(1)).o0000OO0);
            obj.C = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(2)).o0000OO0);
            obj.g = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(3)).o0000OO0);
            obj.alpha = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(4)).o0000OO0);
            obj.s = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(OooOOO0.OooOOOO(5)).o0000OO0);
            if (OooOOO0.size() == 7) {
                obj.PublicKey = C9071Wja3o2vx62.OooO00o(OooOOO0.OooOOOO(6));
            }
            return obj;
        }
        throw new IllegalArgumentException("unrecognized version");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.version));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.delta));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.C));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.g));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.alpha));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.s));
        C9071Wja3o2vx62 wja3o2vx62 = this.PublicKey;
        if (wja3o2vx62 != null) {
            sJowARcXwM.HISPj7KHQ7(new C9071Wja3o2vx62(wja3o2vx62.OooO0O0()));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.alpha);
    }

    public final byte[] OooO0O0() {
        return C3607eyd3OXAZgV.OooO0o(this.C);
    }

    public final byte[] OooO0OO() {
        return C3607eyd3OXAZgV.OooO0o(this.delta);
    }

    public final byte[] OooO0Oo() {
        return C3607eyd3OXAZgV.OooO0o(this.g);
    }

    public final byte[] OooO0o() {
        return C3607eyd3OXAZgV.OooO0o(this.s);
    }
}
