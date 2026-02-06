package oOOO0O0O.o0000oO0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1329cWbN6pumKk extends ReplacementSpan {
    private Paint.FontMetricsInt fontMetrics;
    private final float height;
    private int heightPx;
    private final int heightUnit;
    private boolean isLaidOut;
    private final float pxPerSp;
    private final int verticalAlign;
    private final float width;
    private int widthPx;
    private final int widthUnit;

    public final int DxDJysLV5r() {
        if (this.isLaidOut) {
            return this.widthPx;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    public final Paint.FontMetricsInt HISPj7KHQ7() {
        Paint.FontMetricsInt fontMetricsInt = this.fontMetrics;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        C8255OooO0o0.Ooooo00("fontMetrics");
        throw null;
    }

    public final int Wja3o2vx62() {
        if (this.isLaidOut) {
            return this.heightPx;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.".toString());
    }

    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        C8255OooO0o0.OooOOO0(paint, "paint");
    }

    public final int eyd3OXAZgV() {
        return this.verticalAlign;
    }

    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        double ceil;
        C8255OooO0o0.OooOOO0(paint, "paint");
        this.isLaidOut = true;
        float textSize = paint.getTextSize();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        C8255OooO0o0.OooOO0o(fontMetricsInt2, "paint.fontMetricsInt");
        this.fontMetrics = fontMetricsInt2;
        if (HISPj7KHQ7().descent > HISPj7KHQ7().ascent) {
            int i3 = this.widthUnit;
            if (i3 == 0) {
                f = this.width * this.pxPerSp;
            } else if (i3 == 1) {
                f = this.width * textSize;
            } else {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            this.widthPx = (int) ((float) Math.ceil((double) f));
            int i4 = this.heightUnit;
            if (i4 == 0) {
                ceil = Math.ceil((double) (this.height * this.pxPerSp));
            } else if (i4 == 1) {
                ceil = Math.ceil((double) (this.height * textSize));
            } else {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            this.heightPx = (int) ((float) ceil);
            if (fontMetricsInt != null) {
                fontMetricsInt.ascent = HISPj7KHQ7().ascent;
                fontMetricsInt.descent = HISPj7KHQ7().descent;
                fontMetricsInt.leading = HISPj7KHQ7().leading;
                switch (this.verticalAlign) {
                    case 0:
                        if (fontMetricsInt.ascent > (-Wja3o2vx62())) {
                            fontMetricsInt.ascent = -Wja3o2vx62();
                            break;
                        }
                        break;
                    case 1:
                    case 4:
                        if (Wja3o2vx62() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                            fontMetricsInt.descent = Wja3o2vx62() + fontMetricsInt.ascent;
                            break;
                        }
                        break;
                    case 2:
                    case 5:
                        if (fontMetricsInt.ascent > fontMetricsInt.descent - Wja3o2vx62()) {
                            fontMetricsInt.ascent = fontMetricsInt.descent - Wja3o2vx62();
                            break;
                        }
                        break;
                    case 3:
                    case 6:
                        if (fontMetricsInt.descent - fontMetricsInt.ascent < Wja3o2vx62()) {
                            int Wja3o2vx62 = fontMetricsInt.ascent - ((Wja3o2vx62() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                            fontMetricsInt.ascent = Wja3o2vx62;
                            fontMetricsInt.descent = Wja3o2vx62() + Wja3o2vx62;
                            break;
                        }
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown verticalAlign.");
                }
                fontMetricsInt.top = Math.min(HISPj7KHQ7().top, fontMetricsInt.ascent);
                fontMetricsInt.bottom = Math.max(HISPj7KHQ7().bottom, fontMetricsInt.descent);
            }
            return DxDJysLV5r();
        }
        throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.".toString());
    }
}
