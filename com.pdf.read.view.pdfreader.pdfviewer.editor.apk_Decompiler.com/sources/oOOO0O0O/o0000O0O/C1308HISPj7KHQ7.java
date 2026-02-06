package oOOO0O0O.o0000o0o;

import java.text.CharacterIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1308HISPj7KHQ7 implements CharacterIterator {
    private final CharSequence charSequence;
    private final int end;
    private int index;
    private final int start = 0;

    public C1308HISPj7KHQ7(CharSequence charSequence2, int i) {
        C8255OooO0o0.OooOOO0(charSequence2, "charSequence");
        this.charSequence = charSequence2;
        this.end = i;
        this.index = 0;
    }

    public final Object clone() {
        try {
            Object clone = super.clone();
            C8255OooO0o0.OooOO0o(clone, "{\n            @Suppress(…  super.clone()\n        }");
            return clone;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final char current() {
        int i = this.index;
        if (i == this.end) {
            return 65535;
        }
        return this.charSequence.charAt(i);
    }

    public final char first() {
        this.index = this.start;
        return current();
    }

    public final int getBeginIndex() {
        return this.start;
    }

    public final int getEndIndex() {
        return this.end;
    }

    public final int getIndex() {
        return this.index;
    }

    public final char last() {
        int i = this.start;
        int i2 = this.end;
        if (i == i2) {
            this.index = i2;
            return 65535;
        }
        int i3 = i2 - 1;
        this.index = i3;
        return this.charSequence.charAt(i3);
    }

    public final char next() {
        int i = this.index + 1;
        this.index = i;
        int i2 = this.end;
        if (i < i2) {
            return this.charSequence.charAt(i);
        }
        this.index = i2;
        return 65535;
    }

    public final char previous() {
        int i = this.index;
        if (i <= this.start) {
            return 65535;
        }
        int i2 = i - 1;
        this.index = i2;
        return this.charSequence.charAt(i2);
    }

    public final char setIndex(int i) {
        int i2 = this.start;
        if (i > this.end || i2 > i) {
            throw new IllegalArgumentException("invalid position");
        }
        this.index = i;
        return current();
    }
}
