package oOOO0O0O.o0000o;

import java.util.Locale;

/* renamed from: oOOO0O0O.o0000o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1290HISPj7KHQ7 {
    private final C1291Wja3o2vx62 wordIterator;

    public C1290HISPj7KHQ7(Locale locale, CharSequence charSequence) {
        this.wordIterator = new C1291Wja3o2vx62(charSequence, charSequence.length(), locale);
    }

    public final int HISPj7KHQ7(int i) {
        int i2;
        if (this.wordIterator.BsUTWEAMAI(this.wordIterator.SJowARcXwM(i))) {
            C1291Wja3o2vx62 wja3o2vx62 = this.wordIterator;
            wja3o2vx62.HISPj7KHQ7(i);
            i2 = i;
            while (i2 != -1 && (wja3o2vx62.cWbN6pumKk(i2) || !wja3o2vx62.BsUTWEAMAI(i2))) {
                i2 = wja3o2vx62.SJowARcXwM(i2);
            }
        } else {
            i2 = this.wordIterator.Wja3o2vx62(i);
        }
        return i2 == -1 ? i : i2;
    }

    public final int Wja3o2vx62(int i) {
        int i2;
        if (this.wordIterator.cWbN6pumKk(this.wordIterator.OyIbF7L6XB(i))) {
            C1291Wja3o2vx62 wja3o2vx62 = this.wordIterator;
            wja3o2vx62.HISPj7KHQ7(i);
            i2 = i;
            while (i2 != -1 && (!wja3o2vx62.cWbN6pumKk(i2) || wja3o2vx62.BsUTWEAMAI(i2))) {
                i2 = wja3o2vx62.OyIbF7L6XB(i2);
            }
        } else {
            i2 = this.wordIterator.eyd3OXAZgV(i);
        }
        return i2 == -1 ? i : i2;
    }
}
