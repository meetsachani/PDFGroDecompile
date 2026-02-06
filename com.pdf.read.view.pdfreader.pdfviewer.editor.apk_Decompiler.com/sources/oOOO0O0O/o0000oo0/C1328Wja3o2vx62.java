package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1328Wja3o2vx62 extends MetricAffectingSpan {
    private final String fontFeatureSettings;

    public C1328Wja3o2vx62(String str) {
        this.fontFeatureSettings = str;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.setFontFeatureSettings(this.fontFeatureSettings);
    }

    public final void updateMeasureState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        textPaint.setFontFeatureSettings(this.fontFeatureSettings);
    }
}
