package oOOO0O0O.o0000oO0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1320BsUTWEAMAI implements LineHeightSpan {
    private final float lineHeight;

    public C1320BsUTWEAMAI(float f) {
        this.lineHeight = f;
    }

    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        C8255OooO0o0.OooOOO0(charSequence, "text");
        C8255OooO0o0.OooOOO0(fontMetricsInt, "fontMetricsInt");
        int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
        if (i5 > 0) {
            int ceil = (int) ((float) Math.ceil((double) this.lineHeight));
            int ceil2 = (int) Math.ceil(((double) fontMetricsInt.descent) * ((double) ((((float) ceil) * 1.0f) / ((float) i5))));
            fontMetricsInt.descent = ceil2;
            fontMetricsInt.ascent = ceil2 - ceil;
        }
    }
}
