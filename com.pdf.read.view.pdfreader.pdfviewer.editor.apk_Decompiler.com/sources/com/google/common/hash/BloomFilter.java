package com.google.common.hash;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0Oooo0o.C5445BsUTWEAMAI;
import oOOO0O0O.o0OoooO.C5472Wja3o2vx62;
import oOOO0O0O.o0OoooOO.C5481OooO0O0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public final class BloomFilter<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 912559;
    /* access modifiers changed from: private */
    public final C5445BsUTWEAMAI bits;
    /* access modifiers changed from: private */
    public final Funnel<? super T> funnel;
    /* access modifiers changed from: private */
    public final int numHashFunctions;
    /* access modifiers changed from: private */
    public final Strategy strategy;

    public static class SerialForm<T> implements Serializable {
        private static final long serialVersionUID = 1;
        final long[] data;
        final Funnel<? super T> funnel;
        final int numHashFunctions;
        final Strategy strategy;

        public SerialForm(BloomFilter<T> bloomFilter) {
            this.data = C5445BsUTWEAMAI.R7N8DF4OVS(bloomFilter.bits.HISPj7KHQ7);
            this.numHashFunctions = bloomFilter.numHashFunctions;
            this.funnel = bloomFilter.funnel;
            this.strategy = bloomFilter.strategy;
        }

        public Object readResolve() {
            return new BloomFilter(new C5445BsUTWEAMAI(this.data), this.numHashFunctions, this.funnel, this.strategy);
        }
    }

    public interface Strategy extends Serializable {
        <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI);

        int ordinal();

        <T> boolean put(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel2, int i, double d) {
        return create(funnel2, (long) i, d);
    }

    public static long optimalNumOfBits(long j, double d) {
        if (d == 0.0d) {
            d = Double.MIN_VALUE;
        }
        return (long) ((Math.log(d) * ((double) (-j))) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    public static int optimalNumOfHashFunctions(long j, long j2) {
        return Math.max(1, (int) Math.round(Math.log(2.0d) * (((double) j2) / ((double) j))));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: java.io.InputStream} */
    /* JADX WARNING: type inference failed for: r9v7, types: [byte] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003b, code lost:
        r10 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003c, code lost:
        r0 = r9;
        r9 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0048, code lost:
        r10 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        r2 = -1;
        r0 = r9;
        r9 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0067, code lost:
        throw r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040 A[Catch:{ IOException -> 0x0040, Exception -> 0x003b }, ExcHandler: IOException (r9v4 'e' java.io.IOException A[CUSTOM_DECLARE, Catch:{ IOException -> 0x0040, Exception -> 0x003b }]), Splitter:B:1:0x000b] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> com.google.common.hash.BloomFilter<T> readFrom(java.io.InputStream r9, com.google.common.hash.Funnel<? super T> r10) throws java.io.IOException {
        /*
            java.lang.String r0 = "InputStream"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r9, r0)
            java.lang.String r0 = "Funnel"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r10, r0)
            r0 = -1
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0040, Exception -> 0x004d }
            r1.<init>(r9)     // Catch:{ IOException -> 0x0040, Exception -> 0x004d }
            byte r9 = r1.readByte()     // Catch:{ IOException -> 0x0040, Exception -> 0x004d }
            byte r2 = r1.readByte()     // Catch:{ IOException -> 0x0040, Exception -> 0x0048 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r0 = r1.readInt()     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            com.google.common.hash.BloomFilterStrategies[] r3 = com.google.common.hash.BloomFilterStrategies.values()     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            r3 = r3[r9]     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            oOOO0O0O.o0Oooo0o.BsUTWEAMAI r4 = new oOOO0O0O.o0Oooo0o.BsUTWEAMAI     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            long r5 = (long) r0     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            long r5 = oOOO0O0O.o0OoooO.C5467OooO0O0.Wja3o2vx62(r5)     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            r4.<init>((long) r5)     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            r5 = 0
        L_0x002f:
            if (r5 >= r0) goto L_0x0042
            long r6 = r1.readLong()     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            r4.DxDJysLV5r(r5, r6)     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            int r5 = r5 + 1
            goto L_0x002f
        L_0x003b:
            r10 = move-exception
            r8 = r0
            r0 = r9
            r9 = r8
            goto L_0x0050
        L_0x0040:
            r9 = move-exception
            goto L_0x0067
        L_0x0042:
            com.google.common.hash.BloomFilter r1 = new com.google.common.hash.BloomFilter     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            r1.<init>(r4, r2, r10, r3)     // Catch:{ IOException -> 0x0040, Exception -> 0x003b }
            return r1
        L_0x0048:
            r10 = move-exception
            r2 = r0
            r0 = r9
            r9 = r2
            goto L_0x0050
        L_0x004d:
            r10 = move-exception
            r9 = r0
            r2 = r9
        L_0x0050:
            java.lang.String r1 = "Unable to deserialize BloomFilter from InputStream. strategyOrdinal: "
            java.lang.String r3 = " numHashFunctions: "
            java.lang.String r4 = " dataLength: "
            java.lang.StringBuilder r0 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r0, r2, r1, r3, r4)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r9, r10)
            throw r0
        L_0x0067:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.hash.BloomFilter.readFrom(java.io.InputStream, com.google.common.hash.Funnel):com.google.common.hash.BloomFilter");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerialForm(this);
    }

    @Deprecated
    public boolean apply(T t) {
        return mightContain(t);
    }

    public long approximateElementCount() {
        double Wja3o2vx62 = (double) this.bits.Wja3o2vx62();
        return C5472Wja3o2vx62.Wja3o2vx62(((-Math.log1p(-(((double) this.bits.HISPj7KHQ7()) / Wja3o2vx62))) * Wja3o2vx62) / ((double) this.numHashFunctions), RoundingMode.HALF_UP);
    }

    public long bitSize() {
        return this.bits.Wja3o2vx62();
    }

    public BloomFilter<T> copy() {
        return new BloomFilter<>(new C5445BsUTWEAMAI(C5445BsUTWEAMAI.R7N8DF4OVS(this.bits.HISPj7KHQ7)), this.numHashFunctions, this.funnel, this.strategy);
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
        return Math.pow(((double) this.bits.HISPj7KHQ7()) / ((double) bitSize()), (double) this.numHashFunctions);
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
        C5505OooOOO0.Oooo0oO(this != bloomFilter, "Cannot combine a BloomFilter with itself.");
        int i = this.numHashFunctions;
        int i2 = bloomFilter.numHashFunctions;
        C5505OooOOO0.Oooo0O0(i, i2, "BloomFilters must have the same number of hash functions (%s != %s)", i == i2);
        boolean z2 = bitSize() == bloomFilter.bitSize();
        long bitSize = bitSize();
        long bitSize2 = bloomFilter.bitSize();
        if (z2) {
            C5505OooOOO0.OoooO00(this.strategy.equals(bloomFilter.strategy), "BloomFilters must have equal strategies (%s != %s)", this.strategy, bloomFilter.strategy);
            C5505OooOOO0.OoooO00(this.funnel.equals(bloomFilter.funnel), "BloomFilters must have equal funnels (%s != %s)", this.funnel, bloomFilter.funnel);
            C5445BsUTWEAMAI bsUTWEAMAI = this.bits;
            C5445BsUTWEAMAI bsUTWEAMAI2 = bloomFilter.bits;
            AtomicLongArray atomicLongArray = bsUTWEAMAI.HISPj7KHQ7;
            if (atomicLongArray.length() != bsUTWEAMAI2.HISPj7KHQ7.length()) {
                z = false;
            }
            int length = atomicLongArray.length();
            AtomicLongArray atomicLongArray2 = bsUTWEAMAI2.HISPj7KHQ7;
            C5505OooOOO0.Oooo0O0(length, atomicLongArray2.length(), "BitArrays must be of equal length (%s != %s)", z);
            for (int i3 = 0; i3 < atomicLongArray.length(); i3++) {
                bsUTWEAMAI.DxDJysLV5r(i3, atomicLongArray2.get(i3));
            }
            return;
        }
        throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo("BloomFilters must have the same size underlying bit arrays (%s != %s)", Long.valueOf(bitSize), Long.valueOf(bitSize2)));
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        long ordinal = (long) this.strategy.ordinal();
        byte b2 = (byte) ((int) ordinal);
        C5505OooOOO0.Oooo0oo(((long) b2) == ordinal, "Out of range: %s", ordinal);
        dataOutputStream.writeByte(b2);
        dataOutputStream.writeByte(C5481OooO0O0.HISPj7KHQ7((long) this.numHashFunctions));
        dataOutputStream.writeInt(this.bits.HISPj7KHQ7.length());
        for (int i = 0; i < this.bits.HISPj7KHQ7.length(); i++) {
            dataOutputStream.writeLong(this.bits.HISPj7KHQ7.get(i));
        }
    }

    private BloomFilter(C5445BsUTWEAMAI bsUTWEAMAI, int i, Funnel<? super T> funnel2, Strategy strategy2) {
        boolean z = false;
        C5505OooOOO0.Oooo0OO(i, "numHashFunctions (%s) must be > 0", i > 0);
        C5505OooOOO0.Oooo0OO(i, "numHashFunctions (%s) must be <= 255", i <= 255 ? true : z);
        bsUTWEAMAI.getClass();
        this.bits = bsUTWEAMAI;
        this.numHashFunctions = i;
        funnel2.getClass();
        this.funnel = funnel2;
        strategy2.getClass();
        this.strategy = strategy2;
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel2, long j, double d) {
        return create(funnel2, j, d, BloomFilterStrategies.MURMUR128_MITZ_64);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel2, int i) {
        return create(funnel2, (long) i);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel2, long j) {
        return create(funnel2, j, 0.03d);
    }

    public static <T> BloomFilter<T> create(Funnel<? super T> funnel2, long j, double d, Strategy strategy2) {
        funnel2.getClass();
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        boolean z = false;
        C5505OooOOO0.Oooo0oo(i >= 0, "Expected insertions (%s) must be >= 0", j);
        C5505OooOOO0.Oooo0o0(Double.valueOf(d), "False positive probability (%s) must be > 0.0", d > 0.0d);
        if (d < 1.0d) {
            z = true;
        }
        C5505OooOOO0.Oooo0o0(Double.valueOf(d), "False positive probability (%s) must be < 1.0", z);
        strategy2.getClass();
        if (i == 0) {
            j = 1;
        }
        long optimalNumOfBits = optimalNumOfBits(j, d);
        try {
            return new BloomFilter<>(new C5445BsUTWEAMAI(optimalNumOfBits), optimalNumOfHashFunctions(j, optimalNumOfBits), funnel2, strategy2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0oO("Could not create BloomFilter of ", " bits", optimalNumOfBits), e);
        }
    }
}
