package oOOO0O0O.oO0oOOo0;

import java.util.Random;
import kotlin.random.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8291HISPj7KHQ7 extends HISPj7KHQ7 {
    public abstract Random getImpl();

    public int nextBits(int i) {
        return ((-i) >> 31) & (getImpl().nextInt() >>> (32 - i));
    }

    public boolean nextBoolean() {
        return getImpl().nextBoolean();
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        getImpl().nextBytes(bArr);
        return bArr;
    }

    public double nextDouble() {
        return getImpl().nextDouble();
    }

    public float nextFloat() {
        return getImpl().nextFloat();
    }

    public int nextInt() {
        return getImpl().nextInt();
    }

    public long nextLong() {
        return getImpl().nextLong();
    }

    public int nextInt(int i) {
        return getImpl().nextInt(i);
    }
}
