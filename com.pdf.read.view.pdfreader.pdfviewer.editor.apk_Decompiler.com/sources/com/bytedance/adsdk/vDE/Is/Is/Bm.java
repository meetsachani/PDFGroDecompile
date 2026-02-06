package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Eq.vDE.nO;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Bm implements PLq, vZ, Is.C0043Is {
    private final vDE Bm = new vDE();
    private final Is<?, PointF> Da;
    private final nO.Is EM;
    private final VH Eq;
    private final Path Is = new Path();
    private final Is<?, Float> PLq;
    private final Is<?, Float> VH;
    private final Is<?, Float> bTR;
    private final Is<?, Float> eAq;
    private final boolean eV;
    private final Is<?, Float> nO;
    private final boolean rJU;
    private boolean sWS;
    private final String vDE;
    private final Is<?, Float> vZ;

    /* renamed from: com.bytedance.adsdk.vDE.Is.Is.Bm$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.vDE.nO$Is[] r0 = com.bytedance.adsdk.vDE.Eq.vDE.nO.Is.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.vDE.Eq.vDE.nO$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.nO.Is.STAR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.vDE.nO$Is r1 = com.bytedance.adsdk.vDE.Eq.vDE.nO.Is.POLYGON     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.Is.Bm.AnonymousClass1.<clinit>():void");
        }
    }

    public Bm(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, nO nOVar) {
        this.Eq = vh;
        this.vDE = nOVar.Is();
        nO.Is vDE2 = nOVar.vDE();
        this.EM = vDE2;
        this.eV = nOVar.nO();
        this.rJU = nOVar.PLq();
        Is<Float, Float> Is2 = nOVar.Eq().Is();
        this.bTR = Is2;
        Is<PointF, PointF> Is3 = nOVar.EM().Is();
        this.Da = Is3;
        Is<Float, Float> Is4 = nOVar.eV().Is();
        this.VH = Is4;
        Is<Float, Float> Is5 = nOVar.bTR().Is();
        this.PLq = Is5;
        Is<Float, Float> Is6 = nOVar.VH().Is();
        this.vZ = Is6;
        nO.Is is2 = nO.Is.STAR;
        if (vDE2 == is2) {
            this.nO = nOVar.rJU().Is();
            this.eAq = nOVar.Da().Is();
        } else {
            this.nO = null;
            this.eAq = null;
        }
        is.Is((Is<?, ?>) Is2);
        is.Is((Is<?, ?>) Is3);
        is.Is((Is<?, ?>) Is4);
        is.Is((Is<?, ?>) Is5);
        is.Is((Is<?, ?>) Is6);
        if (vDE2 == is2) {
            is.Is((Is<?, ?>) this.nO);
            is.Is((Is<?, ?>) this.eAq);
        }
        Is2.Is((Is.C0043Is) this);
        Is3.Is((Is.C0043Is) this);
        Is4.Is((Is.C0043Is) this);
        Is5.Is((Is.C0043Is) this);
        Is6.Is((Is.C0043Is) this);
        if (vDE2 == is2) {
            this.nO.Is((Is.C0043Is) this);
            this.eAq.Is((Is.C0043Is) this);
        }
    }

    private void Eq() {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        double d;
        float f5;
        float f6;
        double d2;
        float f7;
        double d3;
        float f8;
        float f9;
        float floatValue = this.bTR.bTR().floatValue();
        Is<?, Float> is = this.VH;
        double radians = Math.toRadians((is == null ? 0.0d : (double) is.bTR().floatValue()) - 90.0d);
        double d4 = (double) floatValue;
        float f10 = (float) (6.283185307179586d / d4);
        if (this.rJU) {
            f10 *= -1.0f;
        }
        float f11 = f10 / 2.0f;
        float f12 = floatValue - ((float) ((int) floatValue));
        int i2 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (double) ((1.0f - f12) * f11);
        }
        float floatValue2 = this.PLq.bTR().floatValue();
        float floatValue3 = this.nO.bTR().floatValue();
        Is<?, Float> is2 = this.eAq;
        float floatValue4 = is2 != null ? is2.bTR().floatValue() / 100.0f : 0.0f;
        Is<?, Float> is3 = this.vZ;
        float floatValue5 = is3 != null ? is3.bTR().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f = C2371HISPj7KHQ7.Wja3o2vx62(floatValue2, floatValue3, f12, floatValue3);
            i = i2;
            double d5 = (double) f;
            float f13 = f11;
            float cos = (float) (Math.cos(radians) * d5);
            f3 = (float) (Math.sin(radians) * d5);
            this.Is.moveTo(cos, f3);
            d = radians + ((double) ((f10 * f12) / 2.0f));
            f2 = cos;
            f4 = f13;
        } else {
            float f14 = f11;
            i = i2;
            double d6 = (double) floatValue2;
            float cos2 = (float) (Math.cos(radians) * d6);
            float sin = (float) (d6 * Math.sin(radians));
            this.Is.moveTo(cos2, sin);
            f2 = cos2;
            f4 = f14;
            d = radians + ((double) f4);
            f3 = sin;
            f = 0.0f;
        }
        double ceil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f15 = f4;
        float f16 = f2;
        float f17 = floatValue2;
        float f18 = floatValue3;
        boolean z = false;
        while (true) {
            double d7 = (double) i3;
            if (d7 < ceil) {
                float f19 = z ? f17 : f18;
                int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i4 == 0 || d7 != ceil - 2.0d) {
                    f5 = f10;
                    f6 = f15;
                } else {
                    f5 = f10;
                    f6 = (f10 * f12) / 2.0f;
                }
                if (i4 == 0 || d7 != ceil - 1.0d) {
                    d2 = d7;
                    f7 = f;
                    f = f19;
                } else {
                    d2 = d7;
                    f7 = f;
                }
                double d8 = (double) f;
                double d9 = ceil;
                float cos3 = (float) (Math.cos(d) * d8);
                float sin2 = (float) (d8 * Math.sin(d));
                if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                    this.Is.lineTo(cos3, sin2);
                    d3 = d;
                    f8 = floatValue4;
                    f9 = floatValue5;
                } else {
                    f8 = floatValue4;
                    double atan2 = (double) ((float) (Math.atan2((double) f3, (double) f16) - 1.5707963267948966d));
                    float cos4 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    f9 = floatValue5;
                    d3 = d;
                    double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos3) - 1.5707963267948966d));
                    float cos5 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    float f20 = z ? f8 : f9;
                    float f21 = z ? f9 : f8;
                    float f22 = (z ? f18 : f17) * f20 * 0.47829f;
                    float f23 = cos4 * f22;
                    float f24 = f22 * sin3;
                    float f25 = (z ? f17 : f18) * f21 * 0.47829f;
                    float f26 = cos5 * f25;
                    float f27 = f25 * sin4;
                    if (i != 0) {
                        if (i3 == 0) {
                            f23 *= f12;
                            f24 *= f12;
                        } else if (d2 == d9 - 1.0d) {
                            f26 *= f12;
                            f27 *= f12;
                        }
                    }
                    this.Is.cubicTo(f16 - f23, f3 - f24, cos3 + f26, sin2 + f27, cos3, sin2);
                }
                d = d3 + ((double) f6);
                z = !z;
                i3++;
                f16 = cos3;
                f3 = sin2;
                floatValue5 = f9;
                floatValue4 = f8;
                f = f7;
                f10 = f5;
                ceil = d9;
            } else {
                PointF bTR2 = this.Da.bTR();
                this.Is.offset(bTR2.x, bTR2.y);
                this.Is.close();
                return;
            }
        }
    }

    private void eV() {
        double d;
        double d2;
        double d3;
        int i;
        int floor = (int) Math.floor((double) this.bTR.bTR().floatValue());
        Is<?, Float> is = this.VH;
        double radians = Math.toRadians((is == null ? 0.0d : (double) is.bTR().floatValue()) - 90.0d);
        double d4 = (double) floor;
        float floatValue = this.vZ.bTR().floatValue() / 100.0f;
        float floatValue2 = this.PLq.bTR().floatValue();
        double d5 = (double) floatValue2;
        float cos = (float) (Math.cos(radians) * d5);
        float sin = (float) (Math.sin(radians) * d5);
        this.Is.moveTo(cos, sin);
        double d6 = (double) ((float) (6.283185307179586d / d4));
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (((double) i2) < ceil) {
            float cos2 = (float) (Math.cos(d7) * d5);
            double d8 = ceil;
            float sin2 = (float) (Math.sin(d7) * d5);
            if (floatValue != 0.0f) {
                d3 = d5;
                i = i2;
                d2 = d7;
                double atan2 = (double) ((float) (Math.atan2((double) sin, (double) cos) - 1.5707963267948966d));
                float cos3 = (float) Math.cos(atan2);
                d = d6;
                double atan22 = (double) ((float) (Math.atan2((double) sin2, (double) cos2) - 1.5707963267948966d));
                float f = floatValue2 * floatValue * 0.25f;
                this.Is.cubicTo(cos - (cos3 * f), sin - (((float) Math.sin(atan2)) * f), cos2 + (((float) Math.cos(atan22)) * f), sin2 + (f * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i = i2;
                d2 = d7;
                d3 = d5;
                d = d6;
                this.Is.lineTo(cos2, sin2);
            }
            d7 = d2 + d;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            ceil = d8;
            d5 = d3;
            d6 = d;
        }
        PointF bTR2 = this.Da.bTR();
        this.Is.offset(bTR2.x, bTR2.y);
        this.Is.close();
    }

    private void vDE() {
        this.sWS = false;
        this.Eq.invalidateSelf();
    }

    public Path EM() {
        if (this.sWS) {
            return this.Is;
        }
        this.Is.reset();
        if (this.eV) {
            this.sWS = true;
            return this.Is;
        }
        int i = AnonymousClass1.Is[this.EM.ordinal()];
        if (i == 1) {
            Eq();
        } else if (i == 2) {
            eV();
        }
        this.Is.close();
        this.Bm.Is(this.Is);
        this.sWS = true;
        return this.Is;
    }

    public void Is() {
        vDE();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        for (int i = 0; i < list.size(); i++) {
            Eq eq = list.get(i);
            if (eq instanceof feP) {
                feP fep = (feP) eq;
                if (fep.vDE() == Dv.Is.SIMULTANEOUSLY) {
                    this.Bm.Is(fep);
                    fep.Is(this);
                }
            }
        }
    }
}
