package oOOO0O0O.oO0oOO0O;

import java.util.NoSuchElementException;
import oOOO0O0O.oO0oO0.C8186OooOo0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8268eyd3OXAZgV extends C8186OooOo0 {
    @NotNull
    private final int[] array;
    private int index;

    public C8268eyd3OXAZgV(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "array");
        this.array = iArr;
    }

    public final int HISPj7KHQ7() {
        try {
            int[] iArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }
}
