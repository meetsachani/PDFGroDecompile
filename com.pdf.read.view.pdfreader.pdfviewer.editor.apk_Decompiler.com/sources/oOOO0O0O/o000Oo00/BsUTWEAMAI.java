package oOOO0O0O.o000Oo00;

import android.graphics.Path;
import android.util.Log;
import com.artifex.sonui.editor.R;

public final class BsUTWEAMAI {
    /* access modifiers changed from: private */
    public final float[] mParams;
    /* access modifiers changed from: private */
    public char mType;

    public BsUTWEAMAI(char c, float[] fArr) {
        this.mType = c;
        this.mParams = fArr;
    }

    public static void BsUTWEAMAI(BsUTWEAMAI[] bsUTWEAMAIArr, Path path) {
        int i;
        int i2;
        int i3;
        float[] fArr;
        char c;
        int i4;
        float[] fArr2;
        char c2;
        int i5;
        float f;
        float f2;
        int i6;
        float f3;
        float f4;
        int i7;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        BsUTWEAMAI[] bsUTWEAMAIArr2 = bsUTWEAMAIArr;
        Path path2 = path;
        int i8 = 6;
        float[] fArr3 = new float[6];
        int length = bsUTWEAMAIArr2.length;
        char c3 = 'm';
        char c4 = 'm';
        int i9 = 0;
        while (i9 < length) {
            BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAIArr2[i9];
            char HISPj7KHQ7 = bsUTWEAMAI.mType;
            float[] eyd3OXAZgV = bsUTWEAMAI.mParams;
            float f19 = fArr3[0];
            float f20 = fArr3[1];
            float f21 = fArr3[2];
            float f22 = fArr3[3];
            float f23 = fArr3[4];
            float f24 = fArr3[5];
            switch (HISPj7KHQ7) {
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /*65*/:
                case R.styleable.AppCompatTheme_textAppearanceListItem /*97*/:
                    i = 7;
                    break;
                case R.styleable.AppCompatTheme_editTextColor /*67*/:
                case R.styleable.AppCompatTheme_textAppearanceListItemSmall /*99*/:
                    i = i8;
                    break;
                case R.styleable.AppCompatTheme_listDividerAlertDialog /*72*/:
                case R.styleable.AppCompatTheme_ratingBarStyle /*86*/:
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case R.styleable.AppCompatTheme_panelMenuListTheme /*81*/:
                case R.styleable.AppCompatTheme_popupMenuStyle /*83*/:
                case 'q':
                case 's':
                    i = 4;
                    break;
                case R.styleable.AppCompatTheme_seekBarStyle /*90*/:
                case INVALID_ADS_ENDPOINT_VALUE:
                    path.close();
                    path2.moveTo(f23, f24);
                    f19 = f23;
                    f21 = f19;
                    f20 = f24;
                    f22 = f20;
                    break;
            }
            i = 2;
            float f25 = f23;
            float f26 = f24;
            float f27 = f19;
            float f28 = f20;
            int i10 = 0;
            while (i10 < eyd3OXAZgV.length) {
                if (HISPj7KHQ7 != 'A') {
                    if (HISPj7KHQ7 != 'C') {
                        if (HISPj7KHQ7 == 'H') {
                            i2 = i10;
                            fArr = eyd3OXAZgV;
                            c = HISPj7KHQ7;
                            i3 = i9;
                            path2.lineTo(fArr[i2], f28);
                            f27 = fArr[i2];
                        } else if (HISPj7KHQ7 == 'Q') {
                            i6 = i10;
                            fArr = eyd3OXAZgV;
                            c = HISPj7KHQ7;
                            i3 = i9;
                            int i11 = i6 + 1;
                            int i12 = i6 + 2;
                            int i13 = i6 + 3;
                            path2.quadTo(fArr[i6], fArr[i11], fArr[i12], fArr[i13]);
                            f3 = fArr[i6];
                            f4 = fArr[i11];
                            f27 = fArr[i12];
                            f28 = fArr[i13];
                        } else if (HISPj7KHQ7 == 'V') {
                            i2 = i10;
                            fArr = eyd3OXAZgV;
                            c = HISPj7KHQ7;
                            i3 = i9;
                            path2.lineTo(f27, fArr[i2]);
                            f28 = fArr[i2];
                        } else if (HISPj7KHQ7 != 'a') {
                            if (HISPj7KHQ7 != 'c') {
                                if (HISPj7KHQ7 == 'h') {
                                    i2 = i10;
                                    float f29 = f28;
                                    path2.rLineTo(eyd3OXAZgV[i2], 0.0f);
                                    f27 += eyd3OXAZgV[i2];
                                } else if (HISPj7KHQ7 == 'q') {
                                    i2 = i10;
                                    float f30 = f28;
                                    float f31 = f27;
                                    int i14 = i2 + 1;
                                    int i15 = i2 + 2;
                                    int i16 = i2 + 3;
                                    path2.rQuadTo(eyd3OXAZgV[i2], eyd3OXAZgV[i14], eyd3OXAZgV[i15], eyd3OXAZgV[i16]);
                                    float f32 = f31 + eyd3OXAZgV[i2];
                                    float f33 = f31 + eyd3OXAZgV[i15];
                                    f28 = f30 + eyd3OXAZgV[i16];
                                    f22 = eyd3OXAZgV[i14] + f30;
                                    f21 = f32;
                                    fArr = eyd3OXAZgV;
                                    c = HISPj7KHQ7;
                                    i3 = i9;
                                    f27 = f33;
                                } else if (HISPj7KHQ7 == 'v') {
                                    i2 = i10;
                                    float f34 = f27;
                                    path2.rLineTo(0.0f, eyd3OXAZgV[i2]);
                                    f28 += eyd3OXAZgV[i2];
                                } else if (HISPj7KHQ7 != 'L') {
                                    if (HISPj7KHQ7 == 'M') {
                                        i2 = i10;
                                        f27 = eyd3OXAZgV[i2];
                                        f28 = eyd3OXAZgV[i2 + 1];
                                        if (i2 > 0) {
                                            path2.lineTo(f27, f28);
                                        } else {
                                            path2.moveTo(f27, f28);
                                        }
                                    } else if (HISPj7KHQ7 == 'S') {
                                        i2 = i10;
                                        float f35 = f28;
                                        float f36 = f27;
                                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                            f13 = (f35 * 2.0f) - f22;
                                            f14 = (f36 * 2.0f) - f21;
                                        } else {
                                            f14 = f36;
                                            f13 = f35;
                                        }
                                        int i17 = i2 + 1;
                                        int i18 = i2 + 2;
                                        int i19 = i2 + 3;
                                        path.cubicTo(f14, f13, eyd3OXAZgV[i2], eyd3OXAZgV[i17], eyd3OXAZgV[i18], eyd3OXAZgV[i19]);
                                        float f37 = eyd3OXAZgV[i2];
                                        float f38 = eyd3OXAZgV[i17];
                                        f27 = eyd3OXAZgV[i18];
                                        f28 = eyd3OXAZgV[i19];
                                        f22 = f38;
                                        f21 = f37;
                                    } else if (HISPj7KHQ7 == 'T') {
                                        i7 = i10;
                                        float f39 = f28;
                                        float f40 = f27;
                                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                            f10 = (f40 * 2.0f) - f21;
                                            f11 = (f39 * 2.0f) - f22;
                                        } else {
                                            f10 = f40;
                                            f11 = f39;
                                        }
                                        int i20 = i7 + 1;
                                        path2.quadTo(f10, f11, eyd3OXAZgV[i7], eyd3OXAZgV[i20]);
                                        f8 = eyd3OXAZgV[i7];
                                        f12 = eyd3OXAZgV[i20];
                                        f22 = f11;
                                        f21 = f10;
                                        fArr = eyd3OXAZgV;
                                        c = HISPj7KHQ7;
                                        i3 = i9;
                                        f27 = f8;
                                        f28 = f12;
                                    } else if (HISPj7KHQ7 == 'l') {
                                        i2 = i10;
                                        int i21 = i2 + 1;
                                        path2.rLineTo(eyd3OXAZgV[i2], eyd3OXAZgV[i21]);
                                        f27 += eyd3OXAZgV[i2];
                                        f28 += eyd3OXAZgV[i21];
                                    } else if (HISPj7KHQ7 == c3) {
                                        i2 = i10;
                                        float f41 = eyd3OXAZgV[i2];
                                        f27 += f41;
                                        float f42 = eyd3OXAZgV[i2 + 1];
                                        f28 += f42;
                                        if (i2 > 0) {
                                            path2.rLineTo(f41, f42);
                                        } else {
                                            path2.rMoveTo(f41, f42);
                                        }
                                    } else if (HISPj7KHQ7 == 's') {
                                        if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                            f15 = f28 - f22;
                                            f16 = f27 - f21;
                                        } else {
                                            f16 = 0.0f;
                                            f15 = 0.0f;
                                        }
                                        int i22 = i10 + 1;
                                        int i23 = i10 + 2;
                                        int i24 = i10 + 3;
                                        i7 = i10;
                                        f5 = f28;
                                        float f43 = f27;
                                        path.rCubicTo(f16, f15, eyd3OXAZgV[i10], eyd3OXAZgV[i22], eyd3OXAZgV[i23], eyd3OXAZgV[i24]);
                                        f6 = f43 + eyd3OXAZgV[i7];
                                        f7 = f5 + eyd3OXAZgV[i22];
                                        f8 = f43 + eyd3OXAZgV[i23];
                                        f9 = eyd3OXAZgV[i24];
                                    } else if (HISPj7KHQ7 != 't') {
                                        i2 = i10;
                                    } else {
                                        if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                            f17 = f27 - f21;
                                            f18 = f28 - f22;
                                        } else {
                                            f18 = 0.0f;
                                            f17 = 0;
                                        }
                                        int i25 = i10 + 1;
                                        path2.rQuadTo(f17, f18, eyd3OXAZgV[i10], eyd3OXAZgV[i25]);
                                        float f44 = f17 + f27;
                                        float f45 = f18 + f28;
                                        f27 += eyd3OXAZgV[i10];
                                        f28 += eyd3OXAZgV[i25];
                                        f22 = f45;
                                        i2 = i10;
                                        fArr = eyd3OXAZgV;
                                        c = HISPj7KHQ7;
                                        i3 = i9;
                                        f21 = f44;
                                    }
                                    f26 = f28;
                                    f25 = f27;
                                } else {
                                    i2 = i10;
                                    int i26 = i2 + 1;
                                    path2.lineTo(eyd3OXAZgV[i2], eyd3OXAZgV[i26]);
                                    f27 = eyd3OXAZgV[i2];
                                    f28 = eyd3OXAZgV[i26];
                                }
                                fArr = eyd3OXAZgV;
                                c = HISPj7KHQ7;
                                i3 = i9;
                            } else {
                                i7 = i10;
                                f5 = f28;
                                float f46 = f27;
                                int i27 = i7 + 2;
                                int i28 = i7 + 3;
                                int i29 = i7 + 4;
                                int i30 = i7 + 5;
                                path.rCubicTo(eyd3OXAZgV[i7], eyd3OXAZgV[i7 + 1], eyd3OXAZgV[i27], eyd3OXAZgV[i28], eyd3OXAZgV[i29], eyd3OXAZgV[i30]);
                                f6 = f46 + eyd3OXAZgV[i27];
                                f7 = f5 + eyd3OXAZgV[i28];
                                f8 = f46 + eyd3OXAZgV[i29];
                                f9 = eyd3OXAZgV[i30];
                            }
                            f12 = f9 + f5;
                            f22 = f11;
                            f21 = f10;
                            fArr = eyd3OXAZgV;
                            c = HISPj7KHQ7;
                            i3 = i9;
                            f27 = f8;
                            f28 = f12;
                        } else {
                            i4 = i10;
                            float f47 = f28;
                            float f48 = f27;
                            int i31 = i4 + 5;
                            float f49 = eyd3OXAZgV[i31] + f48;
                            int i32 = i4 + 6;
                            float f50 = eyd3OXAZgV[i32] + f47;
                            float f51 = eyd3OXAZgV[i4];
                            float f52 = eyd3OXAZgV[i4 + 1];
                            float f53 = eyd3OXAZgV[i4 + 2];
                            boolean z = eyd3OXAZgV[i4 + 3] != 0.0f;
                            boolean z2 = eyd3OXAZgV[i4 + 4] != 0.0f;
                            fArr2 = eyd3OXAZgV;
                            float f54 = f53;
                            c2 = HISPj7KHQ7;
                            i5 = i9;
                            DxDJysLV5r(path, f48, f47, f49, f50, f51, f52, f54, z, z2);
                            f = f48 + fArr2[i31];
                            f2 = f47 + fArr2[i32];
                        }
                        i10 = i2 + i;
                        BsUTWEAMAI[] bsUTWEAMAIArr3 = bsUTWEAMAIArr;
                        c4 = c;
                        HISPj7KHQ7 = c4;
                        eyd3OXAZgV = fArr;
                        i9 = i3;
                        c3 = 'm';
                    } else {
                        i6 = i10;
                        fArr = eyd3OXAZgV;
                        c = HISPj7KHQ7;
                        i3 = i9;
                        int i33 = i6 + 2;
                        int i34 = i6 + 3;
                        int i35 = i6 + 4;
                        int i36 = i6 + 5;
                        path.cubicTo(fArr[i6], fArr[i6 + 1], fArr[i33], fArr[i34], fArr[i35], fArr[i36]);
                        f27 = fArr[i35];
                        f28 = fArr[i36];
                        f3 = fArr[i33];
                        f4 = fArr[i34];
                    }
                    f21 = f3;
                    f22 = f4;
                    i10 = i2 + i;
                    BsUTWEAMAI[] bsUTWEAMAIArr32 = bsUTWEAMAIArr;
                    c4 = c;
                    HISPj7KHQ7 = c4;
                    eyd3OXAZgV = fArr;
                    i9 = i3;
                    c3 = 'm';
                } else {
                    i4 = i10;
                    fArr2 = eyd3OXAZgV;
                    c2 = HISPj7KHQ7;
                    i5 = i9;
                    int i37 = i4 + 5;
                    int i38 = i4 + 6;
                    DxDJysLV5r(path, f27, f28, fArr2[i37], fArr2[i38], fArr2[i4], fArr2[i4 + 1], fArr2[i4 + 2], fArr2[i4 + 3] != 0.0f, fArr2[i4 + 4] != 0.0f);
                    f = fArr2[i37];
                    f2 = fArr2[i38];
                }
                f22 = f28;
                f21 = f27;
                i10 = i2 + i;
                BsUTWEAMAI[] bsUTWEAMAIArr322 = bsUTWEAMAIArr;
                c4 = c;
                HISPj7KHQ7 = c4;
                eyd3OXAZgV = fArr;
                i9 = i3;
                c3 = 'm';
            }
            fArr3[0] = f27;
            fArr3[1] = f28;
            fArr3[2] = f21;
            fArr3[3] = f22;
            fArr3[4] = f25;
            fArr3[5] = f26;
            c4 = bsUTWEAMAI.mType;
            i9++;
            bsUTWEAMAIArr2 = bsUTWEAMAIArr;
            i8 = 6;
            c3 = 'm';
        }
    }

    public static void DxDJysLV5r(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
        double d;
        double d2;
        float f8 = f;
        float f9 = f3;
        float f10 = f5;
        boolean z3 = z2;
        double radians = Math.toRadians((double) f7);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d3 = (double) f8;
        double d4 = (double) f2;
        double d5 = (d4 * sin) + (d3 * cos);
        double d6 = d3;
        double d7 = (double) f10;
        double d8 = d5 / d7;
        double d9 = radians;
        double d10 = (double) f6;
        double d11 = ((d4 * cos) + (((double) (-f8)) * sin)) / d10;
        double d12 = d4;
        double d13 = (double) f4;
        double d14 = ((d13 * sin) + (((double) f9) * cos)) / d7;
        double d15 = ((d13 * cos) + (((double) (-f9)) * sin)) / d10;
        double d16 = d8 - d14;
        double d17 = d11 - d15;
        double d18 = (d8 + d14) / 2.0d;
        double d19 = (d11 + d15) / 2.0d;
        double d20 = sin;
        double d21 = (d17 * d17) + (d16 * d16);
        if (d21 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d21);
            float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
            DxDJysLV5r(path, f, f2, f3, f4, f10 * sqrt, f6 * sqrt, f7, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d22);
        double d23 = d16 * sqrt2;
        double d24 = sqrt2 * d17;
        if (z == z3) {
            d2 = d18 - d24;
            d = d19 + d23;
        } else {
            d2 = d18 + d24;
            d = d19 - d23;
        }
        double atan2 = Math.atan2(d11 - d, d8 - d2);
        double atan22 = Math.atan2(d15 - d, d14 - d2) - atan2;
        int i = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
        if (z3 != (i >= 0)) {
            atan22 = i > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d25 = d2 * d7;
        double d26 = d * d10;
        double d27 = (d25 * cos) - (d26 * d20);
        double d28 = (d26 * cos) + (d25 * d20);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(d9);
        double sin2 = Math.sin(d9);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d29 = -d7;
        double d30 = d29 * cos2;
        double d31 = d10 * sin2;
        double d32 = (d30 * sin3) - (d31 * cos3);
        double d33 = d29 * sin2;
        double d34 = d10 * cos2;
        double d35 = (cos3 * d34) + (sin3 * d33);
        double d36 = d34;
        double d37 = atan22 / ((double) ceil);
        int i2 = 0;
        while (i2 < ceil) {
            double d38 = atan2 + d37;
            double sin4 = Math.sin(d38);
            double cos4 = Math.cos(d38);
            double d39 = d37;
            double d40 = (((d7 * cos2) * cos4) + d27) - (d31 * sin4);
            double d41 = d36;
            double d42 = d27;
            double d43 = (d41 * sin4) + (d7 * sin2 * cos4) + d28;
            double d44 = (d30 * sin4) - (d31 * cos4);
            double d45 = (cos4 * d41) + (sin4 * d33);
            double d46 = d38 - atan2;
            double tan = Math.tan(d46 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            double d47 = d38;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d32 * sqrt3) + d6), (float) ((d35 * sqrt3) + d12), (float) (d40 - (sqrt3 * d44)), (float) (d43 - (sqrt3 * d45)), (float) d40, (float) d43);
            i2++;
            atan2 = d47;
            d33 = d33;
            cos2 = cos2;
            ceil = ceil;
            d35 = d45;
            d7 = d7;
            d32 = d44;
            d6 = d40;
            d12 = d43;
            d27 = d42;
            d37 = d39;
            d36 = d41;
        }
    }

    public BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        this.mType = bsUTWEAMAI.mType;
        float[] fArr = bsUTWEAMAI.mParams;
        this.mParams = R7N8DF4OVS.HISPj7KHQ7(fArr.length, fArr);
    }
}
