package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoOo.C5084DxDJysLV5r;
import oOOO0O0O.o0OoOo.C5089OooO0Oo;
import oOOO0O0O.o0OoOo.C5090OooO0o0;
import oOOO0O0O.o0OoOo.C5092OooO0oo;
import oOOO0O0O.o0OoOo.C5097cWbN6pumKk;
import oOOO0O0O.o0OoOo.OooO;
import oOOO0O0O.o0OoOo.OooO0o;

public class LinearProgressIndicator extends C5084DxDJysLV5r {
    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO oooO = this.o0000OO0;
        C5090OooO0o0 oooO0o0 = new C5090OooO0o0(oooO);
        setIndeterminateDrawable(C5089OooO0Oo.OooO0OO(getContext(), oooO, oooO0o0));
        setProgressDrawable(new C5097cWbN6pumKk(getContext(), oooO, oooO0o0));
    }

    public final void cWbN6pumKk(int i, boolean z) {
        OooO oooO = this.o0000OO0;
        if (oooO == null || oooO.SJowARcXwM != 0 || !isIndeterminate()) {
            super.cWbN6pumKk(i, z);
        }
    }

    public int getIndeterminateAnimationType() {
        return this.o0000OO0.SJowARcXwM;
    }

    public int getIndicatorDirection() {
        return this.o0000OO0.OyIbF7L6XB;
    }

    public int getTrackStopIndicatorSize() {
        return this.o0000OO0.OooO0O0;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        OooO oooO = this.o0000OO0;
        boolean z2 = true;
        if (oooO.OyIbF7L6XB != 1) {
            int i5 = C1550OoooOo0.HISPj7KHQ7;
            if (!((getLayoutDirection() == 1 && oooO.OyIbF7L6XB == 2) || (getLayoutDirection() == 0 && oooO.OyIbF7L6XB == 3))) {
                z2 = false;
            }
        }
        oooO.OooO00o = z2;
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingRight = i - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i2 - (getPaddingBottom() + getPaddingTop());
        C5089OooO0Oo indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        C5097cWbN6pumKk progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.SJowARcXwM != i) {
            if (!SJowARcXwM() || !isIndeterminate()) {
                oooO.SJowARcXwM = i;
                oooO.HISPj7KHQ7();
                if (i == 0) {
                    getIndeterminateDrawable().OooO0o(new OooO0o(oooO));
                } else {
                    getIndeterminateDrawable().OooO0o(new C5092OooO0oo(getContext(), oooO));
                }
                invalidate();
                return;
            }
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
    }

    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        this.o0000OO0.HISPj7KHQ7();
    }

    public void setIndicatorDirection(int i) {
        OooO oooO = this.o0000OO0;
        oooO.OyIbF7L6XB = i;
        boolean z = true;
        if (i != 1) {
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            if (!((getLayoutDirection() == 1 && oooO.OyIbF7L6XB == 2) || (getLayoutDirection() == 0 && i == 3))) {
                z = false;
            }
        }
        oooO.OooO00o = z;
        invalidate();
    }

    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        this.o0000OO0.HISPj7KHQ7();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        OooO oooO = this.o0000OO0;
        if (oooO.OooO0O0 != i) {
            oooO.OooO0O0 = Math.min(i, oooO.HISPj7KHQ7);
            oooO.HISPj7KHQ7();
            invalidate();
        }
    }
}
