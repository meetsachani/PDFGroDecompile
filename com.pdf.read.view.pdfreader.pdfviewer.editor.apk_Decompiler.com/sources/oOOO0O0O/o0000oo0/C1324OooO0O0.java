package oOOO0O0O.o0000oO0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.OooO0O0  reason: case insensitive filesystem */
public final class C1324OooO0O0 extends MetricAffectingSpan {
    private final Typeface typeface;

    public C1324OooO0O0(Typeface typeface2) {
        C8255OooO0o0.OooOOO0(typeface2, "typeface");
        this.typeface = typeface2;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "ds");
        textPaint.setTypeface(this.typeface);
    }

    public final void updateMeasureState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "paint");
        textPaint.setTypeface(this.typeface);
    }
}
