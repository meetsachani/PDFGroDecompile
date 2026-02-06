package oOOO0O0O.oOO00o0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;

public final class BsUTWEAMAI extends C8951HISPj7KHQ7 {
    private static final int DIGEST_LENGTH = 20;
    private static final int Y1 = 1518500249;
    private static final int Y2 = 1859775393;
    private static final int Y3 = -1894007588;
    private static final int Y4 = -899497514;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X = new int[80];
    private int xOff;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BsUTWEAMAI() {
        /*
            r2 = this;
            org.bouncycastle.crypto.CryptoServicePurpose r0 = org.bouncycastle.crypto.CryptoServicePurpose.ANY
            r2.<init>((org.bouncycastle.crypto.CryptoServicePurpose) r0)
            r1 = 80
            int[] r1 = new int[r1]
            r2.X = r1
            r1 = 128(0x80, float:1.794E-43)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOooO(r2, r1, r0)
            oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB.HISPj7KHQ7()
            r2.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00o0.BsUTWEAMAI.<init>():void");
    }

    public final void BsUTWEAMAI(C9193R7N8DF4OVS r7n8df4ovs) {
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) r7n8df4ovs;
        SJowARcXwM(bsUTWEAMAI);
        OooO0Oo(bsUTWEAMAI);
    }

    public final int DxDJysLV5r() {
        return 20;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00o0.BsUTWEAMAI, oOOO0O0O.oOO00Ooo.OooO00o, oOOO0O0O.oOO00o0.HISPj7KHQ7, oOOO0O0O.oOOO00oO.R7N8DF4OVS] */
    public final C9193R7N8DF4OVS HISPj7KHQ7() {
        ? hISPj7KHQ7 = new C8951HISPj7KHQ7((C8951HISPj7KHQ7) this);
        hISPj7KHQ7.X = new int[80];
        C8255OooO0o0.OooOooO(hISPj7KHQ7, 128, hISPj7KHQ7.HISPj7KHQ7);
        C8944OyIbF7L6XB.HISPj7KHQ7();
        hISPj7KHQ7.OooO0Oo(this);
        return hISPj7KHQ7;
    }

    public final void OooO00o() {
        for (int i = 16; i < 80; i++) {
            int[] iArr = this.X;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
        }
        int i3 = this.H1;
        int i4 = this.H2;
        int i5 = this.H3;
        int i6 = this.H4;
        int i7 = this.H5;
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            int i10 = ((i4 & i5) | ((~i4) & i6)) + ((i3 << 5) | (i3 >>> 27));
            int[] iArr2 = this.X;
            int eyd3OXAZgV = C2371HISPj7KHQ7.eyd3OXAZgV(i10, iArr2[i8], Y1, i7);
            int i11 = (i4 >>> 2) | (i4 << 30);
            int eyd3OXAZgV2 = C2371HISPj7KHQ7.eyd3OXAZgV(((i3 & i11) | ((~i3) & i5)) + ((eyd3OXAZgV << 5) | (eyd3OXAZgV >>> 27)), iArr2[i8 + 1], Y1, i6);
            int i12 = (i3 >>> 2) | (i3 << 30);
            int eyd3OXAZgV3 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV & i12) | ((~eyd3OXAZgV) & i11)) + ((eyd3OXAZgV2 << 5) | (eyd3OXAZgV2 >>> 27)), iArr2[i8 + 2], Y1, i5);
            i7 = (eyd3OXAZgV >>> 2) | (eyd3OXAZgV << 30);
            int i13 = i8 + 4;
            i4 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV2 & i7) | ((~eyd3OXAZgV2) & i12)) + ((eyd3OXAZgV3 << 5) | (eyd3OXAZgV3 >>> 27)), iArr2[i8 + 3], Y1, i11);
            i6 = (eyd3OXAZgV2 >>> 2) | (eyd3OXAZgV2 << 30);
            i8 += 5;
            i3 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV3 & i6) | ((~eyd3OXAZgV3) & i7)) + ((i4 << 5) | (i4 >>> 27)), iArr2[i13], Y1, i12);
            i5 = (eyd3OXAZgV3 >>> 2) | (eyd3OXAZgV3 << 30);
        }
        for (int i14 = 0; i14 < 4; i14++) {
            int[] iArr3 = this.X;
            int eyd3OXAZgV4 = C2371HISPj7KHQ7.eyd3OXAZgV(((i3 << 5) | (i3 >>> 27)) + ((i4 ^ i5) ^ i6), iArr3[i8], Y2, i7);
            int i15 = (i4 >>> 2) | (i4 << 30);
            int eyd3OXAZgV5 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV4 << 5) | (eyd3OXAZgV4 >>> 27)) + ((i3 ^ i15) ^ i5), iArr3[i8 + 1], Y2, i6);
            int i16 = (i3 >>> 2) | (i3 << 30);
            int eyd3OXAZgV6 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV5 << 5) | (eyd3OXAZgV5 >>> 27)) + ((eyd3OXAZgV4 ^ i16) ^ i15), iArr3[i8 + 2], Y2, i5);
            i7 = (eyd3OXAZgV4 >>> 2) | (eyd3OXAZgV4 << 30);
            int i17 = i8 + 4;
            i4 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV6 << 5) | (eyd3OXAZgV6 >>> 27)) + ((eyd3OXAZgV5 ^ i7) ^ i16), iArr3[i8 + 3], Y2, i15);
            i6 = (eyd3OXAZgV5 >>> 2) | (eyd3OXAZgV5 << 30);
            i8 += 5;
            i3 = C2371HISPj7KHQ7.eyd3OXAZgV(((i4 << 5) | (i4 >>> 27)) + ((eyd3OXAZgV6 ^ i6) ^ i7), iArr3[i17], Y2, i16);
            i5 = (eyd3OXAZgV6 >>> 2) | (eyd3OXAZgV6 << 30);
        }
        for (int i18 = 0; i18 < 4; i18++) {
            int[] iArr4 = this.X;
            int eyd3OXAZgV7 = C2371HISPj7KHQ7.eyd3OXAZgV((((i5 | i6) & i4) | (i5 & i6)) + ((i3 << 5) | (i3 >>> 27)), iArr4[i8], Y3, i7);
            int i19 = (i4 >>> 2) | (i4 << 30);
            int eyd3OXAZgV8 = C2371HISPj7KHQ7.eyd3OXAZgV((((i19 | i5) & i3) | (i19 & i5)) + ((eyd3OXAZgV7 << 5) | (eyd3OXAZgV7 >>> 27)), iArr4[i8 + 1], Y3, i6);
            int i20 = (i3 >>> 2) | (i3 << 30);
            int eyd3OXAZgV9 = C2371HISPj7KHQ7.eyd3OXAZgV((((i20 | i19) & eyd3OXAZgV7) | (i20 & i19)) + ((eyd3OXAZgV8 << 5) | (eyd3OXAZgV8 >>> 27)), iArr4[i8 + 2], Y3, i5);
            i7 = (eyd3OXAZgV7 >>> 2) | (eyd3OXAZgV7 << 30);
            int i21 = i8 + 4;
            i4 = C2371HISPj7KHQ7.eyd3OXAZgV((((i7 | i20) & eyd3OXAZgV8) | (i7 & i20)) + ((eyd3OXAZgV9 << 5) | (eyd3OXAZgV9 >>> 27)), iArr4[i8 + 3], Y3, i19);
            i6 = (eyd3OXAZgV8 >>> 2) | (eyd3OXAZgV8 << 30);
            i8 += 5;
            i3 = C2371HISPj7KHQ7.eyd3OXAZgV((((i6 | i7) & eyd3OXAZgV9) | (i6 & i7)) + ((i4 << 5) | (i4 >>> 27)), iArr4[i21], Y3, i20);
            i5 = (eyd3OXAZgV9 >>> 2) | (eyd3OXAZgV9 << 30);
        }
        for (int i22 = 0; i22 <= 3; i22++) {
            int[] iArr5 = this.X;
            int eyd3OXAZgV10 = C2371HISPj7KHQ7.eyd3OXAZgV(((i3 << 5) | (i3 >>> 27)) + ((i4 ^ i5) ^ i6), iArr5[i8], Y4, i7);
            int i23 = (i4 >>> 2) | (i4 << 30);
            int eyd3OXAZgV11 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV10 << 5) | (eyd3OXAZgV10 >>> 27)) + ((i3 ^ i23) ^ i5), iArr5[i8 + 1], Y4, i6);
            int i24 = (i3 >>> 2) | (i3 << 30);
            int eyd3OXAZgV12 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV11 << 5) | (eyd3OXAZgV11 >>> 27)) + ((eyd3OXAZgV10 ^ i24) ^ i23), iArr5[i8 + 2], Y4, i5);
            i7 = (eyd3OXAZgV10 >>> 2) | (eyd3OXAZgV10 << 30);
            int i25 = i8 + 4;
            i4 = C2371HISPj7KHQ7.eyd3OXAZgV(((eyd3OXAZgV12 << 5) | (eyd3OXAZgV12 >>> 27)) + ((eyd3OXAZgV11 ^ i7) ^ i24), iArr5[i8 + 3], Y4, i23);
            i6 = (eyd3OXAZgV11 >>> 2) | (eyd3OXAZgV11 << 30);
            i8 += 5;
            i3 = C2371HISPj7KHQ7.eyd3OXAZgV(((i4 << 5) | (i4 >>> 27)) + ((eyd3OXAZgV12 ^ i6) ^ i7), iArr5[i25], Y4, i24);
            i5 = (eyd3OXAZgV12 >>> 2) | (eyd3OXAZgV12 << 30);
        }
        this.H1 += i3;
        this.H2 += i4;
        this.H3 += i5;
        this.H4 += i6;
        this.H5 += i7;
        this.xOff = 0;
        for (int i26 = 0; i26 < 16; i26++) {
            this.X[i26] = 0;
        }
    }

    public final void OooO0O0(long j) {
        if (this.xOff > 14) {
            OooO00o();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    public final void OooO0OO(int i, byte[] bArr) {
        this.X[this.xOff] = C4651Wja3o2vx62.OooO0Oo(i, bArr);
        int i2 = this.xOff + 1;
        this.xOff = i2;
        if (i2 == 16) {
            OooO00o();
        }
    }

    public final void OooO0Oo(BsUTWEAMAI bsUTWEAMAI) {
        this.H1 = bsUTWEAMAI.H1;
        this.H2 = bsUTWEAMAI.H2;
        this.H3 = bsUTWEAMAI.H3;
        this.H4 = bsUTWEAMAI.H4;
        this.H5 = bsUTWEAMAI.H5;
        int[] iArr = bsUTWEAMAI.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = bsUTWEAMAI.xOff;
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        OyIbF7L6XB();
        C4651Wja3o2vx62.OooOoo0(this.H1, i, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H2, i + 4, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H3, i + 8, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H4, i + 12, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H5, i + 16, bArr);
        reset();
        return 20;
    }

    public final String eyd3OXAZgV() {
        return "SHA-1";
    }

    public final void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.X;
            if (i != iArr.length) {
                iArr[i] = 0;
                i++;
            } else {
                return;
            }
        }
    }
}
