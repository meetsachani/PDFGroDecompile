package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOooo.C0521OooOo0;
import oOOO0O0O.OooOooo.C0522OooOo0O;
import oOOO0O0O.OooOooo.C0523OooOo0o;

/* renamed from: oOOO0O0O.OoooO0.Oooo00O  reason: case insensitive filesystem */
public final class C0695Oooo00O extends C0738o00oO0o implements C0696Oooo00o {
    private CharSequence mHintText;
    private int mOriginalHorizontalOffset;
    private final Rect mVisibleRect = new Rect();
    public ListAdapter o0000Oo;
    public final /* synthetic */ eyd3OXAZgV o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0695Oooo00O(eyd3OXAZgV eyd3oxazgv, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.o0000OoO = eyd3oxazgv;
        OooOO0O(eyd3oxazgv);
        OooOOOO();
        OooOOoo();
        OooOOOo(new C0521OooOo0(this, 1));
    }

    public final CharSequence DxDJysLV5r() {
        return this.mHintText;
    }

    public final void OooO0O0(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C0685OooOo0O oooOo0O = this.o0000Oo0;
        boolean isShowing = oooOo0O.isShowing();
        OooOo00();
        this.o0000Oo0.setInputMethodMode(2);
        show();
        C0718Oooooo oooooo = this.o0000OO0;
        oooooo.setChoiceMode(1);
        oooooo.setTextDirection(i);
        oooooo.setTextAlignment(i2);
        eyd3OXAZgV eyd3oxazgv = this.o0000OoO;
        int selectedItemPosition = eyd3oxazgv.getSelectedItemPosition();
        C0718Oooooo oooooo2 = this.o0000OO0;
        if (oooOo0O.isShowing() && oooooo2 != null) {
            oooooo2.setListSelectionHidden(false);
            oooooo2.setSelection(selectedItemPosition);
            if (oooooo2.getChoiceMode() != 0) {
                oooooo2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = eyd3oxazgv.getViewTreeObserver()) != null) {
            C0522OooOo0O oooOo0O2 = new C0522OooOo0O(this, 2);
            viewTreeObserver.addOnGlobalLayoutListener(oooOo0O2);
            this.o0000Oo0.setOnDismissListener(new C0523OooOo0o(this, oooOo0O2, 1));
        }
    }

    public final void OooO0o0(ListAdapter listAdapter) {
        super.OooO0o0(listAdapter);
        this.o0000Oo = listAdapter;
    }

    public final boolean OooOo0(View view) {
        return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.mVisibleRect);
    }

    public final void OooOo00() {
        int i;
        C0685OooOo0O oooOo0O = this.o0000Oo0;
        Drawable background = oooOo0O.getBackground();
        eyd3OXAZgV eyd3oxazgv = this.o0000OoO;
        if (background != null) {
            background.getPadding(eyd3oxazgv.o0000OO);
            int layoutDirection = eyd3oxazgv.getLayoutDirection();
            Rect rect = eyd3oxazgv.o0000OO;
            i = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = eyd3oxazgv.o0000OO;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = eyd3oxazgv.getPaddingLeft();
        int paddingRight = eyd3oxazgv.getPaddingRight();
        int width = eyd3oxazgv.getWidth();
        int i2 = eyd3oxazgv.o0000OO0;
        if (i2 == -2) {
            int HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7((SpinnerAdapter) this.o0000Oo, oooOo0O.getBackground());
            int i3 = eyd3oxazgv.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = eyd3oxazgv.o0000OO;
            int i4 = (i3 - rect3.left) - rect3.right;
            if (HISPj7KHQ7 > i4) {
                HISPj7KHQ7 = i4;
            }
            OooOO0o(Math.max(HISPj7KHQ7, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            OooOO0o((width - paddingLeft) - paddingRight);
        } else {
            OooOO0o(i2);
        }
        eyd3OXAZgV(eyd3oxazgv.getLayoutDirection() == 1 ? (((width - paddingRight) - OooO()) - this.mOriginalHorizontalOffset) + i : paddingLeft + this.mOriginalHorizontalOffset + i);
    }

    public final void OyIbF7L6XB(int i) {
        this.mOriginalHorizontalOffset = i;
    }

    public final void cWbN6pumKk(CharSequence charSequence) {
        this.mHintText = charSequence;
    }
}
