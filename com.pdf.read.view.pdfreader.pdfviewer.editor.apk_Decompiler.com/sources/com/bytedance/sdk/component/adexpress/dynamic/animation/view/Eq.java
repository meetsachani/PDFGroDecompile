package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.PLq;

public class Eq {
    private int EM;
    Path Eq = new Path();
    Paint Is;
    private int eV;
    private int rJU;
    Path vDE = new Path();

    public Eq() {
        Paint paint = new Paint();
        this.Is = paint;
        paint.setAntiAlias(true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.graphics.Canvas r22, com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation r23, android.view.View r24) {
        /*
            r21 = this;
            r0 = r21
            r7 = r22
            r8 = r24
            float r1 = r23.getRippleValue()
            r9 = 0
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r2 = 1
            r12 = 2
            if (r1 == 0) goto L_0x0087
            com.bytedance.sdk.component.adexpress.Is.Is.Is r1 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r1 = r1.Eq()
            if (r1 == 0) goto L_0x0068
            r1 = 2097610712(0x7d06ffd8, float:1.121531E37)
            java.lang.Object r1 = r8.getTag(r1)     // Catch:{ Exception -> 0x002c }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x002c }
            float[] r3 = com.bytedance.sdk.component.adexpress.dynamic.EM.bTR.vDE(r1)     // Catch:{ Exception -> 0x002e }
            goto L_0x002f
        L_0x002c:
            java.lang.String r1 = ""
        L_0x002e:
            r3 = 0
        L_0x002f:
            java.lang.String r4 = "#"
            boolean r4 = r1.startsWith(r4)
            if (r4 == 0) goto L_0x0048
            android.graphics.Paint r3 = r0.Is
            int r1 = android.graphics.Color.parseColor(r1)
            r3.setColor(r1)
            android.graphics.Paint r1 = r0.Is
            r3 = 90
            r1.setAlpha(r3)
            goto L_0x0068
        L_0x0048:
            if (r3 == 0) goto L_0x0068
            r1 = 3
            r1 = r3[r1]
            float r4 = r23.getRippleValue()
            float r4 = r10 - r4
            float r4 = r4 * r1
            r1 = r3[r11]
            r5 = 1132462080(0x43800000, float:256.0)
            float r1 = r1 / r5
            r6 = r3[r2]
            float r6 = r6 / r5
            r3 = r3[r12]
            float r3 = r3 / r5
            int r1 = com.bytedance.sdk.component.adexpress.EM.bTR.Is(r4, r1, r6, r3)
            android.graphics.Paint r3 = r0.Is
            r3.setColor(r1)
        L_0x0068:
            android.view.ViewParent r1 = r24.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.setClipChildren(r2)
            int r1 = r0.EM
            float r3 = (float) r1
            int r4 = r0.eV
            float r5 = (float) r4
            int r1 = java.lang.Math.min(r1, r4)
            int r1 = r1 * r12
            float r1 = (float) r1
            float r4 = r23.getRippleValue()
            float r4 = r4 * r1
            android.graphics.Paint r1 = r0.Is
            r7.drawCircle(r3, r5, r4, r1)
        L_0x0087:
            float r1 = r23.getShineValue()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x013b
            android.view.ViewParent r1 = r24.getParent()
            if (r1 == 0) goto L_0x009e
            android.view.ViewParent r1 = r24.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.setClipChildren(r2)
        L_0x009e:
            android.view.ViewParent r1 = r24.getParent()
            android.view.ViewParent r1 = r1.getParent()
            if (r1 == 0) goto L_0x00b5
            android.view.ViewParent r1 = r24.getParent()
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.setClipChildren(r2)
        L_0x00b5:
            android.graphics.Path r1 = r0.vDE
            r1.reset()
            r1 = 2097610711(0x7d06ffd7, float:1.1215309E37)
            java.lang.Object r1 = r8.getTag(r1)     // Catch:{ Exception -> 0x00c8 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x00c8 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x00c8 }
            goto L_0x00c9
        L_0x00c8:
            r1 = r11
        L_0x00c9:
            if (r1 < 0) goto L_0x013b
            int r2 = r0.EM
            int r2 = r2 * 4
            int r3 = r1 * 2
            int r3 = r3 + r2
            int r2 = r0.eV
            int r2 = r2 * r12
            int r2 = r2 + r3
            float r2 = (float) r2
            float r3 = r23.getShineValue()
            float r3 = r3 * r2
            int r2 = (int) r3
            int r3 = r0.eV
            int r3 = r3 * r12
            int r3 = r3 + r1
            int r2 = r2 - r3
            android.graphics.LinearGradient r3 = new android.graphics.LinearGradient
            float r4 = (float) r2
            int r5 = r0.eV
            int r6 = r1 + r5
            int r6 = r6 / r12
            int r6 = r6 + r2
            float r6 = (float) r6
            int r5 = r5 / r12
            float r5 = (float) r5
            java.lang.String r13 = "#20ffffff"
            int r13 = android.graphics.Color.parseColor(r13)
            java.lang.String r14 = "#60ffffff"
            int r14 = android.graphics.Color.parseColor(r14)
            java.lang.String r15 = "#65ffffff"
            int r15 = android.graphics.Color.parseColor(r15)
            int[] r18 = new int[]{r13, r14, r15}
            r19 = 0
            android.graphics.Shader$TileMode r20 = android.graphics.Shader.TileMode.MIRROR
            r15 = 0
            r13 = r3
            r14 = r4
            r16 = r6
            r17 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            android.graphics.Paint r5 = r0.Is
            r5.setShader(r3)
            android.graphics.Paint r3 = r0.Is
            int r5 = r0.EM
            int r5 = r5 * r12
            float r5 = (float) r5
            r3.setStrokeWidth(r5)
            android.graphics.Path r3 = r0.Eq
            if (r3 == 0) goto L_0x0129
            android.graphics.Region$Op r5 = android.graphics.Region.Op.INTERSECT
            r7.clipPath(r3, r5)
        L_0x0129:
            int r2 = r2 + r1
            int r1 = r0.eV
            int r2 = r2 + r1
            float r5 = (float) r2
            float r6 = (float) r1
            android.graphics.Paint r13 = r0.Is
            r3 = 0
            r1 = r22
            r2 = r4
            r4 = r5
            r5 = r6
            r6 = r13
            r1.drawLine(r2, r3, r4, r5, r6)
        L_0x013b:
            float r1 = r23.getMarqueeValue()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x01cb
            r1 = 2097610709(0x7d06ffd5, float:1.1215307E37)
            java.lang.Object r1 = r8.getTag(r1)     // Catch:{ Exception -> 0x0150 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x0150 }
            int r11 = r1.intValue()     // Catch:{ Exception -> 0x0150 }
        L_0x0150:
            if (r11 < 0) goto L_0x01cb
            android.graphics.Path r1 = r0.vDE
            r1.reset()
            android.graphics.Path r1 = r0.vDE
            r1.moveTo(r9, r9)
            android.graphics.Path r1 = r0.vDE
            int r2 = r0.EM
            int r2 = r2 * r12
            float r2 = (float) r2
            r1.lineTo(r2, r9)
            android.graphics.Path r1 = r0.vDE
            int r2 = r0.EM
            int r2 = r2 * r12
            float r2 = (float) r2
            int r3 = r0.eV
            int r3 = r3 * r12
            float r3 = (float) r3
            r1.lineTo(r2, r3)
            android.graphics.Path r1 = r0.vDE
            int r2 = r0.eV
            int r2 = r2 * r12
            float r2 = (float) r2
            r1.lineTo(r9, r2)
            android.graphics.Path r1 = r0.vDE
            r1.lineTo(r9, r9)
            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
            int r2 = r0.EM
            int r2 = r2 * r12
            float r2 = (float) r2
            int r3 = r0.eV
            int r3 = r3 * r12
            float r3 = (float) r3
            float r4 = r23.getMarqueeValue()
            r5 = -947912704(0xffffffffc7800000, float:-65536.0)
            float r4 = r4 * r5
            int r4 = (int) r4
            float r6 = r23.getMarqueeValue()
            float r10 = r10 - r6
            float r10 = r10 * r5
            int r5 = (int) r10
            int[] r18 = new int[]{r4, r5}
            r19 = 0
            android.graphics.Shader$TileMode r20 = android.graphics.Shader.TileMode.CLAMP
            r14 = 0
            r15 = 0
            r13 = r1
            r16 = r2
            r17 = r3
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            android.graphics.Paint r2 = r0.Is
            r2.setShader(r1)
            android.graphics.Paint r1 = r0.Is
            r2 = -65536(0xffffffffffff0000, float:NaN)
            r1.setColor(r2)
            android.graphics.Paint r1 = r0.Is
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r1.setStyle(r2)
            android.graphics.Paint r1 = r0.Is
            float r2 = (float) r11
            r1.setStrokeWidth(r2)
            android.graphics.Path r1 = r0.vDE
            android.graphics.Paint r2 = r0.Is
            r7.drawPath(r1, r2)
        L_0x01cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.animation.view.Eq.Is(android.graphics.Canvas, com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation, android.view.View):void");
    }

    public void Is(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = this.rJU;
        int i2 = (int) (((float) i) * f);
        layoutParams.width = i2;
        view.setTranslationX((float) ((i - i2) / 2));
        if (view instanceof PLq) {
            int i3 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i3 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i3).setTranslationX((float) ((-(this.rJU - layoutParams.width)) / 2));
                i3++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void Is(View view, int i, int i2) {
        String str;
        this.EM = i / 2;
        this.eV = i2 / 2;
        if (this.rJU == 0 && view.getLayoutParams().width > 0) {
            this.rJU = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.Eq.addRoundRect(new RectF(0.0f, 0.0f, (float) i, (float) i2), (float) (i2 / 2), (float) (i2 / 2), Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if (TtmlNode.RIGHT.equals(str)) {
            view.setPivotX((float) (this.EM * 2));
            view.setPivotY((float) this.eV);
        } else if ("left".equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY((float) this.eV);
        } else {
            view.setPivotX((float) this.EM);
            view.setPivotY((float) this.eV);
        }
    }
}
