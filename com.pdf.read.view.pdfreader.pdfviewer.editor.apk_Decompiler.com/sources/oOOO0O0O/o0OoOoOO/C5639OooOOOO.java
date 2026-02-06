package oOOO0O0O.o0oOoOoo;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0oOoOoo.OooOOOO  reason: case insensitive filesystem */
public final class C5639OooOOOO extends C1565Wja3o2vx62 {
    private final TextInputLayout layout;

    public C5639OooOOOO(TextInputLayout textInputLayout) {
        this.layout = textInputLayout;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        EditText editText = this.layout.getEditText();
        Editable text = editText != null ? editText.getText() : null;
        CharSequence hint = this.layout.getHint();
        CharSequence error = this.layout.getError();
        CharSequence placeholderText = this.layout.getPlaceholderText();
        int counterMaxLength = this.layout.getCounterMaxLength();
        CharSequence counterOverflowDescription = this.layout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(text);
        boolean z = !isEmpty;
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(hint);
        boolean z4 = !this.layout.OooO0oO();
        boolean z5 = !TextUtils.isEmpty(error);
        if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
            z2 = false;
        }
        String charSequence = z3 ? hint.toString() : "";
        this.layout.startLayout.OooOOOO(r7n8df4ovs);
        if (z) {
            r7n8df4ovs.Oooooo(text);
        } else if (!TextUtils.isEmpty(charSequence)) {
            r7n8df4ovs.Oooooo(charSequence);
            if (z4 && placeholderText != null) {
                r7n8df4ovs.Oooooo(charSequence + ", " + placeholderText);
            }
        } else if (placeholderText != null) {
            r7n8df4ovs.Oooooo(placeholderText);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            r7n8df4ovs.Oooo0oO(charSequence);
            r7n8df4ovs.OooooO0(isEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        r7n8df4ovs.OoooO0(counterMaxLength);
        if (z2) {
            if (!z5) {
                error = counterOverflowDescription;
            }
            r7n8df4ovs.Oooo0O0(error);
        }
        TextView OooO0oo = this.layout.indicatorViewController.OooO0oo();
        if (OooO0oo != null) {
            r7n8df4ovs.Oooo0oo(OooO0oo);
        }
        this.layout.endLayout.OyIbF7L6XB().OooO0o0(r7n8df4ovs);
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        this.layout.endLayout.OyIbF7L6XB().OooO0o(accessibilityEvent);
    }
}
