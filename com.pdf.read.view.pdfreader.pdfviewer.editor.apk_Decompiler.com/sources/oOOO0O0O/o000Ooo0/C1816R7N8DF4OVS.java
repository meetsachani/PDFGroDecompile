package oOOO0O0O.o000ooO0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import oOOO0O0O.o000oo0o.C1772OooO0oO;

/* renamed from: oOOO0O0O.o000ooO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1816R7N8DF4OVS extends InputConnectionWrapper {
    private final C1806BsUTWEAMAI mEmojiCompatDeleteHelper;
    private final TextView mTextView;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o000ooO0.BsUTWEAMAI] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1816R7N8DF4OVS(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        ? obj = new Object();
        this.mTextView = textView;
        this.mEmojiCompatDeleteHelper = obj;
        if (C1772OooO0oO.cWbN6pumKk()) {
            C1772OooO0oO.eyd3OXAZgV().OooO0o(editorInfo);
        }
    }

    public final boolean deleteSurroundingText(int i, int i2) {
        C1806BsUTWEAMAI bsUTWEAMAI = this.mEmojiCompatDeleteHelper;
        Editable editableText = this.mTextView.getEditableText();
        bsUTWEAMAI.getClass();
        return C1806BsUTWEAMAI.HISPj7KHQ7(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        C1806BsUTWEAMAI bsUTWEAMAI = this.mEmojiCompatDeleteHelper;
        Editable editableText = this.mTextView.getEditableText();
        bsUTWEAMAI.getClass();
        return C1806BsUTWEAMAI.HISPj7KHQ7(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
