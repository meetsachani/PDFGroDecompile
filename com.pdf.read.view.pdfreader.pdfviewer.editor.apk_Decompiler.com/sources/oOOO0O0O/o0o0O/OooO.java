package oOOO0O0O.o0O0o;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;

public abstract class OooO {
    public static final C3214HISPj7KHQ7 HISPj7KHQ7 = C3214HISPj7KHQ7.HISPj7KHQ7("t", "s", "e", "o", "i", "h", "to", "ti");
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    private static final float MAX_CP_VALUE = 100.0f;
    public static final C3214HISPj7KHQ7 Wja3o2vx62 = C3214HISPj7KHQ7.HISPj7KHQ7("x", "y");
    private static C0789OooOOoo pathInterpolatorCache;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: android.view.animation.PathInterpolator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: android.view.animation.Interpolator} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.view.animation.Interpolator HISPj7KHQ7(android.graphics.PointF r8, android.graphics.PointF r9) {
        /*
            float r0 = r8.x
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = oOOO0O0O.o00ooO00.C3321OyIbF7L6XB.Wja3o2vx62(r0, r1, r2)
            r8.x = r0
            float r0 = r8.y
            r3 = -1027080192(0xffffffffc2c80000, float:-100.0)
            r4 = 1120403456(0x42c80000, float:100.0)
            float r0 = oOOO0O0O.o00ooO00.C3321OyIbF7L6XB.Wja3o2vx62(r0, r3, r4)
            r8.y = r0
            float r0 = r9.x
            float r0 = oOOO0O0O.o00ooO00.C3321OyIbF7L6XB.Wja3o2vx62(r0, r1, r2)
            r9.x = r0
            float r0 = r9.y
            float r0 = oOOO0O0O.o00ooO00.C3321OyIbF7L6XB.Wja3o2vx62(r0, r3, r4)
            r9.y = r0
            float r1 = r8.x
            float r3 = r8.y
            float r4 = r9.x
            android.graphics.Matrix r5 = oOOO0O0O.o00ooO00.C3320OooO0OO.HISPj7KHQ7
            r5 = 0
            int r6 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r6 == 0) goto L_0x003b
            r6 = 527(0x20f, float:7.38E-43)
            float r6 = (float) r6
            float r6 = r6 * r1
            int r1 = (int) r6
            goto L_0x003d
        L_0x003b:
            r1 = 17
        L_0x003d:
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 == 0) goto L_0x0046
            int r1 = r1 * 31
            float r1 = (float) r1
            float r1 = r1 * r3
            int r1 = (int) r1
        L_0x0046:
            int r3 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x004f
            int r1 = r1 * 31
            float r1 = (float) r1
            float r1 = r1 * r4
            int r1 = (int) r1
        L_0x004f:
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0058
            int r1 = r1 * 31
            float r1 = (float) r1
            float r1 = r1 * r0
            int r1 = (int) r1
        L_0x0058:
            boolean r0 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.DxDJysLV5r()
            r3 = 0
            if (r0 == 0) goto L_0x0061
            r4 = r3
            goto L_0x007c
        L_0x0061:
            java.lang.Class<oOOO0O0O.o0O0o.OooO> r0 = oOOO0O0O.o0O0o.OooO.class
            monitor-enter(r0)
            oOOO0O0O.OoooOo0.OooOOoo r4 = pathInterpolatorCache     // Catch:{ all -> 0x00da }
            if (r4 != 0) goto L_0x0070
            oOOO0O0O.OoooOo0.OooOOoo r4 = new oOOO0O0O.OoooOo0.OooOOoo     // Catch:{ all -> 0x00da }
            r6 = 0
            r4.<init>(r6)     // Catch:{ all -> 0x00da }
            pathInterpolatorCache = r4     // Catch:{ all -> 0x00da }
        L_0x0070:
            oOOO0O0O.OoooOo0.OooOOoo r4 = pathInterpolatorCache     // Catch:{ all -> 0x00da }
            r4.getClass()     // Catch:{ all -> 0x00da }
            java.lang.Object r4 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r4, r1)     // Catch:{ all -> 0x00da }
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4     // Catch:{ all -> 0x00da }
            monitor-exit(r0)     // Catch:{ all -> 0x00da }
        L_0x007c:
            if (r4 == 0) goto L_0x0085
            java.lang.Object r0 = r4.get()
            r3 = r0
            android.view.animation.Interpolator r3 = (android.view.animation.Interpolator) r3
        L_0x0085:
            if (r4 == 0) goto L_0x0089
            if (r3 != 0) goto L_0x00d9
        L_0x0089:
            float r0 = r8.x     // Catch:{ IllegalArgumentException -> 0x0098 }
            float r3 = r8.y     // Catch:{ IllegalArgumentException -> 0x0098 }
            float r4 = r9.x     // Catch:{ IllegalArgumentException -> 0x0098 }
            float r6 = r9.y     // Catch:{ IllegalArgumentException -> 0x0098 }
            android.view.animation.PathInterpolator r7 = new android.view.animation.PathInterpolator     // Catch:{ IllegalArgumentException -> 0x0098 }
            r7.<init>(r0, r3, r4, r6)     // Catch:{ IllegalArgumentException -> 0x0098 }
            r3 = r7
            goto L_0x00c1
        L_0x0098:
            r0 = move-exception
            java.lang.String r3 = "The Path cannot loop back on itself."
            java.lang.String r0 = r0.getMessage()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x00bb
            float r0 = r8.x
            float r0 = java.lang.Math.min(r0, r2)
            float r8 = r8.y
            float r2 = r9.x
            float r2 = java.lang.Math.max(r2, r5)
            float r9 = r9.y
            android.view.animation.PathInterpolator r3 = new android.view.animation.PathInterpolator
            r3.<init>(r0, r8, r2, r9)
            goto L_0x00c1
        L_0x00bb:
            android.view.animation.LinearInterpolator r8 = new android.view.animation.LinearInterpolator
            r8.<init>()
            r3 = r8
        L_0x00c1:
            boolean r8 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.DxDJysLV5r()
            if (r8 != 0) goto L_0x00d9
            java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference     // Catch:{ ArrayIndexOutOfBoundsException -> 0x00d9 }
            r8.<init>(r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x00d9 }
            java.lang.Class<oOOO0O0O.o0O0o.OooO> r9 = oOOO0O0O.o0O0o.OooO.class
            monitor-enter(r9)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x00d9 }
            oOOO0O0O.OoooOo0.OooOOoo r0 = pathInterpolatorCache     // Catch:{ all -> 0x00d6 }
            r0.BsUTWEAMAI(r1, r8)     // Catch:{ all -> 0x00d6 }
            monitor-exit(r9)     // Catch:{ all -> 0x00d6 }
            goto L_0x00d9
        L_0x00d6:
            r8 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x00d6 }
            throw r8     // Catch:{ ArrayIndexOutOfBoundsException -> 0x00d9 }
        L_0x00d9:
            return r3
        L_0x00da:
            r8 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00da }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0o.OooO.HISPj7KHQ7(android.graphics.PointF, android.graphics.PointF):android.view.animation.Interpolator");
    }

    public static C3312HISPj7KHQ7 Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, C3203cWbN6pumKk cwbn6pumkk, float f, C3453OooOoO0 oooOoO0, boolean z, boolean z2) {
        Interpolator interpolator;
        Object obj;
        Interpolator interpolator2;
        Interpolator interpolator3;
        Object obj2;
        Interpolator interpolator4;
        PointF pointF;
        C3312HISPj7KHQ7 hISPj7KHQ72;
        C3214HISPj7KHQ7 hISPj7KHQ73;
        PointF pointF2;
        PointF pointF3;
        Object obj3;
        PointF pointF4;
        HISPj7KHQ7 hISPj7KHQ74 = hISPj7KHQ7;
        float f2 = f;
        C3453OooOoO0 oooOoO02 = oooOoO0;
        C3214HISPj7KHQ7 hISPj7KHQ75 = HISPj7KHQ7;
        int i = 1;
        if (!z || !z2) {
            C3214HISPj7KHQ7 hISPj7KHQ76 = hISPj7KHQ75;
            if (!z) {
                return new C3312HISPj7KHQ7(oooOoO02.HISPj7KHQ7(hISPj7KHQ74, f2));
            }
            hISPj7KHQ7.DxDJysLV5r();
            PointF pointF5 = null;
            PointF pointF6 = null;
            PointF pointF7 = null;
            boolean z3 = false;
            PointF pointF8 = null;
            Object obj4 = null;
            float f3 = 0.0f;
            Object obj5 = null;
            while (hISPj7KHQ7.OooO0oo()) {
                C3214HISPj7KHQ7 hISPj7KHQ77 = hISPj7KHQ76;
                switch (hISPj7KHQ74.Oooo00O(hISPj7KHQ77)) {
                    case 0:
                        f3 = (float) hISPj7KHQ7.OooOOOo();
                        break;
                    case 1:
                        obj4 = oooOoO02.HISPj7KHQ7(hISPj7KHQ74, f2);
                        break;
                    case 2:
                        obj5 = oooOoO02.HISPj7KHQ7(hISPj7KHQ74, f2);
                        break;
                    case 3:
                        pointF8 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, 1.0f);
                        break;
                    case 4:
                        pointF5 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, 1.0f);
                        break;
                    case 5:
                        if (hISPj7KHQ7.OooOOoo() != 1) {
                            z3 = false;
                            break;
                        } else {
                            z3 = true;
                            break;
                        }
                    case 6:
                        pointF6 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                        break;
                    case 7:
                        pointF7 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                        break;
                    default:
                        hISPj7KHQ7.Oooo0o();
                        break;
                }
                hISPj7KHQ76 = hISPj7KHQ77;
            }
            hISPj7KHQ7.OooO0O0();
            if (z3) {
                interpolator = LINEAR_INTERPOLATOR;
                obj = obj4;
            } else {
                interpolator = (pointF8 == null || pointF5 == null) ? LINEAR_INTERPOLATOR : HISPj7KHQ7(pointF8, pointF5);
                obj = obj5;
            }
            C3312HISPj7KHQ7 hISPj7KHQ78 = new C3312HISPj7KHQ7(cwbn6pumkk, obj4, obj, interpolator, f3, (Float) null);
            hISPj7KHQ78.SJowARcXwM = pointF6;
            hISPj7KHQ78.OyIbF7L6XB = pointF7;
            return hISPj7KHQ78;
        }
        hISPj7KHQ7.DxDJysLV5r();
        PointF pointF9 = null;
        PointF pointF10 = null;
        int i2 = 0;
        PointF pointF11 = null;
        PointF pointF12 = null;
        PointF pointF13 = null;
        Object obj6 = null;
        PointF pointF14 = null;
        PointF pointF15 = null;
        PointF pointF16 = null;
        float f4 = 0.0f;
        Object obj7 = null;
        while (hISPj7KHQ7.OooO0oo()) {
            int Oooo00O = hISPj7KHQ74.Oooo00O(hISPj7KHQ75);
            C3214HISPj7KHQ7 hISPj7KHQ79 = Wja3o2vx62;
            switch (Oooo00O) {
                case 0:
                    hISPj7KHQ73 = hISPj7KHQ75;
                    PointF pointF17 = pointF9;
                    pointF2 = pointF10;
                    Object obj8 = obj6;
                    PointF pointF18 = pointF14;
                    f4 = (float) hISPj7KHQ7.OooOOOo();
                    break;
                case 1:
                    C3214HISPj7KHQ7 hISPj7KHQ710 = hISPj7KHQ75;
                    PointF pointF19 = pointF9;
                    pointF2 = pointF10;
                    PointF pointF20 = pointF14;
                    obj6 = oooOoO02.HISPj7KHQ7(hISPj7KHQ74, f2);
                    break;
                case 2:
                    C3214HISPj7KHQ7 hISPj7KHQ711 = hISPj7KHQ75;
                    PointF pointF21 = pointF9;
                    pointF2 = pointF10;
                    Object obj9 = obj6;
                    PointF pointF22 = pointF14;
                    obj7 = oooOoO02.HISPj7KHQ7(hISPj7KHQ74, f2);
                    break;
                case 3:
                    hISPj7KHQ73 = hISPj7KHQ75;
                    PointF pointF23 = pointF9;
                    pointF2 = pointF10;
                    Object obj10 = obj6;
                    PointF pointF24 = pointF14;
                    if (hISPj7KHQ7.OooOoOO() != JsonReader$Token.BEGIN_OBJECT) {
                        pointF11 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                        pointF9 = pointF23;
                        obj6 = obj10;
                        pointF14 = pointF24;
                        break;
                    } else {
                        hISPj7KHQ7.DxDJysLV5r();
                        float f5 = 0.0f;
                        float f6 = 0.0f;
                        float f7 = 0.0f;
                        float f8 = 0.0f;
                        while (hISPj7KHQ7.OooO0oo()) {
                            int Oooo00O2 = hISPj7KHQ74.Oooo00O(hISPj7KHQ79);
                            if (Oooo00O2 == 0) {
                                JsonReader$Token OooOoOO = hISPj7KHQ7.OooOoOO();
                                JsonReader$Token jsonReader$Token = JsonReader$Token.NUMBER;
                                if (OooOoOO == jsonReader$Token) {
                                    f7 = (float) hISPj7KHQ7.OooOOOo();
                                    f5 = f7;
                                } else {
                                    hISPj7KHQ7.eyd3OXAZgV();
                                    f5 = (float) hISPj7KHQ7.OooOOOo();
                                    f7 = hISPj7KHQ7.OooOoOO() == jsonReader$Token ? (float) hISPj7KHQ7.OooOOOo() : f5;
                                    hISPj7KHQ7.OyIbF7L6XB();
                                }
                            } else if (Oooo00O2 != 1) {
                                hISPj7KHQ7.Oooo0o();
                            } else {
                                JsonReader$Token OooOoOO2 = hISPj7KHQ7.OooOoOO();
                                JsonReader$Token jsonReader$Token2 = JsonReader$Token.NUMBER;
                                if (OooOoOO2 == jsonReader$Token2) {
                                    f8 = (float) hISPj7KHQ7.OooOOOo();
                                    f6 = f8;
                                } else {
                                    hISPj7KHQ7.eyd3OXAZgV();
                                    f6 = (float) hISPj7KHQ7.OooOOOo();
                                    f8 = hISPj7KHQ7.OooOoOO() == jsonReader$Token2 ? (float) hISPj7KHQ7.OooOOOo() : f6;
                                    hISPj7KHQ7.OyIbF7L6XB();
                                }
                            }
                        }
                        pointF13 = new PointF(f5, f6);
                        pointF14 = new PointF(f7, f8);
                        hISPj7KHQ7.OooO0O0();
                        pointF9 = pointF23;
                        obj6 = obj10;
                        break;
                    }
                case 4:
                    hISPj7KHQ73 = hISPj7KHQ75;
                    if (hISPj7KHQ7.OooOoOO() != JsonReader$Token.BEGIN_OBJECT) {
                        PointF pointF25 = pointF9;
                        pointF2 = pointF10;
                        Object obj11 = obj6;
                        PointF pointF26 = pointF14;
                        pointF12 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                        break;
                    } else {
                        hISPj7KHQ7.DxDJysLV5r();
                        float f9 = 0.0f;
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        while (hISPj7KHQ7.OooO0oo()) {
                            PointF pointF27 = pointF10;
                            int Oooo00O3 = hISPj7KHQ74.Oooo00O(hISPj7KHQ79);
                            if (Oooo00O3 != 0) {
                                pointF3 = pointF9;
                                if (Oooo00O3 != 1) {
                                    hISPj7KHQ7.Oooo0o();
                                    pointF9 = pointF3;
                                } else {
                                    JsonReader$Token OooOoOO3 = hISPj7KHQ7.OooOoOO();
                                    JsonReader$Token jsonReader$Token3 = JsonReader$Token.NUMBER;
                                    if (OooOoOO3 == jsonReader$Token3) {
                                        f12 = (float) hISPj7KHQ7.OooOOOo();
                                        pointF9 = pointF3;
                                        f10 = f12;
                                    } else {
                                        hISPj7KHQ7.eyd3OXAZgV();
                                        obj3 = obj6;
                                        pointF4 = pointF14;
                                        f10 = (float) hISPj7KHQ7.OooOOOo();
                                        f12 = hISPj7KHQ7.OooOoOO() == jsonReader$Token3 ? (float) hISPj7KHQ7.OooOOOo() : f10;
                                        hISPj7KHQ7.OyIbF7L6XB();
                                        pointF9 = pointF3;
                                        obj6 = obj3;
                                        pointF14 = pointF4;
                                    }
                                }
                            } else {
                                pointF3 = pointF9;
                                obj3 = obj6;
                                pointF4 = pointF14;
                                JsonReader$Token OooOoOO4 = hISPj7KHQ7.OooOoOO();
                                JsonReader$Token jsonReader$Token4 = JsonReader$Token.NUMBER;
                                if (OooOoOO4 == jsonReader$Token4) {
                                    f11 = (float) hISPj7KHQ7.OooOOOo();
                                    pointF9 = pointF3;
                                    obj6 = obj3;
                                    pointF14 = pointF4;
                                    f9 = f11;
                                } else {
                                    hISPj7KHQ7.eyd3OXAZgV();
                                    f9 = (float) hISPj7KHQ7.OooOOOo();
                                    f11 = hISPj7KHQ7.OooOoOO() == jsonReader$Token4 ? (float) hISPj7KHQ7.OooOOOo() : f9;
                                    hISPj7KHQ7.OyIbF7L6XB();
                                    pointF9 = pointF3;
                                    obj6 = obj3;
                                    pointF14 = pointF4;
                                }
                            }
                            pointF10 = pointF27;
                        }
                        PointF pointF28 = pointF9;
                        PointF pointF29 = pointF10;
                        Object obj12 = obj6;
                        PointF pointF30 = pointF14;
                        PointF pointF31 = new PointF(f9, f10);
                        PointF pointF32 = new PointF(f11, f12);
                        hISPj7KHQ7.OooO0O0();
                        pointF16 = pointF32;
                        pointF15 = pointF31;
                        hISPj7KHQ75 = hISPj7KHQ73;
                        pointF10 = pointF29;
                        i = 1;
                        pointF9 = pointF28;
                        continue;
                    }
                case 5:
                    if (hISPj7KHQ7.OooOOoo() != i) {
                        i2 = 0;
                        break;
                    } else {
                        i2 = i;
                        continue;
                    }
                case 6:
                    pointF9 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                    continue;
                case 7:
                    pointF10 = C3444OooO0oo.Wja3o2vx62(hISPj7KHQ74, f2);
                    continue;
                default:
                    hISPj7KHQ7.Oooo0o();
                    continue;
            }
            hISPj7KHQ75 = hISPj7KHQ73;
            pointF10 = pointF2;
            i = 1;
        }
        PointF pointF33 = pointF9;
        PointF pointF34 = pointF10;
        Object obj13 = obj6;
        PointF pointF35 = pointF14;
        hISPj7KHQ7.OooO0O0();
        if (i2 != 0) {
            interpolator4 = LINEAR_INTERPOLATOR;
            obj2 = obj13;
        } else {
            if (pointF11 != null && pointF12 != null) {
                interpolator4 = HISPj7KHQ7(pointF11, pointF12);
            } else if (pointF13 == null || pointF35 == null || pointF15 == null || pointF16 == null) {
                interpolator4 = LINEAR_INTERPOLATOR;
            } else {
                interpolator3 = HISPj7KHQ7(pointF13, pointF15);
                interpolator2 = HISPj7KHQ7(pointF35, pointF16);
                obj2 = obj7;
                interpolator4 = null;
                if (interpolator3 != null || interpolator2 == null) {
                    pointF = pointF33;
                    hISPj7KHQ72 = new C3312HISPj7KHQ7(cwbn6pumkk, obj13, obj2, interpolator4, f4, (Float) null);
                } else {
                    hISPj7KHQ72 = new C3312HISPj7KHQ7(cwbn6pumkk, obj13, obj2, interpolator3, interpolator2, f4);
                    pointF = pointF33;
                }
                hISPj7KHQ72.SJowARcXwM = pointF;
                hISPj7KHQ72.OyIbF7L6XB = pointF34;
                return hISPj7KHQ72;
            }
            obj2 = obj7;
        }
        interpolator3 = null;
        interpolator2 = null;
        if (interpolator3 != null) {
        }
        pointF = pointF33;
        hISPj7KHQ72 = new C3312HISPj7KHQ7(cwbn6pumkk, obj13, obj2, interpolator4, f4, (Float) null);
        hISPj7KHQ72.SJowARcXwM = pointF;
        hISPj7KHQ72.OyIbF7L6XB = pointF34;
        return hISPj7KHQ72;
    }
}
