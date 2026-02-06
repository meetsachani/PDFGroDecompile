package oOOO0O0O.o00oo0;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3311DxDJysLV5r;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0.OooOOO0  reason: case insensitive filesystem */
public final class C3233OooOOO0 {
    private C3217BsUTWEAMAI anchorPoint;
    private final boolean autoOrient;
    private C3217BsUTWEAMAI endOpacity;
    private final Matrix matrix = new Matrix();
    private C3217BsUTWEAMAI opacity;
    private C3217BsUTWEAMAI position;
    private C3217BsUTWEAMAI rotation;
    private C3217BsUTWEAMAI scale;
    private C3234OyIbF7L6XB skew;
    private C3234OyIbF7L6XB skewAngle;
    private final Matrix skewMatrix1;
    private final Matrix skewMatrix2;
    private final Matrix skewMatrix3;
    private final float[] skewValues;
    private C3217BsUTWEAMAI startOpacity;

    public C3233OooOOO0(C3271OooO0OO oooO0OO) {
        this.anchorPoint = oooO0OO.Wja3o2vx62() == null ? null : oooO0OO.Wja3o2vx62().eyd3OXAZgV();
        this.position = oooO0OO.BsUTWEAMAI() == null ? null : oooO0OO.BsUTWEAMAI().eyd3OXAZgV();
        this.scale = oooO0OO.cWbN6pumKk() == null ? null : oooO0OO.cWbN6pumKk().eyd3OXAZgV();
        this.rotation = oooO0OO.R7N8DF4OVS() == null ? null : oooO0OO.R7N8DF4OVS().eyd3OXAZgV();
        this.skew = oooO0OO.SJowARcXwM() == null ? null : oooO0OO.SJowARcXwM().eyd3OXAZgV();
        this.autoOrient = oooO0OO.OooO0O0();
        if (this.skew != null) {
            this.skewMatrix1 = new Matrix();
            this.skewMatrix2 = new Matrix();
            this.skewMatrix3 = new Matrix();
            this.skewValues = new float[9];
        } else {
            this.skewMatrix1 = null;
            this.skewMatrix2 = null;
            this.skewMatrix3 = null;
            this.skewValues = null;
        }
        this.skewAngle = oooO0OO.OyIbF7L6XB() == null ? null : oooO0OO.OyIbF7L6XB().eyd3OXAZgV();
        if (oooO0OO.DxDJysLV5r() != null) {
            this.opacity = oooO0OO.DxDJysLV5r().eyd3OXAZgV();
        }
        if (oooO0OO.OooO00o() != null) {
            this.startOpacity = oooO0OO.OooO00o().eyd3OXAZgV();
        } else {
            this.startOpacity = null;
        }
        if (oooO0OO.eyd3OXAZgV() != null) {
            this.endOpacity = oooO0OO.eyd3OXAZgV().eyd3OXAZgV();
        } else {
            this.endOpacity = null;
        }
    }

    public final C3217BsUTWEAMAI BsUTWEAMAI() {
        return this.endOpacity;
    }

    public final void DxDJysLV5r() {
        for (int i = 0; i < 9; i++) {
            this.skewValues[i] = 0.0f;
        }
    }

    public final void HISPj7KHQ7(C3292eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.SJowARcXwM(this.opacity);
        eyd3oxazgv.SJowARcXwM(this.startOpacity);
        eyd3oxazgv.SJowARcXwM(this.endOpacity);
        eyd3oxazgv.SJowARcXwM(this.anchorPoint);
        eyd3oxazgv.SJowARcXwM(this.position);
        eyd3oxazgv.SJowARcXwM(this.scale);
        eyd3oxazgv.SJowARcXwM(this.rotation);
        eyd3oxazgv.SJowARcXwM(this.skew);
        eyd3oxazgv.SJowARcXwM(this.skewAngle);
    }

    public final void OooO00o(float f) {
        C3217BsUTWEAMAI bsUTWEAMAI = this.opacity;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.startOpacity;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI3 = this.endOpacity;
        if (bsUTWEAMAI3 != null) {
            bsUTWEAMAI3.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI4 = this.anchorPoint;
        if (bsUTWEAMAI4 != null) {
            bsUTWEAMAI4.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI5 = this.position;
        if (bsUTWEAMAI5 != null) {
            bsUTWEAMAI5.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI6 = this.scale;
        if (bsUTWEAMAI6 != null) {
            bsUTWEAMAI6.OooO0O0(f);
        }
        C3217BsUTWEAMAI bsUTWEAMAI7 = this.rotation;
        if (bsUTWEAMAI7 != null) {
            bsUTWEAMAI7.OooO0O0(f);
        }
        C3234OyIbF7L6XB oyIbF7L6XB = this.skew;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.OooO0O0(f);
        }
        C3234OyIbF7L6XB oyIbF7L6XB2 = this.skewAngle;
        if (oyIbF7L6XB2 != null) {
            oyIbF7L6XB2.OooO0O0(f);
        }
    }

    public final C3217BsUTWEAMAI OyIbF7L6XB() {
        return this.startOpacity;
    }

    public final Matrix R7N8DF4OVS() {
        PointF pointF;
        C3311DxDJysLV5r dxDJysLV5r;
        PointF pointF2;
        this.matrix.reset();
        C3217BsUTWEAMAI bsUTWEAMAI = this.position;
        if (!(bsUTWEAMAI == null || (pointF2 = (PointF) bsUTWEAMAI.R7N8DF4OVS()) == null)) {
            float f = pointF2.x;
            if (!(f == 0.0f && pointF2.y == 0.0f)) {
                this.matrix.preTranslate(f, pointF2.y);
            }
        }
        if (!this.autoOrient) {
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.rotation;
            if (bsUTWEAMAI2 != null) {
                float floatValue = bsUTWEAMAI2 instanceof C3232OooOOO ? ((Float) bsUTWEAMAI2.R7N8DF4OVS()).floatValue() : ((C3234OyIbF7L6XB) bsUTWEAMAI2).OooO0o0();
                if (floatValue != 0.0f) {
                    this.matrix.preRotate(floatValue);
                }
            }
        } else if (bsUTWEAMAI != null) {
            float f2 = bsUTWEAMAI.Wja3o2vx62;
            PointF pointF3 = (PointF) bsUTWEAMAI.R7N8DF4OVS();
            float f3 = pointF3.x;
            float f4 = pointF3.y;
            bsUTWEAMAI.OooO0O0(1.0E-4f + f2);
            PointF pointF4 = (PointF) bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.OooO0O0(f2);
            this.matrix.preRotate((float) Math.toDegrees(Math.atan2((double) (pointF4.y - f4), (double) (pointF4.x - f3))));
        }
        C3234OyIbF7L6XB oyIbF7L6XB = this.skew;
        if (oyIbF7L6XB != null) {
            C3234OyIbF7L6XB oyIbF7L6XB2 = this.skewAngle;
            float cos = oyIbF7L6XB2 == null ? 0.0f : (float) Math.cos(Math.toRadians((double) ((-oyIbF7L6XB2.OooO0o0()) + 90.0f)));
            C3234OyIbF7L6XB oyIbF7L6XB3 = this.skewAngle;
            float sin = oyIbF7L6XB3 == null ? 1.0f : (float) Math.sin(Math.toRadians((double) ((-oyIbF7L6XB3.OooO0o0()) + 90.0f)));
            float tan = (float) Math.tan(Math.toRadians((double) oyIbF7L6XB.OooO0o0()));
            DxDJysLV5r();
            float[] fArr = this.skewValues;
            fArr[0] = cos;
            fArr[1] = sin;
            float f5 = -sin;
            fArr[3] = f5;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.skewMatrix1.setValues(fArr);
            DxDJysLV5r();
            float[] fArr2 = this.skewValues;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.skewMatrix2.setValues(fArr2);
            DxDJysLV5r();
            float[] fArr3 = this.skewValues;
            fArr3[0] = cos;
            fArr3[1] = f5;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.skewMatrix3.setValues(fArr3);
            this.skewMatrix2.preConcat(this.skewMatrix1);
            this.skewMatrix3.preConcat(this.skewMatrix2);
            this.matrix.preConcat(this.skewMatrix3);
        }
        C3217BsUTWEAMAI bsUTWEAMAI3 = this.scale;
        if (!(bsUTWEAMAI3 == null || (dxDJysLV5r = (C3311DxDJysLV5r) bsUTWEAMAI3.R7N8DF4OVS()) == null || (dxDJysLV5r.Wja3o2vx62() == 1.0f && dxDJysLV5r.eyd3OXAZgV() == 1.0f))) {
            this.matrix.preScale(dxDJysLV5r.Wja3o2vx62(), dxDJysLV5r.eyd3OXAZgV());
        }
        C3217BsUTWEAMAI bsUTWEAMAI4 = this.anchorPoint;
        if (!(bsUTWEAMAI4 == null || (pointF = (PointF) bsUTWEAMAI4.R7N8DF4OVS()) == null)) {
            float f6 = pointF.x;
            if (!(f6 == 0.0f && pointF.y == 0.0f)) {
                this.matrix.preTranslate(-f6, -pointF.y);
            }
        }
        return this.matrix;
    }

    public final C3217BsUTWEAMAI SJowARcXwM() {
        return this.opacity;
    }

    public final void Wja3o2vx62(C3219HISPj7KHQ7 hISPj7KHQ7) {
        C3217BsUTWEAMAI bsUTWEAMAI = this.opacity;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.startOpacity;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI3 = this.endOpacity;
        if (bsUTWEAMAI3 != null) {
            bsUTWEAMAI3.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI4 = this.anchorPoint;
        if (bsUTWEAMAI4 != null) {
            bsUTWEAMAI4.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI5 = this.position;
        if (bsUTWEAMAI5 != null) {
            bsUTWEAMAI5.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI6 = this.scale;
        if (bsUTWEAMAI6 != null) {
            bsUTWEAMAI6.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3217BsUTWEAMAI bsUTWEAMAI7 = this.rotation;
        if (bsUTWEAMAI7 != null) {
            bsUTWEAMAI7.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3234OyIbF7L6XB oyIbF7L6XB = this.skew;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.HISPj7KHQ7(hISPj7KHQ7);
        }
        C3234OyIbF7L6XB oyIbF7L6XB2 = this.skewAngle;
        if (oyIbF7L6XB2 != null) {
            oyIbF7L6XB2.HISPj7KHQ7(hISPj7KHQ7);
        }
    }

    public final Matrix cWbN6pumKk(float f) {
        C3217BsUTWEAMAI bsUTWEAMAI = this.position;
        PointF pointF = null;
        PointF pointF2 = bsUTWEAMAI == null ? null : (PointF) bsUTWEAMAI.R7N8DF4OVS();
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.scale;
        C3311DxDJysLV5r dxDJysLV5r = bsUTWEAMAI2 == null ? null : (C3311DxDJysLV5r) bsUTWEAMAI2.R7N8DF4OVS();
        this.matrix.reset();
        if (pointF2 != null) {
            this.matrix.preTranslate(pointF2.x * f, pointF2.y * f);
        }
        if (dxDJysLV5r != null) {
            double d = (double) f;
            this.matrix.preScale((float) Math.pow((double) dxDJysLV5r.Wja3o2vx62(), d), (float) Math.pow((double) dxDJysLV5r.eyd3OXAZgV(), d));
        }
        C3217BsUTWEAMAI bsUTWEAMAI3 = this.rotation;
        if (bsUTWEAMAI3 != null) {
            float floatValue = ((Float) bsUTWEAMAI3.R7N8DF4OVS()).floatValue();
            C3217BsUTWEAMAI bsUTWEAMAI4 = this.anchorPoint;
            if (bsUTWEAMAI4 != null) {
                pointF = (PointF) bsUTWEAMAI4.R7N8DF4OVS();
            }
            Matrix matrix2 = this.matrix;
            float f2 = floatValue * f;
            float f3 = 0.0f;
            float f4 = pointF == null ? 0.0f : pointF.x;
            if (pointF != null) {
                f3 = pointF.y;
            }
            matrix2.preRotate(f2, f4, f3);
        }
        return this.matrix;
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [oOOO0O0O.o00oo0.OyIbF7L6XB, oOOO0O0O.o00oo0.BsUTWEAMAI] */
    /* JADX WARNING: type inference failed for: r4v9, types: [oOOO0O0O.o00oo0.OyIbF7L6XB, oOOO0O0O.o00oo0.BsUTWEAMAI] */
    public final boolean eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        if (obj == C3191OooOOOo.HISPj7KHQ7) {
            C3217BsUTWEAMAI bsUTWEAMAI = this.anchorPoint;
            if (bsUTWEAMAI == null) {
                this.anchorPoint = new C3232OooOOO(new PointF(), eyd3oxazgv);
                return true;
            }
            bsUTWEAMAI.OooO0OO(eyd3oxazgv);
            return true;
        } else if (obj == C3191OooOOOo.Wja3o2vx62) {
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.position;
            if (bsUTWEAMAI2 == null) {
                this.position = new C3232OooOOO(new PointF(), eyd3oxazgv);
                return true;
            }
            bsUTWEAMAI2.OooO0OO(eyd3oxazgv);
            return true;
        } else {
            if (obj == C3191OooOOOo.eyd3OXAZgV) {
                C3217BsUTWEAMAI bsUTWEAMAI3 = this.position;
                if (bsUTWEAMAI3 instanceof C3229OooOO0) {
                    C3229OooOO0 oooOO0 = (C3229OooOO0) bsUTWEAMAI3;
                    C3314eyd3OXAZgV eyd3oxazgv2 = oooOO0.DxDJysLV5r;
                    if (eyd3oxazgv2 != null) {
                        eyd3oxazgv2.eyd3OXAZgV((C3217BsUTWEAMAI) null);
                    }
                    oooOO0.DxDJysLV5r = eyd3oxazgv;
                    if (eyd3oxazgv == null) {
                        return true;
                    }
                    eyd3oxazgv.eyd3OXAZgV(oooOO0);
                    return true;
                }
            }
            if (obj == C3191OooOOOo.DxDJysLV5r) {
                C3217BsUTWEAMAI bsUTWEAMAI4 = this.position;
                if (bsUTWEAMAI4 instanceof C3229OooOO0) {
                    C3229OooOO0 oooOO02 = (C3229OooOO0) bsUTWEAMAI4;
                    C3314eyd3OXAZgV eyd3oxazgv3 = oooOO02.BsUTWEAMAI;
                    if (eyd3oxazgv3 != null) {
                        eyd3oxazgv3.eyd3OXAZgV((C3217BsUTWEAMAI) null);
                    }
                    oooOO02.BsUTWEAMAI = eyd3oxazgv;
                    if (eyd3oxazgv == null) {
                        return true;
                    }
                    eyd3oxazgv.eyd3OXAZgV(oooOO02);
                    return true;
                }
            }
            if (obj == C3191OooOOOo.OooO00o) {
                C3217BsUTWEAMAI bsUTWEAMAI5 = this.scale;
                if (bsUTWEAMAI5 == null) {
                    this.scale = new C3232OooOOO(new C3311DxDJysLV5r(), eyd3oxazgv);
                    return true;
                }
                bsUTWEAMAI5.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj == C3191OooOOOo.OooO0O0) {
                C3217BsUTWEAMAI bsUTWEAMAI6 = this.rotation;
                if (bsUTWEAMAI6 == null) {
                    this.rotation = new C3232OooOOO(Float.valueOf(0.0f), eyd3oxazgv);
                    return true;
                }
                bsUTWEAMAI6.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj == 3) {
                C3217BsUTWEAMAI bsUTWEAMAI7 = this.opacity;
                if (bsUTWEAMAI7 == null) {
                    this.opacity = new C3232OooOOO(100, eyd3oxazgv);
                    return true;
                }
                bsUTWEAMAI7.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj == C3191OooOOOo.OooOOOO) {
                C3217BsUTWEAMAI bsUTWEAMAI8 = this.startOpacity;
                if (bsUTWEAMAI8 == null) {
                    this.startOpacity = new C3232OooOOO(Float.valueOf(100.0f), eyd3oxazgv);
                    return true;
                }
                bsUTWEAMAI8.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj == C3191OooOOOo.OooOOOo) {
                C3217BsUTWEAMAI bsUTWEAMAI9 = this.endOpacity;
                if (bsUTWEAMAI9 == null) {
                    this.endOpacity = new C3232OooOOO(Float.valueOf(100.0f), eyd3oxazgv);
                    return true;
                }
                bsUTWEAMAI9.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj == C3191OooOOOo.OooO0OO) {
                if (this.skew == null) {
                    this.skew = new C3217BsUTWEAMAI(Collections.singletonList(new C3312HISPj7KHQ7(Float.valueOf(0.0f))));
                }
                this.skew.OooO0OO(eyd3oxazgv);
                return true;
            } else if (obj != C3191OooOOOo.OooO0Oo) {
                return false;
            } else {
                if (this.skewAngle == null) {
                    this.skewAngle = new C3217BsUTWEAMAI(Collections.singletonList(new C3312HISPj7KHQ7(Float.valueOf(0.0f))));
                }
                this.skewAngle.OooO0OO(eyd3oxazgv);
                return true;
            }
        }
    }
}
