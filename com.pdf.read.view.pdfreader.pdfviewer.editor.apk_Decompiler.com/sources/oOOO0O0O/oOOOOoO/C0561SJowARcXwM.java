package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C0561SJowARcXwM extends AutoCompleteTextView {
    private static final int[] TINT_ATTRS = {16843126};
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private final C0524OooOoO mTextHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0561SJowARcXwM(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.autoCompleteTextViewStyle
            oOOO0O0O.OooOooo.o00Ooo.HISPj7KHQ7(r4)
            r3.<init>(r4, r5, r0)
            android.content.Context r4 = r3.getContext()
            int[] r1 = TINT_ATTRS
            r2 = 0
            oOOO0O0O.OooOooo.oo000o r4 = oOOO0O0O.OooOooo.oo000o.OooO0oO(r4, r5, r1, r0, r2)
            boolean r1 = r4.OooO0Oo(r2)
            if (r1 == 0) goto L_0x0020
            android.graphics.drawable.Drawable r1 = r4.BsUTWEAMAI(r2)
            r3.setDropDownBackgroundDrawable(r1)
        L_0x0020:
            r4.OooO0oo()
            oOOO0O0O.OooOooo.OyIbF7L6XB r4 = new oOOO0O0O.OooOooo.OyIbF7L6XB
            r4.<init>(r3)
            r3.mBackgroundTintHelper = r4
            r4.DxDJysLV5r(r5, r0)
            oOOO0O0O.OooOooo.OooOoO r4 = new oOOO0O0O.OooOooo.OooOoO
            r4.<init>(r3)
            r3.mTextHelper = r4
            r4.DxDJysLV5r(r5, r0)
            r4.Wja3o2vx62()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0561SJowARcXwM.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.HISPj7KHQ7();
        }
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.Wja3o2vx62();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.eyd3OXAZgV();
        }
        return null;
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C8275HISPj7KHQ7.OoooO0(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.R7N8DF4OVS(i);
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(C0460HISPj7KHQ7.Wja3o2vx62(getContext(), i));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.OyIbF7L6XB(mode);
        }
    }

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.R7N8DF4OVS(i, context);
        }
    }
}
