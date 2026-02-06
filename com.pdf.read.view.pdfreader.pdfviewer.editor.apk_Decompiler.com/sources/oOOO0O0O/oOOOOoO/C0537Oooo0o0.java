package oOOO0O0O.OooOooo;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import oOOO0O0O.OooOooO.OooOO0;

/* renamed from: oOOO0O0O.OooOooo.Oooo0o0  reason: case insensitive filesystem */
public abstract class C0537Oooo0o0 implements View.OnAttachStateChangeListener, View.OnTouchListener {
    private int mActivePointerId;
    private Runnable mDisallowIntercept;
    private boolean mForwarding;
    private final int mLongPressTimeout;
    private final float mScaledTouchSlop;
    private final int mTapTimeout;
    private final int[] mTmpLocation = new int[2];
    private Runnable mTriggerLongPress;
    public final View o0000OO0;

    public C0537Oooo0o0(View view) {
        this.o0000OO0 = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.mScaledTouchSlop = (float) ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.mTapTimeout = tapTimeout;
        this.mLongPressTimeout = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void BsUTWEAMAI() {
        HISPj7KHQ7();
        View view = this.o0000OO0;
        if (view.isEnabled() && !view.isLongClickable()) {
            eyd3OXAZgV();
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.mForwarding = true;
        }
    }

    public boolean DxDJysLV5r() {
        OooOO0 Wja3o2vx62 = Wja3o2vx62();
        if (Wja3o2vx62 == null || !Wja3o2vx62.HISPj7KHQ7()) {
            return true;
        }
        Wja3o2vx62.dismiss();
        return true;
    }

    public final void HISPj7KHQ7() {
        Runnable runnable = this.mTriggerLongPress;
        View view = this.o0000OO0;
        if (runnable != null) {
            view.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.mDisallowIntercept;
        if (runnable2 != null) {
            view.removeCallbacks(runnable2);
        }
    }

    public abstract OooOO0 Wja3o2vx62();

    public abstract void eyd3OXAZgV();

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005b, code lost:
        if (r14 != false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007d, code lost:
        if (r4 != 3) goto L_0x00fc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            r12 = this;
            boolean r13 = r12.mForwarding
            r0 = 3
            android.view.View r1 = r12.o0000OO0
            r2 = 1
            r3 = 0
            if (r13 == 0) goto L_0x006a
            oOOO0O0O.OooOooO.OooOO0 r4 = r12.Wja3o2vx62()
            if (r4 == 0) goto L_0x005e
            boolean r5 = r4.HISPj7KHQ7()
            if (r5 != 0) goto L_0x0016
            goto L_0x005e
        L_0x0016:
            oOOO0O0O.OooOooo.Oooo0O0 r4 = r4.BsUTWEAMAI()
            if (r4 == 0) goto L_0x005e
            boolean r5 = r4.isShown()
            if (r5 != 0) goto L_0x0023
            goto L_0x005e
        L_0x0023:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r14)
            int[] r6 = r12.mTmpLocation
            r1.getLocationOnScreen(r6)
            r1 = r6[r3]
            float r1 = (float) r1
            r6 = r6[r2]
            float r6 = (float) r6
            r5.offsetLocation(r1, r6)
            int[] r1 = r12.mTmpLocation
            r4.getLocationOnScreen(r1)
            r6 = r1[r3]
            int r6 = -r6
            float r6 = (float) r6
            r1 = r1[r2]
            int r1 = -r1
            float r1 = (float) r1
            r5.offsetLocation(r6, r1)
            int r1 = r12.mActivePointerId
            boolean r1 = r4.Wja3o2vx62(r5, r1)
            r5.recycle()
            int r14 = r14.getActionMasked()
            if (r14 == r2) goto L_0x0058
            if (r14 == r0) goto L_0x0058
            r14 = r2
            goto L_0x0059
        L_0x0058:
            r14 = r3
        L_0x0059:
            if (r1 == 0) goto L_0x005e
            if (r14 == 0) goto L_0x005e
            goto L_0x0064
        L_0x005e:
            boolean r14 = r12.DxDJysLV5r()
            if (r14 != 0) goto L_0x0067
        L_0x0064:
            r14 = r2
            goto L_0x0112
        L_0x0067:
            r14 = r3
            goto L_0x0112
        L_0x006a:
            boolean r4 = r1.isEnabled()
            if (r4 != 0) goto L_0x0072
            goto L_0x00fc
        L_0x0072:
            int r4 = r14.getActionMasked()
            if (r4 == 0) goto L_0x00ce
            if (r4 == r2) goto L_0x00ca
            r5 = 2
            if (r4 == r5) goto L_0x0081
            if (r4 == r0) goto L_0x00ca
            goto L_0x00fc
        L_0x0081:
            int r0 = r12.mActivePointerId
            int r0 = r14.findPointerIndex(r0)
            if (r0 < 0) goto L_0x00fc
            float r4 = r14.getX(r0)
            float r14 = r14.getY(r0)
            float r0 = r12.mScaledTouchSlop
            float r5 = -r0
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 < 0) goto L_0x00bb
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x00bb
            int r5 = r1.getRight()
            int r6 = r1.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            float r5 = r5 + r0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x00bb
            int r4 = r1.getBottom()
            int r5 = r1.getTop()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 + r0
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x00bb
            goto L_0x00fc
        L_0x00bb:
            r12.HISPj7KHQ7()
            android.view.ViewParent r14 = r1.getParent()
            r14.requestDisallowInterceptTouchEvent(r2)
            r12.eyd3OXAZgV()
            r14 = r2
            goto L_0x00fd
        L_0x00ca:
            r12.HISPj7KHQ7()
            goto L_0x00fc
        L_0x00ce:
            int r14 = r14.getPointerId(r3)
            r12.mActivePointerId = r14
            java.lang.Runnable r14 = r12.mDisallowIntercept
            if (r14 != 0) goto L_0x00e0
            oOOO0O0O.OooOooo.Oooo0OO r14 = new oOOO0O0O.OooOooo.Oooo0OO
            r0 = 0
            r14.<init>(r12, r0)
            r12.mDisallowIntercept = r14
        L_0x00e0:
            java.lang.Runnable r14 = r12.mDisallowIntercept
            int r0 = r12.mTapTimeout
            long r4 = (long) r0
            r1.postDelayed(r14, r4)
            java.lang.Runnable r14 = r12.mTriggerLongPress
            if (r14 != 0) goto L_0x00f4
            oOOO0O0O.OooOooo.Oooo0OO r14 = new oOOO0O0O.OooOooo.Oooo0OO
            r0 = 1
            r14.<init>(r12, r0)
            r12.mTriggerLongPress = r14
        L_0x00f4:
            java.lang.Runnable r14 = r12.mTriggerLongPress
            int r0 = r12.mLongPressTimeout
            long r4 = (long) r0
            r1.postDelayed(r14, r4)
        L_0x00fc:
            r14 = r3
        L_0x00fd:
            if (r14 == 0) goto L_0x0112
            long r6 = android.os.SystemClock.uptimeMillis()
            r8 = 3
            r9 = 0
            r10 = 0
            r11 = 0
            r4 = r6
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r1.onTouchEvent(r0)
            r0.recycle()
        L_0x0112:
            r12.mForwarding = r14
            if (r14 != 0) goto L_0x011a
            if (r13 == 0) goto L_0x0119
            goto L_0x011a
        L_0x0119:
            r2 = r3
        L_0x011a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0537Oooo0o0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void onViewAttachedToWindow(View view) {
    }

    public final void onViewDetachedFromWindow(View view) {
        this.mForwarding = false;
        this.mActivePointerId = -1;
        Runnable runnable = this.mDisallowIntercept;
        if (runnable != null) {
            this.o0000OO0.removeCallbacks(runnable);
        }
    }
}
