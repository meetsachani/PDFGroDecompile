package oOOO0O0O.o0000Oo0;

import java.text.BreakIterator;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS extends C1219HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static R7N8DF4OVS instance;
    private BreakIterator impl;

    public R7N8DF4OVS(Locale locale) {
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        C8255OooO0o0.OooOO0o(wordInstance, "getWordInstance(locale)");
        this.impl = wordInstance;
    }

    public final int[] DxDJysLV5r(int i) {
        int length = eyd3OXAZgV().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && !OyIbF7L6XB(i - 1) && !SJowARcXwM(i)) {
            BreakIterator breakIterator = this.impl;
            if (breakIterator != null) {
                i = breakIterator.preceding(i);
                if (i == -1) {
                    return null;
                }
            } else {
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 != null) {
            int preceding = breakIterator2.preceding(i);
            if (preceding == -1 || !OyIbF7L6XB(preceding) || (preceding != 0 && OyIbF7L6XB(preceding - 1))) {
                return null;
            }
            return Wja3o2vx62(preceding, i);
        }
        C8255OooO0o0.Ooooo00("impl");
        throw null;
    }

    public final int[] HISPj7KHQ7(int i) {
        if (eyd3OXAZgV().length() <= 0 || i >= eyd3OXAZgV().length()) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (!OyIbF7L6XB(i) && (!OyIbF7L6XB(i) || (i != 0 && OyIbF7L6XB(i - 1)))) {
            BreakIterator breakIterator = this.impl;
            if (breakIterator != null) {
                i = breakIterator.following(i);
                if (i == -1) {
                    return null;
                }
            } else {
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 != null) {
            int following = breakIterator2.following(i);
            if (following == -1 || !SJowARcXwM(following)) {
                return null;
            }
            return Wja3o2vx62(i, following);
        }
        C8255OooO0o0.Ooooo00("impl");
        throw null;
    }

    public final boolean OyIbF7L6XB(int i) {
        if (i < 0 || i >= eyd3OXAZgV().length()) {
            return false;
        }
        return Character.isLetterOrDigit(eyd3OXAZgV().codePointAt(i));
    }

    public final boolean SJowARcXwM(int i) {
        return i > 0 && OyIbF7L6XB(i + -1) && (i == eyd3OXAZgV().length() || !OyIbF7L6XB(i));
    }

    public final void cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        this.HISPj7KHQ7 = str;
        BreakIterator breakIterator = this.impl;
        if (breakIterator != null) {
            breakIterator.setText(str);
        } else {
            C8255OooO0o0.Ooooo00("impl");
            throw null;
        }
    }
}
