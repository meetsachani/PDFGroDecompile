package oOOO0O0O.oO0oOO0O;

import java.util.NoSuchElementException;
import oOOO0O0O.oO0oO0.C8187OooOo0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOO0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8246BsUTWEAMAI extends C8187OooOo0O {
    @NotNull
    private final long[] array;
    private int index;

    public C8246BsUTWEAMAI(long[] jArr) {
        C8255OooO0o0.OooOOO0(jArr, "array");
        this.array = jArr;
    }

    public final long HISPj7KHQ7() {
        try {
            long[] jArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }
}
