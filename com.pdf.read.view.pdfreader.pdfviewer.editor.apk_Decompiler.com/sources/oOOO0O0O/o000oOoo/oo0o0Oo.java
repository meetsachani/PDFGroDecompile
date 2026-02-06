package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

public final class oo0o0Oo {
    public static final oo0o0Oo HISPj7KHQ7;
    private static final String TAG = "WindowInsetsCompat";
    private final o0Oo0oo mImpl;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            HISPj7KHQ7 = o0OOO0o.BsUTWEAMAI;
        } else {
            HISPj7KHQ7 = o0Oo0oo.Wja3o2vx62;
        }
    }

    public oo0o0Oo(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.mImpl = new o0OOO0o(this, windowInsets);
        } else if (i >= 29) {
            this.mImpl = new o0ooOOo(this, windowInsets);
        } else {
            this.mImpl = new C1572o0ooOO0(this, windowInsets);
        }
    }

    public static eyd3OXAZgV OooO0oO(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3, int i4) {
        int max = Math.max(0, eyd3oxazgv.HISPj7KHQ7 - i);
        int max2 = Math.max(0, eyd3oxazgv.Wja3o2vx62 - i2);
        int max3 = Math.max(0, eyd3oxazgv.eyd3OXAZgV - i3);
        int max4 = Math.max(0, eyd3oxazgv.DxDJysLV5r - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? eyd3oxazgv : eyd3OXAZgV.Wja3o2vx62(max, max2, max3, max4);
    }

    public static oo0o0Oo OooOOO(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        oo0o0Oo oo0o0oo = new oo0o0Oo(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            oo0o0oo.OooOO0O(C1544OoooO0.HISPj7KHQ7(view));
            oo0o0oo.DxDJysLV5r(view.getRootView());
        }
        return oo0o0oo;
    }

    public final C1510OooO BsUTWEAMAI() {
        return this.mImpl.BsUTWEAMAI();
    }

    public final void DxDJysLV5r(View view) {
        this.mImpl.DxDJysLV5r(view);
    }

    public final oo0o0Oo HISPj7KHQ7() {
        return this.mImpl.HISPj7KHQ7();
    }

    public final boolean OooO(int i) {
        return this.mImpl.OooO0oO(i);
    }

    public final int OooO00o() {
        return this.mImpl.OooO0O0().DxDJysLV5r;
    }

    public final int OooO0O0() {
        return this.mImpl.OooO0O0().HISPj7KHQ7;
    }

    public final int OooO0OO() {
        return this.mImpl.OooO0O0().eyd3OXAZgV;
    }

    public final int OooO0Oo() {
        return this.mImpl.OooO0O0().Wja3o2vx62;
    }

    public final oo0o0Oo OooO0o(int i, int i2, int i3, int i4) {
        return this.mImpl.OooO0Oo(i, i2, i3, i4);
    }

    public final boolean OooO0o0() {
        return !this.mImpl.OooO0O0().equals(eyd3OXAZgV.BsUTWEAMAI);
    }

    public final boolean OooO0oo() {
        return this.mImpl.OooO0o0();
    }

    public final void OooOO0(eyd3OXAZgV[] eyd3oxazgvArr) {
        this.mImpl.OooO0oo(eyd3oxazgvArr);
    }

    public final void OooOO0O(oo0o0Oo oo0o0oo) {
        this.mImpl.OooO(oo0o0oo);
    }

    public final void OooOO0o(eyd3OXAZgV eyd3oxazgv) {
        this.mImpl.OooOO0(eyd3oxazgv);
    }

    public final WindowInsets OooOOO0() {
        o0Oo0oo o0oo0oo = this.mImpl;
        if (o0oo0oo instanceof C1570o00oO0o) {
            return ((C1570o00oO0o) o0oo0oo).eyd3OXAZgV;
        }
        return null;
    }

    public final eyd3OXAZgV OyIbF7L6XB() {
        return this.mImpl.OooO00o();
    }

    public final eyd3OXAZgV R7N8DF4OVS(int i) {
        return this.mImpl.R7N8DF4OVS(i);
    }

    public final eyd3OXAZgV SJowARcXwM() {
        return this.mImpl.OyIbF7L6XB();
    }

    public final oo0o0Oo Wja3o2vx62() {
        return this.mImpl.Wja3o2vx62();
    }

    public final eyd3OXAZgV cWbN6pumKk(int i) {
        return this.mImpl.cWbN6pumKk(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo0o0Oo)) {
            return false;
        }
        return Objects.equals(this.mImpl, ((oo0o0Oo) obj).mImpl);
    }

    public final oo0o0Oo eyd3OXAZgV() {
        return this.mImpl.eyd3OXAZgV();
    }

    public final int hashCode() {
        o0Oo0oo o0oo0oo = this.mImpl;
        if (o0oo0oo == null) {
            return 0;
        }
        return o0oo0oo.hashCode();
    }

    public oo0o0Oo() {
        this.mImpl = new o0Oo0oo(this);
    }
}
