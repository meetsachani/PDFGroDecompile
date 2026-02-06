package oOOO0O0O.oOO00OOo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0Oo.C8997HISPj7KHQ7;
import oOOO0O0O.oOO0Oo.DxDJysLV5r;

/* renamed from: oOOO0O0O.oOO00OOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C8926SJowARcXwM extends C8817OooO0o implements C8922OooO0o {
    private SJowARcXwM curve;
    private C8812OooO fieldIdentifier = null;
    private byte[] seed;

    /* JADX WARNING: type inference failed for: r2v24, types: [oOOO0O0O.oOO0OOo.SJowARcXwM] */
    /* JADX WARNING: type inference failed for: r7v8, types: [oOOO0O0O.oOO0OOo.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r6v10, types: [oOOO0O0O.oOO0OOo.cWbN6pumKk] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C8926SJowARcXwM(oOOO0O0O.oOO00OOo.C8921OooO0Oo r17, java.math.BigInteger r18, java.math.BigInteger r19, oOOO0O0O.oO0oooOo.C8827OooOOOo r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            r16.<init>()
            r2 = 0
            r0.fieldIdentifier = r2
            oOOO0O0O.oO0oooOo.OooO r2 = r17.OooO00o()
            r0.fieldIdentifier = r2
            oOOO0O0O.oO0oooOo.OooO r3 = oOOO0O0O.oOO00OOo.C8922OooO0o.OoooOoo
            boolean r2 = r2.OooO0oO(r3)
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L_0x0052
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r17.OooO0OO()
            oOOO0O0O.oO0oooOo.OooO0Oo r2 = (oOOO0O0O.oO0oooOo.C8816OooO0Oo) r2
            java.math.BigInteger r7 = r2.OooOOO0()
            java.math.BigInteger r8 = new java.math.BigInteger
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r1.OooOOOO(r4)
            oOOO0O0O.oO0oooOo.OooOO0 r2 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r2)
            byte[] r2 = r2.o0000OO0
            r8.<init>(r5, r2)
            java.math.BigInteger r9 = new java.math.BigInteger
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r1.OooOOOO(r5)
            oOOO0O0O.oO0oooOo.OooOO0 r2 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r2)
            byte[] r2 = r2.o0000OO0
            r9.<init>(r5, r2)
            oOOO0O0O.oOO0OOo.cWbN6pumKk r2 = new oOOO0O0O.oOO0OOo.cWbN6pumKk
            r12 = 0
            r6 = r2
            r10 = r18
            r11 = r19
            r6.<init>(r7, r8, r9, r10, r11, r12)
        L_0x004e:
            r0.curve = r2
            goto L_0x00ed
        L_0x0052:
            oOOO0O0O.oO0oooOo.OooO r2 = r0.fieldIdentifier
            oOOO0O0O.oO0oooOo.OooO r6 = oOOO0O0O.oOO00OOo.C8922OooO0o.Ooooo00
            boolean r2 = r2.OooO0oO(r6)
            if (r2 == 0) goto L_0x0109
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r17.OooO0OO()
            oOOO0O0O.oO0oooOo.OooOOOo r2 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r2)
            oOOO0O0O.oO0oooOo.cWbN6pumKk r6 = r2.OooOOOO(r4)
            oOOO0O0O.oO0oooOo.OooO0Oo r6 = (oOOO0O0O.oO0oooOo.C8816OooO0Oo) r6
            int r8 = r6.OooOOo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r6 = r2.OooOOOO(r5)
            oOOO0O0O.oO0oooOo.OooO r6 = (oOOO0O0O.oO0oooOo.C8812OooO) r6
            oOOO0O0O.oO0oooOo.OooO r7 = oOOO0O0O.oOO00OOo.C8922OooO0o.Ooooo0o
            boolean r7 = r6.OooO0oO(r7)
            if (r7 == 0) goto L_0x008c
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r2.OooOOOO(r3)
            oOOO0O0O.oO0oooOo.OooO0Oo r2 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r2)
            int r2 = r2.OooOOo()
            r9 = r2
            r10 = r4
            r11 = r10
            goto L_0x00c3
        L_0x008c:
            oOOO0O0O.oO0oooOo.OooO r7 = oOOO0O0O.oOO00OOo.C8922OooO0o.OooooO0
            boolean r6 = r6.OooO0oO(r7)
            if (r6 == 0) goto L_0x0101
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r2.OooOOOO(r3)
            oOOO0O0O.oO0oooOo.OooOOOo r2 = oOOO0O0O.oO0oooOo.C8827OooOOOo.OooOOO0(r2)
            oOOO0O0O.oO0oooOo.cWbN6pumKk r6 = r2.OooOOOO(r4)
            oOOO0O0O.oO0oooOo.OooO0Oo r6 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r6)
            int r6 = r6.OooOOo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r7 = r2.OooOOOO(r5)
            oOOO0O0O.oO0oooOo.OooO0Oo r7 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r7)
            int r7 = r7.OooOOo()
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r2.OooOOOO(r3)
            oOOO0O0O.oO0oooOo.OooO0Oo r2 = oOOO0O0O.oO0oooOo.C8816OooO0Oo.OooOO0O(r2)
            int r2 = r2.OooOOo()
            r11 = r2
            r9 = r6
            r10 = r7
        L_0x00c3:
            java.math.BigInteger r12 = new java.math.BigInteger
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r1.OooOOOO(r4)
            oOOO0O0O.oO0oooOo.OooOO0 r2 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r2)
            byte[] r2 = r2.o0000OO0
            r12.<init>(r5, r2)
            java.math.BigInteger r13 = new java.math.BigInteger
            oOOO0O0O.oO0oooOo.cWbN6pumKk r2 = r1.OooOOOO(r5)
            oOOO0O0O.oO0oooOo.OooOO0 r2 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r2)
            byte[] r2 = r2.o0000OO0
            r13.<init>(r5, r2)
            oOOO0O0O.oOO0OOo.R7N8DF4OVS r2 = new oOOO0O0O.oOO0OOo.R7N8DF4OVS
            r7 = r2
            r14 = r18
            r15 = r19
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            goto L_0x004e
        L_0x00ed:
            int r2 = r20.size()
            r4 = 3
            if (r2 != r4) goto L_0x0100
            oOOO0O0O.oO0oooOo.cWbN6pumKk r1 = r1.OooOOOO(r3)
            oOOO0O0O.oO0oooOo.Oooo0o r1 = (oOOO0O0O.oO0oooOo.C8850Oooo0o) r1
            byte[] r1 = r1.OooOO0o()
            r0.seed = r1
        L_0x0100:
            return
        L_0x0101:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This type of EC basis is not implemented"
            r1.<init>(r2)
            throw r1
        L_0x0109:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This type of ECCurve is not implemented"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00OOo.C8926SJowARcXwM.<init>(oOOO0O0O.oOO00OOo.OooO0Oo, java.math.BigInteger, java.math.BigInteger, oOOO0O0O.oO0oooOo.OooOOOo):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0059  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oooOo.C8825OooOOO0 BsUTWEAMAI() {
        /*
            r4 = this;
            oOOO0O0O.oO0oooOo.SJowARcXwM r0 = new oOOO0O0O.oO0oooOo.SJowARcXwM
            r1 = 3
            r0.<init>(r1)
            oOOO0O0O.oO0oooOo.OooO r1 = r4.fieldIdentifier
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oOO00OOo.C8922OooO0o.OoooOoo
            boolean r1 = r1.OooO0oO(r2)
            if (r1 == 0) goto L_0x0031
            oOOO0O0O.oOO00OOo.OooO0OO r1 = new oOOO0O0O.oOO00OOo.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r4.curve
            oOOO0O0O.oOO0OOo.OooO0Oo r2 = r2.Wja3o2vx62
            r1.<init>(r2)
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r1.BsUTWEAMAI()
            r0.HISPj7KHQ7(r1)
            oOOO0O0O.oOO00OOo.OooO0OO r1 = new oOOO0O0O.oOO00OOo.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r4.curve
            oOOO0O0O.oOO0OOo.OooO0Oo r2 = r2.eyd3OXAZgV
            r1.<init>(r2)
        L_0x0029:
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r1.BsUTWEAMAI()
            r0.HISPj7KHQ7(r1)
            goto L_0x0055
        L_0x0031:
            oOOO0O0O.oO0oooOo.OooO r1 = r4.fieldIdentifier
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.oOO00OOo.C8922OooO0o.Ooooo00
            boolean r1 = r1.OooO0oO(r2)
            if (r1 == 0) goto L_0x0055
            oOOO0O0O.oOO00OOo.OooO0OO r1 = new oOOO0O0O.oOO00OOo.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r4.curve
            oOOO0O0O.oOO0OOo.OooO0Oo r2 = r2.Wja3o2vx62
            r1.<init>(r2)
            oOOO0O0O.oO0oooOo.OooOOO0 r1 = r1.BsUTWEAMAI()
            r0.HISPj7KHQ7(r1)
            oOOO0O0O.oOO00OOo.OooO0OO r1 = new oOOO0O0O.oOO00OOo.OooO0OO
            oOOO0O0O.oOO0OOo.SJowARcXwM r2 = r4.curve
            oOOO0O0O.oOO0OOo.OooO0Oo r2 = r2.eyd3OXAZgV
            r1.<init>(r2)
            goto L_0x0029
        L_0x0055:
            byte[] r1 = r4.seed
            if (r1 == 0) goto L_0x0062
            oOOO0O0O.oO0oooOo.Oooo0o r2 = new oOOO0O0O.oO0oooOo.Oooo0o
            r3 = 0
            r2.<init>((byte[]) r1, (int) r3)
            r0.HISPj7KHQ7(r2)
        L_0x0062:
            oOOO0O0O.oO0oooOo.OoooOoO r1 = new oOOO0O0O.oO0oooOo.OoooOoO
            r1.<init>((oOOO0O0O.oO0oooOo.C8875SJowARcXwM) r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00OOo.C8926SJowARcXwM.BsUTWEAMAI():oOOO0O0O.oO0oooOo.OooOOO0");
    }

    public final SJowARcXwM OooO00o() {
        return this.curve;
    }

    public final byte[] OooO0O0() {
        return C3607eyd3OXAZgV.OooO0o(this.seed);
    }

    public C8926SJowARcXwM(SJowARcXwM sJowARcXwM, byte[] bArr) {
        C8812OooO oooO;
        this.curve = sJowARcXwM;
        this.seed = C3607eyd3OXAZgV.OooO0o(bArr);
        if (this.curve.HISPj7KHQ7.HISPj7KHQ7() == 1) {
            oooO = C8922OooO0o.OoooOoo;
        } else {
            C8997HISPj7KHQ7 hISPj7KHQ7 = this.curve.HISPj7KHQ7;
            if (hISPj7KHQ7.HISPj7KHQ7() <= 1 || !hISPj7KHQ7.Wja3o2vx62().equals(C8981HISPj7KHQ7.eyd3OXAZgV) || !(hISPj7KHQ7 instanceof DxDJysLV5r)) {
                throw new IllegalArgumentException("This type of ECCurve is not implemented");
            }
            oooO = C8922OooO0o.Ooooo00;
        }
        this.fieldIdentifier = oooO;
    }
}
