package oOOO0O0O.OooOooo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.OooO0OO  reason: case insensitive filesystem */
public final class C0508OooO0OO extends CheckedTextView {
    private static final int[] TINT_ATTRS = {16843016};
    private final C0524OooOoO mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0508OooO0OO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 16843720);
        o00Ooo.HISPj7KHQ7(context);
        C0524OooOoO oooOoO = new C0524OooOoO(this);
        this.mTextHelper = oooOoO;
        oooOoO.DxDJysLV5r(attributeSet, 16843720);
        oooOoO.Wja3o2vx62();
        oo000o OooO0oO = oo000o.OooO0oO(getContext(), attributeSet, TINT_ATTRS, 16843720, 0);
        setCheckMarkDrawable(OooO0oO.BsUTWEAMAI(0));
        OooO0oO.OooO0oo();
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.Wja3o2vx62();
        }
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C8275HISPj7KHQ7.OoooO0(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(C0460HISPj7KHQ7.Wja3o2vx62(getContext(), i));
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.R7N8DF4OVS(i, context);
        }
    }
}
