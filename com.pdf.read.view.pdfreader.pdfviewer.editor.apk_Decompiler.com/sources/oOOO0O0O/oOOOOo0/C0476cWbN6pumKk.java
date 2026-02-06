package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.supportv1.v7.appcompat.R;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;

/* renamed from: oOOO0O0O.OooOoO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0476cWbN6pumKk extends OooOOO0 implements DialogInterface {
    public final C0461BsUTWEAMAI o0000OO0 = new C0461BsUTWEAMAI(getContext(), this, getWindow());

    public C0476cWbN6pumKk(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, BsUTWEAMAI(i, contextThemeWrapper));
    }

    public static int BsUTWEAMAI(int i, Context context) {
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
        throw null;
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        this.o0000OO0.getClass();
        return super.onKeyDown(i, keyEvent);
    }

    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.o0000OO0.getClass();
        return super.onKeyUp(i, keyEvent);
    }

    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.o0000OO0.SJowARcXwM(charSequence);
    }
}
