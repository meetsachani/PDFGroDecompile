package com.ping.comed.hash;

import com.ping.comed.hash.BloomFilter;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.ooOOoOOo.C9977BsUTWEAMAI;

enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 {
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI) {
            long length = ((long) bsUTWEAMAI.Wja3o2vx62.length) * 64;
            int i2 = DxDJysLV5r.HISPj7KHQ7;
            long asLong = eyd3OXAZgV.HISPj7KHQ7.hashObject(t, funnel).asLong();
            int i3 = (int) asLong;
            int i4 = (int) (asLong >>> 32);
            for (int i5 = 1; i5 <= i; i5++) {
                if (!bsUTWEAMAI.HISPj7KHQ7(((long) ((i5 * i4) + i3)) % length)) {
                    return false;
                }
            }
            return true;
        }

        public <T> boolean put(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI) {
            long length = ((long) bsUTWEAMAI.Wja3o2vx62.length) * 64;
            int i2 = DxDJysLV5r.HISPj7KHQ7;
            long asLong = eyd3OXAZgV.HISPj7KHQ7.hashObject(t, funnel).asLong();
            int i3 = (int) asLong;
            int i4 = (int) (asLong >>> 32);
            boolean z = false;
            for (int i5 = 1; i5 <= i; i5++) {
                z |= bsUTWEAMAI.Wja3o2vx62(((long) ((i5 * i4) + i3)) % length);
            }
            return z;
        }
    },
    MURMUR128_MITZ_64 {
        private long lowerEight(byte[] bArr) {
            return Wja3o2vx62.OooOo(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return Wja3o2vx62.OooOo(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI) {
            long length = ((long) bsUTWEAMAI.Wja3o2vx62.length) * 64;
            int i2 = DxDJysLV5r.HISPj7KHQ7;
            byte[] bytesInternal = eyd3OXAZgV.HISPj7KHQ7.hashObject(t, funnel).getBytesInternal();
            long lowerEight = lowerEight(bytesInternal);
            long upperEight = upperEight(bytesInternal);
            for (int i3 = 0; i3 < i; i3++) {
                if (!bsUTWEAMAI.HISPj7KHQ7((Long.MAX_VALUE & lowerEight) % length)) {
                    return false;
                }
                lowerEight += upperEight;
            }
            return true;
        }

        public <T> boolean put(T t, Funnel<? super T> funnel, int i, C9977BsUTWEAMAI bsUTWEAMAI) {
            long length = ((long) bsUTWEAMAI.Wja3o2vx62.length) * 64;
            int i2 = DxDJysLV5r.HISPj7KHQ7;
            byte[] bytesInternal = eyd3OXAZgV.HISPj7KHQ7.hashObject(t, funnel).getBytesInternal();
            long lowerEight = lowerEight(bytesInternal);
            long upperEight = upperEight(bytesInternal);
            boolean z = false;
            for (int i3 = 0; i3 < i; i3++) {
                z |= bsUTWEAMAI.Wja3o2vx62((Long.MAX_VALUE & lowerEight) % length);
                lowerEight += upperEight;
            }
            return z;
        }
    }
}
