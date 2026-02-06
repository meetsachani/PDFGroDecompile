package oOOO0O0O.o00oo00O;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oOooo.C3211HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0Oo.C3267DxDJysLV5r;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3320OooO0OO;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo00O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C3252Wja3o2vx62 implements C3219HISPj7KHQ7, OooO0OO, R7N8DF4OVS {
    public final C3292eyd3OXAZgV HISPj7KHQ7;
    public final C3211HISPj7KHQ7 Wja3o2vx62;
    private C3217BsUTWEAMAI blurAnimation;
    private C3217BsUTWEAMAI colorFilterAnimation;
    private final List<C3217BsUTWEAMAI> dashPatternAnimations;
    private final C3217BsUTWEAMAI dashPatternOffsetAnimation;
    private final float[] dashPatternValues;
    public float eyd3OXAZgV;
    private final Wja3o2vx62 lottieDrawable;
    private final C3217BsUTWEAMAI opacityAnimation;
    private final Path path = new Path();
    private final List<C3246HISPj7KHQ7> pathGroups = new ArrayList();
    private final PathMeasure pm = new PathMeasure();
    private final RectF rect = new RectF();
    private final Path trimPathPath = new Path();
    private final C3217BsUTWEAMAI widthAnimation;

    /* JADX WARNING: type inference failed for: r0v5, types: [android.graphics.Paint, oOOO0O0O.o00oOooo.HISPj7KHQ7] */
    public C3252Wja3o2vx62(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, Paint.Cap cap, Paint.Join join, float f, C3267DxDJysLV5r dxDJysLV5r, C3276Wja3o2vx62 wja3o2vx622, List list, C3276Wja3o2vx62 wja3o2vx623) {
        ? paint = new Paint(1);
        this.Wja3o2vx62 = paint;
        this.eyd3OXAZgV = 0.0f;
        this.lottieDrawable = wja3o2vx62;
        this.HISPj7KHQ7 = eyd3oxazgv;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(join);
        paint.setStrokeMiter(f);
        this.opacityAnimation = dxDJysLV5r.eyd3OXAZgV();
        this.widthAnimation = wja3o2vx622.eyd3OXAZgV();
        if (wja3o2vx623 == null) {
            this.dashPatternOffsetAnimation = null;
        } else {
            this.dashPatternOffsetAnimation = wja3o2vx623.eyd3OXAZgV();
        }
        this.dashPatternAnimations = new ArrayList(list.size());
        this.dashPatternValues = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.dashPatternAnimations.add(((C3276Wja3o2vx62) list.get(i)).eyd3OXAZgV());
        }
        eyd3oxazgv.SJowARcXwM(this.opacityAnimation);
        eyd3oxazgv.SJowARcXwM(this.widthAnimation);
        for (int i2 = 0; i2 < this.dashPatternAnimations.size(); i2++) {
            eyd3oxazgv.SJowARcXwM(this.dashPatternAnimations.get(i2));
        }
        C3217BsUTWEAMAI bsUTWEAMAI = this.dashPatternOffsetAnimation;
        if (bsUTWEAMAI != null) {
            eyd3oxazgv.SJowARcXwM(bsUTWEAMAI);
        }
        this.opacityAnimation.HISPj7KHQ7(this);
        this.widthAnimation.HISPj7KHQ7(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.dashPatternAnimations.get(i3).HISPj7KHQ7(this);
        }
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.dashPatternOffsetAnimation;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.HISPj7KHQ7(this);
        }
        if (eyd3oxazgv.OooO0OO() != null) {
            C3234OyIbF7L6XB OooOOoo = eyd3oxazgv.OooO0OO().HISPj7KHQ7.eyd3OXAZgV();
            this.blurAnimation = OooOOoo;
            OooOOoo.HISPj7KHQ7(this);
            eyd3oxazgv.SJowARcXwM(this.blurAnimation);
        }
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#getBounds");
        }
        this.path.reset();
        for (int i = 0; i < this.pathGroups.size(); i++) {
            C3246HISPj7KHQ7 hISPj7KHQ7 = this.pathGroups.get(i);
            for (int i2 = 0; i2 < hISPj7KHQ7.paths.size(); i2++) {
                this.path.addPath(((OooO0o) hISPj7KHQ7.paths.get(i2)).getPath(), matrix);
            }
        }
        this.path.computeBounds(this.rect, false);
        float OooO0o0 = ((C3234OyIbF7L6XB) this.widthAnimation).OooO0o0();
        RectF rectF2 = this.rect;
        float f = OooO0o0 / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.rect);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#getBounds");
        }
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, this);
    }

    public final void HISPj7KHQ7() {
        this.lottieDrawable.invalidateSelf();
    }

    public final void Wja3o2vx62(List list, List list2) {
        ArrayList arrayList = (ArrayList) list;
        C3246HISPj7KHQ7 hISPj7KHQ7 = null;
        OooOOO oooOOO = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) arrayList.get(size);
            if (dxDJysLV5r instanceof OooOOO) {
                OooOOO oooOOO2 = (OooOOO) dxDJysLV5r;
                if (oooOOO2.OyIbF7L6XB() == ShapeTrimPath$Type.INDIVIDUALLY) {
                    oooOOO = oooOOO2;
                }
            }
        }
        if (oooOOO != null) {
            oooOOO.eyd3OXAZgV(this);
        }
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            C3245DxDJysLV5r dxDJysLV5r2 = (C3245DxDJysLV5r) list2.get(size2);
            if (dxDJysLV5r2 instanceof OooOOO) {
                OooOOO oooOOO3 = (OooOOO) dxDJysLV5r2;
                if (oooOOO3.OyIbF7L6XB() == ShapeTrimPath$Type.INDIVIDUALLY) {
                    if (hISPj7KHQ7 != null) {
                        this.pathGroups.add(hISPj7KHQ7);
                    }
                    C3246HISPj7KHQ7 hISPj7KHQ72 = new C3246HISPj7KHQ7(oooOOO3);
                    oooOOO3.eyd3OXAZgV(this);
                    hISPj7KHQ7 = hISPj7KHQ72;
                }
            }
            if (dxDJysLV5r2 instanceof OooO0o) {
                if (hISPj7KHQ7 == null) {
                    hISPj7KHQ7 = new C3246HISPj7KHQ7(oooOOO);
                }
                hISPj7KHQ7.paths.add((OooO0o) dxDJysLV5r2);
            }
        }
        if (hISPj7KHQ7 != null) {
            this.pathGroups.add(hISPj7KHQ7);
        }
    }

    public void cWbN6pumKk(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        float f;
        float f2;
        float f3;
        BlurMaskFilter blurMaskFilter;
        Canvas canvas2 = canvas;
        C3324Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#draw");
        }
        if (!C3320OooO0OO.BsUTWEAMAI(matrix)) {
            float f4 = 100.0f;
            float intValue = ((float) ((Integer) this.opacityAnimation.R7N8DF4OVS()).intValue()) / 100.0f;
            int eyd3OXAZgV2 = C3321OyIbF7L6XB.eyd3OXAZgV((int) (((float) i) * intValue));
            C3211HISPj7KHQ7 hISPj7KHQ7 = this.Wja3o2vx62;
            hISPj7KHQ7.setAlpha(eyd3OXAZgV2);
            hISPj7KHQ7.setStrokeWidth(((C3234OyIbF7L6XB) this.widthAnimation).OooO0o0());
            float f5 = 0.0f;
            if (hISPj7KHQ7.getStrokeWidth() > 0.0f) {
                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                    C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#applyDashPattern");
                }
                boolean z = false;
                float f6 = 1.0f;
                if (!this.dashPatternAnimations.isEmpty()) {
                    for (int i2 = 0; i2 < this.dashPatternAnimations.size(); i2++) {
                        this.dashPatternValues[i2] = ((Float) this.dashPatternAnimations.get(i2).R7N8DF4OVS()).floatValue();
                        if (i2 % 2 == 0) {
                            float[] fArr = this.dashPatternValues;
                            if (fArr[i2] < 1.0f) {
                                fArr[i2] = 1.0f;
                            }
                        } else {
                            float[] fArr2 = this.dashPatternValues;
                            if (fArr2[i2] < 0.1f) {
                                fArr2[i2] = 0.1f;
                            }
                        }
                    }
                    C3217BsUTWEAMAI bsUTWEAMAI = this.dashPatternOffsetAnimation;
                    hISPj7KHQ7.setPathEffect(new DashPathEffect(this.dashPatternValues, bsUTWEAMAI == null ? 0.0f : ((Float) bsUTWEAMAI.R7N8DF4OVS()).floatValue()));
                    if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                        C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#applyDashPattern");
                    }
                } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                    C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#applyDashPattern");
                }
                C3217BsUTWEAMAI bsUTWEAMAI2 = this.colorFilterAnimation;
                if (bsUTWEAMAI2 != null) {
                    hISPj7KHQ7.setColorFilter((ColorFilter) bsUTWEAMAI2.R7N8DF4OVS());
                }
                C3217BsUTWEAMAI bsUTWEAMAI3 = this.blurAnimation;
                if (bsUTWEAMAI3 != null) {
                    float floatValue = ((Float) bsUTWEAMAI3.R7N8DF4OVS()).floatValue();
                    if (floatValue == 0.0f) {
                        hISPj7KHQ7.setMaskFilter((MaskFilter) null);
                    } else if (floatValue != this.eyd3OXAZgV) {
                        C3292eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
                        if (eyd3oxazgv.BsUTWEAMAI == floatValue) {
                            blurMaskFilter = eyd3oxazgv.R7N8DF4OVS;
                        } else {
                            BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                            eyd3oxazgv.R7N8DF4OVS = blurMaskFilter2;
                            eyd3oxazgv.BsUTWEAMAI = floatValue;
                            blurMaskFilter = blurMaskFilter2;
                        }
                        hISPj7KHQ7.setMaskFilter(blurMaskFilter);
                    }
                    this.eyd3OXAZgV = floatValue;
                }
                if (wja3o2vx622 != null) {
                    wja3o2vx622.eyd3OXAZgV((int) (intValue * 255.0f), hISPj7KHQ7);
                }
                canvas.save();
                canvas.concat(matrix);
                int i3 = 0;
                while (i3 < this.pathGroups.size()) {
                    C3246HISPj7KHQ7 hISPj7KHQ72 = this.pathGroups.get(i3);
                    if (hISPj7KHQ72.trimPath != null) {
                        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                            C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#applyTrimPath");
                        }
                        if (hISPj7KHQ72.trimPath != null) {
                            this.path.reset();
                            for (int size = hISPj7KHQ72.paths.size() - 1; size >= 0; size--) {
                                this.path.addPath(((OooO0o) hISPj7KHQ72.paths.get(size)).getPath());
                            }
                            float floatValue2 = ((Float) hISPj7KHQ72.trimPath.SJowARcXwM().R7N8DF4OVS()).floatValue() / f4;
                            float floatValue3 = ((Float) hISPj7KHQ72.trimPath.DxDJysLV5r().R7N8DF4OVS()).floatValue() / f4;
                            float floatValue4 = ((Float) hISPj7KHQ72.trimPath.R7N8DF4OVS().R7N8DF4OVS()).floatValue() / 360.0f;
                            if (floatValue2 >= 0.01f || floatValue3 <= 0.99f) {
                                this.pm.setPath(this.path, z);
                                float length = this.pm.getLength();
                                while (this.pm.nextContour()) {
                                    length += this.pm.getLength();
                                }
                                float f7 = floatValue4 * length;
                                float f8 = (floatValue2 * length) + f7;
                                float min = Math.min((floatValue3 * length) + f7, (f8 + length) - f6);
                                int size2 = hISPj7KHQ72.paths.size() - 1;
                                float f9 = f5;
                                while (size2 >= 0) {
                                    this.trimPathPath.set(((OooO0o) hISPj7KHQ72.paths.get(size2)).getPath());
                                    this.pm.setPath(this.trimPathPath, z);
                                    float length2 = this.pm.getLength();
                                    if (min > length) {
                                        float f10 = min - length;
                                        if (f10 < f9 + length2 && f9 < f10) {
                                            f2 = length;
                                            C3320OooO0OO.HISPj7KHQ7(this.trimPathPath, f8 > length ? (f8 - length) / length2 : 0.0f, Math.min(f10 / length2, f6), 0.0f);
                                            canvas2.drawPath(this.trimPathPath, hISPj7KHQ7);
                                            f3 = 0.0f;
                                            f9 += length2;
                                            size2--;
                                            length = f2;
                                            f5 = f3;
                                            z = false;
                                            f6 = 1.0f;
                                        }
                                    }
                                    f2 = length;
                                    float f11 = f9 + length2;
                                    if (f11 >= f8 && f9 <= min) {
                                        if (f11 > min || f8 >= f9) {
                                            f3 = 0.0f;
                                            C3320OooO0OO.HISPj7KHQ7(this.trimPathPath, f8 < f9 ? 0.0f : (f8 - f9) / length2, min > f11 ? 1.0f : (min - f9) / length2, 0.0f);
                                            canvas2.drawPath(this.trimPathPath, hISPj7KHQ7);
                                            f9 += length2;
                                            size2--;
                                            length = f2;
                                            f5 = f3;
                                            z = false;
                                            f6 = 1.0f;
                                        } else {
                                            canvas2.drawPath(this.trimPathPath, hISPj7KHQ7);
                                        }
                                    }
                                    f3 = 0.0f;
                                    f9 += length2;
                                    size2--;
                                    length = f2;
                                    f5 = f3;
                                    z = false;
                                    f6 = 1.0f;
                                }
                                f = f5;
                                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                                    C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#applyTrimPath");
                                }
                            } else {
                                canvas2.drawPath(this.path, hISPj7KHQ7);
                                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                                    C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#applyTrimPath");
                                }
                            }
                        } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                            C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#applyTrimPath");
                        }
                        f = f5;
                    } else {
                        f = f5;
                        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                            C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#buildPath");
                        }
                        this.path.reset();
                        for (int size3 = hISPj7KHQ72.paths.size() - 1; size3 >= 0; size3--) {
                            this.path.addPath(((OooO0o) hISPj7KHQ72.paths.get(size3)).getPath());
                        }
                        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                            C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#buildPath");
                            C3204eyd3OXAZgV.HISPj7KHQ7("StrokeContent#drawPath");
                        }
                        canvas2.drawPath(this.path, hISPj7KHQ7);
                        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                            C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#drawPath");
                        }
                    }
                    i3++;
                    f5 = f;
                    f4 = 100.0f;
                    z = false;
                    f6 = 1.0f;
                }
                canvas.restore();
                if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                    C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#draw");
                }
            } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#draw");
            }
        } else if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("StrokeContent#draw");
        }
    }

    public void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 4) {
            this.opacityAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooO0o0) {
            this.widthAnimation.OooO0OO(eyd3oxazgv);
        } else {
            ColorFilter colorFilter = C3191OooOOOo.OooOo0o;
            C3292eyd3OXAZgV eyd3oxazgv2 = this.HISPj7KHQ7;
            if (obj == colorFilter) {
                C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
                if (bsUTWEAMAI != null) {
                    eyd3oxazgv2.OooO0o0(bsUTWEAMAI);
                }
                if (eyd3oxazgv == null) {
                    this.colorFilterAnimation = null;
                    return;
                }
                C3232OooOOO oooOOO = new C3232OooOOO((Object) null, eyd3oxazgv);
                this.colorFilterAnimation = oooOOO;
                oooOOO.HISPj7KHQ7(this);
                eyd3oxazgv2.SJowARcXwM(this.colorFilterAnimation);
            } else if (obj == C3191OooOOOo.BsUTWEAMAI) {
                C3217BsUTWEAMAI bsUTWEAMAI2 = this.blurAnimation;
                if (bsUTWEAMAI2 != null) {
                    bsUTWEAMAI2.OooO0OO(eyd3oxazgv);
                    return;
                }
                C3232OooOOO oooOOO2 = new C3232OooOOO((Object) null, eyd3oxazgv);
                this.blurAnimation = oooOOO2;
                oooOOO2.HISPj7KHQ7(this);
                eyd3oxazgv2.SJowARcXwM(this.blurAnimation);
            }
        }
    }
}
