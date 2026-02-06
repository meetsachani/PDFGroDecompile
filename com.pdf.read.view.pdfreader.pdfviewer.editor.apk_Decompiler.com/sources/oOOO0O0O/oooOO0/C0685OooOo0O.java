package oOOO0O0O.OoooO0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooO0.OooOo0O  reason: case insensitive filesystem */
public final class C0685OooOo0O extends PopupWindow {
    private static final boolean COMPAT_OVERLAP_ANCHOR = false;
    private boolean mOverlapAnchor;

    public C0685OooOo0O(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, C0615HISPj7KHQ7.OooOO0, i, i2);
        if (OooOO0O.OooOO0(2)) {
            boolean HISPj7KHQ7 = OooOO0O.HISPj7KHQ7(2, false);
            if (COMPAT_OVERLAP_ANCHOR) {
                this.mOverlapAnchor = HISPj7KHQ7;
            } else {
                setOverlapAnchor(HISPj7KHQ7);
            }
        }
        setBackgroundDrawable(OooOO0O.cWbN6pumKk(0));
        OooOO0O.OooOOO0();
    }

    public final void showAsDropDown(View view, int i, int i2) {
        if (COMPAT_OVERLAP_ANCHOR && this.mOverlapAnchor) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    public final void update(View view, int i, int i2, int i3, int i4) {
        if (COMPAT_OVERLAP_ANCHOR && this.mOverlapAnchor) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    public final void showAsDropDown(View view, int i, int i2, int i3) {
        if (COMPAT_OVERLAP_ANCHOR && this.mOverlapAnchor) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
