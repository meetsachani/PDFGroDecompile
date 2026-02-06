package oOOO0O0O.o000ooO0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import oOOO0O0O.o000oo0o.C1772OooO0oO;
import oOOO0O0O.o000oo0o.OooO0OO;

/* renamed from: oOOO0O0O.o000ooO0.OooO0oO  reason: case insensitive filesystem */
public final class C1813OooO0oO implements TextWatcher {
    private final EditText mEditText;
    private int mEmojiReplaceStrategy = 0;
    private boolean mEnabled;
    private final boolean mExpectInitializedEmojiCompat;
    private OooO0OO mInitCallback;
    private int mMaxEmojiCount = Integer.MAX_VALUE;

    public C1813OooO0oO(EditText editText) {
        this.mEditText = editText;
        this.mExpectInitializedEmojiCompat = false;
        this.mEnabled = true;
    }

    public static void HISPj7KHQ7(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
            if (editableText == null) {
                length = 0;
            } else {
                eyd3OXAZgV.getClass();
                length = editableText.length();
            }
            eyd3OXAZgV.OooO0OO(0, length, editableText, Integer.MAX_VALUE, 0);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    public final void Wja3o2vx62(boolean z) {
        if (this.mEnabled != z) {
            if (this.mInitCallback != null) {
                C1772OooO0oO.eyd3OXAZgV().OooO0o0(this.mInitCallback);
            }
            this.mEnabled = z;
            if (z) {
                HISPj7KHQ7(this.mEditText, C1772OooO0oO.eyd3OXAZgV().BsUTWEAMAI());
            }
        }
    }

    public final void afterTextChanged(Editable editable) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.mEditText.isInEditMode() && this.mEnabled) {
            if ((this.mExpectInitializedEmojiCompat || C1772OooO0oO.cWbN6pumKk()) && i2 <= i3 && (charSequence instanceof Spannable)) {
                int BsUTWEAMAI = C1772OooO0oO.eyd3OXAZgV().BsUTWEAMAI();
                if (BsUTWEAMAI != 0) {
                    if (BsUTWEAMAI == 1) {
                        int i4 = i;
                        C1772OooO0oO.eyd3OXAZgV().OooO0OO(i4, i + i3, (Spannable) charSequence, this.mMaxEmojiCount, this.mEmojiReplaceStrategy);
                        return;
                    } else if (BsUTWEAMAI != 3) {
                        return;
                    }
                }
                C1772OooO0oO eyd3OXAZgV = C1772OooO0oO.eyd3OXAZgV();
                if (this.mInitCallback == null) {
                    this.mInitCallback = new OooO0o(this.mEditText);
                }
                eyd3OXAZgV.OooO0Oo(this.mInitCallback);
            }
        }
    }
}
