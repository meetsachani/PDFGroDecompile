package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import com.bytedance.adsdk.ugeno.core.vDE.Is;
import java.util.Map;

public class eV extends Eq {
    private String Bm = "up";
    private float PLq;
    private float eAq;
    private Is sWS;
    private int vZ = 0;

    public eV(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.eV;
        if (map != null) {
            this.Bm = TextUtils.isEmpty(map.get("direction")) ? "all" : this.eV.get("direction");
            this.vZ = Eq.Is(this.eV.get("distance"), 0);
        }
        com.bytedance.adsdk.ugeno.vDE.Eq eq = this.vDE;
        if (eq != null && eq.Dr() && this.sWS == null) {
            this.sWS = new Is();
        }
        return Is(this.vDE, objArr[0]);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Is(com.bytedance.adsdk.ugeno.vDE.Eq r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            com.bytedance.adsdk.ugeno.core.vDE.Is r0 = r10.sWS
            r1 = 0
            java.lang.String r2 = "GesThrough_UGSlideEvent"
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.Is((android.view.MotionEvent) r12)
            if (r0 == 0) goto L_0x0013
            java.lang.String r11 = "mockEvent，skip"
            android.util.Log.d(r2, r11)
            return r1
        L_0x0013:
            com.bytedance.adsdk.ugeno.core.vDE.Is r0 = r10.sWS
            r0.Is(r11, r12)
        L_0x0018:
            int r0 = r12.getAction()
            r3 = 1
            if (r0 == 0) goto L_0x00e3
            r4 = 3
            if (r0 == r3) goto L_0x0026
            if (r0 == r4) goto L_0x0026
            goto L_0x00ef
        L_0x0026:
            float r0 = r12.getX()
            float r12 = r12.getY()
            int r5 = r10.vZ
            if (r5 != 0) goto L_0x0042
            com.bytedance.adsdk.ugeno.EM.PLq r5 = r10.Is
            if (r5 == 0) goto L_0x0042
            java.lang.String r12 = r10.rJU
            com.bytedance.adsdk.ugeno.EM.rJU r0 = r10.Eq
            java.util.List r0 = r0.vDE()
            r5.Is(r11, r12, r0)
            return r3
        L_0x0042:
            android.content.Context r5 = r10.nO
            float r6 = r10.PLq
            float r0 = r0 - r6
            int r0 = com.bytedance.adsdk.ugeno.bTR.Da.vDE(r5, r0)
            android.content.Context r5 = r10.nO
            float r6 = r10.eAq
            float r12 = r12 - r6
            int r12 = com.bytedance.adsdk.ugeno.bTR.Da.vDE(r5, r12)
            java.lang.String r5 = r10.Bm
            int r6 = r5.hashCode()
            r7 = 2
            switch(r6) {
                case 3739: goto L_0x0087;
                case 96673: goto L_0x007d;
                case 3089570: goto L_0x0073;
                case 3317767: goto L_0x0069;
                case 108511772: goto L_0x005f;
                default: goto L_0x005e;
            }
        L_0x005e:
            goto L_0x0091
        L_0x005f:
            java.lang.String r6 = "right"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0091
            r5 = r4
            goto L_0x0092
        L_0x0069:
            java.lang.String r6 = "left"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0091
            r5 = r7
            goto L_0x0092
        L_0x0073:
            java.lang.String r6 = "down"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0091
            r5 = r3
            goto L_0x0092
        L_0x007d:
            java.lang.String r6 = "all"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0091
            r5 = 4
            goto L_0x0092
        L_0x0087:
            java.lang.String r6 = "up"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x0091
            r5 = r1
            goto L_0x0092
        L_0x0091:
            r5 = -1
        L_0x0092:
            if (r5 == 0) goto L_0x00b5
            if (r5 == r3) goto L_0x00b3
            if (r5 == r7) goto L_0x00b1
            if (r5 == r4) goto L_0x00b6
            double r4 = (double) r0
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = java.lang.Math.pow(r4, r6)
            double r8 = (double) r12
            double r6 = java.lang.Math.pow(r8, r6)
            double r6 = r6 + r4
            double r4 = java.lang.Math.sqrt(r6)
            double r4 = java.lang.Math.abs(r4)
            int r0 = (int) r4
            goto L_0x00b6
        L_0x00b1:
            int r0 = -r0
            goto L_0x00b6
        L_0x00b3:
            r0 = r12
            goto L_0x00b6
        L_0x00b5:
            int r0 = -r12
        L_0x00b6:
            int r12 = r10.vZ
            if (r0 < r12) goto L_0x00d4
            java.lang.String r12 = "Slide event, direct handling"
            android.util.Log.d(r2, r12)
            com.bytedance.adsdk.ugeno.EM.PLq r12 = r10.Is
            if (r12 == 0) goto L_0x00ef
            r0 = 0
            r10.PLq = r0
            r10.eAq = r0
            java.lang.String r0 = r10.rJU
            com.bytedance.adsdk.ugeno.EM.rJU r1 = r10.Eq
            java.util.List r1 = r1.vDE()
            r12.Is(r11, r0, r1)
            return r3
        L_0x00d4:
            com.bytedance.adsdk.ugeno.core.vDE.Is r12 = r10.sWS
            if (r12 == 0) goto L_0x00e2
            java.lang.String r12 = "Non-slide event, need gesture through"
            android.util.Log.d(r2, r12)
            com.bytedance.adsdk.ugeno.core.vDE.Is r12 = r10.sWS
            r12.Is((com.bytedance.adsdk.ugeno.vDE.Eq) r11)
        L_0x00e2:
            return r1
        L_0x00e3:
            float r11 = r12.getX()
            r10.PLq = r11
            float r11 = r12.getY()
            r10.eAq = r11
        L_0x00ef:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.EM.EM.eV.Is(com.bytedance.adsdk.ugeno.vDE.Eq, android.view.MotionEvent):boolean");
    }
}
