package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.WindowInsets;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

public abstract class o00oO0O extends C1570o00oO0o {
    private eyd3OXAZgV mStableInsets = null;

    public o00oO0O(oo0o0Oo oo0o0oo, WindowInsets windowInsets) {
        super(oo0o0oo, windowInsets);
    }

    public boolean OooO0o0() {
        return this.eyd3OXAZgV.isConsumed();
    }

    public void OooOO0(eyd3OXAZgV eyd3oxazgv) {
        this.mStableInsets = eyd3oxazgv;
    }

    public final eyd3OXAZgV OyIbF7L6XB() {
        if (this.mStableInsets == null) {
            WindowInsets windowInsets = this.eyd3OXAZgV;
            this.mStableInsets = eyd3OXAZgV.Wja3o2vx62(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.mStableInsets;
    }

    public oo0o0Oo Wja3o2vx62() {
        return oo0o0Oo.OooOOO((View) null, this.eyd3OXAZgV.consumeStableInsets());
    }

    public oo0o0Oo eyd3OXAZgV() {
        return oo0o0Oo.OooOOO((View) null, this.eyd3OXAZgV.consumeSystemWindowInsets());
    }
}
