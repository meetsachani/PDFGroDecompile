package oOOO0O0O.o00OoO;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: oOOO0O0O.o00OoO.Oooo000  reason: case insensitive filesystem */
public final class C2411Oooo000 extends GestureDetector.SimpleOnGestureListener {
    private boolean mShouldReactToLongPress = true;
    public final /* synthetic */ C2410Oooo0 o0000OO0;

    public C2411Oooo000(C2410Oooo0 oooo0) {
        this.o0000OO0 = oooo0;
    }

    public final void HISPj7KHQ7() {
        this.mShouldReactToLongPress = false;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0005, code lost:
        r0 = r5.o0000OO0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLongPress(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.mShouldReactToLongPress
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            oOOO0O0O.o00OoO.Oooo0 r0 = r5.o0000OO0
            android.view.View r1 = r0.OooO0O0(r6)
            if (r1 == 0) goto L_0x0054
            androidx.recyclerview.widget.RecyclerView r2 = r0.OooO0O0
            androidx.recyclerview.widget.OooOO0o r1 = r2.getChildViewHolder(r1)
            if (r1 == 0) goto L_0x0054
            oOOO0O0O.o00OoO.OooOooo r2 = r0.SJowARcXwM
            androidx.recyclerview.widget.RecyclerView r3 = r0.OooO0O0
            int r2 = r2.DxDJysLV5r(r3, r1)
            int r4 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            int r3 = r3.getLayoutDirection()
            int r2 = oOOO0O0O.o00OoO.C2408OooOooo.Wja3o2vx62(r2, r3)
            r3 = 16711680(0xff0000, float:2.3418052E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L_0x0054
            r2 = 0
            int r2 = r6.getPointerId(r2)
            int r3 = r0.cWbN6pumKk
            if (r2 != r3) goto L_0x0054
            int r2 = r6.findPointerIndex(r3)
            float r3 = r6.getX(r2)
            float r6 = r6.getY(r2)
            r0.eyd3OXAZgV = r3
            r0.DxDJysLV5r = r6
            r6 = 0
            r0.R7N8DF4OVS = r6
            r0.BsUTWEAMAI = r6
            oOOO0O0O.o00OoO.OooOooo r6 = r0.SJowARcXwM
            r6.getClass()
            r6 = 2
            r0.OooO0oo(r1, r6)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2411Oooo000.onLongPress(android.view.MotionEvent):void");
    }
}
