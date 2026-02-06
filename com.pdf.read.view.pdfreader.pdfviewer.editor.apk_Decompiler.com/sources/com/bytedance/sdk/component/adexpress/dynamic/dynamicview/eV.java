package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.animation.Is.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.bytedance.sdk.component.adexpress.dynamic.vDE.Is;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.Xfp;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class eV extends FrameLayout implements IAnimation, JB, jT {
    private static final View.OnTouchListener HO = new View.OnTouchListener() {
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener iEF = new View.OnClickListener() {
        public void onClick(View view) {
        }
    };
    protected DynamicRootView Bm;
    protected int Da = ((int) bTR.Is(this.PLq, this.rJU));
    private float Dv;
    protected float EM;
    protected float Eq;
    Eq ID;
    private float Is;
    protected Context PLq;
    protected int VH = ((int) bTR.Is(this.PLq, this.Eq));
    protected boolean YWK;
    protected int bTR = ((int) bTR.Is(this.PLq, this.eV));
    protected com.bytedance.sdk.component.adexpress.dynamic.EM.bTR eAq;
    protected float eV;
    private Xfp feP;
    protected int nO = ((int) bTR.Is(this.PLq, this.EM));
    protected float rJU;
    protected View sWS;
    protected vDE uQ;
    private float vDE;
    protected Da vZ;
    private float ySz;

    public eV(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context);
        this.PLq = context;
        this.Bm = dynamicRootView;
        this.vZ = da;
        this.Eq = da.rJU();
        this.EM = da.bTR();
        this.eV = da.Da();
        this.rJU = da.VH();
        com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr = new com.bytedance.sdk.component.adexpress.dynamic.EM.bTR(da.nO());
        this.eAq = btr;
        if (btr.ID() > 0) {
            this.bTR = (this.eAq.ID() * 2) + this.bTR;
            this.Da = (this.eAq.ID() * 2) + this.Da;
            this.VH -= this.eAq.ID();
            this.nO -= this.eAq.ID();
            List<Da> PLq2 = da.PLq();
            if (PLq2 != null) {
                for (Da next : PLq2) {
                    next.Eq(next.rJU() + ((float) bTR.vDE(this.PLq, (float) this.eAq.ID())));
                    next.EM(next.bTR() + ((float) bTR.vDE(this.PLq, (float) this.eAq.ID())));
                    next.Is((float) bTR.vDE(this.PLq, (float) this.eAq.ID()));
                    next.vDE((float) bTR.vDE(this.PLq, (float) this.eAq.ID()));
                }
            }
        }
        this.YWK = this.eAq.Bm() > 0.0d;
        this.ID = new Eq();
    }

    public boolean Da() {
        Da da = this.vZ;
        return da == null || da.nO() == null || this.vZ.nO().eV() == null || this.vZ.nO().eV().Zs() == null;
    }

    public boolean EM() {
        View.OnClickListener onClickListener;
        View.OnTouchListener onTouchListener;
        View view = this.sWS;
        if (view == null) {
            view = this;
        }
        if (eV()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = HO;
            onClickListener = iEF;
        }
        if (!(onTouchListener == null || onClickListener == null)) {
            view.setOnTouchListener(onTouchListener);
            view.setOnClickListener(onClickListener);
            int Is2 = Is.Is(this.eAq);
            if (Is2 == 2 || Is2 == 3) {
                view.setOnClickListener(iEF);
            } else {
                view.setOnClickListener(onClickListener);
            }
        }
        Is(view);
        vDE(view);
        return true;
    }

    public boolean Eq() {
        VH();
        rJU();
        EM();
        return true;
    }

    public void Is(int i) {
        com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr = this.eAq;
        if (btr != null && btr.Is(i)) {
            VH();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof eV)) {
                    ((eV) childAt).Is(i);
                }
            }
        }
    }

    public void bTR() {
        if (!Da()) {
            View view = this.sWS;
            if (view == null) {
                view = this;
            }
            this.uQ = new vDE(view, this.vZ.nO().eV().Zs());
            post(new Runnable() {
                public void run() {
                    vDE vde = eV.this.uQ;
                    if (vde != null) {
                        vde.Is();
                    }
                }
            });
        }
    }

    public boolean eV() {
        com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr = this.eAq;
        return (btr == null || btr.hi() == 0) ? false : true;
    }

    public Drawable getBackgroundDrawable() {
        return Is(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.YWK;
    }

    public int getClickArea() {
        return this.eAq.hi();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.rJU.Is getDynamicClickListener() {
        return this.Bm.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.Da;
    }

    public rJU getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.EM.eV nO2;
        Da da = this.vZ;
        if (da == null || (nO2 = da.nO()) == null) {
            return null;
        }
        return nO2.eV();
    }

    public int getDynamicWidth() {
        return this.bTR;
    }

    public String getImageObjectFit() {
        return this.eAq.Zc();
    }

    public float getMarqueeValue() {
        return this.Dv;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(Is(vDE(this.eAq.Zgl().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    public float getRippleValue() {
        return this.Is;
    }

    public float getShineValue() {
        return this.vDE;
    }

    public float getStretchValue() {
        return this.ySz;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        bTR();
        Is();
    }

    public void onDetachedFromWindow() {
        vDE();
        super.onDetachedFromWindow();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.ID.Is(canvas, (IAnimation) this, (View) this);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Eq eq = this.ID;
        View view = this.sWS;
        if (view == null) {
            view = this;
        }
        eq.Is(view, i, i2);
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
        layoutParams.topMargin = this.nO;
        int i = this.VH;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public void setMarqueeValue(float f) {
        this.Dv = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.Is = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.vDE = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z) {
        this.YWK = z;
    }

    public void setStretchValue(float f) {
        this.ySz = f;
        this.ID.Is(this, f);
    }

    public void vDE(@NonNull View view) {
        rJU eV2;
        Da da = this.vZ;
        if (da != null && (eV2 = da.nO().eV()) != null) {
            view.setTag(2097610716, Boolean.valueOf(eV2.iM()));
        }
    }

    private List<String> vDE(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public void Is(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", (double) this.vZ.Da());
            jSONObject.put("height", (double) this.vZ.VH());
            if (EM.vDE()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.ySz, this.eAq.sp());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.feP, this.vZ.nO().vDE());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.HO, this.vZ.Eq());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.iEF, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.eAq.sp());
            view.setTag(2097610715, this.vZ.nO().vDE());
            view.setTag(2097610714, this.vZ.Eq());
            view.setTag(2097610713, jSONObject.toString());
            int Is2 = Is.Is(this.eAq);
            if (Is2 == 1) {
                view.setTag(2097610707, new Pair(this.eAq.DaZ(), Long.valueOf(this.eAq.SSI())));
                view.setTag(2097610708, Integer.valueOf(Is2));
            }
        } catch (JSONException unused) {
        }
    }

    public void vDE() {
        vDE vde = this.uQ;
        if (vde != null) {
            vde.vDE();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:2|3|(1:8)(1:7)|9|10|11|(1:15)|16|17|18) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x00c5 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.drawable.Drawable Is(boolean r14, java.lang.String r15) {
        /*
            r13 = this;
            java.lang.String r0 = ","
            java.lang.String r1 = "%"
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r13.eAq
            java.lang.String r2 = r2.Zgl()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 7
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 != 0) goto L_0x00e9
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r13.eAq     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r2 = r2.Zgl()     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r7 = "("
            int r7 = r2.indexOf(r7)     // Catch:{ Exception -> 0x00e2 }
            int r7 = r7 + r6
            int r8 = r2.length()     // Catch:{ Exception -> 0x00e2 }
            int r8 = r8 - r6
            java.lang.String r2 = r2.substring(r7, r8)     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r7 = "rgba"
            boolean r7 = r2.contains(r7)     // Catch:{ Exception -> 0x00e2 }
            if (r7 == 0) goto L_0x0078
            boolean r7 = r2.contains(r1)     // Catch:{ Exception -> 0x00e2 }
            if (r7 == 0) goto L_0x0078
            int r7 = r2.indexOf(r0)     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r7 = r2.substring(r5, r7)     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r7 = r7.trim()     // Catch:{ Exception -> 0x00e2 }
            int r0 = r2.indexOf(r0)     // Catch:{ Exception -> 0x00e2 }
            int r0 = r0 + r6
            int r8 = r2.indexOf(r1)     // Catch:{ Exception -> 0x00e2 }
            int r8 = r8 + r6
            java.lang.String r0 = r2.substring(r0, r8)     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r0 = r0.trim()     // Catch:{ Exception -> 0x00e2 }
            int r1 = r2.indexOf(r1)     // Catch:{ Exception -> 0x00e2 }
            int r1 = r1 + r4
            java.lang.String r1 = r2.substring(r1)     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r1 = r1.trim()     // Catch:{ Exception -> 0x00e2 }
            java.lang.String[] r0 = new java.lang.String[]{r7, r0, r1}     // Catch:{ Exception -> 0x00e2 }
            r1 = r0[r6]     // Catch:{ Exception -> 0x00e2 }
            int r1 = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is((java.lang.String) r1)     // Catch:{ Exception -> 0x00e2 }
            r7 = r0[r4]     // Catch:{ Exception -> 0x00e2 }
            int r7 = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is((java.lang.String) r7)     // Catch:{ Exception -> 0x00e2 }
            int[] r1 = new int[]{r1, r7}     // Catch:{ Exception -> 0x00e2 }
            goto L_0x0096
        L_0x0078:
            java.lang.String r0 = ", "
            java.lang.String[] r0 = r2.split(r0)     // Catch:{ Exception -> 0x00e2 }
            r1 = r0[r6]     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r1 = r1.substring(r5, r3)     // Catch:{ Exception -> 0x00e2 }
            int r1 = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is((java.lang.String) r1)     // Catch:{ Exception -> 0x00e2 }
            r7 = r0[r4]     // Catch:{ Exception -> 0x00e2 }
            java.lang.String r7 = r7.substring(r5, r3)     // Catch:{ Exception -> 0x00e2 }
            int r7 = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is((java.lang.String) r7)     // Catch:{ Exception -> 0x00e2 }
            int[] r1 = new int[]{r1, r7}     // Catch:{ Exception -> 0x00e2 }
        L_0x0096:
            java.lang.String r7 = "linear-gradient("
            int r7 = r2.indexOf(r7)     // Catch:{ Exception -> 0x00c5 }
            int r7 = r7 + r6
            java.lang.String r8 = "deg"
            int r8 = r2.indexOf(r8)     // Catch:{ Exception -> 0x00c5 }
            java.lang.String r2 = r2.substring(r7, r8)     // Catch:{ Exception -> 0x00c5 }
            double r7 = java.lang.Double.parseDouble(r2)     // Catch:{ Exception -> 0x00c5 }
            r9 = 4642120500284227584(0x406c200000000000, double:225.0)
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 <= 0) goto L_0x00c5
            r9 = 4644249154795601920(0x4073b00000000000, double:315.0)
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 >= 0) goto L_0x00c5
            r2 = r1[r6]     // Catch:{ Exception -> 0x00c5 }
            r7 = r1[r5]     // Catch:{ Exception -> 0x00c5 }
            r1[r6] = r7     // Catch:{ Exception -> 0x00c5 }
            r1[r5] = r2     // Catch:{ Exception -> 0x00c5 }
        L_0x00c5:
            r0 = r0[r5]     // Catch:{ Exception -> 0x00e2 }
            android.graphics.drawable.GradientDrawable$Orientation r0 = r13.Is((java.lang.String) r0)     // Catch:{ Exception -> 0x00e2 }
            android.graphics.drawable.GradientDrawable r0 = r13.Is((android.graphics.drawable.GradientDrawable.Orientation) r0, (int[]) r1)     // Catch:{ Exception -> 0x00e2 }
            r0.setShape(r5)     // Catch:{ Exception -> 0x00e2 }
            android.content.Context r1 = r13.PLq     // Catch:{ Exception -> 0x00e2 }
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r13.eAq     // Catch:{ Exception -> 0x00e2 }
            float r2 = r2.sWS()     // Catch:{ Exception -> 0x00e2 }
            float r1 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r1, r2)     // Catch:{ Exception -> 0x00e2 }
            r0.setCornerRadius(r1)     // Catch:{ Exception -> 0x00e2 }
            return r0
        L_0x00e2:
            android.graphics.drawable.Drawable r0 = r13.getMutilBackgroundDrawable()
            if (r0 == 0) goto L_0x00e9
            return r0
        L_0x00e9:
            android.graphics.drawable.GradientDrawable r0 = r13.getDrawable()
            r0.setShape(r5)
            android.content.Context r1 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r2 = r13.eAq
            float r2 = r2.sWS()
            float r1 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r1, r2)
            r0.setCornerRadius(r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r7 = 0
            if (r2 >= 0) goto L_0x0165
            android.content.Context r2 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r8 = r13.eAq
            int r8 = r8.vW()
            float r8 = (float) r8
            float r2 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r2, r8)
            android.content.Context r8 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r9 = r13.eAq
            int r9 = r9.by()
            float r9 = (float) r9
            float r8 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r8, r9)
            android.content.Context r9 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r10 = r13.eAq
            int r10 = r10.Tf()
            float r10 = (float) r10
            float r9 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r9, r10)
            android.content.Context r10 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r11 = r13.eAq
            int r11 = r11.JB()
            float r11 = (float) r11
            float r10 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r10, r11)
            r11 = 8
            float[] r11 = new float[r11]
            int r12 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x0146
            r11[r5] = r2
            r11[r6] = r2
        L_0x0146:
            int r2 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x014f
            r11[r4] = r8
            r2 = 3
            r11[r2] = r8
        L_0x014f:
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0159
            r2 = 4
            r11[r2] = r9
            r2 = 5
            r11[r2] = r9
        L_0x0159:
            int r2 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0162
            r2 = 6
            r11[r2] = r10
            r11[r3] = r10
        L_0x0162:
            r0.setCornerRadii(r11)
        L_0x0165:
            if (r14 == 0) goto L_0x016c
            int r14 = android.graphics.Color.parseColor(r15)
            goto L_0x0172
        L_0x016c:
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r14 = r13.eAq
            int r14 = r14.zN()
        L_0x0172:
            r0.setColor(r14)
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r14 = r13.eAq
            float r14 = r14.uQ()
            int r14 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r14 <= 0) goto L_0x0196
            android.content.Context r14 = r13.PLq
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r15 = r13.eAq
            float r15 = r15.uQ()
            float r14 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r14, r15)
            int r14 = (int) r14
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r15 = r13.eAq
            int r15 = r15.YWK()
            r0.setStroke(r14, r15)
            goto L_0x01cd
        L_0x0196:
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r14 = r13.eAq
            int r14 = r14.ID()
            if (r14 <= 0) goto L_0x01cd
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r14 = r13.eAq
            int r14 = r14.ID()
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r15 = r13.eAq
            int r15 = r15.YWK()
            r0.setStroke(r14, r15)
            r14 = 50
            r0.setAlpha(r14)
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da r14 = r13.vZ
            java.lang.String r15 = "video-vd"
            boolean r14 = oOOO0O0O.o00oO0o.C3038OoooO.OooOOOo(r14, r15)
            if (r14 == 0) goto L_0x01cd
            r14 = 0
            r13.setLayerType(r6, r14)
            com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Dv r14 = new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Dv
            int r15 = (int) r1
            com.bytedance.sdk.component.adexpress.dynamic.EM.bTR r0 = r13.eAq
            int r0 = r0.ID()
            r14.<init>(r15, r0)
            return r14
        L_0x01cd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV.Is(boolean, java.lang.String):android.graphics.drawable.Drawable");
    }

    public vDE Is(Bitmap bitmap) {
        return new Is(bitmap, (vDE) null);
    }

    private Drawable[] Is(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = split.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.Is(split[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable Is2 = Is(Is(split[0]), iArr);
                Is2.setShape(0);
                Is2.setCornerRadius(bTR.Is(this.PLq, this.eAq.sWS()));
                drawableArr[(list.size() - 1) - i] = Is2;
            }
        }
        return drawableArr;
    }

    public GradientDrawable Is(GradientDrawable.Orientation orientation, int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return new GradientDrawable();
        }
        if (iArr.length != 1) {
            return new GradientDrawable(orientation, iArr);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iArr[0]);
        return gradientDrawable;
    }

    public GradientDrawable.Orientation Is(String str) {
        try {
            int parseFloat = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (parseFloat <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseFloat <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseFloat <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void Is() {
        if (isShown()) {
            int Is2 = Is.Is(this.eAq);
            if (Is2 == 2) {
                if (this.feP == null) {
                    this.feP = new Xfp(getContext().getApplicationContext(), 1);
                }
                new Object() {
                };
                vZ renderRequest = this.Bm.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.sWS();
                    renderRequest.feP();
                    renderRequest.Dv();
                }
            } else if (Is2 == 3) {
                if (this.feP == null) {
                    this.feP = new Xfp(getContext().getApplicationContext(), 2);
                }
                new Object() {
                };
                vZ renderRequest2 = this.Bm.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.uQ();
                    renderRequest2.HO();
                    renderRequest2.ID();
                    renderRequest2.ySz();
                }
            }
        }
    }
}
