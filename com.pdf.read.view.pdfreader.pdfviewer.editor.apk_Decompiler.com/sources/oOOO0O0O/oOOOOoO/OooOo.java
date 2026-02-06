package oOOO0O0O.OooOooo;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

public final class OooOo extends C0545OoooOOO {
    public ListAdapter R7N8DF4OVS;
    public final /* synthetic */ C0525OooOoO0 cWbN6pumKk;
    private CharSequence mHintText;
    private final Rect mVisibleRect = new Rect();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOo(C0525OooOoO0 oooOoO0, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.cWbN6pumKk = oooOoO0;
        OyIbF7L6XB(oooOoO0);
        OooO0o0();
        OooO0oo();
        OooO0oO(new C0521OooOo0(this, 0));
    }

    public final void OooOO0() {
        ViewTreeObserver viewTreeObserver;
        OooOOO0 oooOOO0 = this.DxDJysLV5r;
        boolean isShowing = oooOOO0.isShowing();
        OooOO0o();
        OooO0Oo();
        super.OooOO0();
        this.HISPj7KHQ7.setChoiceMode(1);
        C0525OooOoO0 oooOoO0 = this.cWbN6pumKk;
        int selectedItemPosition = oooOoO0.getSelectedItemPosition();
        C0534Oooo0O0 oooo0O0 = this.HISPj7KHQ7;
        if (oooOOO0.isShowing() && oooo0O0 != null) {
            oooo0O0.eyd3OXAZgV(false);
            oooo0O0.setSelection(selectedItemPosition);
            if (oooo0O0.getChoiceMode() != 0) {
                oooo0O0.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = oooOoO0.getViewTreeObserver()) != null) {
            C0522OooOo0O oooOo0O = new C0522OooOo0O(this, 0);
            viewTreeObserver.addOnGlobalLayoutListener(oooOo0O);
            OooO0o(new C0523OooOo0o(this, oooOo0O, 0));
        }
    }

    public final void OooOO0o() {
        int i;
        OooOOO0 oooOOO0 = this.DxDJysLV5r;
        Drawable background = oooOOO0.getBackground();
        C0525OooOoO0 oooOoO0 = this.cWbN6pumKk;
        if (background != null) {
            background.getPadding(oooOoO0.o0000OOO);
            int i2 = o0OOO0o.HISPj7KHQ7;
            int i3 = C0456R7N8DF4OVS.HISPj7KHQ7;
            int layoutDirection = oooOoO0.getLayoutDirection();
            Rect rect = oooOoO0.o0000OOO;
            i = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = oooOoO0.o0000OOO;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = oooOoO0.getPaddingLeft();
        int paddingRight = oooOoO0.getPaddingRight();
        int width = oooOoO0.getWidth();
        int i4 = oooOoO0.o0000OO0;
        if (i4 == -2) {
            int HISPj7KHQ7 = oooOoO0.HISPj7KHQ7((SpinnerAdapter) this.R7N8DF4OVS, oooOOO0.getBackground());
            int i5 = oooOoO0.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = oooOoO0.o0000OOO;
            int i6 = (i5 - rect3.left) - rect3.right;
            if (HISPj7KHQ7 > i6) {
                HISPj7KHQ7 = i6;
            }
            i4 = Math.max(HISPj7KHQ7, (width - paddingLeft) - paddingRight);
        } else if (i4 == -1) {
            i4 = (width - paddingLeft) - paddingRight;
        }
        OooO0O0(i4);
        int i7 = o0OOO0o.HISPj7KHQ7;
        int i8 = C0456R7N8DF4OVS.HISPj7KHQ7;
        OooO0OO(oooOoO0.getLayoutDirection() == 1 ? ((width - paddingRight) - cWbN6pumKk()) + i : i + paddingLeft);
    }

    public final boolean OooOOO(View view) {
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.mVisibleRect);
    }

    public final CharSequence OooOOO0() {
        return this.mHintText;
    }

    public final void OooOOOO(CharSequence charSequence) {
        this.mHintText = charSequence;
    }

    public final void SJowARcXwM(ListAdapter listAdapter) {
        super.SJowARcXwM(listAdapter);
        this.R7N8DF4OVS = listAdapter;
    }
}
