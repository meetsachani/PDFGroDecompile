package oOOO0O0O.o0ooOOO0;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.o0Ooo00.C5308OooO0OO;
import oOOO0O0O.o0Ooo00.C5314R7N8DF4OVS;
import oOOO0O0O.o0Ooo00.OooO;

/* renamed from: oOOO0O0O.o0ooOOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5648HISPj7KHQ7 extends C1604cWbN6pumKk {
    private static final int INVALID_POINTER_ID = -1;
    public final /* synthetic */ SwipeDismissBehavior HISPj7KHQ7;
    private int activePointerId = -1;
    private int originalCapturedViewLeft;

    public C5648HISPj7KHQ7(SwipeDismissBehavior swipeDismissBehavior) {
        this.HISPj7KHQ7 = swipeDismissBehavior;
    }

    public final int HISPj7KHQ7(int i, View view) {
        int i2;
        int i3;
        int width;
        int i4 = C1550OoooOo0.HISPj7KHQ7;
        boolean z = view.getLayoutDirection() == 1;
        int i5 = this.HISPj7KHQ7.o0000OOO;
        if (i5 != 0) {
            if (i5 != 1) {
                i3 = this.originalCapturedViewLeft - view.getWidth();
                i2 = view.getWidth() + this.originalCapturedViewLeft;
            } else if (z) {
                i3 = this.originalCapturedViewLeft;
                width = view.getWidth();
            } else {
                i3 = this.originalCapturedViewLeft - view.getWidth();
                i2 = this.originalCapturedViewLeft;
            }
            return Math.min(Math.max(i3, i), i2);
        } else if (z) {
            i3 = this.originalCapturedViewLeft - view.getWidth();
            i2 = this.originalCapturedViewLeft;
            return Math.min(Math.max(i3, i), i2);
        } else {
            i3 = this.originalCapturedViewLeft;
            width = view.getWidth();
        }
        i2 = width + i3;
        return Math.min(Math.max(i3, i), i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0050, code lost:
        if (java.lang.Math.abs(r9.getLeft() - r8.originalCapturedViewLeft) >= java.lang.Math.round(((float) r9.getWidth()) * r3.o0000OOo)) goto L_0x0052;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0080  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.activePointerId = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 1
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.HISPj7KHQ7
            r4 = 0
            if (r1 == 0) goto L_0x0039
            int r5 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r5 = r9.getLayoutDirection()
            if (r5 != r2) goto L_0x001a
            r5 = r2
            goto L_0x001b
        L_0x001a:
            r5 = r4
        L_0x001b:
            int r6 = r3.o0000OOO
            r7 = 2
            if (r6 != r7) goto L_0x0021
            goto L_0x0052
        L_0x0021:
            if (r6 != 0) goto L_0x002d
            if (r5 == 0) goto L_0x002a
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0066
            goto L_0x0052
        L_0x002a:
            if (r1 <= 0) goto L_0x0066
            goto L_0x0052
        L_0x002d:
            if (r6 != r2) goto L_0x0066
            if (r5 == 0) goto L_0x0034
            if (r1 <= 0) goto L_0x0066
            goto L_0x0052
        L_0x0034:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0066
            goto L_0x0052
        L_0x0039:
            int r1 = r9.getLeft()
            int r5 = r8.originalCapturedViewLeft
            int r1 = r1 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            float r6 = r3.o0000OOo
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r1 = java.lang.Math.abs(r1)
            if (r1 < r5) goto L_0x0066
        L_0x0052:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L_0x0061
            int r10 = r9.getLeft()
            int r0 = r8.originalCapturedViewLeft
            if (r10 >= r0) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            int r0 = r0 + r11
            goto L_0x0069
        L_0x0061:
            int r10 = r8.originalCapturedViewLeft
            int r0 = r10 - r11
            goto L_0x0069
        L_0x0066:
            int r0 = r8.originalCapturedViewLeft
            r2 = r4
        L_0x0069:
            oOOO0O0O.o000o0O0.SJowARcXwM r10 = r3.o0000OO0
            int r11 = r9.getTop()
            boolean r10 = r10.OooOOo(r0, r11)
            if (r10 == 0) goto L_0x0080
            oOOO0O0O.o0ooOOO0.Wja3o2vx62 r10 = new oOOO0O0O.o0ooOOO0.Wja3o2vx62
            r10.<init>(r3, r9, r2)
            int r11 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r9.postOnAnimation(r10)
            goto L_0x0089
        L_0x0080:
            if (r2 == 0) goto L_0x0089
            oOOO0O0O.o0Ooo00.R7N8DF4OVS r10 = r3.o0000OO
            if (r10 == 0) goto L_0x0089
            r10.HISPj7KHQ7(r9)
        L_0x0089:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooOOO0.C5648HISPj7KHQ7.OooO00o(android.view.View, float, float):void");
    }

    public final boolean OooO0O0(int i, View view) {
        int i2 = this.activePointerId;
        return (i2 == -1 || i2 == i) && this.HISPj7KHQ7.OooOOO(view);
    }

    public final void OyIbF7L6XB(int i, View view, int i2) {
        SwipeDismissBehavior swipeDismissBehavior = this.HISPj7KHQ7;
        float width = ((float) view.getWidth()) * swipeDismissBehavior.o0000Oo0;
        float width2 = ((float) view.getWidth()) * swipeDismissBehavior.o0000Oo;
        float abs = (float) Math.abs(i - this.originalCapturedViewLeft);
        if (abs <= width) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - width) / (width2 - width))), 1.0f));
        }
    }

    public final void SJowARcXwM(int i) {
        C5314R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7.o0000OO;
        if (r7n8df4ovs != null) {
            C5308OooO0OO oooO0OO = r7n8df4ovs.o0000OO0;
            if (i == 0) {
                OooO.eyd3OXAZgV().OooO00o(oooO0OO.Wja3o2vx62);
            } else if (i == 1 || i == 2) {
                OooO.eyd3OXAZgV().OyIbF7L6XB(oooO0OO.Wja3o2vx62);
            }
        }
    }

    public final int Wja3o2vx62(int i, View view) {
        return view.getTop();
    }

    public final void cWbN6pumKk(int i, View view) {
        this.activePointerId = i;
        this.originalCapturedViewLeft = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.HISPj7KHQ7;
            swipeDismissBehavior.requestingDisallowInterceptTouchEvent = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.requestingDisallowInterceptTouchEvent = false;
        }
    }

    public final int eyd3OXAZgV(View view) {
        return view.getWidth();
    }
}
