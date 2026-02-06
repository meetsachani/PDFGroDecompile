package com.bytedance.sdk.openadsdk.core.vDE;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.uQ;

public abstract class Eq implements View.OnClickListener, View.OnTouchListener {
    private static float EM = 0.0f;
    private static float Eq = 0.0f;
    private static float Is = 0.0f;
    private static long eV = 0;
    private static float vDE = 0.0f;
    protected static int vW = uQ.vDE();
    protected long DaZ = -1;
    protected float HO = -1.0f;
    public SparseArray<Is> JB = new SparseArray<>();
    protected long SSI = -1;
    protected View Tf;
    protected float Xfp = -1.0f;
    protected int aW = -1;
    private int bTR = 0;
    protected boolean by = true;
    protected float feP = -1.0f;
    protected int hi = -1;
    protected float iEF = -1.0f;
    private int rJU = 0;
    protected int zN = -1024;

    public static class Is {
        public long EM;
        public double Eq;
        public int Is;
        public double vDE;

        public Is(int i, double d, double d2, long j) {
            this.Is = i;
            this.vDE = d;
            this.Eq = d2;
            this.EM = j;
        }
    }

    static {
        if (uQ.Is() != null) {
        }
    }

    private boolean Is(View view, Point point) {
        int i;
        int i2;
        int i3;
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i5 = 0;
            while (i5 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i5);
                if (vDE.Eq(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    if (!view.isShown() || (i = point.x) < (i2 = iArr[0]) || i > childAt.getWidth() + i2 || (i3 = point.y) < (i4 = iArr[1]) || i3 > childAt.getHeight() + i4) {
                        return false;
                    }
                    return true;
                } else if (Is(childAt, point)) {
                    return true;
                } else {
                    i5++;
                }
            }
        }
        return false;
    }

    public abstract void Is(View view, float f, float f2, float f3, float f4, SparseArray<Is> sparseArray, boolean z);

    public boolean bTR() {
        return this.by;
    }

    public void onClick(View view) {
        if (VH.Is()) {
            Is(view, this.feP, this.HO, this.iEF, this.Xfp, this.JB, this.by);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006f, code lost:
        if (EM <= ((float) r3)) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            r13 = this;
            int r0 = r15.getDeviceId()
            r13.zN = r0
            r0 = 0
            int r1 = r15.getToolType(r0)
            r13.hi = r1
            int r1 = r15.getSource()
            r13.aW = r1
            int r1 = r15.getActionMasked()
            r2 = 1
            if (r1 == 0) goto L_0x00fc
            r3 = 3
            if (r1 == r2) goto L_0x00a6
            r14 = 2
            if (r1 == r14) goto L_0x0028
            if (r1 == r3) goto L_0x0026
            r3 = -1
        L_0x0023:
            r6 = r3
            goto L_0x013c
        L_0x0026:
            r3 = 4
            goto L_0x0023
        L_0x0028:
            float r1 = Eq
            float r3 = r15.getX()
            float r4 = Is
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 + r1
            Eq = r3
            float r1 = EM
            float r3 = r15.getY()
            float r4 = vDE
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 + r1
            EM = r3
            float r1 = r15.getX()
            Is = r1
            float r1 = r15.getY()
            vDE = r1
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = eV
            long r3 = r3 - r5
            r5 = 200(0xc8, double:9.9E-322)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x0072
            float r1 = Eq
            int r3 = vW
            float r4 = (float) r3
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 > 0) goto L_0x0073
            float r1 = EM
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r2 = r14
        L_0x0073:
            float r14 = r15.getRawX()
            r13.iEF = r14
            float r14 = r15.getRawY()
            r13.Xfp = r14
            float r14 = r13.iEF
            int r1 = r13.rJU
            float r1 = (float) r1
            float r14 = r14 - r1
            float r14 = java.lang.Math.abs(r14)
            int r1 = vW
            float r1 = (float) r1
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 >= 0) goto L_0x00a1
            float r14 = r13.Xfp
            int r1 = r13.bTR
            float r1 = (float) r1
            float r14 = r14 - r1
            float r14 = java.lang.Math.abs(r14)
            int r1 = vW
            float r1 = (float) r1
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 < 0) goto L_0x00a3
        L_0x00a1:
            r13.by = r0
        L_0x00a3:
            r6 = r2
            goto L_0x013c
        L_0x00a6:
            float r1 = r15.getRawX()
            r13.iEF = r1
            float r1 = r15.getRawY()
            r13.Xfp = r1
            long r4 = java.lang.System.currentTimeMillis()
            r13.SSI = r4
            float r1 = r13.iEF
            int r4 = r13.rJU
            float r4 = (float) r4
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            int r4 = vW
            float r4 = (float) r4
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x00da
            float r1 = r13.Xfp
            int r4 = r13.bTR
            float r4 = (float) r4
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            int r4 = vW
            float r4 = (float) r4
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 < 0) goto L_0x00dc
        L_0x00da:
            r13.by = r0
        L_0x00dc:
            android.graphics.Point r1 = new android.graphics.Point
            float r4 = r13.iEF
            int r4 = (int) r4
            float r5 = r13.Xfp
            int r5 = (int) r5
            r1.<init>(r4, r5)
            if (r14 == 0) goto L_0x0023
            boolean r4 = com.bytedance.sdk.openadsdk.core.vDE.vDE.Eq((android.view.View) r14)
            if (r4 != 0) goto L_0x0023
            android.view.ViewParent r14 = r14.getParent()
            android.view.View r14 = (android.view.View) r14
            boolean r14 = r13.Is(r14, r1)
            if (r14 == 0) goto L_0x0023
            return r2
        L_0x00fc:
            float r1 = r15.getRawX()
            int r1 = (int) r1
            r13.rJU = r1
            float r1 = r15.getRawY()
            int r1 = (int) r1
            r13.bTR = r1
            float r1 = r15.getRawX()
            r13.feP = r1
            float r1 = r15.getRawY()
            r13.HO = r1
            long r3 = java.lang.System.currentTimeMillis()
            r13.DaZ = r3
            int r1 = r15.getToolType(r0)
            r13.hi = r1
            int r1 = r15.getDeviceId()
            r13.zN = r1
            int r1 = r15.getSource()
            r13.aW = r1
            long r3 = java.lang.System.currentTimeMillis()
            eV = r3
            r13.by = r2
            r13.Tf = r14
            com.bytedance.sdk.openadsdk.core.VH.Eq.Is((android.view.MotionEvent) r15)
            r6 = r0
        L_0x013c:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r14 = r13.JB
            int r1 = r15.getActionMasked()
            com.bytedance.sdk.openadsdk.core.vDE.Eq$Is r2 = new com.bytedance.sdk.openadsdk.core.vDE.Eq$Is
            float r3 = r15.getSize()
            double r7 = (double) r3
            float r15 = r15.getPressure()
            double r9 = (double) r15
            long r11 = java.lang.System.currentTimeMillis()
            r5 = r2
            r5.<init>(r6, r7, r9, r11)
            r14.put(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.Eq.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
