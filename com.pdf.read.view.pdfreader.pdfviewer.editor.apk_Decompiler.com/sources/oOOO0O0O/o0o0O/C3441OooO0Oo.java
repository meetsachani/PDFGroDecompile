package oOOO0O0O.o0O0o;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o00oo0o0.C3294DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0O0o.OooO0Oo  reason: case insensitive filesystem */
public final class C3441OooO0Oo implements C3453OooOoO0 {
    private int colorPoints;

    public C3441OooO0Oo(int i) {
        this.colorPoints = i;
    }

    public final Object HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, float f) {
        int i;
        int i2;
        int argb;
        int i3;
        float R7N8DF4OVS;
        ArrayList arrayList = new ArrayList();
        char c = 0;
        boolean z = hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY;
        if (z) {
            hISPj7KHQ7.eyd3OXAZgV();
        }
        while (hISPj7KHQ7.OooO0oo()) {
            arrayList.add(Float.valueOf((float) hISPj7KHQ7.OooOOOo()));
        }
        int i4 = 2;
        int i5 = 4;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.colorPoints = 2;
        }
        if (z) {
            hISPj7KHQ7.OyIbF7L6XB();
        }
        if (this.colorPoints == -1) {
            this.colorPoints = arrayList.size() / 4;
        }
        int i6 = this.colorPoints;
        float[] fArr = new float[i6];
        int[] iArr = new int[i6];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i = this.colorPoints * i5;
            if (i7 >= i) {
                break;
            }
            int i10 = i7 / 4;
            double floatValue = (double) ((Float) arrayList.get(i7)).floatValue();
            int i11 = i7 % 4;
            if (i11 == 0) {
                if (i10 > 0) {
                    float f2 = (float) floatValue;
                    if (fArr[i10 - 1] >= f2) {
                        fArr[i10] = f2 + 0.01f;
                    }
                }
                fArr[i10] = (float) floatValue;
            } else if (i11 == 1) {
                i8 = (int) (floatValue * 255.0d);
            } else if (i11 == 2) {
                i9 = (int) (floatValue * 255.0d);
            } else if (i11 == 3) {
                iArr[i10] = Color.argb(255, i8, i9, (int) (floatValue * 255.0d));
            }
            i7++;
            i5 = 4;
        }
        C3294DxDJysLV5r dxDJysLV5r = new C3294DxDJysLV5r(fArr, iArr);
        if (arrayList.size() <= i) {
            return dxDJysLV5r;
        }
        float[] DxDJysLV5r = dxDJysLV5r.DxDJysLV5r();
        int[] eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i12 = 0;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i12] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i12] = ((Float) arrayList.get(i)).floatValue();
                i12++;
            }
            i++;
        }
        float[] DxDJysLV5r2 = dxDJysLV5r.DxDJysLV5r();
        if (DxDJysLV5r2.length == 0) {
            DxDJysLV5r2 = fArr2;
        } else if (size != 0) {
            int length = DxDJysLV5r2.length + size;
            float[] fArr4 = new float[length];
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                float f3 = Float.NaN;
                float f4 = i14 < DxDJysLV5r2.length ? DxDJysLV5r2[i14] : Float.NaN;
                if (i15 < size) {
                    f3 = fArr2[i15];
                }
                if (Float.isNaN(f3) || f4 < f3) {
                    fArr4[i16] = f4;
                    i14++;
                } else if (Float.isNaN(f4) || f3 < f4) {
                    fArr4[i16] = f3;
                    i15++;
                } else {
                    fArr4[i16] = f4;
                    i14++;
                    i15++;
                    i13++;
                }
            }
            DxDJysLV5r2 = i13 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i13);
        }
        int length2 = DxDJysLV5r2.length;
        int[] iArr2 = new int[length2];
        int i17 = 0;
        while (i17 < length2) {
            float f5 = DxDJysLV5r2[i17];
            int binarySearch = Arrays.binarySearch(DxDJysLV5r, f5);
            int binarySearch2 = Arrays.binarySearch(fArr2, f5);
            if (binarySearch < 0 || binarySearch2 > 0) {
                if (binarySearch2 < 0) {
                    binarySearch2 = -(binarySearch2 + 1);
                }
                float f6 = fArr3[binarySearch2];
                if (eyd3OXAZgV.length < 2 || f5 == DxDJysLV5r[c]) {
                    i2 = eyd3OXAZgV[c];
                } else {
                    int i18 = 1;
                    while (i18 < DxDJysLV5r.length) {
                        float f7 = DxDJysLV5r[i18];
                        if (f7 < f5) {
                            if (i18 != DxDJysLV5r.length - 1) {
                                i18++;
                            }
                        }
                        if (i18 != DxDJysLV5r.length - 1 || f5 < f7) {
                            int i19 = i18 - 1;
                            float f8 = DxDJysLV5r[i19];
                            int OooOoO0 = C8255OooO0o0.OooOoO0((f5 - f8) / (f7 - f8), eyd3OXAZgV[i19], eyd3OXAZgV[i18]);
                            argb = Color.argb((int) (f6 * 255.0f), Color.red(OooOoO0), Color.green(OooOoO0), Color.blue(OooOoO0));
                        } else {
                            argb = Color.argb((int) (f6 * 255.0f), Color.red(eyd3OXAZgV[i18]), Color.green(eyd3OXAZgV[i18]), Color.blue(eyd3OXAZgV[i18]));
                        }
                        i2 = argb;
                        c = 0;
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i17] = i2;
            } else {
                int i20 = eyd3OXAZgV[binarySearch];
                if (size < i4 || f5 <= fArr2[c]) {
                    i3 = Color.argb((int) (fArr3[c] * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                } else {
                    int i21 = 1;
                    while (i21 < size) {
                        float f9 = fArr2[i21];
                        int i22 = (f9 > f5 ? 1 : (f9 == f5 ? 0 : -1));
                        if (i22 >= 0 || i21 == size - 1) {
                            if (i22 <= 0) {
                                R7N8DF4OVS = fArr3[i21];
                            } else {
                                int i23 = i21 - 1;
                                float f10 = fArr2[i23];
                                R7N8DF4OVS = C3321OyIbF7L6XB.R7N8DF4OVS(fArr3[i23], fArr3[i21], (f5 - f10) / (f9 - f10));
                            }
                            i3 = Color.argb((int) (R7N8DF4OVS * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                        } else {
                            i21++;
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArr2[i17] = i3;
            }
            i17++;
            i4 = 2;
        }
        return new C3294DxDJysLV5r(DxDJysLV5r2, iArr2);
    }
}
