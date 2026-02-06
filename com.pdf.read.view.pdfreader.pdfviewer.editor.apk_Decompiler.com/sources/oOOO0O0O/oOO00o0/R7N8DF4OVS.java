package oOOO0O0O.oOO00o0;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;

public final class R7N8DF4OVS extends C8951HISPj7KHQ7 {
    private static final int DIGEST_LENGTH = 28;
    public static final int[] Wja3o2vx62 = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int H8;
    private int[] X = new int[64];
    private int xOff;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public R7N8DF4OVS() {
        /*
            r2 = this;
            org.bouncycastle.crypto.CryptoServicePurpose r0 = org.bouncycastle.crypto.CryptoServicePurpose.ANY
            r2.<init>((org.bouncycastle.crypto.CryptoServicePurpose) r0)
            r1 = 64
            int[] r1 = new int[r1]
            r2.X = r1
            r1 = 192(0xc0, float:2.69E-43)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOooO(r2, r1, r0)
            oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB.HISPj7KHQ7()
            r2.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00o0.R7N8DF4OVS.<init>():void");
    }

    public static int OooO0Oo(int i, int i2, int i3) {
        return ((~i) & i3) ^ (i2 & i);
    }

    public static int OooO0o(int i) {
        return ((i << 10) | (i >>> 22)) ^ (((i >>> 2) | (i << 30)) ^ ((i >>> 13) | (i << 19)));
    }

    public static int OooO0o0(int i, int i2, int i3) {
        return ((i & i3) ^ (i & i2)) ^ (i2 & i3);
    }

    public static int OooO0oO(int i) {
        return ((i << 7) | (i >>> 25)) ^ (((i >>> 6) | (i << 26)) ^ ((i >>> 11) | (i << 21)));
    }

    public final void BsUTWEAMAI(C9193R7N8DF4OVS r7n8df4ovs) {
        OooO0oo((R7N8DF4OVS) r7n8df4ovs);
    }

    public final int DxDJysLV5r() {
        return 28;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00Ooo.OooO00o, oOOO0O0O.oOO00o0.HISPj7KHQ7, oOOO0O0O.oOOO00oO.R7N8DF4OVS, oOOO0O0O.oOO00o0.R7N8DF4OVS] */
    public final C9193R7N8DF4OVS HISPj7KHQ7() {
        ? hISPj7KHQ7 = new C8951HISPj7KHQ7((C8951HISPj7KHQ7) this);
        hISPj7KHQ7.X = new int[64];
        C8255OooO0o0.OooOooO(hISPj7KHQ7, PsExtractor.AUDIO_STREAM, hISPj7KHQ7.HISPj7KHQ7);
        C8944OyIbF7L6XB.HISPj7KHQ7();
        hISPj7KHQ7.OooO0oo(this);
        return hISPj7KHQ7;
    }

    public final void OooO00o() {
        for (int i = 16; i <= 63; i++) {
            int[] iArr = this.X;
            int i2 = iArr[i - 2];
            int i3 = ((i2 >>> 10) ^ (((i2 >>> 17) | (i2 << 15)) ^ ((i2 >>> 19) | (i2 << 13)))) + iArr[i - 7];
            int i4 = iArr[i - 15];
            iArr[i] = i3 + ((i4 >>> 3) ^ (((i4 >>> 7) | (i4 << 25)) ^ ((i4 >>> 18) | (i4 << 14)))) + iArr[i - 16];
        }
        int i5 = this.H1;
        int i6 = this.H2;
        int i7 = this.H3;
        int i8 = this.H4;
        int i9 = this.H5;
        int i10 = this.H6;
        int i11 = this.H7;
        int i12 = this.H8;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int OooO0Oo = OooO0Oo(i9, i10, i11) + OooO0oO(i9);
            int[] iArr2 = Wja3o2vx62;
            int i15 = OooO0Oo + iArr2[i13] + this.X[i13] + i12;
            int i16 = i8 + i15;
            int OooO0o0 = OooO0o0(i5, i6, i7) + OooO0o(i5) + i15;
            int i17 = i13 + 1;
            int OooO0Oo2 = OooO0Oo(i16, i9, i10) + OooO0oO(i16) + iArr2[i17] + this.X[i17] + i11;
            int i18 = i7 + OooO0Oo2;
            int OooO0o02 = OooO0o0(OooO0o0, i5, i6) + OooO0o(OooO0o0) + OooO0Oo2;
            int i19 = i13 + 2;
            int OooO0Oo3 = OooO0Oo(i18, i16, i9) + OooO0oO(i18) + iArr2[i19] + this.X[i19] + i10;
            int i20 = i6 + OooO0Oo3;
            int OooO0o03 = OooO0o0(OooO0o02, OooO0o0, i5) + OooO0o(OooO0o02) + OooO0Oo3;
            int i21 = i13 + 3;
            int OooO0Oo4 = OooO0Oo(i20, i18, i16) + OooO0oO(i20) + iArr2[i21] + this.X[i21] + i9;
            int i22 = i5 + OooO0Oo4;
            int OooO0o04 = OooO0o0(OooO0o03, OooO0o02, OooO0o0) + OooO0o(OooO0o03) + OooO0Oo4;
            int i23 = i13 + 4;
            int OooO0Oo5 = OooO0Oo(i22, i20, i18) + OooO0oO(i22) + iArr2[i23] + this.X[i23] + i16;
            i12 = OooO0o0 + OooO0Oo5;
            i8 = OooO0o0(OooO0o04, OooO0o03, OooO0o02) + OooO0o(OooO0o04) + OooO0Oo5;
            int i24 = i13 + 5;
            int OooO0Oo6 = OooO0Oo(i12, i22, i20) + OooO0oO(i12) + iArr2[i24] + this.X[i24] + i18;
            i11 = OooO0o02 + OooO0Oo6;
            i7 = OooO0o0(i8, OooO0o04, OooO0o03) + OooO0o(i8) + OooO0Oo6;
            int i25 = i13 + 6;
            int OooO0Oo7 = OooO0Oo(i11, i12, i22) + OooO0oO(i11) + iArr2[i25] + this.X[i25] + i20;
            i10 = OooO0o03 + OooO0Oo7;
            i6 = OooO0o0(i7, i8, OooO0o04) + OooO0o(i7) + OooO0Oo7;
            int i26 = i13 + 7;
            int OooO0Oo8 = OooO0Oo(i10, i11, i12) + OooO0oO(i10) + iArr2[i26] + this.X[i26] + i22;
            i9 = OooO0o04 + OooO0Oo8;
            i5 = OooO0o0(i6, i7, i8) + OooO0o(i6) + OooO0Oo8;
            i13 += 8;
        }
        this.H1 += i5;
        this.H2 += i6;
        this.H3 += i7;
        this.H4 += i8;
        this.H5 += i9;
        this.H6 += i10;
        this.H7 += i11;
        this.H8 += i12;
        this.xOff = 0;
        for (int i27 = 0; i27 < 16; i27++) {
            this.X[i27] = 0;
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

    public final void OooO0oo(R7N8DF4OVS r7n8df4ovs) {
        SJowARcXwM(r7n8df4ovs);
        this.H1 = r7n8df4ovs.H1;
        this.H2 = r7n8df4ovs.H2;
        this.H3 = r7n8df4ovs.H3;
        this.H4 = r7n8df4ovs.H4;
        this.H5 = r7n8df4ovs.H5;
        this.H6 = r7n8df4ovs.H6;
        this.H7 = r7n8df4ovs.H7;
        this.H8 = r7n8df4ovs.H8;
        int[] iArr = r7n8df4ovs.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = r7n8df4ovs.xOff;
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        OyIbF7L6XB();
        C4651Wja3o2vx62.OooOoo0(this.H1, i, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H2, i + 4, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H3, i + 8, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H4, i + 12, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H5, i + 16, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H6, i + 20, bArr);
        C4651Wja3o2vx62.OooOoo0(this.H7, i + 24, bArr);
        reset();
        return 28;
    }

    public final String eyd3OXAZgV() {
        return "SHA-224";
    }

    public final void reset() {
        super.reset();
        this.H1 = -1056596264;
        this.H2 = 914150663;
        this.H3 = 812702999;
        this.H4 = -150054599;
        this.H5 = -4191439;
        this.H6 = 1750603025;
        this.H7 = 1694076839;
        this.H8 = -1090891868;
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
