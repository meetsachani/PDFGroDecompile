package oOOO0O0O.o000o00O;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;

/* renamed from: oOOO0O0O.o000o00O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C1591Wja3o2vx62 implements View.OnTouchListener {
    private static final int DEFAULT_ACTIVATION_DELAY = ViewConfiguration.getTapTimeout();
    private static final int DEFAULT_EDGE_TYPE = 1;
    private static final float DEFAULT_MAXIMUM_EDGE = Float.MAX_VALUE;
    private static final int DEFAULT_MAXIMUM_VELOCITY_DIPS = 1575;
    private static final int DEFAULT_MINIMUM_VELOCITY_DIPS = 315;
    private static final int DEFAULT_RAMP_DOWN_DURATION = 500;
    private static final int DEFAULT_RAMP_UP_DURATION = 500;
    private static final float DEFAULT_RELATIVE_EDGE = 0.2f;
    private static final float DEFAULT_RELATIVE_VELOCITY = 1.0f;
    private static final int HORIZONTAL = 0;
    private static final int VERTICAL = 1;
    private int mActivationDelay;
    private boolean mAlreadyDelayed;
    private final Interpolator mEdgeInterpolator = new AccelerateInterpolator();
    private int mEdgeType;
    private boolean mEnabled;
    private boolean mExclusive;
    private float[] mMaximumEdges = {DEFAULT_MAXIMUM_EDGE, DEFAULT_MAXIMUM_EDGE};
    private float[] mMaximumVelocity = {DEFAULT_MAXIMUM_EDGE, DEFAULT_MAXIMUM_EDGE};
    private float[] mMinimumVelocity = {0.0f, 0.0f};
    private float[] mRelativeEdges = {0.0f, 0.0f};
    private float[] mRelativeVelocity = {0.0f, 0.0f};
    private Runnable mRunnable;
    public final View o0000OO;
    public final C1585HISPj7KHQ7 o0000OO0;
    public boolean o0000OOO;
    public boolean o0000OOo;
    public boolean o0000Oo0;

    public C1591Wja3o2vx62(View view) {
        C1585HISPj7KHQ7 hISPj7KHQ7 = new C1585HISPj7KHQ7();
        this.o0000OO0 = hISPj7KHQ7;
        this.o0000OO = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.mMaximumVelocity;
        float f2 = ((float) ((int) ((1575.0f * f) + 0.5f))) / 1000.0f;
        fArr[0] = f2;
        fArr[1] = f2;
        float[] fArr2 = this.mMinimumVelocity;
        float f3 = ((float) ((int) ((f * 315.0f) + 0.5f))) / 1000.0f;
        fArr2[0] = f3;
        fArr2[1] = f3;
        this.mEdgeType = 1;
        float[] fArr3 = this.mMaximumEdges;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.mRelativeEdges;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.mRelativeVelocity;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.mActivationDelay = DEFAULT_ACTIVATION_DELAY;
        hISPj7KHQ7.OyIbF7L6XB();
        hISPj7KHQ7.SJowARcXwM();
    }

    public static float eyd3OXAZgV(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    public abstract void BsUTWEAMAI(int i);

    public final float DxDJysLV5r(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.mEdgeType;
        if (i == 0 || i == 1) {
            if (f < f2) {
                return f >= 0.0f ? 1.0f - (f / f2) : (!this.o0000Oo0 || i != 1) ? 0.0f : 1.0f;
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
    }

    public abstract boolean HISPj7KHQ7(int i);

    public final void R7N8DF4OVS(boolean z) {
        if (this.mEnabled && !z) {
            if (this.o0000OOO) {
                this.o0000Oo0 = false;
            } else {
                this.o0000OO0.cWbN6pumKk();
            }
        }
        this.mEnabled = z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float Wja3o2vx62(float r4, float r5, int r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.mRelativeEdges
            r0 = r0[r6]
            float[] r1 = r3.mMaximumEdges
            r1 = r1[r6]
            float r0 = r0 * r5
            r2 = 0
            float r0 = eyd3OXAZgV(r0, r2, r1)
            float r1 = r3.DxDJysLV5r(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.DxDJysLV5r(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 >= 0) goto L_0x0025
            android.view.animation.Interpolator r5 = r3.mEdgeInterpolator
            float r4 = -r4
            float r4 = r5.getInterpolation(r4)
            float r4 = -r4
            goto L_0x002f
        L_0x0025:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0038
            android.view.animation.Interpolator r5 = r3.mEdgeInterpolator
            float r4 = r5.getInterpolation(r4)
        L_0x002f:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = eyd3OXAZgV(r4, r5, r0)
            goto L_0x0039
        L_0x0038:
            r4 = r2
        L_0x0039:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L_0x003e
            return r2
        L_0x003e:
            float[] r0 = r3.mRelativeVelocity
            r0 = r0[r6]
            float[] r1 = r3.mMinimumVelocity
            r1 = r1[r6]
            float[] r2 = r3.mMaximumVelocity
            r6 = r2[r6]
            float r0 = r0 * r7
            if (r5 <= 0) goto L_0x0053
            float r4 = r4 * r0
            float r4 = eyd3OXAZgV(r4, r1, r6)
            return r4
        L_0x0053:
            float r4 = -r4
            float r4 = r4 * r0
            float r4 = eyd3OXAZgV(r4, r1, r6)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000o00O.C1591Wja3o2vx62.Wja3o2vx62(float, float, int, float):float");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0015, code lost:
        if (r0 != 3) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.mEnabled
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r10.getActionMasked()
            oOOO0O0O.o000o00O.HISPj7KHQ7 r2 = r8.o0000OO0
            r3 = 1
            if (r0 == 0) goto L_0x0024
            if (r0 == r3) goto L_0x0019
            r4 = 2
            if (r0 == r4) goto L_0x0028
            r9 = 3
            if (r0 == r9) goto L_0x0019
            goto L_0x008e
        L_0x0019:
            boolean r9 = r8.o0000OOO
            if (r9 == 0) goto L_0x0020
            r8.o0000Oo0 = r1
            goto L_0x008e
        L_0x0020:
            r2.cWbN6pumKk()
            goto L_0x008e
        L_0x0024:
            r8.o0000OOo = r3
            r8.mAlreadyDelayed = r1
        L_0x0028:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            android.view.View r5 = r8.o0000OO
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r8.Wja3o2vx62(r0, r4, r1, r6)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r9 = r8.Wja3o2vx62(r10, r9, r3, r4)
            r2.OooO00o(r0, r9)
            boolean r9 = r8.o0000Oo0
            if (r9 != 0) goto L_0x008e
            int r9 = r2.BsUTWEAMAI()
            r2.eyd3OXAZgV()
            if (r9 == 0) goto L_0x008e
            boolean r9 = r8.HISPj7KHQ7(r9)
            if (r9 != 0) goto L_0x0065
            goto L_0x008e
        L_0x0065:
            java.lang.Runnable r9 = r8.mRunnable
            if (r9 != 0) goto L_0x0072
            oOOO0O0O.OooOO0.OooO0Oo r9 = new oOOO0O0O.OooOO0.OooO0Oo
            r10 = 11
            r9.<init>((java.lang.Object) r8, (int) r10)
            r8.mRunnable = r9
        L_0x0072:
            r8.o0000Oo0 = r3
            r8.o0000OOO = r3
            boolean r9 = r8.mAlreadyDelayed
            if (r9 != 0) goto L_0x0087
            int r9 = r8.mActivationDelay
            if (r9 <= 0) goto L_0x0087
            java.lang.Runnable r10 = r8.mRunnable
            long r6 = (long) r9
            int r9 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r5.postOnAnimationDelayed(r10, r6)
            goto L_0x008c
        L_0x0087:
            java.lang.Runnable r9 = r8.mRunnable
            r9.run()
        L_0x008c:
            r8.mAlreadyDelayed = r3
        L_0x008e:
            boolean r9 = r8.mExclusive
            if (r9 == 0) goto L_0x0097
            boolean r9 = r8.o0000Oo0
            if (r9 == 0) goto L_0x0097
            r1 = r3
        L_0x0097:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000o00O.C1591Wja3o2vx62.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
