package oOOO0O0O.o0oOoOoo;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0oO  reason: case insensitive filesystem */
public final class C5632OooO0oO extends View.AccessibilityDelegate {
    public final /* synthetic */ C5633OooO0oo HISPj7KHQ7;

    public C5632OooO0oO(C5633OooO0oo oooO0oo) {
        this.HISPj7KHQ7 = oooO0oo;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        EditText editText = this.HISPj7KHQ7.textInputView.getEditText();
        if (editText != null) {
            accessibilityNodeInfo.setLabeledBy(editText);
        }
    }
}
