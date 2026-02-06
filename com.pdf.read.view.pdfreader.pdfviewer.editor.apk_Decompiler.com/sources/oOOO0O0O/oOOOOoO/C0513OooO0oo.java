package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.OooO0oo  reason: case insensitive filesystem */
public final class C0513OooO0oo extends EditText {
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private final C0524OooOoO mTextHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0513OooO0oo(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.editTextStyle
            oOOO0O0O.OooOooo.o00Ooo.HISPj7KHQ7(r2)
            r1.<init>(r2, r3, r0)
            oOOO0O0O.OooOooo.OyIbF7L6XB r2 = new oOOO0O0O.OooOooo.OyIbF7L6XB
            r2.<init>(r1)
            r1.mBackgroundTintHelper = r2
            r2.DxDJysLV5r(r3, r0)
            oOOO0O0O.OooOooo.OooOoO r2 = new oOOO0O0O.OooOooo.OooOoO
            r2.<init>(r1)
            r1.mTextHelper = r2
            r2.DxDJysLV5r(r3, r0)
            r2.Wja3o2vx62()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0513OooO0oo.<init>(android.content.Context, android.util.AttributeSet):void");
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

    public Editable getText() {
        return super.getText();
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
