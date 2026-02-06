package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import androidx.core.widget.NestedScrollView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.Oooo0o0.SJowARcXwM  reason: case insensitive filesystem */
public final class C0648SJowARcXwM extends C0631OooOoO implements DialogInterface {
    public final C0647R7N8DF4OVS o0000OO0 = new C0647R7N8DF4OVS(getContext(), this, getWindow());

    public C0648SJowARcXwM(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, cWbN6pumKk(i, contextThemeWrapper));
    }

    public static int cWbN6pumKk(int i, Context context) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o0000OO0.Wja3o2vx62();
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.o0000OO0.OyIbF7L6XB;
        if (nestedScrollView == null || !nestedScrollView.OooO0O0(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.o0000OO0.OyIbF7L6XB;
        if (nestedScrollView == null || !nestedScrollView.OooO0O0(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.o0000OO0.SJowARcXwM(charSequence);
    }
}
