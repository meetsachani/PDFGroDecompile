package oOOO0O0O.o00oo0o0;

import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oo0o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3294DxDJysLV5r {
    private final int[] colors;
    private final float[] positions;

    public C3294DxDJysLV5r(float[] fArr, int[] iArr) {
        this.positions = fArr;
        this.colors = iArr;
    }

    public final int BsUTWEAMAI() {
        return this.colors.length;
    }

    public final float[] DxDJysLV5r() {
        return this.positions;
    }

    public final void HISPj7KHQ7(C3294DxDJysLV5r dxDJysLV5r) {
        int i = 0;
        while (true) {
            int[] iArr = dxDJysLV5r.colors;
            if (i < iArr.length) {
                this.positions[i] = dxDJysLV5r.positions[i];
                this.colors[i] = iArr[i];
                i++;
            } else {
                return;
            }
        }
    }

    public final void R7N8DF4OVS(C3294DxDJysLV5r dxDJysLV5r, C3294DxDJysLV5r dxDJysLV5r2, float f) {
        int[] iArr;
        if (dxDJysLV5r.equals(dxDJysLV5r2)) {
            HISPj7KHQ7(dxDJysLV5r);
        } else if (f <= 0.0f) {
            HISPj7KHQ7(dxDJysLV5r);
        } else if (f >= 1.0f) {
            HISPj7KHQ7(dxDJysLV5r2);
        } else if (dxDJysLV5r.colors.length == dxDJysLV5r2.colors.length) {
            int i = 0;
            while (true) {
                iArr = dxDJysLV5r.colors;
                if (i >= iArr.length) {
                    break;
                }
                this.positions[i] = C3321OyIbF7L6XB.R7N8DF4OVS(dxDJysLV5r.positions[i], dxDJysLV5r2.positions[i], f);
                this.colors[i] = C8255OooO0o0.OooOoO0(f, dxDJysLV5r.colors[i], dxDJysLV5r2.colors[i]);
                i++;
            }
            int length = iArr.length;
            while (true) {
                float[] fArr = this.positions;
                if (length < fArr.length) {
                    int[] iArr2 = dxDJysLV5r.colors;
                    fArr[length] = fArr[iArr2.length - 1];
                    int[] iArr3 = this.colors;
                    iArr3[length] = iArr3[iArr2.length - 1];
                    length++;
                } else {
                    return;
                }
            }
        } else {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(dxDJysLV5r.colors.length);
            sb.append(" vs ");
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(sb, dxDJysLV5r2.colors.length, ")"));
        }
    }

    public final C3294DxDJysLV5r Wja3o2vx62(float[] fArr) {
        int i;
        int[] iArr = new int[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f = fArr[i2];
            int binarySearch = Arrays.binarySearch(this.positions, f);
            if (binarySearch >= 0) {
                i = this.colors[binarySearch];
            } else {
                int i3 = -(binarySearch + 1);
                if (i3 == 0) {
                    i = this.colors[0];
                } else {
                    int[] iArr2 = this.colors;
                    if (i3 == iArr2.length - 1) {
                        i = iArr2[iArr2.length - 1];
                    } else {
                        float[] fArr2 = this.positions;
                        int i4 = i3 - 1;
                        float f2 = fArr2[i4];
                        i = C8255OooO0o0.OooOoO0((f - f2) / (fArr2[i3] - f2), iArr2[i4], iArr2[i3]);
                    }
                }
            }
            iArr[i2] = i;
        }
        return new C3294DxDJysLV5r(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3294DxDJysLV5r.class != obj.getClass()) {
            return false;
        }
        C3294DxDJysLV5r dxDJysLV5r = (C3294DxDJysLV5r) obj;
        return Arrays.equals(this.positions, dxDJysLV5r.positions) && Arrays.equals(this.colors, dxDJysLV5r.colors);
    }

    public final int[] eyd3OXAZgV() {
        return this.colors;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.colors) + (Arrays.hashCode(this.positions) * 31);
    }
}
