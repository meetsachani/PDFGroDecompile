package oOOO0O0O.o000ooO0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import oOOO0O0O.o000oo0o.C1772OooO0oO;
import oOOO0O0O.o000oo0o.OooO0OO;

/* renamed from: oOOO0O0O.o000ooO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C1817SJowARcXwM implements InputFilter {
    private OooO0OO mInitCallback;
    private final TextView mTextView;

    public C1817SJowARcXwM(TextView textView) {
        this.mTextView = textView;
    }

    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.mTextView.isInEditMode()) {
            return charSequence;
        }
        int BsUTWEAMAI = C1772OooO0oO.eyd3OXAZgV().BsUTWEAMAI();
        if (BsUTWEAMAI != 0) {
            if (BsUTWEAMAI != 1) {
                if (BsUTWEAMAI != 3) {
                    return charSequence;
                }
            } else if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.mTextView.getText()) || charSequence == null) {
                return charSequence;
            } else {
                if (!(i == 0 && i2 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                CharSequence charSequence2 = charSequence;
                return C1772OooO0oO.eyd3OXAZgV().OooO0OO(0, charSequence2.length(), charSequence2, Integer.MAX_VALUE, 0);
            }
        }
        C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
        if (this.mInitCallback == null) {
            this.mInitCallback = new C1819cWbN6pumKk(this.mTextView, this);
        }
        eyd3OXAZgV.OooO0Oo(this.mInitCallback);
        return charSequence;
    }
}
