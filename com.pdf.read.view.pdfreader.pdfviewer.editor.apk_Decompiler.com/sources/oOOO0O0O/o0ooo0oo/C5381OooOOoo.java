package oOOO0O0O.o0Ooo0oO;

import com.google.common.base.Wja3o2vx62;
import oOOO0O0O.o0OO.SJowARcXwM;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOOoo  reason: case insensitive filesystem */
public final class C5381OooOOoo extends Wja3o2vx62 {
    public final C5393SJowARcXwM o0000OO;
    public final CharSequence o0000OO0;
    public final boolean o0000OOO;
    public int o0000OOo = 0;
    public final /* synthetic */ SJowARcXwM o0000Oo;
    public int o0000Oo0;

    public C5381OooOOoo(SJowARcXwM sJowARcXwM, C5383OooOo0 oooOo0, CharSequence charSequence) {
        this.o0000Oo = sJowARcXwM;
        this.o0000OO = oooOo0.trimmer;
        this.o0000OOO = oooOo0.omitEmptyStrings;
        this.o0000Oo0 = oooOo0.limit;
        this.o0000OO0 = charSequence;
    }

    public final Object HISPj7KHQ7() {
        CharSequence charSequence;
        int i;
        int i2 = this.o0000OOo;
        while (true) {
            int i3 = this.o0000OOo;
            if (i3 != -1) {
                charSequence = this.o0000OO0;
                int Wja3o2vx62 = ((C5393SJowARcXwM) this.o0000Oo.o0000OO).Wja3o2vx62(charSequence, i3);
                if (Wja3o2vx62 == -1) {
                    Wja3o2vx62 = charSequence.length();
                    this.o0000OOo = -1;
                } else {
                    this.o0000OOo = Wja3o2vx62 + 1;
                }
                int i4 = this.o0000OOo;
                if (i4 == i2) {
                    int i5 = i4 + 1;
                    this.o0000OOo = i5;
                    if (i5 > charSequence.length()) {
                        this.o0000OOo = -1;
                    }
                } else {
                    while (true) {
                        C5393SJowARcXwM sJowARcXwM = this.o0000OO;
                        if (i2 < Wja3o2vx62 && sJowARcXwM.eyd3OXAZgV(charSequence.charAt(i2))) {
                            i2++;
                        }
                    }
                    while (i > i2 && sJowARcXwM.eyd3OXAZgV(charSequence.charAt(i - 1))) {
                        Wja3o2vx62 = i - 1;
                    }
                    if (!this.o0000OOO || i2 != i) {
                        int i6 = this.o0000Oo0;
                    } else {
                        i2 = this.o0000OOo;
                    }
                }
            } else {
                Wja3o2vx62();
                return null;
            }
        }
        int i62 = this.o0000Oo0;
        if (i62 == 1) {
            i = charSequence.length();
            this.o0000OOo = -1;
            while (i > i2 && sJowARcXwM.eyd3OXAZgV(charSequence.charAt(i - 1))) {
                i--;
            }
        } else {
            this.o0000Oo0 = i62 - 1;
        }
        return charSequence.subSequence(i2, i).toString();
    }
}
