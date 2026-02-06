package oOOO0O0O.OooOooo;

import android.content.Context;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

public final class OooOOO0 extends PopupWindow {
    private static final boolean COMPAT_OVERLAP_ANCHOR = false;
    private boolean mOverlapAnchor;

    public OooOOO0(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        HISPj7KHQ7(context, attributeSet, i, i2);
    }

    public final void HISPj7KHQ7(Context context, AttributeSet attributeSet, int i, int i2) {
        oo000o OooO0oO = oo000o.OooO0oO(context, attributeSet, R.styleable.PopupWindow, i, i2);
        if (OooO0oO.OooO0Oo(R.styleable.PopupWindow_overlapAnchor)) {
            boolean HISPj7KHQ7 = OooO0oO.HISPj7KHQ7(R.styleable.PopupWindow_overlapAnchor);
            if (COMPAT_OVERLAP_ANCHOR) {
                this.mOverlapAnchor = HISPj7KHQ7;
            } else {
                setOverlapAnchor(HISPj7KHQ7);
            }
        }
        setBackgroundDrawable(OooO0oO.BsUTWEAMAI(R.styleable.PopupWindow_android_popupBackground));
        OooO0oO.OooO0oo();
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
