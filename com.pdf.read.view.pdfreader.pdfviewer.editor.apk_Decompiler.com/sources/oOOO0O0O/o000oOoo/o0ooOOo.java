package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.WindowInsets;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

public class o0ooOOo extends C1572o0ooOO0 {
    private eyd3OXAZgV mMandatorySystemGestureInsets = null;
    private eyd3OXAZgV mSystemGestureInsets = null;
    private eyd3OXAZgV mTappableElementInsets = null;

    public o0ooOOo(oo0o0Oo oo0o0oo, WindowInsets windowInsets) {
        super(oo0o0oo, windowInsets);
    }

    public eyd3OXAZgV OooO00o() {
        if (this.mSystemGestureInsets == null) {
            this.mSystemGestureInsets = eyd3OXAZgV.eyd3OXAZgV(this.eyd3OXAZgV.getSystemGestureInsets());
        }
        return this.mSystemGestureInsets;
    }

    public eyd3OXAZgV OooO0OO() {
        if (this.mTappableElementInsets == null) {
            this.mTappableElementInsets = eyd3OXAZgV.eyd3OXAZgV(this.eyd3OXAZgV.getTappableElementInsets());
        }
        return this.mTappableElementInsets;
    }

    public oo0o0Oo OooO0Oo(int i, int i2, int i3, int i4) {
        return oo0o0Oo.OooOOO((View) null, this.eyd3OXAZgV.inset(i, i2, i3, i4));
    }

    public void OooOO0(eyd3OXAZgV eyd3oxazgv) {
    }

    public eyd3OXAZgV SJowARcXwM() {
        if (this.mMandatorySystemGestureInsets == null) {
            this.mMandatorySystemGestureInsets = eyd3OXAZgV.eyd3OXAZgV(this.eyd3OXAZgV.getMandatorySystemGestureInsets());
        }
        return this.mMandatorySystemGestureInsets;
    }
}
