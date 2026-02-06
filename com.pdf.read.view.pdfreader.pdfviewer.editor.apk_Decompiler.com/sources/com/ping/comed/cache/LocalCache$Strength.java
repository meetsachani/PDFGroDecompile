package com.ping.comed.cache;

import com.ping.comed.base.DxDJysLV5r;
import oOOO0O0O.oO00OOOo.C7304OooOo0;
import oOOO0O0O.oO00OOOo.C7305OooOo0O;
import oOOO0O0O.oO00OOOo.C7306OooOo0o;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooOO0;
import oOOO0O0O.oO00OOOo.OooOOO;
import oOOO0O0O.oO00OOOo.OooOOOO;
import oOOO0O0O.oO00OOOo.OooOo00;

enum LocalCache$Strength {
    STRONG {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.equals();
        }

        public <K, V> OooOOOO referenceValue(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, V v, int i) {
            return i == 1 ? new OooOOO(v) : new C7305OooOo0O(v, i);
        }
    },
    SOFT {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.identity();
        }

        public <K, V> OooOOOO referenceValue(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, V v, int i) {
            return i == 1 ? new OooOO0(localCache$Segment.valueReferenceQueue, v, oooO) : new C7304OooOo0(i, v, localCache$Segment.valueReferenceQueue, oooO);
        }
    },
    WEAK {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.identity();
        }

        public <K, V> OooOOOO referenceValue(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, V v, int i) {
            return i == 1 ? new OooOo00(localCache$Segment.valueReferenceQueue, v, oooO) : new C7306OooOo0o(i, v, localCache$Segment.valueReferenceQueue, oooO);
        }
    };

    public abstract DxDJysLV5r defaultEquivalence();

    public abstract <K, V> OooOOOO referenceValue(LocalCache$Segment<K, V> localCache$Segment, OooO oooO, V v, int i);
}
