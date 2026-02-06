package com.bytedance.sdk.component.vDE.Is.vDE;

import java.util.Arrays;

final class bTR extends EM {
    final transient int[] Da;
    final transient byte[][] bTR;

    public bTR(Is is, int i) {
        super((byte[]) null);
        VH.Is(is.vDE, 0, (long) i);
        eV eVVar = is.Is;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = eVVar.Eq;
            int i6 = eVVar.vDE;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                eVVar = eVVar.rJU;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.bTR = new byte[i4][];
        this.Da = new int[(i4 * 2)];
        eV eVVar2 = is.Is;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.bTR;
            bArr[i7] = eVVar2.Is;
            int i8 = eVVar2.Eq;
            int i9 = eVVar2.vDE;
            int i10 = (i8 - i9) + i2;
            i2 = i10 > i ? i : i10;
            int[] iArr = this.Da;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            eVVar2.EM = true;
            i7++;
            eVVar2 = eVVar2.rJU;
        }
    }

    private EM eV() {
        return new EM(EM());
    }

    public byte[] EM() {
        int[] iArr = this.Da;
        byte[][] bArr = this.bTR;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.Da;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.bTR[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    public int Eq() {
        return this.Da[this.bTR.length - 1];
    }

    public String Is() {
        return eV().Is();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EM) {
            EM em = (EM) obj;
            return em.Eq() == Eq() && Is(0, em, 0, Eq());
        }
    }

    public int hashCode() {
        int i = this.eV;
        if (i != 0) {
            return i;
        }
        int length = this.bTR.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.bTR[i2];
            int[] iArr = this.Da;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.eV = i3;
        return i3;
    }

    public String toString() {
        return eV().toString();
    }

    public String vDE() {
        return eV().vDE();
    }

    private int vDE(int i) {
        int binarySearch = Arrays.binarySearch(this.Da, 0, this.bTR.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    public EM Is(int i, int i2) {
        return eV().Is(i, i2);
    }

    public byte Is(int i) {
        int i2;
        VH.Is((long) this.Da[this.bTR.length - 1], (long) i, 1);
        int vDE = vDE(i);
        if (vDE == 0) {
            i2 = 0;
        } else {
            i2 = this.Da[vDE - 1];
        }
        int[] iArr = this.Da;
        byte[][] bArr = this.bTR;
        return bArr[vDE][(i - i2) + iArr[bArr.length + vDE]];
    }

    public boolean Is(int i, EM em, int i2, int i3) {
        int i4;
        if (i < 0 || i > Eq() - i3) {
            return false;
        }
        int vDE = vDE(i);
        while (i3 > 0) {
            if (vDE == 0) {
                i4 = 0;
            } else {
                i4 = this.Da[vDE - 1];
            }
            int min = Math.min(i3, ((this.Da[vDE] - i4) + i4) - i);
            int[] iArr = this.Da;
            byte[][] bArr = this.bTR;
            if (!em.Is(i2, bArr[vDE], (i - i4) + iArr[bArr.length + vDE], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            vDE++;
        }
        return true;
    }

    public boolean Is(int i, byte[] bArr, int i2, int i3) {
        int i4;
        if (i < 0 || i > Eq() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int vDE = vDE(i);
        while (i3 > 0) {
            if (vDE == 0) {
                i4 = 0;
            } else {
                i4 = this.Da[vDE - 1];
            }
            int min = Math.min(i3, ((this.Da[vDE] - i4) + i4) - i);
            int[] iArr = this.Da;
            byte[][] bArr2 = this.bTR;
            if (!VH.Is(bArr2[vDE], (i - i4) + iArr[bArr2.length + vDE], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            vDE++;
        }
        return true;
    }
}
