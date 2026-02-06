package kotlin.random;

import java.util.Random;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOo0.C8290DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

final class KotlinRandom extends Random {
    @NotNull
    private static final C8290DxDJysLV5r Companion = new Object();
    private static final long serialVersionUID = 0;
    @NotNull
    private final HISPj7KHQ7 impl;
    private boolean seedInitialized;

    public KotlinRandom(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "impl");
        this.impl = hISPj7KHQ7;
    }

    @NotNull
    public final HISPj7KHQ7 getImpl() {
        return this.impl;
    }

    public int next(int i) {
        return this.impl.nextBits(i);
    }

    public boolean nextBoolean() {
        return this.impl.nextBoolean();
    }

    public void nextBytes(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "bytes");
        this.impl.nextBytes(bArr);
    }

    public double nextDouble() {
        return this.impl.nextDouble();
    }

    public float nextFloat() {
        return this.impl.nextFloat();
    }

    public int nextInt() {
        return this.impl.nextInt();
    }

    public long nextLong() {
        return this.impl.nextLong();
    }

    public void setSeed(long j) {
        if (!this.seedInitialized) {
            this.seedInitialized = true;
            return;
        }
        throw new UnsupportedOperationException("Setting seed is not supported.");
    }

    public int nextInt(int i) {
        return this.impl.nextInt(i);
    }
}
