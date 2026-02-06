package oOOO0O0O.o000Oooo;

import android.content.Context;
import android.view.VelocityTracker;
import com.facebook.OyIbF7L6XB;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.OooO0oO  reason: case insensitive filesystem */
public final class C1517OooO0oO {
    private final Context mContext;
    private final int[] mFlingVelocityThresholds = {Integer.MAX_VALUE, 0};
    private float mLastFlingVelocity;
    private int mLastProcessedAxis = -1;
    private int mLastProcessedDeviceId = -1;
    private int mLastProcessedSource = -1;
    private final C1518OooO0oo mTarget;
    private final C1516OooO0o0 mVelocityProvider;
    private final C1515OooO0o mVelocityThresholdCalculator;
    private VelocityTracker mVelocityTracker;

    public C1517OooO0oO(Context context, eyd3OXAZgV eyd3oxazgv) {
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(23);
        OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(24);
        this.mContext = context;
        this.mTarget = eyd3oxazgv;
        this.mVelocityThresholdCalculator = oyIbF7L6XB;
        this.mVelocityProvider = oyIbF7L6XB2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006f, code lost:
        if (r11 >= 0) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(android.view.MotionEvent r17, int r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            int r2 = r17.getSource()
            int r3 = r17.getDeviceId()
            int r4 = r0.mLastProcessedSource
            r8 = 34
            if (r4 != r2) goto L_0x001e
            int r4 = r0.mLastProcessedDeviceId
            if (r4 != r3) goto L_0x001e
            int r4 = r0.mLastProcessedAxis
            if (r4 == r1) goto L_0x001b
            goto L_0x001e
        L_0x001b:
            r12 = 0
            goto L_0x00d0
        L_0x001e:
            oOOO0O0O.o000Oooo.OooO0o r4 = r0.mVelocityThresholdCalculator
            android.content.Context r9 = r0.mContext
            int[] r10 = r0.mFlingVelocityThresholds
            com.facebook.OyIbF7L6XB r4 = (com.facebook.OyIbF7L6XB) r4
            r4.getClass()
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r9)
            int r11 = r17.getDeviceId()
            int r12 = r17.getSource()
            int r13 = android.os.Build.VERSION.SDK_INT
            java.lang.String r14 = "android"
            java.lang.String r15 = "dimen"
            r7 = 26
            r6 = -1
            r5 = 4194304(0x400000, float:5.877472E-39)
            if (r13 < r8) goto L_0x0048
            int r11 = oOOO0O0O.Oooo000.HISPj7KHQ7.R7N8DF4OVS(r4, r11, r1, r12)
        L_0x0046:
            r12 = 0
            goto L_0x007b
        L_0x0048:
            android.view.InputDevice r11 = android.view.InputDevice.getDevice(r11)
            if (r11 == 0) goto L_0x0077
            android.view.InputDevice$MotionRange r11 = r11.getMotionRange(r1, r12)
            if (r11 == 0) goto L_0x0077
            android.content.res.Resources r11 = r9.getResources()
            if (r12 != r5) goto L_0x0063
            if (r1 != r7) goto L_0x0063
            java.lang.String r12 = "config_viewMinRotaryEncoderFlingVelocity"
            int r12 = r11.getIdentifier(r12, r15, r14)
            goto L_0x0064
        L_0x0063:
            r12 = r6
        L_0x0064:
            java.util.Objects.requireNonNull(r4)
            if (r12 == r6) goto L_0x0072
            if (r12 == 0) goto L_0x0077
            int r11 = r11.getDimensionPixelSize(r12)
            if (r11 >= 0) goto L_0x0046
            goto L_0x0077
        L_0x0072:
            int r11 = r4.getScaledMinimumFlingVelocity()
            goto L_0x0046
        L_0x0077:
            r11 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x0046
        L_0x007b:
            r10[r12] = r11
            int r11 = r17.getDeviceId()
            int r12 = r17.getSource()
            if (r13 < r8) goto L_0x008d
            int r4 = oOOO0O0O.Oooo000.HISPj7KHQ7.BsUTWEAMAI(r4, r11, r1, r12)
        L_0x008b:
            r5 = 1
            goto L_0x00c7
        L_0x008d:
            android.view.InputDevice r11 = android.view.InputDevice.getDevice(r11)
            if (r11 == 0) goto L_0x009b
            android.view.InputDevice$MotionRange r11 = r11.getMotionRange(r1, r12)
            if (r11 == 0) goto L_0x009b
            r11 = 1
            goto L_0x009c
        L_0x009b:
            r11 = 0
        L_0x009c:
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 != 0) goto L_0x00a2
        L_0x00a0:
            r4 = r13
            goto L_0x008b
        L_0x00a2:
            android.content.res.Resources r9 = r9.getResources()
            if (r12 != r5) goto L_0x00b1
            if (r1 != r7) goto L_0x00b1
            java.lang.String r5 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r5 = r9.getIdentifier(r5, r15, r14)
            goto L_0x00b2
        L_0x00b1:
            r5 = r6
        L_0x00b2:
            java.util.Objects.requireNonNull(r4)
            if (r5 == r6) goto L_0x00c2
            if (r5 == 0) goto L_0x00a0
            int r4 = r9.getDimensionPixelSize(r5)
            if (r4 >= 0) goto L_0x00c0
            goto L_0x00a0
        L_0x00c0:
            r13 = r4
            goto L_0x00a0
        L_0x00c2:
            int r4 = r4.getScaledMaximumFlingVelocity()
            goto L_0x008b
        L_0x00c7:
            r10[r5] = r4
            r0.mLastProcessedSource = r2
            r0.mLastProcessedDeviceId = r3
            r0.mLastProcessedAxis = r1
            r12 = 1
        L_0x00d0:
            int[] r2 = r0.mFlingVelocityThresholds
            r3 = 0
            r2 = r2[r3]
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L_0x00e5
            android.view.VelocityTracker r1 = r0.mVelocityTracker
            if (r1 == 0) goto L_0x00e4
            r1.recycle()
            r1 = 0
            r0.mVelocityTracker = r1
        L_0x00e4:
            return
        L_0x00e5:
            android.view.VelocityTracker r2 = r0.mVelocityTracker
            if (r2 != 0) goto L_0x00ef
            android.view.VelocityTracker r2 = android.view.VelocityTracker.obtain()
            r0.mVelocityTracker = r2
        L_0x00ef:
            oOOO0O0O.o000Oooo.OooO0o0 r2 = r0.mVelocityProvider
            android.view.VelocityTracker r3 = r0.mVelocityTracker
            com.facebook.OyIbF7L6XB r2 = (com.facebook.OyIbF7L6XB) r2
            r2.getClass()
            r2 = r17
            oOOO0O0O.o000Oooo.Oooo0.HISPj7KHQ7(r3, r2)
            r2 = 1000(0x3e8, float:1.401E-42)
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r3.computeCurrentVelocity(r2, r4)
            oOOO0O0O.o000Oooo.Oooo0O0 r2 = oOOO0O0O.o000Oooo.Oooo0.Wja3o2vx62(r3)
            if (r2 == 0) goto L_0x010e
            r2.Wja3o2vx62()
        L_0x010e:
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r2 < r8) goto L_0x0118
            float r1 = oOOO0O0O.Oooo000.HISPj7KHQ7.Wja3o2vx62(r3, r1)
            goto L_0x0133
        L_0x0118:
            if (r1 != 0) goto L_0x011f
            float r1 = r3.getXVelocity()
            goto L_0x0133
        L_0x011f:
            r2 = 1
            if (r1 != r2) goto L_0x0127
            float r1 = r3.getYVelocity()
            goto L_0x0133
        L_0x0127:
            oOOO0O0O.o000Oooo.Oooo0O0 r2 = oOOO0O0O.o000Oooo.Oooo0.Wja3o2vx62(r3)
            if (r2 == 0) goto L_0x0132
            float r1 = r2.eyd3OXAZgV(r1)
            goto L_0x0133
        L_0x0132:
            r1 = r4
        L_0x0133:
            oOOO0O0O.o000Oooo.OooO0oo r2 = r0.mTarget
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r2 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r2
            java.lang.Object r2 = r2.o0000OO
            androidx.core.widget.NestedScrollView r2 = (androidx.core.widget.NestedScrollView) r2
            float r2 = r2.getVerticalScrollFactorCompat()
            float r2 = -r2
            float r1 = r1 * r2
            float r2 = java.lang.Math.signum(r1)
            if (r12 != 0) goto L_0x0155
            float r3 = r0.mLastFlingVelocity
            float r3 = java.lang.Math.signum(r3)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0164
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0164
        L_0x0155:
            oOOO0O0O.o000Oooo.OooO0oo r2 = r0.mTarget
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r2 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r2
            java.lang.Object r2 = r2.o0000OO
            androidx.core.widget.NestedScrollView r2 = (androidx.core.widget.NestedScrollView) r2
            android.widget.OverScroller r2 = r2.mScroller
            r2.abortAnimation()
        L_0x0164:
            float r2 = java.lang.Math.abs(r1)
            int[] r3 = r0.mFlingVelocityThresholds
            r5 = 0
            r5 = r3[r5]
            float r5 = (float) r5
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L_0x0173
            return
        L_0x0173:
            r2 = 1
            r2 = r3[r2]
            int r3 = -r2
            float r3 = (float) r3
            float r2 = (float) r2
            float r1 = java.lang.Math.min(r1, r2)
            float r1 = java.lang.Math.max(r3, r1)
            oOOO0O0O.o000Oooo.OooO0oo r2 = r0.mTarget
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r2 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r2
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x018d
            r2.getClass()
            goto L_0x01a1
        L_0x018d:
            java.lang.Object r3 = r2.o0000OO
            androidx.core.widget.NestedScrollView r3 = (androidx.core.widget.NestedScrollView) r3
            android.widget.OverScroller r3 = r3.mScroller
            r3.abortAnimation()
            java.lang.Object r2 = r2.o0000OO
            androidx.core.widget.NestedScrollView r2 = (androidx.core.widget.NestedScrollView) r2
            int r3 = (int) r1
            r2.OooO0OO(r3)
            r4 = r1
        L_0x01a1:
            r0.mLastFlingVelocity = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000Oooo.C1517OooO0oO.HISPj7KHQ7(android.view.MotionEvent, int):void");
    }
}
