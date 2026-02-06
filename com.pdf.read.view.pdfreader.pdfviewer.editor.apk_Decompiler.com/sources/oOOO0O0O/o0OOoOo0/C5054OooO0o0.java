package oOOO0O0O.o0OoOOo0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000oooO.C1862HISPj7KHQ7;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO0.eyd3OXAZgV;
import oOOO0O0O.o0OoOo00.C5111OooOO0;
import oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0OoOOo0.OooO0o0  reason: case insensitive filesystem */
public abstract class C5054OooO0o0 {
    private static final int HIDE_ANIM_DURATION_ATTR = R.attr.motionDurationMedium1;
    private static final int HIDE_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    private static final float HIDE_ICON_SCALE = 0.4f;
    private static final float HIDE_OPACITY = 0.0f;
    private static final float HIDE_SCALE = 0.4f;
    public static final int[] OooO = {16843623, 16842910};
    public static final int[] OooO0o = {16842919, 16842910};
    public static final C1862HISPj7KHQ7 OooO0o0 = C5010HISPj7KHQ7.eyd3OXAZgV;
    public static final int[] OooO0oO = {16843623, 16842908, 16842910};
    public static final int[] OooO0oo = {16842908, 16842910};
    public static final int[] OooOO0 = {16842910};
    public static final int[] OooOO0O = new int[0];
    private static final int SHOW_ANIM_DURATION_ATTR = R.attr.motionDurationLong2;
    private static final int SHOW_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedInterpolator;
    private static final float SHOW_ICON_SCALE = 1.0f;
    private static final float SHOW_OPACITY = 1.0f;
    private static final float SHOW_SCALE = 1.0f;
    private static final float SPEC_HIDE_ICON_SCALE = 0.0f;
    private static final float SPEC_HIDE_SCALE = 0.0f;
    public LayerDrawable BsUTWEAMAI;
    public C5059Wja3o2vx62 DxDJysLV5r;
    public C5148OooO0OO HISPj7KHQ7;
    public float OooO00o;
    public int OooO0O0;
    public final FloatingActionButton OooO0OO;
    public final SJowARcXwM OooO0Oo;
    public float OyIbF7L6XB;
    public boolean R7N8DF4OVS;
    public float SJowARcXwM;
    public C5165SJowARcXwM Wja3o2vx62;
    /* access modifiers changed from: private */
    public int animState = 0;
    public boolean cWbN6pumKk = true;
    /* access modifiers changed from: private */
    @Nullable
    public Animator currentAnimator;
    public Drawable eyd3OXAZgV;
    private ArrayList<Animator.AnimatorListener> hideListeners;
    @Nullable
    private BsUTWEAMAI hideMotionSpec;
    /* access modifiers changed from: private */
    public float imageMatrixScale = 1.0f;
    private int maxImageSize;
    @Nullable
    private ViewTreeObserver.OnPreDrawListener preDrawListener;
    private float rotation;
    private ArrayList<Animator.AnimatorListener> showListeners;
    @Nullable
    private BsUTWEAMAI showMotionSpec;
    @NonNull
    private final C5111OooOO0 stateListAnimator;
    private final Matrix tmpMatrix = new Matrix();
    private final Rect tmpRect = new Rect();
    private final RectF tmpRectF1 = new RectF();
    private final RectF tmpRectF2 = new RectF();
    private ArrayList<C5047BsUTWEAMAI> transformationCallbacks;

    public C5054OooO0o0(FloatingActionButton floatingActionButton, SJowARcXwM sJowARcXwM) {
        this.OooO0OO = floatingActionButton;
        this.OooO0Oo = sJowARcXwM;
        C5111OooOO0 oooOO0 = new C5111OooOO0();
        this.stateListAnimator = oooOO0;
        C5055OooO0oO oooO0oO = (C5055OooO0oO) this;
        oooOO0.HISPj7KHQ7(OooO0o, cWbN6pumKk(new C5052OooO0OO(oooO0oO, 1)));
        oooOO0.HISPj7KHQ7(OooO0oO, cWbN6pumKk(new C5052OooO0OO(oooO0oO, 0)));
        oooOO0.HISPj7KHQ7(OooO0oo, cWbN6pumKk(new C5052OooO0OO(oooO0oO, 0)));
        oooOO0.HISPj7KHQ7(OooO, cWbN6pumKk(new C5052OooO0OO(oooO0oO, 0)));
        oooOO0.HISPj7KHQ7(OooOO0, cWbN6pumKk(new C5052OooO0OO(oooO0oO, 2)));
        oooOO0.HISPj7KHQ7(OooOO0O, cWbN6pumKk(new C5053OooO0Oo(oooO0oO)));
        this.rotation = floatingActionButton.getRotation();
    }

    public static ValueAnimator cWbN6pumKk(C5053OooO0Oo oooO0Oo) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(OooO0o0);
        valueAnimator.setDuration(100);
        valueAnimator.addListener(oooO0Oo);
        valueAnimator.addUpdateListener(oooO0Oo);
        valueAnimator.setFloatValues(new float[]{HIDE_OPACITY, 1.0f});
        return valueAnimator;
    }

    public final AnimatorSet BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.OooO0OO;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(floatingActionButton, property, fArr);
        bsUTWEAMAI.DxDJysLV5r("opacity").HISPj7KHQ7(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_X, new float[]{f2});
        bsUTWEAMAI.DxDJysLV5r("scale").HISPj7KHQ7(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, View.SCALE_Y, new float[]{f2});
        bsUTWEAMAI.DxDJysLV5r("scale").HISPj7KHQ7(ofFloat3);
        arrayList.add(ofFloat3);
        DxDJysLV5r(f3, this.tmpMatrix);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(floatingActionButton, new eyd3OXAZgV(), new C5058SJowARcXwM(this), new Matrix[]{new Matrix(this.tmpMatrix)});
        bsUTWEAMAI.DxDJysLV5r("iconScale").HISPj7KHQ7(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C5505OooOOO0.o00000O(animatorSet, arrayList);
        return animatorSet;
    }

    public final void DxDJysLV5r(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.OooO0OO.getDrawable();
        if (drawable != null && this.maxImageSize != 0) {
            RectF rectF = this.tmpRectF1;
            RectF rectF2 = this.tmpRectF2;
            rectF.set(HIDE_OPACITY, HIDE_OPACITY, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
            int i = this.maxImageSize;
            rectF2.set(HIDE_OPACITY, HIDE_OPACITY, (float) i, (float) i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.maxImageSize;
            matrix.postScale(f, f, ((float) i2) / 2.0f, ((float) i2) / 2.0f);
        }
    }

    public final void OooO() {
        ViewTreeObserver viewTreeObserver = this.OooO0OO.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.preDrawListener;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.preDrawListener = null;
        }
    }

    public void OooO00o(Rect rect) {
        int i = 0;
        if (this.R7N8DF4OVS) {
            i = Math.max((this.OooO0O0 - this.OooO0OO.getSizeDimension()) / 2, 0);
        }
        float SJowARcXwM2 = this.cWbN6pumKk ? SJowARcXwM() + this.OooO00o : HIDE_OPACITY;
        int max = Math.max(i, (int) Math.ceil((double) SJowARcXwM2));
        int max2 = Math.max(i, (int) Math.ceil((double) (SJowARcXwM2 * 1.5f)));
        rect.set(max, max2, max, max2);
    }

    public final BsUTWEAMAI OooO0O0() {
        return this.showMotionSpec;
    }

    public final void OooO0OO() {
        AnimatorSet animatorSet;
        FloatingActionButton floatingActionButton = this.OooO0OO;
        if (floatingActionButton.getVisibility() == 0) {
            if (this.animState == 1) {
                return;
            }
        } else if (this.animState != 2) {
            return;
        }
        Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            floatingActionButton.HISPj7KHQ7(4, false);
            return;
        }
        BsUTWEAMAI bsUTWEAMAI = this.hideMotionSpec;
        if (bsUTWEAMAI != null) {
            animatorSet = BsUTWEAMAI(bsUTWEAMAI, HIDE_OPACITY, HIDE_OPACITY, HIDE_OPACITY);
        } else {
            animatorSet = R7N8DF4OVS(HIDE_OPACITY, 0.4f, 0.4f, HIDE_ANIM_DURATION_ATTR, HIDE_ANIM_EASING_ATTR);
        }
        animatorSet.addListener(new C5057R7N8DF4OVS(this));
        ArrayList<Animator.AnimatorListener> arrayList = this.hideListeners;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                animatorSet.addListener(it2.next());
            }
        }
        animatorSet.start();
    }

    public abstract void OooO0Oo(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i);

    public abstract void OooO0o();

    public final boolean OooO0o0() {
        return this.OooO0OO.getVisibility() != 0 ? this.animState == 2 : this.animState != 1;
    }

    public final void OooO0oO() {
        C5165SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
        FloatingActionButton floatingActionButton = this.OooO0OO;
        if (sJowARcXwM != null) {
            C8259OooOO0O.o00ooo(floatingActionButton, sJowARcXwM);
        }
        if (!(this instanceof C5055OooO0oO)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (this.preDrawListener == null) {
                this.preDrawListener = new C5050OooO00o(this);
            }
            viewTreeObserver.addOnPreDrawListener(this.preDrawListener);
        }
    }

    public abstract void OooO0oo();

    public abstract void OooOO0(int[] iArr);

    public abstract void OooOO0O(float f, float f2, float f3);

    public final void OooOO0o() {
        float rotation2 = this.OooO0OO.getRotation();
        if (this.rotation != rotation2) {
            this.rotation = rotation2;
        }
    }

    public final void OooOOO() {
        ArrayList<C5047BsUTWEAMAI> arrayList = this.transformationCallbacks;
        if (arrayList != null) {
            Iterator<C5047BsUTWEAMAI> it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw null;
            }
        }
    }

    public final void OooOOO0() {
        ArrayList<C5047BsUTWEAMAI> arrayList = this.transformationCallbacks;
        if (arrayList != null) {
            Iterator<C5047BsUTWEAMAI> it2 = arrayList.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                throw null;
            }
        }
    }

    public final void OooOOOO(BsUTWEAMAI bsUTWEAMAI) {
        this.hideMotionSpec = bsUTWEAMAI;
    }

    public final void OooOOOo(int i) {
        if (this.maxImageSize != i) {
            this.maxImageSize = i;
            OooOo0o();
        }
    }

    public final void OooOOo(C5148OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = oooO0OO;
        C5165SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
        if (sJowARcXwM != null) {
            sJowARcXwM.setShapeAppearanceModel(oooO0OO);
        }
        Drawable drawable = this.eyd3OXAZgV;
        if (drawable instanceof C5159OooOOOO) {
            ((C5159OooOOOO) drawable).setShapeAppearanceModel(oooO0OO);
        }
        C5059Wja3o2vx62 wja3o2vx62 = this.DxDJysLV5r;
        if (wja3o2vx62 != null) {
            wja3o2vx62.BsUTWEAMAI(oooO0OO);
        }
    }

    public void OooOOo0(ColorStateList colorStateList) {
        Drawable drawable = this.eyd3OXAZgV;
        if (drawable != null) {
            drawable.setTintList(C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList));
        }
    }

    public final void OooOOoo(BsUTWEAMAI bsUTWEAMAI) {
        this.showMotionSpec = bsUTWEAMAI;
    }

    public final void OooOo() {
        Rect rect = this.tmpRect;
        OooO00o(rect);
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0Oo(this.BsUTWEAMAI, "Didn't initialize content background");
        boolean OooOo00 = OooOo00();
        SJowARcXwM sJowARcXwM = this.OooO0Oo;
        if (OooOo00) {
            C5054OooO0o0.super.setBackgroundDrawable(new InsetDrawable(this.BsUTWEAMAI, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.BsUTWEAMAI;
            if (layerDrawable != null) {
                C5054OooO0o0.super.setBackgroundDrawable(layerDrawable);
            } else {
                sJowARcXwM.getClass();
            }
        }
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) sJowARcXwM.o0000OO;
        floatingActionButton.o0000OO.set(i, i2, i3, i4);
        floatingActionButton.setPadding(floatingActionButton.imagePadding + i, floatingActionButton.imagePadding + i2, floatingActionButton.imagePadding + i3, floatingActionButton.imagePadding + i4);
    }

    public final void OooOo0() {
        if (!OooO0o0()) {
            Animator animator = this.currentAnimator;
            if (animator != null) {
                animator.cancel();
            }
            boolean z = true;
            boolean z2 = this.showMotionSpec == null;
            int i = C1550OoooOo0.HISPj7KHQ7;
            FloatingActionButton floatingActionButton = this.OooO0OO;
            if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
                z = false;
            }
            if (z) {
                if (floatingActionButton.getVisibility() != 0) {
                    float f = HIDE_OPACITY;
                    floatingActionButton.setAlpha(HIDE_OPACITY);
                    floatingActionButton.setScaleY(z2 ? 0.4f : 0.0f);
                    floatingActionButton.setScaleX(z2 ? 0.4f : 0.0f);
                    if (z2) {
                        f = 0.4f;
                    }
                    this.imageMatrixScale = f;
                    Matrix matrix = this.tmpMatrix;
                    DxDJysLV5r(f, matrix);
                    floatingActionButton.setImageMatrix(matrix);
                }
                BsUTWEAMAI bsUTWEAMAI = this.showMotionSpec;
                AnimatorSet BsUTWEAMAI2 = bsUTWEAMAI != null ? BsUTWEAMAI(bsUTWEAMAI, 1.0f, 1.0f, 1.0f) : R7N8DF4OVS(1.0f, 1.0f, 1.0f, SHOW_ANIM_DURATION_ATTR, SHOW_ANIM_EASING_ATTR);
                BsUTWEAMAI2.addListener(new C5060cWbN6pumKk(this));
                ArrayList<Animator.AnimatorListener> arrayList = this.showListeners;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        BsUTWEAMAI2.addListener(it2.next());
                    }
                }
                BsUTWEAMAI2.start();
                return;
            }
            floatingActionButton.HISPj7KHQ7(0, false);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            this.imageMatrixScale = 1.0f;
            Matrix matrix2 = this.tmpMatrix;
            DxDJysLV5r(1.0f, matrix2);
            floatingActionButton.setImageMatrix(matrix2);
        }
    }

    public abstract boolean OooOo00();

    public abstract void OooOo0O();

    public final void OooOo0o() {
        float f = this.imageMatrixScale;
        this.imageMatrixScale = f;
        Matrix matrix = this.tmpMatrix;
        DxDJysLV5r(f, matrix);
        this.OooO0OO.setImageMatrix(matrix);
    }

    public final BsUTWEAMAI OyIbF7L6XB() {
        return this.hideMotionSpec;
    }

    public final AnimatorSet R7N8DF4OVS(float f, float f2, float f3, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{HIDE_OPACITY, 1.0f});
        FloatingActionButton floatingActionButton = this.OooO0OO;
        ofFloat.addUpdateListener(new C5056OyIbF7L6XB(this, floatingActionButton.getAlpha(), f, floatingActionButton.getScaleX(), f2, floatingActionButton.getScaleY(), this.imageMatrixScale, f3, new Matrix(this.tmpMatrix)));
        arrayList.add(ofFloat);
        C5505OooOOO0.o00000O(animatorSet, arrayList);
        animatorSet.setDuration((long) C5654OooO0O0.eyd3OXAZgV(floatingActionButton.getContext(), i, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C5654OooO0O0.DxDJysLV5r(floatingActionButton.getContext(), i2, C5010HISPj7KHQ7.Wja3o2vx62));
        return animatorSet;
    }

    public abstract float SJowARcXwM();
}
