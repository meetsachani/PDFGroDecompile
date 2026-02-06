package kotlin.random;

import java.io.Serializable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class Random$Default extends HISPj7KHQ7 implements Serializable {

    public static final class Serialized implements Serializable {
        @NotNull
        public static final Serialized INSTANCE = new Serialized();
        private static final long serialVersionUID = 0;

        private Serialized() {
        }

        private final Object readResolve() {
            return HISPj7KHQ7.Default;
        }
    }

    public /* synthetic */ Random$Default(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    private final Object writeReplace() {
        return Serialized.INSTANCE;
    }

    public int nextBits(int i) {
        return HISPj7KHQ7.defaultRandom.nextBits(i);
    }

    public boolean nextBoolean() {
        return HISPj7KHQ7.defaultRandom.nextBoolean();
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        return HISPj7KHQ7.defaultRandom.nextBytes(bArr);
    }

    public double nextDouble() {
        return HISPj7KHQ7.defaultRandom.nextDouble();
    }

    public float nextFloat() {
        return HISPj7KHQ7.defaultRandom.nextFloat();
    }

    public int nextInt() {
        return HISPj7KHQ7.defaultRandom.nextInt();
    }

    public long nextLong() {
        return HISPj7KHQ7.defaultRandom.nextLong();
    }

    private Random$Default() {
    }

    @NotNull
    public byte[] nextBytes(int i) {
        return HISPj7KHQ7.defaultRandom.nextBytes(i);
    }

    public double nextDouble(double d) {
        return HISPj7KHQ7.defaultRandom.nextDouble(d);
    }

    public int nextInt(int i) {
        return HISPj7KHQ7.defaultRandom.nextInt(i);
    }

    public long nextLong(long j) {
        return HISPj7KHQ7.defaultRandom.nextLong(j);
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "array");
        return HISPj7KHQ7.defaultRandom.nextBytes(bArr, i, i2);
    }

    public double nextDouble(double d, double d2) {
        return HISPj7KHQ7.defaultRandom.nextDouble(d, d2);
    }

    public int nextInt(int i, int i2) {
        return HISPj7KHQ7.defaultRandom.nextInt(i, i2);
    }

    public long nextLong(long j, long j2) {
        return HISPj7KHQ7.defaultRandom.nextLong(j, j2);
    }
}
