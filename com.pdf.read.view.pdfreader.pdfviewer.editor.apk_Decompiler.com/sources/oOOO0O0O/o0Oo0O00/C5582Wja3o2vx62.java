package oOOO0O0O.o0oO0O00;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0oO0O00.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C5582Wja3o2vx62 extends C5580DxDJysLV5r {
    private static final int INVALID_POINTER = -1;
    private int activePointerId = -1;
    @Nullable
    private Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
    private int touchSlop = -1;
    @Nullable
    private VelocityTracker velocityTracker;

    public C5582Wja3o2vx62() {
    }

    public final boolean OooO00o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i = this.activePointerId;
            if (i == -1 || (findPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y - this.lastMotionY) > this.touchSlop) {
                this.lastMotionY = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return false;
        }
        this.activePointerId = -1;
        motionEvent.getX();
        motionEvent.getY();
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOO0o(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r0 = r8.getActionMasked()
            r1 = -1
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 == r2) goto L_0x0041
            r5 = 2
            if (r0 == r5) goto L_0x002d
            r7 = 3
            if (r0 == r7) goto L_0x0045
            r7 = 6
            if (r0 == r7) goto L_0x0014
            goto L_0x0052
        L_0x0014:
            int r7 = r8.getActionIndex()
            if (r7 != 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r2 = r4
        L_0x001c:
            int r7 = r8.getPointerId(r2)
            r6.activePointerId = r7
            float r7 = r8.getY(r2)
            r0 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 + r0
            int r7 = (int) r7
            r6.lastMotionY = r7
            goto L_0x0052
        L_0x002d:
            int r0 = r6.activePointerId
            int r0 = r8.findPointerIndex(r0)
            if (r0 != r1) goto L_0x0036
            return r4
        L_0x0036:
            float r8 = r8.getY(r0)
            int r8 = (int) r8
            r6.lastMotionY = r8
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r7)
            throw r3
        L_0x0041:
            android.view.VelocityTracker r0 = r6.velocityTracker
            if (r0 != 0) goto L_0x005c
        L_0x0045:
            r6.isBeingDragged = r4
            r6.activePointerId = r1
            android.view.VelocityTracker r7 = r6.velocityTracker
            if (r7 == 0) goto L_0x0052
            r7.recycle()
            r6.velocityTracker = r3
        L_0x0052:
            android.view.VelocityTracker r7 = r6.velocityTracker
            if (r7 == 0) goto L_0x0059
            r7.addMovement(r8)
        L_0x0059:
            boolean r7 = r6.isBeingDragged
            return r7
        L_0x005c:
            r0.addMovement(r8)
            android.view.VelocityTracker r8 = r6.velocityTracker
            r0 = 1000(0x3e8, float:1.401E-42)
            r8.computeCurrentVelocity(r0)
            android.view.VelocityTracker r8 = r6.velocityTracker
            int r0 = r6.activePointerId
            r8.getYVelocity(r0)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r7)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oO0O00.C5582Wja3o2vx62.OooOO0o(android.view.View, android.view.MotionEvent):boolean");
    }

    public C5582Wja3o2vx62(int i) {
        super(0);
    }
}
