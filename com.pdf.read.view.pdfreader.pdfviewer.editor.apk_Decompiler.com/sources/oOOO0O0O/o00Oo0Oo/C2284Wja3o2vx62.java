package oOOO0O0O.o00OO0oO;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00.HISPj7KHQ7;
import oOOO0O0O.o00O00.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OO0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2284Wja3o2vx62 {
    private static final int BASE_ROW = 15;
    private static final int SCREEN_CHARWIDTH = 32;
    private int captionMode;
    private int captionRowCount;
    private final StringBuilder captionStringBuilder = new StringBuilder();
    private final List<C2278HISPj7KHQ7> cueStyles = new ArrayList();
    /* access modifiers changed from: private */
    public int indent;
    private final List<SpannableString> rolledUpCaptions = new ArrayList();
    /* access modifiers changed from: private */
    public int row;
    /* access modifiers changed from: private */
    public int tabOffset;

    public C2284Wja3o2vx62(int i, int i2) {
        OooO00o(i);
        this.captionRowCount = i2;
    }

    public final void BsUTWEAMAI(char c) {
        if (this.captionStringBuilder.length() < 32) {
            this.captionStringBuilder.append(c);
        }
    }

    public final void OooO00o(int i) {
        this.captionMode = i;
        this.cueStyles.clear();
        this.rolledUpCaptions.clear();
        this.captionStringBuilder.setLength(0);
        this.row = 15;
        this.indent = 0;
        this.tabOffset = 0;
    }

    public final void OooO0O0() {
        this.rolledUpCaptions.add(SJowARcXwM());
        this.captionStringBuilder.setLength(0);
        this.cueStyles.clear();
        int min = Math.min(this.captionRowCount, this.row);
        while (this.rolledUpCaptions.size() >= min) {
            this.rolledUpCaptions.remove(0);
        }
    }

    public final void OooO0OO(int i) {
        this.captionMode = i;
    }

    public final void OooO0Oo(int i) {
        this.captionRowCount = i;
    }

    public final void OooO0o0(int i, boolean z) {
        this.cueStyles.add(new C2278HISPj7KHQ7(i, z, this.captionStringBuilder.length()));
    }

    public final boolean OyIbF7L6XB() {
        return this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0;
    }

    public final void R7N8DF4OVS() {
        int length = this.captionStringBuilder.length();
        if (length > 0) {
            this.captionStringBuilder.delete(length - 1, length);
            int size = this.cueStyles.size() - 1;
            while (size >= 0) {
                C2278HISPj7KHQ7 hISPj7KHQ7 = this.cueStyles.get(size);
                int i = hISPj7KHQ7.eyd3OXAZgV;
                if (i == length) {
                    hISPj7KHQ7.eyd3OXAZgV = i - 1;
                    size--;
                } else {
                    return;
                }
            }
        }
    }

    public final SpannableString SJowARcXwM() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.captionStringBuilder);
        int length = spannableStringBuilder.length();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        while (i5 < this.cueStyles.size()) {
            C2278HISPj7KHQ7 hISPj7KHQ7 = this.cueStyles.get(i5);
            boolean z2 = hISPj7KHQ7.Wja3o2vx62;
            int i7 = hISPj7KHQ7.HISPj7KHQ7;
            if (i7 != 8) {
                z = i7 == 7;
                if (i7 != 7) {
                    i4 = C2286eyd3OXAZgV.STYLE_COLORS[i7];
                }
            }
            int i8 = hISPj7KHQ7.eyd3OXAZgV;
            i5++;
            if (i8 != (i5 < this.cueStyles.size() ? this.cueStyles.get(i5).eyd3OXAZgV : length)) {
                if (i != -1 && !z2) {
                    OooOOO0.OooOOO0(spannableStringBuilder, i, i8, 33);
                    i = -1;
                } else if (i == -1 && z2) {
                    i = i8;
                }
                if (i2 != -1 && !z) {
                    OooOOO0.OooOO0(2, spannableStringBuilder, i2, i8, 33);
                    i2 = -1;
                } else if (i2 == -1 && z) {
                    i2 = i8;
                }
                if (i4 != i3) {
                    if (i3 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, i8, 33);
                    }
                    i6 = i8;
                    i3 = i4;
                }
            }
        }
        if (!(i == -1 || i == length)) {
            OooOOO0.OooOOO0(spannableStringBuilder, i, length, 33);
        }
        if (!(i2 == -1 || i2 == length)) {
            OooOOO0.OooOO0(2, spannableStringBuilder, i2, length, 33);
        }
        if (!(i6 == length || i3 == -1)) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final Wja3o2vx62 cWbN6pumKk(int i) {
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 0; i2 < this.rolledUpCaptions.size(); i2++) {
            spannableStringBuilder.append(this.rolledUpCaptions.get(i2));
            spannableStringBuilder.append(10);
        }
        spannableStringBuilder.append(SJowARcXwM());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i3 = this.indent + this.tabOffset;
        int length = (32 - i3) - spannableStringBuilder.length();
        int i4 = i3 - length;
        if (i == Integer.MIN_VALUE) {
            i = (this.captionMode != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.captionMode != 2 || i4 <= 0) ? 0 : 2 : 1;
        }
        if (i != 1) {
            if (i == 2) {
                i3 = 32 - length;
            }
            f = ((((float) i3) / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        int i5 = this.row;
        if (i5 > 7) {
            i5 -= 17;
        } else if (this.captionMode == 1) {
            i5 -= this.captionRowCount - 1;
        }
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        hISPj7KHQ7.OooO0o(spannableStringBuilder);
        hISPj7KHQ7.OooO0oO(Layout.Alignment.ALIGN_NORMAL);
        hISPj7KHQ7.SJowARcXwM((float) i5, 1);
        hISPj7KHQ7.OooO0O0(f);
        hISPj7KHQ7.OooO0OO(i);
        return hISPj7KHQ7.HISPj7KHQ7();
    }
}
