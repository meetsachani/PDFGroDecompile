package com.bytedance.adsdk.ugeno.Is.Is;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.bytedance.adsdk.ugeno.Is.eV;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class Eq extends Is {
    private Paint Da;
    private float EM;
    private String Eq;
    private Matrix PLq;
    private PorterDuffXfermode VH;
    private Paint bTR;
    private float eV;
    private LinearGradient nO;
    private View rJU = this.vDE.PLq();

    public Eq(com.bytedance.adsdk.ugeno.vDE.Eq eq, JSONObject jSONObject) {
        super(eq, jSONObject);
        Paint paint = new Paint();
        this.bTR = paint;
        paint.setAntiAlias(true);
        this.rJU.setLayerType(2, (Paint) null);
        this.VH = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.Da = new Paint();
        this.PLq = new Matrix();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Eq(android.graphics.Canvas r18) {
        /*
            r17 = this;
            r1 = r17
            com.bytedance.adsdk.ugeno.vDE.Eq r0 = r1.vDE     // Catch:{ all -> 0x003f }
            float r0 = r0.vNj()     // Catch:{ all -> 0x003f }
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x01c9
            float r0 = r1.EM     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r3 = r1.vDE     // Catch:{ all -> 0x003f }
            float r3 = r3.vNj()     // Catch:{ all -> 0x003f }
            float r0 = r0 * r3
            int r0 = (int) r0     // Catch:{ all -> 0x003f }
            float r3 = r1.eV     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r4 = r1.vDE     // Catch:{ all -> 0x003f }
            float r4 = r4.vNj()     // Catch:{ all -> 0x003f }
            float r3 = r3 * r4
            int r3 = (int) r3     // Catch:{ all -> 0x003f }
            android.graphics.Paint r4 = r1.bTR     // Catch:{ all -> 0x003f }
            android.graphics.PorterDuffXfermode r5 = r1.VH     // Catch:{ all -> 0x003f }
            r4.setXfermode(r5)     // Catch:{ all -> 0x003f }
            java.lang.String r4 = r1.Eq     // Catch:{ all -> 0x003f }
            int r5 = r4.hashCode()     // Catch:{ all -> 0x003f }
            r6 = 2
            r7 = 3
            r8 = 1
            switch(r5) {
                case -1383228885: goto L_0x0056;
                case 115029: goto L_0x004c;
                case 3317767: goto L_0x0042;
                case 108511772: goto L_0x0035;
                default: goto L_0x0034;
            }     // Catch:{ all -> 0x003f }
        L_0x0034:
            goto L_0x0060
        L_0x0035:
            java.lang.String r5 = "right"
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0060
            r4 = 0
            goto L_0x0061
        L_0x003f:
            r0 = move-exception
            goto L_0x01de
        L_0x0042:
            java.lang.String r5 = "left"
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0060
            r4 = r8
            goto L_0x0061
        L_0x004c:
            java.lang.String r5 = "top"
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0060
            r4 = r7
            goto L_0x0061
        L_0x0056:
            java.lang.String r5 = "bottom"
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0060
            r4 = r6
            goto L_0x0061
        L_0x0060:
            r4 = -1
        L_0x0061:
            r5 = 1063675494(0x3f666666, float:0.9)
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 1132396544(0x437f0000, float:255.0)
            if (r4 == 0) goto L_0x0175
            if (r4 == r8) goto L_0x011c
            if (r4 == r6) goto L_0x00ca
            if (r4 == r7) goto L_0x0071
            goto L_0x00c9
        L_0x0071:
            float r14 = r1.EM     // Catch:{ all -> 0x003f }
            float r0 = r1.eV     // Catch:{ all -> 0x003f }
            float r3 = (float) r3     // Catch:{ all -> 0x003f }
            float r15 = r0 - r3
            android.graphics.Paint r0 = r1.bTR     // Catch:{ all -> 0x003f }
            r12 = 0
            r13 = 0
            r11 = r18
            r16 = r0
            r11.drawRect(r12, r13, r14, r15, r16)     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r0 = r1.PLq     // Catch:{ all -> 0x003f }
            float r4 = r1.eV     // Catch:{ all -> 0x003f }
            float r4 = r4 - r3
            r0.setTranslate(r2, r4)     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r0 = r1.nO     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r2 = r1.PLq     // Catch:{ all -> 0x003f }
            r0.setLocalMatrix(r2)     // Catch:{ all -> 0x003f }
            android.graphics.Paint r0 = r1.Da     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r2 = r1.nO     // Catch:{ all -> 0x003f }
            r0.setShader(r2)     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r0 = r1.vDE     // Catch:{ all -> 0x003f }
            float r0 = r0.vNj()     // Catch:{ all -> 0x003f }
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 > 0) goto L_0x00bb
            com.bytedance.adsdk.ugeno.vDE.Eq r0 = r1.vDE     // Catch:{ all -> 0x003f }
            float r0 = r0.vNj()     // Catch:{ all -> 0x003f }
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00bb
            android.graphics.Paint r0 = r1.Da     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            float r2 = r2 * r10
            float r10 = r10 - r2
            int r2 = (int) r10     // Catch:{ all -> 0x003f }
            r0.setAlpha(r2)     // Catch:{ all -> 0x003f }
        L_0x00bb:
            float r5 = r1.EM     // Catch:{ all -> 0x003f }
            float r6 = r1.eV     // Catch:{ all -> 0x003f }
            float r8 = r6 - r3
            android.graphics.Paint r9 = r1.Da     // Catch:{ all -> 0x003f }
            r7 = 0
            r4 = r18
            r4.drawRect(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003f }
        L_0x00c9:
            return
        L_0x00ca:
            float r0 = (float) r3     // Catch:{ all -> 0x003f }
            float r14 = r1.EM     // Catch:{ all -> 0x003f }
            float r15 = r1.eV     // Catch:{ all -> 0x003f }
            android.graphics.Paint r3 = r1.bTR     // Catch:{ all -> 0x003f }
            r12 = 0
            r11 = r18
            r13 = r0
            r16 = r3
            r11.drawRect(r12, r13, r14, r15, r16)     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r3 = r1.PLq     // Catch:{ all -> 0x003f }
            r3.setTranslate(r2, r0)     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r2 = r1.nO     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r3 = r1.PLq     // Catch:{ all -> 0x003f }
            r2.setLocalMatrix(r3)     // Catch:{ all -> 0x003f }
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r3 = r1.nO     // Catch:{ all -> 0x003f }
            r2.setShader(r3)     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x010f
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x010f
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r3 = r1.vDE     // Catch:{ all -> 0x003f }
            float r3 = r3.vNj()     // Catch:{ all -> 0x003f }
            float r3 = r3 * r10
            float r10 = r10 - r3
            int r3 = (int) r10     // Catch:{ all -> 0x003f }
            r2.setAlpha(r3)     // Catch:{ all -> 0x003f }
        L_0x010f:
            float r13 = r1.EM     // Catch:{ all -> 0x003f }
            android.graphics.Paint r15 = r1.Da     // Catch:{ all -> 0x003f }
            r11 = 0
            r12 = 0
            r10 = r18
            r14 = r0
            r10.drawRect(r11, r12, r13, r14, r15)     // Catch:{ all -> 0x003f }
            return
        L_0x011c:
            float r3 = r1.EM     // Catch:{ all -> 0x003f }
            float r0 = (float) r0     // Catch:{ all -> 0x003f }
            float r14 = r3 - r0
            float r15 = r1.eV     // Catch:{ all -> 0x003f }
            android.graphics.Paint r3 = r1.bTR     // Catch:{ all -> 0x003f }
            r12 = 0
            r13 = 0
            r11 = r18
            r16 = r3
            r11.drawRect(r12, r13, r14, r15, r16)     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r3 = r1.PLq     // Catch:{ all -> 0x003f }
            float r4 = r1.EM     // Catch:{ all -> 0x003f }
            float r4 = r4 - r0
            r3.setTranslate(r4, r2)     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r2 = r1.nO     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r3 = r1.PLq     // Catch:{ all -> 0x003f }
            r2.setLocalMatrix(r3)     // Catch:{ all -> 0x003f }
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r3 = r1.nO     // Catch:{ all -> 0x003f }
            r2.setShader(r3)     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x0166
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x0166
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r3 = r1.vDE     // Catch:{ all -> 0x003f }
            float r3 = r3.vNj()     // Catch:{ all -> 0x003f }
            float r3 = r3 * r10
            float r10 = r10 - r3
            int r3 = (int) r10     // Catch:{ all -> 0x003f }
            r2.setAlpha(r3)     // Catch:{ all -> 0x003f }
        L_0x0166:
            float r5 = r1.EM     // Catch:{ all -> 0x003f }
            float r6 = r1.eV     // Catch:{ all -> 0x003f }
            float r7 = r5 - r0
            android.graphics.Paint r9 = r1.Da     // Catch:{ all -> 0x003f }
            r8 = 0
            r4 = r18
            r4.drawRect(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003f }
            return
        L_0x0175:
            float r0 = (float) r0     // Catch:{ all -> 0x003f }
            float r14 = r1.EM     // Catch:{ all -> 0x003f }
            float r15 = r1.eV     // Catch:{ all -> 0x003f }
            android.graphics.Paint r2 = r1.bTR     // Catch:{ all -> 0x003f }
            r13 = 0
            r11 = r18
            r12 = r0
            r16 = r2
            r11.drawRect(r12, r13, r14, r15, r16)     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r2 = r1.PLq     // Catch:{ all -> 0x003f }
            float r3 = r1.eV     // Catch:{ all -> 0x003f }
            r2.setTranslate(r0, r3)     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r2 = r1.nO     // Catch:{ all -> 0x003f }
            android.graphics.Matrix r3 = r1.PLq     // Catch:{ all -> 0x003f }
            r2.setLocalMatrix(r3)     // Catch:{ all -> 0x003f }
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            android.graphics.LinearGradient r3 = r1.nO     // Catch:{ all -> 0x003f }
            r2.setShader(r3)     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x01bc
            com.bytedance.adsdk.ugeno.vDE.Eq r2 = r1.vDE     // Catch:{ all -> 0x003f }
            float r2 = r2.vNj()     // Catch:{ all -> 0x003f }
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x01bc
            android.graphics.Paint r2 = r1.Da     // Catch:{ all -> 0x003f }
            com.bytedance.adsdk.ugeno.vDE.Eq r3 = r1.vDE     // Catch:{ all -> 0x003f }
            float r3 = r3.vNj()     // Catch:{ all -> 0x003f }
            float r3 = r3 * r10
            float r10 = r10 - r3
            int r3 = (int) r10     // Catch:{ all -> 0x003f }
            r2.setAlpha(r3)     // Catch:{ all -> 0x003f }
        L_0x01bc:
            float r14 = r1.eV     // Catch:{ all -> 0x003f }
            android.graphics.Paint r15 = r1.Da     // Catch:{ all -> 0x003f }
            r11 = 0
            r12 = 0
            r10 = r18
            r13 = r0
            r10.drawRect(r11, r12, r13, r14, r15)     // Catch:{ all -> 0x003f }
            return
        L_0x01c9:
            android.graphics.Paint r0 = r1.bTR     // Catch:{ all -> 0x003f }
            android.graphics.PorterDuffXfermode r2 = r1.VH     // Catch:{ all -> 0x003f }
            r0.setXfermode(r2)     // Catch:{ all -> 0x003f }
            float r6 = r1.EM     // Catch:{ all -> 0x003f }
            float r7 = r1.eV     // Catch:{ all -> 0x003f }
            android.graphics.Paint r8 = r1.bTR     // Catch:{ all -> 0x003f }
            r4 = 0
            r5 = 0
            r3 = r18
            r3.drawRect(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x003f }
            return
        L_0x01de:
            java.lang.String r2 = "BaseEffectWrapper"
            java.lang.String r0 = r0.getMessage()
            android.util.Log.e(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Is.Is.Eq.Eq(android.graphics.Canvas):void");
    }

    public void Is(Canvas canvas) {
        Eq(canvas);
    }

    public void vDE() {
        this.Eq = this.Is.optString("direction", "left");
    }

    public void Is(int i, int i2) {
        this.EM = (float) i;
        this.eV = (float) i2;
        String str = this.Eq;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1383228885:
                if (str.equals("bottom")) {
                    c = 0;
                    break;
                }
                break;
            case 115029:
                if (str.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                    c = 1;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 2;
                    break;
                }
                break;
            case 108511772:
                if (str.equals(TtmlNode.RIGHT)) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.nO = new LinearGradient(0.0f, -this.eV, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 1:
                this.nO = new LinearGradient(0.0f, this.eV, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 2:
                this.nO = new LinearGradient(this.EM, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 3:
                this.nO = new LinearGradient(-this.EM, 0.0f, 0.0f, this.eV, 0, -1, Shader.TileMode.CLAMP);
                return;
            default:
                return;
        }
    }

    public void vDE(Canvas canvas) {
        Eq(canvas);
    }

    public List<PropertyValuesHolder> Eq() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", new float[]{0.0f, 1.0f}));
        arrayList.add(PropertyValuesHolder.ofFloat(eV.ALPHA.vDE(), new float[]{0.0f, 1.0f}));
        return arrayList;
    }
}
