package com.bytedance.adsdk.ugeno.yoga.vDE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.Is.Da;
import com.bytedance.adsdk.ugeno.Is.bTR;
import com.bytedance.adsdk.ugeno.yoga.Bm;
import com.bytedance.adsdk.ugeno.yoga.PLq;
import com.bytedance.adsdk.ugeno.yoga.VH;
import com.bytedance.adsdk.ugeno.yoga.eV;
import com.bytedance.adsdk.ugeno.yoga.nO;
import com.bytedance.adsdk.ugeno.yoga.rJU;
import com.bytedance.adsdk.ugeno.yoga.vZ;
import java.util.HashMap;
import java.util.Map;

public class Eq extends ViewGroup implements bTR, com.bytedance.adsdk.ugeno.vDE.vDE {
    private Da EM;
    private EM Eq;
    private final Map<View, nO> Is;
    private final nO vDE;

    public Eq(Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public void EM(View view, int i) {
        int Is2;
        view.setVisibility(i);
        try {
            nO nOVar = this.Is.get(view);
            Object tag = view.getTag(151060224);
            if (i == 0) {
                if (tag != null && this.vDE.Is(nOVar) == -1) {
                    int intValue = ((Integer) tag).intValue();
                    if (intValue < this.vDE.Is()) {
                        this.vDE.Is(this.Is.get(view), intValue);
                    } else {
                        this.vDE.Is(this.Is.get(view), this.vDE.Is());
                    }
                    Is(this.vDE);
                }
            } else if (i == 8 && (Is2 = this.vDE.Is(nOVar)) != -1) {
                this.vDE.vDE(Is2);
                view.setTag(151060224, Integer.valueOf(Is2));
                Is(this.vDE);
            }
        } catch (Throwable unused) {
        }
    }

    public void Eq(View view, int i) {
        EM(view, i);
    }

    public nO Is(View view) {
        return this.Is.get(view);
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        nO nOVar;
        this.vDE.Is((com.bytedance.adsdk.ugeno.yoga.bTR) null);
        if (!(view instanceof vDE)) {
            super.addView(view, i, layoutParams);
            if (!this.Is.containsKey(view)) {
                if (view instanceof Eq) {
                    nOVar = ((Eq) view).getYogaNode();
                } else {
                    nOVar = this.Is.containsKey(view) ? this.Is.get(view) : PLq.Is();
                    nOVar.Is((Object) view);
                    nOVar.Is((com.bytedance.adsdk.ugeno.yoga.bTR) new vDE());
                }
                Is((Is) view.getLayoutParams(), nOVar, view);
                this.Is.put(view, nOVar);
                if (view.getVisibility() == 8) {
                    view.setTag(151060224, Integer.valueOf(this.vDE.Is()));
                    return;
                }
                nO nOVar2 = this.vDE;
                nOVar2.Is(nOVar, nOVar2.Is());
                return;
            }
            return;
        }
        throw null;
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Is;
    }

    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        EM em = this.Eq;
        if (em != null) {
            em.vDE(canvas);
        }
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new Is(-1, -1);
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new Is(layoutParams);
    }

    public float getBorderRadius() {
        return this.EM.Is();
    }

    public float getRipple() {
        return this.EM.getRipple();
    }

    public float getRubIn() {
        return this.EM.getRubIn();
    }

    public float getShine() {
        return this.EM.getShine();
    }

    public float getStretch() {
        return this.EM.getStretch();
    }

    public nO getYogaNode() {
        return this.vDE;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.Eq;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.Eq;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        EM em = this.Eq;
        if (em != null) {
            em.Is(canvas);
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.Eq;
        if (em != null) {
            em.rJU();
        }
        if (!(getParent() instanceof Eq)) {
            Is(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        Is(this.vDE, 0.0f, 0.0f);
        EM em2 = this.Eq;
        if (em2 != null) {
            em2.Is(i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof Eq)) {
            Is(i, i2);
        }
        EM em = this.Eq;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            setMeasuredDimension(Is2[0], Is2[1]);
        } else {
            setMeasuredDimension(Math.round(this.vDE.Da()), Math.round(this.vDE.VH()));
        }
        EM em2 = this.Eq;
        if (em2 != null) {
            em2.eV();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.Eq;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            Is(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            Is(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    public void removeView(View view) {
        Is(view, false);
        super.removeView(view);
    }

    public void removeViewAt(int i) {
        Is(getChildAt(i), false);
        super.removeViewAt(i);
    }

    public void removeViewInLayout(View view) {
        Is(view, true);
        super.removeViewInLayout(view);
    }

    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            Is(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            Is(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    public void setBackgroundColor(int i) {
        this.EM.Is(i);
    }

    public void setBorderRadius(float f) {
        this.EM.Is(f);
    }

    public void setRipple(float f) {
        Da da = this.EM;
        if (da != null) {
            da.vDE(f);
        }
    }

    public void setRubIn(float f) {
        Da da = this.EM;
        if (da != null) {
            da.eV(f);
        }
    }

    public void setShine(float f) {
        Da da = this.EM;
        if (da != null) {
            da.Eq(f);
        }
    }

    public void setStretch(float f) {
        Da da = this.EM;
        if (da != null) {
            da.EM(f);
        }
    }

    public void vDE(int i) {
        nO nOVar = this.vDE;
        if (nOVar != null) {
            vDE(nOVar, i);
            requestLayout();
        }
    }

    public Eq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EM = new Da(this);
        nO Is2 = PLq.Is();
        this.vDE = Is2;
        this.Is = new HashMap();
        Is2.Is((Object) this);
        Is2.Is((com.bytedance.adsdk.ugeno.yoga.bTR) new vDE());
        Is((Is) generateDefaultLayoutParams(), Is2, (View) this);
    }

    public void Is(int i) {
        nO nOVar = this.vDE;
        if (nOVar != null) {
            Is(nOVar, i);
            requestLayout();
        }
    }

    public void vDE(View view, int i) {
        nO Is2;
        if (view != null && (Is2 = Is(view)) != null) {
            vDE(Is2, i);
            view.requestLayout();
        }
    }

    public void Is(View view, int i) {
        nO Is2;
        if (view != null && (Is2 = Is(view)) != null) {
            Is(Is2, i);
            view.requestLayout();
        }
    }

    private void vDE(nO nOVar, int i) {
        if (i == -1) {
            nOVar.bTR(100.0f);
        } else if (i == -2) {
            nOVar.eV();
        } else {
            nOVar.rJU((float) i);
        }
    }

    private void Is(nO nOVar, int i) {
        if (i == -1) {
            nOVar.eV(100.0f);
        } else if (i == -2) {
            nOVar.EM();
        } else {
            nOVar.EM((float) i);
        }
    }

    public static class vDE implements com.bytedance.adsdk.ugeno.yoga.bTR {
        public long Is(nO nOVar, float f, com.bytedance.adsdk.ugeno.yoga.Da da, float f2, com.bytedance.adsdk.ugeno.yoga.Da da2) {
            View view = (View) nOVar.nO();
            if (view == null || (view instanceof Eq)) {
                return VH.Is(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, Is(da)), View.MeasureSpec.makeMeasureSpec((int) f2, Is(da2)));
            return VH.Is(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int Is(com.bytedance.adsdk.ugeno.yoga.Da da) {
            if (da == com.bytedance.adsdk.ugeno.yoga.Da.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return da == com.bytedance.adsdk.ugeno.yoga.Da.EXACTLY ? 1073741824 : 0;
        }
    }

    public static class Is extends ViewGroup.LayoutParams {
        private float Bm;
        private float Da;
        private float Dv;
        private float EM;
        private float Eq;
        private float ID;
        SparseArray<Float> Is;
        private float PLq;
        private float VH;
        private float YWK;
        private float bTR;
        private float eAq;
        private float eV;
        private float nO;
        private float rJU;
        private float sWS;
        private float uQ;
        SparseArray<String> vDE;
        private float vZ;

        public Is(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof Is) {
                Is is = (Is) layoutParams;
                this.Is = is.Is.clone();
                this.vDE = is.vDE.clone();
                return;
            }
            this.Is = new SparseArray<>();
            this.vDE = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.Is.put(15, Float.valueOf((float) this.width));
            }
            if (layoutParams.height >= 0) {
                this.Is.put(16, Float.valueOf((float) this.height));
            }
        }

        public void Bm(float f) {
            this.rJU = f;
            this.Is.put(20, Float.valueOf(f));
        }

        public void Da(float f) {
            this.Bm = f;
            this.Is.put(11, Float.valueOf(f));
        }

        public void EM(float f) {
            this.nO = f;
            this.Is.put(8, Float.valueOf(f));
        }

        public void Eq(float f) {
            this.VH = f;
            this.Is.put(7, Float.valueOf(f));
        }

        public void Is(float f) {
            this.bTR = f;
            this.Is.put(5, Float.valueOf(f));
        }

        public void PLq(float f) {
            this.Eq = f;
            this.Is.put(17, Float.valueOf(f));
        }

        public void VH(float f) {
            this.sWS = f;
            this.Is.put(12, Float.valueOf(f));
        }

        public void YWK(float f) {
            this.ID = f;
            this.Is.put(27, Float.valueOf(f));
        }

        public void bTR(float f) {
            this.vZ = f;
            this.Is.put(10, Float.valueOf(f));
        }

        public void eAq(float f) {
            this.EM = f;
            this.Is.put(18, Float.valueOf(f));
        }

        public void eV(float f) {
            this.PLq = f;
            this.Is.put(9, Float.valueOf(f));
        }

        public void nO(float f) {
            this.YWK = f;
            this.Is.put(13, Float.valueOf(f));
        }

        public void rJU(float f) {
            this.eAq = f;
            this.Is.put(14, Float.valueOf(f));
        }

        public void sWS(float f) {
            this.uQ = f;
            this.Is.put(25, Float.valueOf(f));
        }

        public void uQ(float f) {
            this.Dv = f;
            this.Is.put(28, Float.valueOf(f));
        }

        public void vDE(float f) {
            this.Da = f;
            this.Is.put(6, Float.valueOf(f));
        }

        public void vZ(float f) {
            this.eV = f;
            this.Is.put(19, Float.valueOf(f));
        }

        public Is(int i, int i2) {
            super(i, i2);
            this.Is = new SparseArray<>();
            this.vDE = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.Is.put(15, Float.valueOf((float) i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.Is.put(16, Float.valueOf((float) i2));
            }
        }
    }

    private void Is(nO nOVar) {
        if (nOVar.vDE() != null) {
            Is(nOVar.vDE());
        } else {
            nOVar.Is(Float.NaN, Float.NaN);
        }
    }

    private void Is(View view, boolean z) {
        nO nOVar = this.Is.get(view);
        if (nOVar != null) {
            nO vDE2 = nOVar.vDE();
            int i = 0;
            while (true) {
                if (i >= vDE2.Is()) {
                    break;
                } else if (vDE2.Is(i).equals(nOVar)) {
                    vDE2.vDE(i);
                    break;
                } else {
                    i++;
                }
            }
            nOVar.Is((Object) null);
            this.Is.remove(view);
            if (z) {
                this.vDE.Is(Float.NaN, Float.NaN);
            }
        }
    }

    private void Is(nO nOVar, float f, float f2) {
        View view = (View) nOVar.nO();
        if (!(view == null || view == this)) {
            if (view.getVisibility() != 8) {
                int round = Math.round(nOVar.rJU() + f);
                int round2 = Math.round(nOVar.bTR() + f2);
                view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(nOVar.Da()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(nOVar.VH()), 1073741824));
                view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
            } else {
                return;
            }
        }
        int Is2 = nOVar.Is();
        for (int i = 0; i < Is2; i++) {
            if (equals(view)) {
                Is(nOVar.Is(i), f, f2);
            } else if (!(view instanceof Eq)) {
                Is(nOVar.Is(i), nOVar.rJU() + f, nOVar.bTR() + f2);
            }
        }
    }

    private void Is(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.vDE.rJU((float) size2);
        }
        if (mode == 1073741824) {
            this.vDE.EM((float) size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.vDE.PLq((float) size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.vDE.nO((float) size);
        }
        this.vDE.Is(Float.NaN, Float.NaN);
    }

    public static void Is(Is is, nO nOVar, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            nOVar.Is(com.bytedance.adsdk.ugeno.yoga.Eq.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            Rect rect = new Rect();
            if (background.getPadding(rect)) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.LEFT, (float) rect.left);
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.TOP, (float) rect.top);
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.RIGHT, (float) rect.right);
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.BOTTOM, (float) rect.bottom);
            }
        }
        for (int i = 0; i < is.Is.size(); i++) {
            int keyAt = is.Is.keyAt(i);
            float floatValue = is.Is.valueAt(i).floatValue();
            if (keyAt == 4) {
                nOVar.Eq(com.bytedance.adsdk.ugeno.yoga.Is.Is(Math.round(floatValue)));
            } else if (keyAt == 0) {
                nOVar.Is(com.bytedance.adsdk.ugeno.yoga.Is.Is(Math.round(floatValue)));
            } else if (keyAt == 9) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.Is.Is(Math.round(floatValue)));
            } else if (keyAt == 25) {
                nOVar.eAq(floatValue);
            } else if (keyAt == 8) {
                if (floatValue < 0.0f) {
                    nOVar.Eq();
                } else {
                    nOVar.Eq(floatValue);
                }
            } else if (keyAt == 1) {
                nOVar.Is(eV.Is(Math.round(floatValue)));
            } else if (keyAt == 6) {
                nOVar.Is(floatValue);
            } else if (keyAt == 7) {
                nOVar.vDE(floatValue);
            } else if (keyAt == 16) {
                if (floatValue == -1.0f) {
                    nOVar.bTR(100.0f);
                } else if (floatValue == -2.0f) {
                    nOVar.eV();
                } else {
                    nOVar.rJU(floatValue);
                }
            } else if (keyAt == 18) {
                nOVar.Is(com.bytedance.adsdk.ugeno.yoga.EM.LEFT, floatValue);
            } else if (keyAt == 3) {
                nOVar.Is(rJU.Is(Math.round(floatValue)));
            } else if (keyAt == 17) {
                nOVar.Is(com.bytedance.adsdk.ugeno.yoga.EM.TOP, floatValue);
            } else if (keyAt == 20) {
                nOVar.Is(com.bytedance.adsdk.ugeno.yoga.EM.RIGHT, floatValue);
            } else if (keyAt == 19) {
                nOVar.Is(com.bytedance.adsdk.ugeno.yoga.EM.BOTTOM, floatValue);
            } else if (keyAt == 28) {
                nOVar.VH(floatValue);
            } else if (keyAt == 27) {
                nOVar.Da(floatValue);
            } else if (keyAt == 22) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.LEFT, floatValue);
            } else if (keyAt == 21) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.TOP, floatValue);
            } else if (keyAt == 24) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.RIGHT, floatValue);
            } else if (keyAt == 23) {
                nOVar.vDE(com.bytedance.adsdk.ugeno.yoga.EM.BOTTOM, floatValue);
            } else if (keyAt == 11) {
                nOVar.Eq(com.bytedance.adsdk.ugeno.yoga.EM.LEFT, floatValue);
            } else if (keyAt == 10) {
                nOVar.Eq(com.bytedance.adsdk.ugeno.yoga.EM.TOP, floatValue);
            } else if (keyAt == 13) {
                nOVar.Eq(com.bytedance.adsdk.ugeno.yoga.EM.RIGHT, floatValue);
            } else if (keyAt == 12) {
                nOVar.Eq(com.bytedance.adsdk.ugeno.yoga.EM.BOTTOM, floatValue);
            } else if (keyAt == 14) {
                nOVar.Is(vZ.Is(Math.round(floatValue)));
            } else if (keyAt == 15) {
                if (floatValue == -1.0f) {
                    nOVar.eV(100.0f);
                } else if (floatValue == -2.0f) {
                    nOVar.EM();
                } else {
                    nOVar.EM(floatValue);
                }
            } else if (keyAt == 2) {
                nOVar.Is(Bm.Is(Math.round(floatValue)));
            }
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq) {
        this.Eq = eq;
    }
}
