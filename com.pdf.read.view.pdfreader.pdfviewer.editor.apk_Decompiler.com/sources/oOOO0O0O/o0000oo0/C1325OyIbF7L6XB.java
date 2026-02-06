package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1325OyIbF7L6XB extends MetricAffectingSpan {
    private final float skewX;

    public C1325OyIbF7L6XB(float f) {
        this.skewX = f;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.setTextSkewX(textPaint.getTextSkewX() + this.skewX);
    }

    public final void updateMeasureState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.setTextSkewX(textPaint.getTextSkewX() + this.skewX);
    }
}
