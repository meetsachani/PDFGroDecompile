package oOOO0O0O.o0000Oo0;

import java.text.BreakIterator;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends C1219HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static Wja3o2vx62 instance;
    private BreakIterator impl;

    public Wja3o2vx62(Locale locale) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance(locale);
        C8255OooO0o0.OooOO0o(characterInstance, "getCharacterInstance(locale)");
        this.impl = characterInstance;
    }

    public final int[] DxDJysLV5r(int i) {
        int length = eyd3OXAZgV().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        do {
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            } else if (!breakIterator.isBoundary(i)) {
                BreakIterator breakIterator2 = this.impl;
                if (breakIterator2 != null) {
                    i = breakIterator2.preceding(i);
                } else {
                    C8255OooO0o0.Ooooo00("impl");
                    throw null;
                }
            } else {
                BreakIterator breakIterator3 = this.impl;
                if (breakIterator3 != null) {
                    int preceding = breakIterator3.preceding(i);
                    if (preceding == -1) {
                        return null;
                    }
                    return Wja3o2vx62(preceding, i);
                }
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            }
        } while (i != -1);
        return null;
    }

    public final int[] HISPj7KHQ7(int i) {
        int length = eyd3OXAZgV().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        do {
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            } else if (!breakIterator.isBoundary(i)) {
                BreakIterator breakIterator2 = this.impl;
                if (breakIterator2 != null) {
                    i = breakIterator2.following(i);
                } else {
                    C8255OooO0o0.Ooooo00("impl");
                    throw null;
                }
            } else {
                BreakIterator breakIterator3 = this.impl;
                if (breakIterator3 != null) {
                    int following = breakIterator3.following(i);
                    if (following == -1) {
                        return null;
                    }
                    return Wja3o2vx62(i, following);
                }
                C8255OooO0o0.Ooooo00("impl");
                throw null;
            }
        } while (i != -1);
        return null;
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
