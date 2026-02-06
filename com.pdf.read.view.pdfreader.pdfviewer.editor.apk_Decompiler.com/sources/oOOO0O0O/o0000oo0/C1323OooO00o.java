package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.OooO00o  reason: case insensitive filesystem */
public final class C1323OooO00o extends CharacterStyle {
    private final boolean isStrikethroughText;
    private final boolean isUnderlineText;

    public C1323OooO00o(boolean z, boolean z2) {
        this.isUnderlineText = z;
        this.isStrikethroughText = z2;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.setUnderlineText(this.isUnderlineText);
        textPaint.setStrikeThruText(this.isStrikethroughText);
    }
}
