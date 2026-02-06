package com.google.common.hash;

import com.google.common.hash.BloomFilter;
import oOOO0O0O.o0Oooo0o.C5445BsUTWEAMAI;
import oOOO0O0O.o0Oooo0o.C5457OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 {
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI) {
            long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i2 = C5457OyIbF7L6XB.HISPj7KHQ7;
            long asLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).asLong();
            int i3 = (int) asLong;
            int i4 = (int) (asLong >>> 32);
            for (int i5 = 1; i5 <= i; i5++) {
                int i6 = (i5 * i4) + i3;
                if (i6 < 0) {
                    i6 = ~i6;
                }
                if (!bsUTWEAMAI.eyd3OXAZgV(((long) i6) % Wja3o2vx62)) {
                    return false;
                }
            }
            return true;
        }

        public <T> boolean put(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI) {
            long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i2 = C5457OyIbF7L6XB.HISPj7KHQ7;
            long asLong = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).asLong();
            int i3 = (int) asLong;
            int i4 = (int) (asLong >>> 32);
            boolean z = false;
            for (int i5 = 1; i5 <= i; i5++) {
                int i6 = (i5 * i4) + i3;
                if (i6 < 0) {
                    i6 = ~i6;
                }
                z |= bsUTWEAMAI.BsUTWEAMAI(((long) i6) % Wja3o2vx62);
            }
            return z;
        }
    },
    MURMUR128_MITZ_64 {
        private long lowerEight(byte[] bArr) {
            return C8275HISPj7KHQ7.OooOoo0(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return C8275HISPj7KHQ7.OooOoo0(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI) {
            long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i2 = C5457OyIbF7L6XB.HISPj7KHQ7;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).getBytesInternal();
            long lowerEight = lowerEight(bytesInternal);
            long upperEight = upperEight(bytesInternal);
            for (int i3 = 0; i3 < i; i3++) {
                if (!bsUTWEAMAI.eyd3OXAZgV((Long.MAX_VALUE & lowerEight) % Wja3o2vx62)) {
                    return false;
                }
                lowerEight += upperEight;
            }
            return true;
        }

        public <T> boolean put(T t, Funnel<? super T> funnel, int i, C5445BsUTWEAMAI bsUTWEAMAI) {
            long Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i2 = C5457OyIbF7L6XB.HISPj7KHQ7;
            byte[] bytesInternal = Murmur3_128HashFunction.MURMUR3_128.hashObject(t, funnel).getBytesInternal();
            long lowerEight = lowerEight(bytesInternal);
            long upperEight = upperEight(bytesInternal);
            boolean z = false;
            for (int i3 = 0; i3 < i; i3++) {
                z |= bsUTWEAMAI.BsUTWEAMAI((Long.MAX_VALUE & lowerEight) % Wja3o2vx62);
                lowerEight += upperEight;
            }
            return z;
        }
    }
}
