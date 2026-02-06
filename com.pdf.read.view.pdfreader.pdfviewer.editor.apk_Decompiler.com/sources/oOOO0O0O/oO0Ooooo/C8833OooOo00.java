package oOOO0O0O.oO0oooOo;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooOo00  reason: case insensitive filesystem */
public abstract class C8833OooOo00 extends C8825OooOOO0 implements C8882o0ooOO0 {
    private static final int DECLARED_EXPLICIT = 1;
    private static final int DECLARED_IMPLICIT = 2;
    private static final int PARSED_EXPLICIT = 3;
    private static final int PARSED_IMPLICIT = 4;
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final C8877cWbN6pumKk o0000OOo;

    public C8833OooOo00(int i, int i2, int i3, C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null) {
            throw new NullPointerException("'obj' cannot be null");
        } else if (i2 == 0 || (i2 & PsExtractor.AUDIO_STREAM) != i2) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "invalid tag class: "));
        } else {
            this.o0000OO0 = cwbn6pumkk instanceof C8874R7N8DF4OVS ? 1 : i;
            this.o0000OO = i2;
            this.o0000OOO = i3;
            this.o0000OOo = cwbn6pumkk;
        }
    }

    public static C8833OooOo00 OooOO0O(int i, int i2, C8875SJowARcXwM sJowARcXwM) {
        C8833OooOo00 oooOo00 = sJowARcXwM.DxDJysLV5r() == 1 ? new C8833OooOo00(3, i, i2, sJowARcXwM.eyd3OXAZgV(0)) : new C8833OooOo00(4, i, i2, o0OoOo0.HISPj7KHQ7(sJowARcXwM));
        return i != 64 ? oooOo00 : new C8811HISPj7KHQ7(oooOo00);
    }

    public static C8833OooOo00 OooOOO0(Object obj) {
        if (obj == null || (obj instanceof C8833OooOo00)) {
            return (C8833OooOo00) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8833OooOo00) {
                return (C8833OooOo00) BsUTWEAMAI;
            }
        } else if (obj instanceof byte[]) {
            try {
                C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo((byte[]) obj);
                if (OooO0oo instanceof C8833OooOo00) {
                    return (C8833OooOo00) OooO0oo;
                }
                throw new IllegalStateException("unexpected object: ".concat(OooO0oo.getClass().getName()));
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct tagged object from byte[]: ")));
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return this;
    }

    public C8825OooOOO0 OooO() {
        return new C8833OooOo00(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r5 = (oOOO0O0O.oO0oooOo.C8833OooOo00) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO00o(oOOO0O0O.oO0oooOo.C8825OooOOO0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof oOOO0O0O.oO0oooOo.C8833OooOo00
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.oO0oooOo.OooOo00 r5 = (oOOO0O0O.oO0oooOo.C8833OooOo00) r5
            int r0 = r5.o0000OOO
            int r2 = r4.o0000OOO
            if (r2 != r0) goto L_0x004f
            int r0 = r4.o0000OO
            int r2 = r5.o0000OO
            if (r0 == r2) goto L_0x0015
            goto L_0x004f
        L_0x0015:
            int r0 = r4.o0000OO0
            int r2 = r5.o0000OO0
            if (r0 == r2) goto L_0x0026
            boolean r0 = r4.OooOOOo()
            boolean r2 = r5.OooOOOo()
            if (r0 == r2) goto L_0x0026
            return r1
        L_0x0026:
            oOOO0O0O.oO0oooOo.cWbN6pumKk r0 = r4.o0000OOo
            oOOO0O0O.oO0oooOo.OooOOO0 r0 = r0.BsUTWEAMAI()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r5.o0000OOo
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r2.BsUTWEAMAI()
            if (r0 != r2) goto L_0x0036
            r5 = 1
            return r5
        L_0x0036:
            boolean r3 = r4.OooOOOo()
            if (r3 != 0) goto L_0x004a
            byte[] r0 = r4.getEncoded()     // Catch:{ IOException -> 0x0049 }
            byte[] r5 = r5.getEncoded()     // Catch:{ IOException -> 0x0049 }
            boolean r5 = java.util.Arrays.equals(r0, r5)     // Catch:{ IOException -> 0x0049 }
            return r5
        L_0x0049:
            return r1
        L_0x004a:
            boolean r5 = r0.OooO00o(r2)
            return r5
        L_0x004f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOo.C8833OooOo00.OooO00o(oOOO0O0O.oO0oooOo.OooOOO0):boolean");
    }

    public C8825OooOOO0 OooOO0() {
        return new C8833OooOo00(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo);
    }

    public final C8825OooOOO0 OooOO0o(boolean z, C0501eyd3OXAZgV eyd3oxazgv) {
        C8877cWbN6pumKk cwbn6pumkk = this.o0000OOo;
        if (!z) {
            int i = this.o0000OO0;
            if (1 != i) {
                C8825OooOOO0 BsUTWEAMAI = cwbn6pumkk.BsUTWEAMAI();
                if (i == 3) {
                    return eyd3oxazgv.OooO0o0(OooOOo0(BsUTWEAMAI));
                }
                if (i == 4) {
                    return BsUTWEAMAI instanceof C8827OooOOOo ? eyd3oxazgv.OooO0o0((C8827OooOOOo) BsUTWEAMAI) : eyd3oxazgv.OooO0o((o000oOoO) BsUTWEAMAI);
                }
                eyd3oxazgv.OooO00o(BsUTWEAMAI);
                return BsUTWEAMAI;
            }
            throw new IllegalStateException("object explicit - implicit expected.");
        } else if (OooOOOo()) {
            C8825OooOOO0 BsUTWEAMAI2 = cwbn6pumkk.BsUTWEAMAI();
            eyd3oxazgv.OooO00o(BsUTWEAMAI2);
            return BsUTWEAMAI2;
        } else {
            throw new IllegalStateException("object explicit - implicit expected.");
        }
    }

    public final C8825OooOOO0 OooOOO() {
        if (128 == this.o0000OO) {
            return this.o0000OOo.BsUTWEAMAI();
        }
        throw new IllegalStateException("this method only valid for CONTEXT_SPECIFIC tags");
    }

    public boolean OooOOOO() {
        return this.o0000OO == 128 && this.o0000OOO == 1;
    }

    public final boolean OooOOOo() {
        int i = this.o0000OO0;
        return i == 1 || i == 3;
    }

    public abstract C8827OooOOOo OooOOo0(C8825OooOOO0 oooOOO0);

    public final int hashCode() {
        return (((this.o0000OO * 7919) ^ this.o0000OOO) ^ (OooOOOo() ? 15 : PsExtractor.VIDEO_STREAM_MASK)) ^ this.o0000OOo.BsUTWEAMAI().hashCode();
    }

    public final String toString() {
        return C3607eyd3OXAZgV.OooOo(this.o0000OO, this.o0000OOO) + this.o0000OOo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C8833OooOo00(boolean z, int i, C8877cWbN6pumKk cwbn6pumkk) {
        this(z ? 1 : 2, 128, i, cwbn6pumkk);
    }
}
