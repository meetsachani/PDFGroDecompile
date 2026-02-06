package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1322HISPj7KHQ7 extends MetricAffectingSpan {
    private final float multiplier;

    public C1322HISPj7KHQ7(float f) {
        this.multiplier = f;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.baselineShift += (int) ((float) Math.ceil((double) (textPaint.ascent() * this.multiplier)));
    }

    public final void updateMeasureState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.baselineShift += (int) ((float) Math.ceil((double) (textPaint.ascent() * this.multiplier)));
    }
}
