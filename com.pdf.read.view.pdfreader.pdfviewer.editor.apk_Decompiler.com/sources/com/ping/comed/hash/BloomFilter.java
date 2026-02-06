package com.ping.comed.hash;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.ooOOoOOo.C9977BsUTWEAMAI;

public final class BloomFilter<T> implements OooOO0O, Serializable {
    private static final Strategy DEFAULT_STRATEGY = getDefaultStrategyFromSystemProperty();
    static final String USE_MITZ32_PROPERTY = "com.ping.comed.hash.BloomFilter.useMitz32";
    /* access modifiers changed from: private */
    public final C9977BsUTWEAMAI bits;
    /* access modifiers changed from: private */
    public final Funnel<T> funnel;
    /* access modifiers changed from: private */
    public final int numHashFunctions;
    /* access modifiers changed from: private */
    public final Strategy strategy;

    public static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = bloomFilter.bits.Wja3o2vx62;
            this.numHashFunctions = bloomFilter.numHashFunctions;
            this.funnel = bloomFilter.funnel;
            this.strategy = bloomFilter.strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new C9977BsUTWEAMAI(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    public interface Strategy extends Serializable {
        <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI);

        int ordinal();

        <T> boolean put(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI);
    }

    private BloomFilter(C9977BsUTWEAMAI bsUTWEAMAI, int i, Funnel<T> funnel2, Strategy strategy2) {
        boolean z = false;
        C6887OooO0oo.OooOO0O(i > 0, "numHashFunctions (%s) must be > 0", Integer.valueOf(i));
        C6887OooO0oo.OooOO0O(i <= 255 ? true : z, "numHashFunctions (%s) must be <= 255", Integer.valueOf(i));
        bsUTWEAMAI.getClass();
        this.bits = bsUTWEAMAI;
        this.numHashFunctions = i;
        funnel2.getClass();
        this.funnel = funnel2;
        strategy2.getClass();
        this.strategy = strategy2;
    }

    public static <T> BloomFilter<T> create(Funnel<T> funnel2, int i) {
        return create(funnel2, i, 0.03d);
    }

    public static Strategy getDefaultStrategyFromSystemProperty() {
        return Boolean.parseBoolean(System.getProperty(USE_MITZ32_PROPERTY)) ? BloomFilterStrategies.MURMUR128_MITZ_32 : BloomFilterStrategies.MURMUR128_MITZ_64;
    }

    public static long optimalNumOfBits(long j, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        double d2 = (double) (-j);
        double log = Math.log(d);
        Double.isNaN(d2);
        return (long) (C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, log) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    public static int optimalNumOfHashFunctions(long j, long j2) {
        double d = (double) (j2 / j);
        double log = Math.log(2.0d);
        Double.isNaN(d);
        return Math.max(1, (int) Math.round(C2371HISPj7KHQ7.HISPj7KHQ7(d, d, d, log)));
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Deprecated
    public boolean apply(T t) {
        return mightContain(t);
    }

    public long bitSize() {
        return ((long) this.bits.Wja3o2vx62.length) * 64;
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(new C9977BsUTWEAMAI((long[]) this.bits.Wja3o2vx62.clone()), this.numHashFunctions, this.funnel, this.strategy);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BloomFilter)) {
            return false;
        }
        BloomFilter bloomFilter = (BloomFilter) obj;
        return this.numHashFunctions == bloomFilter.numHashFunctions && this.funnel.equals(bloomFilter.funnel) && this.bits.equals(bloomFilter.bits) && this.strategy.equals(bloomFilter.strategy);
    }

    public double expectedFpp() {
        double d = (double) this.bits.HISPj7KHQ7;
        double bitSize = (double) bitSize();
        Double.isNaN(d);
        Double.isNaN(bitSize);
        Double.isNaN(d);
        Double.isNaN(bitSize);
        Double.isNaN(d);
        Double.isNaN(bitSize);
        return Math.pow(d / bitSize, (double) this.numHashFunctions);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.numHashFunctions), this.funnel, this.strategy, this.bits});
    }

    public boolean isCompatible(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        return this != bloomFilter && this.numHashFunctions == bloomFilter.numHashFunctions && bitSize() == bloomFilter.bitSize() && this.strategy.equals(bloomFilter.strategy) && this.funnel.equals(bloomFilter.funnel);
    }

    public boolean mightContain(T t) {
        return this.strategy.mightContain(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public boolean put(T t) {
        return this.strategy.put(t, this.funnel, this.numHashFunctions, this.bits);
    }

    public void putAll(BloomFilter<T> bloomFilter) {
        bloomFilter.getClass();
        boolean z = true;
        C6887OooO0oo.OooOO0(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i = this.numHashFunctions;
        C6887OooO0oo.OooOO0O(i == bloomFilter.numHashFunctions, "BloomFilters must have the same number of hash functions (%s != %s)", Integer.valueOf(i), Integer.valueOf(bloomFilter.numHashFunctions));
        C6887OooO0oo.OooOO0O(bitSize() == bloomFilter.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", Long.valueOf(bitSize()), Long.valueOf(bloomFilter.bitSize()));
        C6887OooO0oo.OooOO0O(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
        C6887OooO0oo.OooOO0O(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
        C9977BsUTWEAMAI bsUTWEAMAI = this.bits;
        C9977BsUTWEAMAI bsUTWEAMAI2 = bloomFilter.bits;
        long[] jArr = bsUTWEAMAI.Wja3o2vx62;
        if (jArr.length != bsUTWEAMAI2.Wja3o2vx62.length) {
            z = false;
        }
        Integer valueOf = Integer.valueOf(jArr.length);
        long[] jArr2 = bsUTWEAMAI2.Wja3o2vx62;
        C6887OooO0oo.OooOO0O(z, "BitArrays must be of equal length (%s != %s)", valueOf, Integer.valueOf(jArr2.length));
        bsUTWEAMAI.HISPj7KHQ7 = 0;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long j = jArr[i2] | jArr2[i2];
            jArr[i2] = j;
            bsUTWEAMAI.HISPj7KHQ7 += (long) Long.bitCount(j);
        }
    }

    public static <T> BloomFilter<T> create(Funnel<T> funnel2, int i, double d) {
        return create(funnel2, i, d, DEFAULT_STRATEGY);
    }

    public static <T> BloomFilter<T> create(Funnel<T> funnel2, int i, double d, Strategy strategy2) {
        funnel2.getClass();
        boolean z = false;
        C6887OooO0oo.OooOO0O(i >= 0, "Expected insertions (%s) must be >= 0", Integer.valueOf(i));
        C6887OooO0oo.OooOO0O(d > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(d));
        if (d < 1.0d) {
            z = true;
        }
        C6887OooO0oo.OooOO0O(z, "False positive probability (%s) must be < 1.0", Double.valueOf(d));
        strategy2.getClass();
        if (i == 0) {
            i = 1;
        }
        long j = (long) i;
        long optimalNumOfBits = optimalNumOfBits(j, d);
        try {
            return new BloomFilter<>(new C9977BsUTWEAMAI(optimalNumOfBits), optimalNumOfHashFunctions(j, optimalNumOfBits), funnel2, strategy2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(C0810OooO0o.OooOO0o("Could not create BloomFilter of ", " bits", optimalNumOfBits).toString(), e);
        }
    }
}
