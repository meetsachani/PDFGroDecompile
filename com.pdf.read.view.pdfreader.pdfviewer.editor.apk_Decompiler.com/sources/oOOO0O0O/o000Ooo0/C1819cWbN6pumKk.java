package oOOO0O0O.o000ooO0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000oo0o.C1772OooO0oO;
import oOOO0O0O.o000oo0o.OooO0OO;

/* renamed from: oOOO0O0O.o000ooO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1819cWbN6pumKk extends OooO0OO {
    private final Reference<C1817SJowARcXwM> mEmojiInputFilterReference;
    private final Reference<TextView> mViewRef;

    public C1819cWbN6pumKk(TextView textView, C1817SJowARcXwM sJowARcXwM) {
        this.mViewRef = new WeakReference(textView);
        this.mEmojiInputFilterReference = new WeakReference(sJowARcXwM);
    }

    public final void Wja3o2vx62() {
        InputFilter[] filters;
        TextView textView = this.mViewRef.get();
        InputFilter inputFilter = this.mEmojiInputFilterReference.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            int i = 0;
            int i2 = 0;
            while (i2 < filters.length) {
                if (filters[i2] != inputFilter) {
                    i2++;
                } else if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
                    if (text != null) {
                        eyd3OXAZgV.getClass();
                        i = text.length();
                    }
                    CharSequence OooO0OO = eyd3OXAZgV.OooO0OO(0, i, text, Integer.MAX_VALUE, 0);
                    if (text != OooO0OO) {
                        int selectionStart = Selection.getSelectionStart(OooO0OO);
                        int selectionEnd = Selection.getSelectionEnd(OooO0OO);
                        textView.setText(OooO0OO);
                        if (OooO0OO instanceof Spannable) {
                            Spannable spannable = (Spannable) OooO0OO;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
