package com.bytedance.sdk.openadsdk.core.vDE;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;

public class rJU {
    private static float Bm = 0.0f;
    private static float YWK = 0.0f;
    public static int nO = uQ.vDE();
    private static float sWS = 0.0f;
    private static long uQ = 0;
    private static float vZ = 0.0f;
    public int Da = -1024;
    private int Dv = 0;
    public float EM = -1.0f;
    public float Eq = -1.0f;
    private int ID = 0;
    public float Is = -1.0f;
    public boolean PLq = true;
    public int VH = -1;
    public int bTR = -1;
    public SparseArray<Eq.Is> eAq = new SparseArray<>();
    public long eV = -1;
    public long rJU = -1;
    public float vDE = -1.0f;

    static {
        if (uQ.Is() != null) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006f, code lost:
        if (YWK <= ((float) r3)) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.view.MotionEvent r14) {
        /*
            r13 = this;
            int r0 = r14.getDeviceId()
            r13.Da = r0
            r0 = 0
            int r1 = r14.getToolType(r0)
            r13.bTR = r1
            int r1 = r14.getSource()
            r13.VH = r1
            int r1 = r14.getActionMasked()
            r2 = 1
            if (r1 == 0) goto L_0x00dd
            r3 = 3
            if (r1 == r2) goto L_0x00a5
            r4 = 2
            if (r1 == r4) goto L_0x0028
            if (r1 == r3) goto L_0x0026
            r0 = -1
        L_0x0023:
            r6 = r0
            goto L_0x0119
        L_0x0026:
            r0 = 4
            goto L_0x0023
        L_0x0028:
            float r1 = sWS
            float r3 = r14.getX()
            float r5 = vZ
            float r3 = r3 - r5
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 + r1
            sWS = r3
            float r1 = YWK
            float r3 = r14.getY()
            float r5 = Bm
            float r3 = r3 - r5
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 + r1
            YWK = r3
            float r1 = r14.getX()
            vZ = r1
            float r1 = r14.getY()
            Bm = r1
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = uQ
            long r5 = r5 - r7
            r7 = 200(0xc8, double:9.9E-322)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x0072
            float r1 = sWS
            int r3 = nO
            float r5 = (float) r3
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 > 0) goto L_0x0073
            float r1 = YWK
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r2 = r4
        L_0x0073:
            float r1 = r14.getRawX()
            r13.Eq = r1
            float r1 = r14.getRawY()
            r13.EM = r1
            float r1 = r13.Eq
            int r3 = r13.ID
            float r3 = (float) r3
            float r1 = r1 - r3
            float r1 = java.lang.Math.abs(r1)
            int r3 = nO
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x00a1
            float r1 = r13.EM
            int r3 = r13.Dv
            float r3 = (float) r3
            float r1 = r1 - r3
            float r1 = java.lang.Math.abs(r1)
            int r3 = nO
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L_0x00a3
        L_0x00a1:
            r13.PLq = r0
        L_0x00a3:
            r6 = r2
            goto L_0x0119
        L_0x00a5:
            float r1 = r14.getRawX()
            r13.Eq = r1
            float r1 = r14.getRawY()
            r13.EM = r1
            long r1 = java.lang.System.currentTimeMillis()
            r13.rJU = r1
            float r1 = r13.Eq
            int r2 = r13.ID
            float r2 = (float) r2
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            int r2 = nO
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x00d9
            float r1 = r13.EM
            int r2 = r13.Dv
            float r2 = (float) r2
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            int r2 = nO
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x00db
        L_0x00d9:
            r13.PLq = r0
        L_0x00db:
            r6 = r3
            goto L_0x0119
        L_0x00dd:
            float r1 = r14.getRawX()
            int r1 = (int) r1
            r13.ID = r1
            float r1 = r14.getRawY()
            int r1 = (int) r1
            r13.Dv = r1
            float r1 = r14.getRawX()
            r13.Is = r1
            float r1 = r14.getRawY()
            r13.vDE = r1
            long r3 = java.lang.System.currentTimeMillis()
            r13.eV = r3
            int r1 = r14.getToolType(r0)
            r13.bTR = r1
            int r1 = r14.getDeviceId()
            r13.Da = r1
            int r1 = r14.getSource()
            r13.VH = r1
            long r3 = java.lang.System.currentTimeMillis()
            uQ = r3
            r13.PLq = r2
            goto L_0x0023
        L_0x0119:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r0 = r13.eAq
            int r1 = r14.getActionMasked()
            com.bytedance.sdk.openadsdk.core.vDE.Eq$Is r2 = new com.bytedance.sdk.openadsdk.core.vDE.Eq$Is
            float r3 = r14.getSize()
            double r7 = (double) r3
            float r14 = r14.getPressure()
            double r9 = (double) r14
            long r11 = java.lang.System.currentTimeMillis()
            r5 = r2
            r5.<init>(r6, r7, r9, r11)
            r0.put(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.rJU.Is(android.view.MotionEvent):void");
    }
}
