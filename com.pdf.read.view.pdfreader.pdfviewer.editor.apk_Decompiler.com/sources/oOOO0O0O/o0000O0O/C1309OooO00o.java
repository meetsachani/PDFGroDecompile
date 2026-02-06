package oOOO0O0O.o0000o0o;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import oOOO0O0O.o000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0o.OooO00o  reason: case insensitive filesystem */
public final class C1309OooO00o {
    private final Layout.Alignment alignment;
    private final int breakStrategy;
    private final TextUtils.TruncateAt ellipsize;
    private final int ellipsizedWidth;
    private final int end;
    private final int hyphenationFrequency;
    private final boolean includePadding;
    private final int justificationMode;
    private final int[] leftIndents;
    private final float lineSpacingExtra;
    private final float lineSpacingMultiplier;
    private final int maxLines;
    private final TextPaint paint;
    private final int[] rightIndents;
    private final int start = 0;
    private final CharSequence text;
    private final TextDirectionHeuristic textDir;
    private final boolean useFallbackLineSpacing;
    private final int width;

    public C1309OooO00o(CharSequence charSequence, int i, Wja3o2vx62 wja3o2vx62, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment2, int i3, TextUtils.TruncateAt truncateAt, int i4, float f, float f2, int i5, boolean z, boolean z2, int i6, int i7, int[] iArr, int[] iArr2) {
        int i8 = i;
        int i9 = i2;
        Layout.Alignment alignment3 = alignment2;
        int i10 = i3;
        int i11 = i4;
        float f3 = f;
        C8255OooO0o0.OooOOO0(charSequence, "text");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "paint");
        C8255OooO0o0.OooOOO0(alignment3, "alignment");
        this.text = charSequence;
        this.end = i8;
        this.paint = wja3o2vx62;
        this.width = i9;
        this.textDir = textDirectionHeuristic;
        this.alignment = alignment3;
        this.maxLines = i10;
        this.ellipsize = truncateAt;
        this.ellipsizedWidth = i11;
        this.lineSpacingMultiplier = f3;
        this.lineSpacingExtra = f2;
        this.justificationMode = i5;
        this.includePadding = z;
        this.useFallbackLineSpacing = z2;
        this.breakStrategy = i6;
        this.hyphenationFrequency = i7;
        this.leftIndents = iArr;
        this.rightIndents = iArr2;
        if (i8 >= 0) {
            int length = charSequence.length();
            if (i8 < 0 || i8 > length) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (i10 < 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (i9 < 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (i11 < 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            } else if (f3 < 0.0f) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final int BsUTWEAMAI() {
        return this.end;
    }

    public final int DxDJysLV5r() {
        return this.ellipsizedWidth;
    }

    public final Layout.Alignment HISPj7KHQ7() {
        return this.alignment;
    }

    public final boolean OooO() {
        return this.useFallbackLineSpacing;
    }

    public final float OooO00o() {
        return this.lineSpacingExtra;
    }

    public final float OooO0O0() {
        return this.lineSpacingMultiplier;
    }

    public final int OooO0OO() {
        return this.maxLines;
    }

    public final TextPaint OooO0Oo() {
        return this.paint;
    }

    public final int OooO0o() {
        return this.start;
    }

    public final int[] OooO0o0() {
        return this.rightIndents;
    }

    public final CharSequence OooO0oO() {
        return this.text;
    }

    public final TextDirectionHeuristic OooO0oo() {
        return this.textDir;
    }

    public final int OooOO0() {
        return this.width;
    }

    public final int[] OyIbF7L6XB() {
        return this.leftIndents;
    }

    public final int R7N8DF4OVS() {
        return this.hyphenationFrequency;
    }

    public final int SJowARcXwM() {
        return this.justificationMode;
    }

    public final int Wja3o2vx62() {
        return this.breakStrategy;
    }

    public final boolean cWbN6pumKk() {
        return this.includePadding;
    }

    public final TextUtils.TruncateAt eyd3OXAZgV() {
        return this.ellipsize;
    }
}
