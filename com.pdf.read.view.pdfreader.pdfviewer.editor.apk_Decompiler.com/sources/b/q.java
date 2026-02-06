package b;

import java.nio.charset.Charset;
import java.util.Arrays;
import oOOO0O0O.o00oo000.OooO00o;
import oOOO0O0O.o00oo000.OooO0o;

final class q extends f {
    final transient byte[][] f;
    final transient int[] g;

    public q(HISPj7KHQ7 hISPj7KHQ7, int i) {
        super((byte[]) null);
        OooO0o.HISPj7KHQ7(hISPj7KHQ7.o0000OO, 0, (long) i);
        OooO00o oooO00o = hISPj7KHQ7.o0000OO0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = oooO00o.eyd3OXAZgV;
            int i6 = oooO00o.Wja3o2vx62;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                oooO00o = oooO00o.R7N8DF4OVS;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f = new byte[i4][];
        this.g = new int[(i4 * 2)];
        OooO00o oooO00o2 = hISPj7KHQ7.o0000OO0;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f;
            bArr[i7] = oooO00o2.HISPj7KHQ7;
            int i8 = oooO00o2.eyd3OXAZgV;
            int i9 = oooO00o2.Wja3o2vx62;
            int i10 = (i8 - i9) + i2;
            i2 = i10 > i ? i : i10;
            int[] iArr = this.g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            oooO00o2.DxDJysLV5r = true;
            i7++;
            oooO00o2 = oooO00o2.R7N8DF4OVS;
        }
    }

    private int b(int i) {
        return Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
    }

    private f k() {
        return new f(i());
    }

    public byte a(int i) {
        OooO0o.HISPj7KHQ7((long) this.g[this.f.length - 1], (long) i, 1);
        int b2 = b(i);
        int i2 = b2 == 0 ? 0 : this.g[b2 - 1];
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        return bArr[b2][(i - i2) + iArr[bArr.length + b2]];
    }

    public f c() {
        return k().c();
    }

    public f d() {
        return k().d();
    }

    public f e() {
        return k().e();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.h() == h() && a(0, fVar, 0, h())) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return k().f();
    }

    public f g() {
        return k().g();
    }

    public int h() {
        return this.g[this.f.length - 1];
    }

    public int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int length = this.f.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f[i2];
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            for (int i7 = i5; i7 < (i6 - i4) + i5; i7++) {
                i3 = (i3 * 31) + bArr[i7];
            }
            i2++;
            i4 = i6;
        }
        this.d = i3;
        return i3;
    }

    public byte[] i() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    public byte[] j() {
        return i();
    }

    public String toString() {
        return k().toString();
    }

    public f a(int i, int i2) {
        return k().a(i, i2);
    }

    public String b() {
        return k().b();
    }

    public String a() {
        return k().a();
    }

    public void a(HISPj7KHQ7 hISPj7KHQ7) {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            OooO00o oooO00o = new OooO00o(this.f[i], i3, (i3 + i4) - i2);
            OooO00o oooO00o2 = hISPj7KHQ7.o0000OO0;
            if (oooO00o2 == null) {
                oooO00o.cWbN6pumKk = oooO00o;
                oooO00o.R7N8DF4OVS = oooO00o;
                hISPj7KHQ7.o0000OO0 = oooO00o;
            } else {
                oooO00o2.cWbN6pumKk.Wja3o2vx62(oooO00o);
            }
            i++;
            i2 = i4;
        }
        hISPj7KHQ7.o0000OO += (long) i2;
    }

    public boolean a(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > h() - i3) {
            return false;
        }
        int b2 = b(i);
        while (i3 > 0) {
            int i4 = b2 == 0 ? 0 : this.g[b2 - 1];
            int min = Math.min(i3, ((this.g[b2] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr = this.f;
            if (!fVar.a(i2, bArr[b2], (i - i4) + iArr[bArr.length + b2], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            b2++;
        }
        return true;
    }

    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > h() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int b2 = b(i);
        while (i3 > 0) {
            int i4 = b2 == 0 ? 0 : this.g[b2 - 1];
            int min = Math.min(i3, ((this.g[b2] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr2 = this.f;
            int i5 = iArr[bArr2.length + b2];
            byte[] bArr3 = bArr2[b2];
            int i6 = (i - i4) + i5;
            Charset charset = OooO0o.HISPj7KHQ7;
            for (int i7 = 0; i7 < min; i7++) {
                if (bArr3[i7 + i6] != bArr[i7 + i2]) {
                    return false;
                }
            }
            i += min;
            i2 += min;
            i3 -= min;
            b2++;
        }
        return true;
    }
}
