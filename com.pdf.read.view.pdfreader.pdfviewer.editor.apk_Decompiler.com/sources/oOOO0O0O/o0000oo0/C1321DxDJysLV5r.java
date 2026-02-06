package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1321DxDJysLV5r extends MetricAffectingSpan {
    private final float letterSpacing;

    public C1321DxDJysLV5r(float f) {
        this.letterSpacing = f;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX != 0.0f) {
            textPaint.setLetterSpacing(this.letterSpacing / textScaleX);
        }
    }

    public final void updateMeasureState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        float textScaleX = textPaint.getTextScaleX() * textPaint.getTextSize();
        if (textScaleX != 0.0f) {
            textPaint.setLetterSpacing(this.letterSpacing / textScaleX);
        }
    }
}
