package oOOO0O0O.o0000o;

import java.text.BreakIterator;
import java.util.Locale;
import oOOO0O0O.o0000o0o.C1308HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1291Wja3o2vx62 {
    private static final int WINDOW_WIDTH = 50;
    private final CharSequence charSequence;
    private final int end;
    private final BreakIterator iterator;
    private final int start;

    public C1291Wja3o2vx62(CharSequence charSequence2, int i, Locale locale) {
        this.charSequence = charSequence2;
        if (charSequence2.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        } else if (i < 0 || i > charSequence2.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        } else {
            BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
            C8255OooO0o0.OooOO0o(wordInstance, "getWordInstance(locale)");
            this.iterator = wordInstance;
            this.start = Math.max(0, -50);
            this.end = Math.min(charSequence2.length(), i + 50);
            wordInstance.setText(new C1308HISPj7KHQ7(charSequence2, i));
        }
    }

    public final boolean BsUTWEAMAI(int i) {
        int i2 = this.start + 1;
        if (i > this.end || i2 > i) {
            return false;
        }
        return C8253OooO0Oo.OooOo0o(Character.codePointBefore(this.charSequence, i));
    }

    public final boolean DxDJysLV5r(int i) {
        return i <= this.end && this.start + 1 <= i && Character.isLetterOrDigit(Character.codePointBefore(this.charSequence, i));
    }

    public final void HISPj7KHQ7(int i) {
        int i2 = this.start;
        if (i > this.end || i2 > i) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Invalid offset: ", ". Valid range is [");
            OooOO0.append(this.start);
            OooOO0.append(" , ");
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0Oo(OooOO0, this.end, ']').toString());
        }
    }

    public final int OyIbF7L6XB(int i) {
        HISPj7KHQ7(i);
        return this.iterator.preceding(i);
    }

    public final boolean R7N8DF4OVS(int i) {
        return i < this.end && this.start <= i && Character.isLetterOrDigit(Character.codePointAt(this.charSequence, i));
    }

    public final int SJowARcXwM(int i) {
        HISPj7KHQ7(i);
        return this.iterator.following(i);
    }

    public final int Wja3o2vx62(int i) {
        HISPj7KHQ7(i);
        if (DxDJysLV5r(i)) {
            return (!this.iterator.isBoundary(i) || R7N8DF4OVS(i)) ? this.iterator.following(i) : i;
        }
        if (R7N8DF4OVS(i)) {
            return this.iterator.following(i);
        }
        return -1;
    }

    public final boolean cWbN6pumKk(int i) {
        int i2 = this.start;
        if (i >= this.end || i2 > i) {
            return false;
        }
        return C8253OooO0Oo.OooOo0o(Character.codePointAt(this.charSequence, i));
    }

    public final int eyd3OXAZgV(int i) {
        HISPj7KHQ7(i);
        if (R7N8DF4OVS(i)) {
            return (!this.iterator.isBoundary(i) || DxDJysLV5r(i)) ? this.iterator.preceding(i) : i;
        }
        if (DxDJysLV5r(i)) {
            return this.iterator.preceding(i);
        }
        return -1;
    }
}
