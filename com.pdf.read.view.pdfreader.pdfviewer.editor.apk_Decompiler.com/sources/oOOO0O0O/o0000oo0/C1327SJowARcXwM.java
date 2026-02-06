package oOOO0O0O.o0000oO0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C1327SJowARcXwM extends CharacterStyle {
    private final int color;
    private final float offsetX;
    private final float offsetY;
    private final float radius;

    public C1327SJowARcXwM(int i, float f, float f2, float f3) {
        this.color = i;
        this.offsetX = f;
        this.offsetY = f2;
        this.radius = f3;
    }

    public final void updateDrawState(TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(textPaint, "tp");
        textPaint.setShadowLayer(this.radius, this.offsetX, this.offsetY, this.color);
    }
}
