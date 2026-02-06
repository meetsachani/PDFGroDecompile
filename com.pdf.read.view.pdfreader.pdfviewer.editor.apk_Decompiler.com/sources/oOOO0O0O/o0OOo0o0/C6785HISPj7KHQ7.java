package oOOO0O0O.o0ooO0o0;

import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oOO00o.C8950HISPj7KHQ7;
import oOOO0O0O.oOO00o0O.C8956Wja3o2vx62;
import oOOO0O0O.oOO00oO0.C8959HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;
import oOOO0O0O.ooooOOo0.OooOo00;
import org.bouncycastle.crypto.OutputLengthException;

/* renamed from: oOOO0O0O.o0ooO0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6785HISPj7KHQ7 {
    private C8959HISPj7KHQ7 bp;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO00oO0.HISPj7KHQ7, java.lang.Object] */
    public C6785HISPj7KHQ7(boolean z, byte[] bArr, byte[] bArr2) {
        C8950HISPj7KHQ7 hISPj7KHQ7 = new C8950HISPj7KHQ7(new C8956Wja3o2vx62());
        C7678HISPj7KHQ7 hISPj7KHQ72 = new C7678HISPj7KHQ7(17);
        ? obj = new Object();
        obj.DxDJysLV5r = hISPj7KHQ7;
        obj.BsUTWEAMAI = hISPj7KHQ72;
        obj.HISPj7KHQ7 = new byte[hISPj7KHQ7.Wja3o2vx62()];
        obj.Wja3o2vx62 = 0;
        this.bp = obj;
        OooOo00 oooOo00 = new OooOo00(new C10051OooOOoo(bArr), bArr2);
        C8959HISPj7KHQ7 hISPj7KHQ73 = this.bp;
        hISPj7KHQ73.eyd3OXAZgV = z;
        hISPj7KHQ73.Wja3o2vx62();
        hISPj7KHQ73.BsUTWEAMAI.getClass();
        hISPj7KHQ73.DxDJysLV5r.eyd3OXAZgV(z, oooOo00);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000d, code lost:
        if (r0.eyd3OXAZgV != false) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] HISPj7KHQ7() {
        /*
            r4 = this;
            oOOO0O0O.oOO00oO0.HISPj7KHQ7 r0 = r4.bp
            int r1 = r0.Wja3o2vx62
            byte[] r2 = r0.HISPj7KHQ7
            int r3 = r2.length
            int r3 = r1 % r3
            if (r3 != 0) goto L_0x0012
            boolean r3 = r0.eyd3OXAZgV
            if (r3 == 0) goto L_0x0014
        L_0x000f:
            int r2 = r2.length
            int r1 = r1 + r2
            goto L_0x0014
        L_0x0012:
            int r1 = r1 - r3
            goto L_0x000f
        L_0x0014:
            byte[] r2 = new byte[r1]
            int r0 = r0.HISPj7KHQ7(r2)     // Catch:{ Exception -> 0x0023 }
            if (r0 == r1) goto L_0x0023
            byte[] r1 = new byte[r0]
            r3 = 0
            java.lang.System.arraycopy(r2, r3, r1, r3, r0)
            return r1
        L_0x0023:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0o0.C6785HISPj7KHQ7.HISPj7KHQ7():byte[]");
    }

    public final byte[] Wja3o2vx62(int i, int i2, byte[] bArr) {
        C8959HISPj7KHQ7 hISPj7KHQ7 = this.bp;
        int i3 = hISPj7KHQ7.Wja3o2vx62 + i2;
        byte[] bArr2 = hISPj7KHQ7.HISPj7KHQ7;
        int length = i3 % bArr2.length;
        int max = length == 0 ? Math.max(0, i3 - bArr2.length) : i3 - length;
        byte[] bArr3 = max > 0 ? new byte[max] : null;
        C8959HISPj7KHQ7 hISPj7KHQ72 = this.bp;
        if (i2 >= 0) {
            int Wja3o2vx62 = hISPj7KHQ72.DxDJysLV5r.Wja3o2vx62();
            int i4 = hISPj7KHQ72.Wja3o2vx62 + i2;
            byte[] bArr4 = hISPj7KHQ72.HISPj7KHQ7;
            int length2 = i4 % bArr4.length;
            int max2 = length2 == 0 ? Math.max(0, i4 - bArr4.length) : i4 - length2;
            if (max2 <= 0 || max2 <= bArr3.length) {
                byte[] bArr5 = hISPj7KHQ72.HISPj7KHQ7;
                int length3 = bArr5.length;
                int i5 = hISPj7KHQ72.Wja3o2vx62;
                int i6 = length3 - i5;
                if (i2 > i6) {
                    System.arraycopy(bArr, i, bArr5, i5, i6);
                    int HISPj7KHQ7 = hISPj7KHQ72.DxDJysLV5r.HISPj7KHQ7(hISPj7KHQ72.HISPj7KHQ7, 0, 0, bArr3);
                    hISPj7KHQ72.Wja3o2vx62 = 0;
                    i2 -= i6;
                    i += i6;
                    while (i2 > hISPj7KHQ72.HISPj7KHQ7.length) {
                        HISPj7KHQ7 += hISPj7KHQ72.DxDJysLV5r.HISPj7KHQ7(bArr, i, HISPj7KHQ7, bArr3);
                        i2 -= Wja3o2vx62;
                        i += Wja3o2vx62;
                    }
                }
                System.arraycopy(bArr, i, hISPj7KHQ72.HISPj7KHQ7, hISPj7KHQ72.Wja3o2vx62, i2);
                hISPj7KHQ72.Wja3o2vx62 += i2;
                return bArr3;
            }
            throw new OutputLengthException("output buffer too short");
        }
        hISPj7KHQ72.getClass();
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
