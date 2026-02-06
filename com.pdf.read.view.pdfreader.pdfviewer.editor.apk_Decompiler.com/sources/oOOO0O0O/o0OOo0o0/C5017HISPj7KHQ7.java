package oOOO0O0O.o0OoO0o0;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0OoO0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5017HISPj7KHQ7 extends C1604cWbN6pumKk {
    public final /* synthetic */ BottomSheetBehavior HISPj7KHQ7;
    private long viewCapturedMillis;

    public C5017HISPj7KHQ7(BottomSheetBehavior bottomSheetBehavior) {
        this.HISPj7KHQ7 = bottomSheetBehavior;
    }

    public final int DxDJysLV5r() {
        BottomSheetBehavior bottomSheetBehavior = this.HISPj7KHQ7;
        return bottomSheetBehavior.o0000OoO ? bottomSheetBehavior.o0000o : bottomSheetBehavior.o0000Oo0;
    }

    public final int HISPj7KHQ7(int i, View view) {
        return view.getLeft();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006f, code lost:
        if (java.lang.Math.abs(r6.getTop() - r4.Oooo0OO()) < java.lang.Math.abs(r6.getTop() - r4.o0000OOO)) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009f, code lost:
        if (java.lang.Math.abs(r7 - r4.o0000OOO) < java.lang.Math.abs(r7 - r4.o0000Oo0)) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bb, code lost:
        if (java.lang.Math.abs(r7 - r4.o0000OO) < java.lang.Math.abs(r7 - r4.o0000Oo0)) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00cb, code lost:
        if (r7 < java.lang.Math.abs(r7 - r4.o0000Oo0)) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00dc, code lost:
        if (java.lang.Math.abs(r7 - r8) < java.lang.Math.abs(r7 - r4.o0000Oo0)) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r7 > r4.o0000OOO) goto L_0x00de;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(android.view.View r6, float r7, float r8) {
        /*
            r5 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 6
            r3 = 3
            com.google.android.material.bottomsheet.BottomSheetBehavior r4 = r5.HISPj7KHQ7
            if (r1 >= 0) goto L_0x001f
            boolean r7 = r4.fitToContents
            if (r7 == 0) goto L_0x0012
        L_0x000f:
            r2 = r3
            goto L_0x00de
        L_0x0012:
            int r7 = r6.getTop()
            java.lang.System.currentTimeMillis()
            int r8 = r4.o0000OOO
            if (r7 <= r8) goto L_0x000f
            goto L_0x00de
        L_0x001f:
            boolean r1 = r4.o0000OoO
            if (r1 == 0) goto L_0x0072
            boolean r1 = r4.o000oOoO(r6, r8)
            if (r1 == 0) goto L_0x0072
            float r7 = java.lang.Math.abs(r7)
            float r0 = java.lang.Math.abs(r8)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L_0x003e
            int r7 = r4.significantVelocityThreshold
            float r7 = (float) r7
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 > 0) goto L_0x004d
        L_0x003e:
            int r7 = r6.getTop()
            int r8 = r4.o0000o
            int r0 = r4.Oooo0OO()
            int r0 = r0 + r8
            int r0 = r0 / 2
            if (r7 <= r0) goto L_0x0050
        L_0x004d:
            r2 = 5
            goto L_0x00de
        L_0x0050:
            boolean r7 = r4.fitToContents
            if (r7 == 0) goto L_0x0057
            goto L_0x000f
        L_0x0057:
            int r7 = r6.getTop()
            int r8 = r4.Oooo0OO()
            int r7 = r7 - r8
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6.getTop()
            int r0 = r4.o0000OOO
            int r8 = r8 - r0
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00de
            goto L_0x000f
        L_0x0072:
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 4
            if (r0 == 0) goto L_0x00a2
            float r7 = java.lang.Math.abs(r7)
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L_0x0084
            goto L_0x00a2
        L_0x0084:
            boolean r7 = r4.fitToContents
            if (r7 == 0) goto L_0x008c
        L_0x008a:
            r2 = r1
            goto L_0x00de
        L_0x008c:
            int r7 = r6.getTop()
            int r8 = r4.o0000OOO
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r0 = r4.o0000Oo0
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008a
            goto L_0x00de
        L_0x00a2:
            int r7 = r6.getTop()
            boolean r8 = r4.fitToContents
            if (r8 == 0) goto L_0x00bf
            int r8 = r4.o0000OO
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r0 = r4.o0000Oo0
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008a
            goto L_0x000f
        L_0x00bf:
            int r8 = r4.o0000OOO
            if (r7 >= r8) goto L_0x00cf
            int r8 = r4.o0000Oo0
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            if (r7 >= r8) goto L_0x00de
            goto L_0x000f
        L_0x00cf:
            int r8 = r7 - r8
            int r8 = java.lang.Math.abs(r8)
            int r0 = r4.o0000Oo0
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r8 >= r7) goto L_0x008a
        L_0x00de:
            r4.getClass()
            r7 = 1
            r4.OoooOOO(r6, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoO0o0.C5017HISPj7KHQ7.OooO00o(android.view.View, float, float):void");
    }

    public final boolean OooO0O0(int i, View view) {
        BottomSheetBehavior bottomSheetBehavior = this.HISPj7KHQ7;
        int i2 = bottomSheetBehavior.o0000o0;
        if (i2 == 1 || bottomSheetBehavior.o0000ooO) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.o0000oo0 == i) {
            WeakReference weakReference = bottomSheetBehavior.o0000oOO;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        this.viewCapturedMillis = System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.o0000oO0;
        return weakReference2 != null && weakReference2.get() == view;
    }

    public final void OyIbF7L6XB(int i, View view, int i2) {
        this.HISPj7KHQ7.Oooo00O(i2);
    }

    public final void SJowARcXwM(int i) {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.HISPj7KHQ7;
            if (bottomSheetBehavior.draggable) {
                bottomSheetBehavior.OoooOO0(1);
            }
        }
    }

    public final int Wja3o2vx62(int i, View view) {
        return C8252OooO0OO.OooO0O0(i, this.HISPj7KHQ7.Oooo0OO(), DxDJysLV5r());
    }
}
