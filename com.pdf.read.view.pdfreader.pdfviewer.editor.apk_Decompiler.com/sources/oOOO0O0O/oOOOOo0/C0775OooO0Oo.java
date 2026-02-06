package oOOO0O0O.OoooOo0;

import com.ironsource.d9;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooO0Oo  reason: case insensitive filesystem */
public final class C0775OooO0Oo {
    public int[] HISPj7KHQ7 = new int[16];
    public int Wja3o2vx62;

    public final void DxDJysLV5r(int i, int i2) {
        if (i < 0 || i >= this.Wja3o2vx62) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "set index ", " must be between 0 .. ");
            OooOO0.append(this.Wja3o2vx62 - 1);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        int[] iArr = this.HISPj7KHQ7;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final void HISPj7KHQ7(int i) {
        int i2 = this.Wja3o2vx62 + 1;
        int[] iArr = this.HISPj7KHQ7;
        if (iArr.length < i2) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.HISPj7KHQ7 = copyOf;
        }
        int[] iArr2 = this.HISPj7KHQ7;
        int i3 = this.Wja3o2vx62;
        iArr2[i3] = i;
        this.Wja3o2vx62 = i3 + 1;
    }

    public final int Wja3o2vx62(int i) {
        if (i >= 0 && i < this.Wja3o2vx62) {
            return this.HISPj7KHQ7[i];
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index ", " must be in 0..");
        OooOO0.append(this.Wja3o2vx62 - 1);
        throw new IndexOutOfBoundsException(OooOO0.toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r7 = (oOOO0O0O.OoooOo0.C0775OooO0Oo) r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof oOOO0O0O.OoooOo0.C0775OooO0Oo
            r1 = 0
            if (r0 == 0) goto L_0x002e
            oOOO0O0O.OoooOo0.OooO0Oo r7 = (oOOO0O0O.OoooOo0.C0775OooO0Oo) r7
            int r0 = r7.Wja3o2vx62
            int r2 = r6.Wja3o2vx62
            if (r0 == r2) goto L_0x000e
            goto L_0x002e
        L_0x000e:
            int[] r0 = r6.HISPj7KHQ7
            int[] r7 = r7.HISPj7KHQ7
            oOOO0O0O.oO0oOOoO.SJowARcXwM r2 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r1, r2)
            int r3 = r2.HISPj7KHQ7()
            int r2 = r2.DxDJysLV5r()
            if (r3 > r2) goto L_0x002c
        L_0x0020:
            r4 = r0[r3]
            r5 = r7[r3]
            if (r4 == r5) goto L_0x0027
            return r1
        L_0x0027:
            if (r3 == r2) goto L_0x002c
            int r3 = r3 + 1
            goto L_0x0020
        L_0x002c:
            r7 = 1
            return r7
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0775OooO0Oo.equals(java.lang.Object):boolean");
    }

    public final int eyd3OXAZgV(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.Wja3o2vx62)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index ", " must be in 0..");
            OooOO0.append(this.Wja3o2vx62 - 1);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        int[] iArr = this.HISPj7KHQ7;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            C8179OooO0oO.OooooO0(i, i + 1, i2, iArr, iArr);
        }
        this.Wja3o2vx62--;
        return i3;
    }

    public final int hashCode() {
        int[] iArr = this.HISPj7KHQ7;
        int i = this.Wja3o2vx62;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += Integer.hashCode(iArr[i3]) * 31;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(d9.i.d);
        int[] iArr = this.HISPj7KHQ7;
        int i = this.Wja3o2vx62;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append(d9.i.e);
                break;
            }
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append("...");
                break;
            }
            if (i2 != 0) {
                sb.append(", ");
            }
            sb.append(i3);
            i2++;
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
