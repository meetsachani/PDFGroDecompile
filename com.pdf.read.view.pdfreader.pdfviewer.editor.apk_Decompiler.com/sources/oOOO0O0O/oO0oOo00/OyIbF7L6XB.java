package oOOO0O0O.oO0oOo00;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class OyIbF7L6XB implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private static final SJowARcXwM State = new Object();
    private int delimiterLength;
    private int delimiterStartIndex;
    private int state;
    @NotNull
    private final CharSequence string;
    private int tokenStartIndex;

    public OyIbF7L6XB(CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "string");
        this.string = charSequence;
    }

    public final boolean hasNext() {
        int i;
        int i2 = this.state;
        if (i2 != 0) {
            return i2 == 1;
        }
        int i3 = 2;
        if (this.delimiterLength < 0) {
            this.state = 2;
            return false;
        }
        int length = this.string.length();
        int i4 = this.tokenStartIndex;
        int length2 = this.string.length();
        while (true) {
            if (i4 >= length2) {
                i3 = -1;
                break;
            }
            char charAt = this.string.charAt(i4);
            if (charAt != 10 && charAt != 13) {
                i4++;
            } else if (!(charAt == 13 && (i = i4 + 1) < this.string.length() && this.string.charAt(i) == 10)) {
                i3 = 1;
            }
        }
        i3 = 1;
        length = i4;
        this.state = 1;
        this.delimiterLength = i3;
        this.delimiterStartIndex = length;
        return true;
    }

    public final Object next() {
        if (hasNext()) {
            this.state = 0;
            int i = this.delimiterStartIndex;
            int i2 = this.tokenStartIndex;
            this.tokenStartIndex = this.delimiterLength + i;
            return this.string.subSequence(i2, i).toString();
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
