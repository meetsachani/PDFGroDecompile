package oOOO0O0O.o00OoO;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.C0369OooO0o0;

/* renamed from: oOOO0O0O.o00OoO.OoooOO0  reason: case insensitive filesystem */
public abstract class C2424OoooOO0 {
    private static final int INVALID_SIZE = Integer.MIN_VALUE;
    public final C0369OooO0o0 HISPj7KHQ7;
    public final Rect Wja3o2vx62 = new Rect();
    private int mLastTotalSpace = Integer.MIN_VALUE;

    public C2424OoooOO0(C0369OooO0o0 oooO0o0) {
        this.HISPj7KHQ7 = oooO0o0;
    }

    public static C2424OoooOO0 HISPj7KHQ7(C0369OooO0o0 oooO0o0, int i) {
        if (i == 0) {
            return new C2420OoooO(oooO0o0, 0);
        }
        if (i == 1) {
            return new C2420OoooO(oooO0o0, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int BsUTWEAMAI(View view);

    public abstract int DxDJysLV5r(View view);

    public abstract int OooO00o();

    public abstract int OooO0O0();

    public abstract int OooO0OO();

    public final int OooO0Oo() {
        if (Integer.MIN_VALUE == this.mLastTotalSpace) {
            return 0;
        }
        return OooO0OO() - this.mLastTotalSpace;
    }

    public abstract int OooO0o(View view);

    public abstract int OooO0o0(View view);

    public abstract void OooO0oO(int i);

    public final void OooO0oo() {
        this.mLastTotalSpace = OooO0OO();
    }

    public abstract int OyIbF7L6XB();

    public abstract int R7N8DF4OVS();

    public abstract int SJowARcXwM();

    public abstract int Wja3o2vx62(View view);

    public abstract int cWbN6pumKk();

    public abstract int eyd3OXAZgV(View view);
}
