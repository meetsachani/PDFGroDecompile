package oOOO0O0O.o0000oO0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1326R7N8DF4OVS implements LineHeightSpan {
    private int ascent;
    private int descent;
    private final int endIndex;
    private int firstAscent;
    private int firstAscentDiff;
    private int lastDescent;
    private int lastDescentDiff;
    private final float lineHeight;
    private final int startIndex = 0;
    private final int topPercentage;
    private final boolean trimFirstLineTop;
    private final boolean trimLastLineBottom;

    public C1326R7N8DF4OVS(float f, int i, boolean z, boolean z2, int i2) {
        this.lineHeight = f;
        this.endIndex = i;
        this.trimFirstLineTop = z;
        this.trimLastLineBottom = z2;
        this.topPercentage = i2;
        if ((i2 < 0 || i2 >= 101) && i2 != -1) {
            throw new IllegalStateException("topRatio should be in [0..100] range or -1".toString());
        }
    }

    public final int HISPj7KHQ7() {
        return this.firstAscentDiff;
    }

    public final int Wja3o2vx62() {
        return this.lastDescentDiff;
    }

    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        C8255OooO0o0.OooOOO0(charSequence, "text");
        C8255OooO0o0.OooOOO0(fontMetricsInt, "fontMetricsInt");
        if (fontMetricsInt.descent - fontMetricsInt.ascent > 0) {
            boolean z = false;
            boolean z2 = i == this.startIndex;
            if (i2 == this.endIndex) {
                z = true;
            }
            if (!z2 || !z || !this.trimFirstLineTop || !this.trimLastLineBottom) {
                if (z2) {
                    int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
                    int ceil = (int) ((float) Math.ceil((double) this.lineHeight));
                    int i6 = ceil - i5;
                    int i7 = this.topPercentage;
                    if (i7 == -1) {
                        i7 = (int) ((Math.abs((float) fontMetricsInt.ascent) / ((float) (fontMetricsInt.descent - fontMetricsInt.ascent))) * 100.0f);
                    }
                    int ceil2 = (int) ((float) (i6 <= 0 ? Math.ceil((double) (((float) (i6 * i7)) / 100.0f)) : Math.ceil((double) (((float) ((100 - i7) * i6)) / 100.0f))));
                    int i8 = fontMetricsInt.descent;
                    int i9 = ceil2 + i8;
                    this.descent = i9;
                    int i10 = i9 - ceil;
                    this.ascent = i10;
                    if (this.trimFirstLineTop) {
                        i10 = fontMetricsInt.ascent;
                    }
                    this.firstAscent = i10;
                    if (this.trimLastLineBottom) {
                        i9 = i8;
                    }
                    this.lastDescent = i9;
                    this.firstAscentDiff = fontMetricsInt.ascent - i10;
                    this.lastDescentDiff = i9 - i8;
                }
                fontMetricsInt.ascent = z2 ? this.firstAscent : this.ascent;
                fontMetricsInt.descent = z ? this.lastDescent : this.descent;
            }
        }
    }
}
