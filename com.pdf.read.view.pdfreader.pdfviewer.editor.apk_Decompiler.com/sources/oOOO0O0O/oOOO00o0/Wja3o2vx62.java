package oOOO0O0O.oOOO00o0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.slf4j.Marker;

public final class Wja3o2vx62 {
    private int[] coefficients;
    private int degree;
    private HISPj7KHQ7 field;

    public Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.field = hISPj7KHQ7;
        this.degree = i;
        int[] iArr = new int[(i + 1)];
        this.coefficients = iArr;
        iArr[i] = 1;
    }

    public static int Wja3o2vx62(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oOOO00o0.Wja3o2vx62, java.lang.Object] */
    public final Wja3o2vx62 HISPj7KHQ7() {
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = {1};
        int[] iArr4 = this.coefficients;
        if (iArr4.length < 1) {
            iArr = new int[1];
            System.arraycopy(iArr3, 0, iArr, 0, 1);
            iArr3 = iArr4;
        } else {
            iArr = new int[iArr4.length];
            System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
        }
        for (int length = iArr3.length - 1; length >= 0; length--) {
            HISPj7KHQ7 hISPj7KHQ7 = this.field;
            int i = iArr[length];
            int i2 = iArr3[length];
            hISPj7KHQ7.getClass();
            iArr[length] = i ^ i2;
        }
        HISPj7KHQ7 hISPj7KHQ72 = this.field;
        ? obj = new Object();
        obj.field = hISPj7KHQ72;
        int Wja3o2vx62 = Wja3o2vx62(iArr);
        if (Wja3o2vx62 == -1) {
            iArr2 = new int[1];
        } else {
            int i3 = Wja3o2vx62 + 1;
            if (iArr.length == i3) {
                int[] iArr5 = new int[iArr.length];
                System.arraycopy(iArr, 0, iArr5, 0, iArr.length);
                iArr2 = iArr5;
            } else {
                int[] iArr6 = new int[i3];
                System.arraycopy(iArr, 0, iArr6, 0, i3);
                iArr2 = iArr6;
            }
        }
        obj.coefficients = iArr2;
        obj.degree = iArr2.length - 1;
        while (true) {
            int i4 = obj.degree;
            if (i4 < 0 || obj.coefficients[i4] != 0) {
                return obj;
            }
            obj.degree = i4 - 1;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Wja3o2vx62)) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
            if (this.field.equals(wja3o2vx62.field) && this.degree == wja3o2vx62.degree) {
                int[] iArr = this.coefficients;
                int[] iArr2 = wja3o2vx62.coefficients;
                int Wja3o2vx62 = Wja3o2vx62(iArr);
                if (Wja3o2vx62 == Wja3o2vx62(iArr2)) {
                    int i = 0;
                    while (i <= Wja3o2vx62) {
                        if (iArr[i] == iArr2[i]) {
                            i++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.field.hashCode();
        int i = 0;
        while (true) {
            int[] iArr = this.coefficients;
            if (i >= iArr.length) {
                return hashCode;
            }
            hashCode = (hashCode * 31) + iArr[i];
            i++;
        }
    }

    public final String toString() {
        String str = " Polynomial over " + this.field.toString() + ": \n";
        for (int i = 0; i < this.coefficients.length; i++) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(this.field.HISPj7KHQ7(this.coefficients[i]));
            OooOO0O.append("Y^");
            OooOO0O.append(i);
            OooOO0O.append(Marker.ANY_NON_NULL_MARKER);
            str = OooOO0O.toString();
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(str, ";");
    }
}
