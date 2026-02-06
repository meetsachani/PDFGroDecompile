package com.google.common.cache;

import com.google.common.base.DxDJysLV5r;
import oOOO0O0O.o0Ooo0oo.C5411OooOO0o;
import oOOO0O0O.o0Ooo0oo.C5415OooOOOo;
import oOOO0O0O.o0Ooo0oo.C5417OooOOo0;
import oOOO0O0O.o0Ooo0oo.C5419OooOo;
import oOOO0O0O.o0Ooo0oo.C5420OooOo0;
import oOOO0O0O.o0Ooo0oo.C5422OooOo0O;
import oOOO0O0O.o0Ooo0oo.C5423OooOo0o;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;

enum LocalCache$Strength {
    STRONG {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.equals();
        }

        public <K, V> C5417OooOOo0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, V v, int i) {
            return i == 1 ? new C5415OooOOOo(v) : new C5423OooOo0o(v, i);
        }
    },
    SOFT {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.identity();
        }

        public <K, V> C5417OooOOo0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, V v, int i) {
            return i == 1 ? new C5411OooOO0o(localCache$Segment.valueReferenceQueue, v, oooOoOO) : new C5422OooOo0O(i, v, localCache$Segment.valueReferenceQueue, oooOoOO);
        }
    },
    WEAK {
        public DxDJysLV5r defaultEquivalence() {
            return DxDJysLV5r.identity();
        }

        public <K, V> C5417OooOOo0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, V v, int i) {
            return i == 1 ? new C5420OooOo0(localCache$Segment.valueReferenceQueue, v, oooOoOO) : new C5419OooOo(i, v, localCache$Segment.valueReferenceQueue, oooOoOO);
        }
    };

    public abstract DxDJysLV5r defaultEquivalence();

    public abstract <K, V> C5417OooOOo0 referenceValue(LocalCache$Segment<K, V> localCache$Segment, C5426OooOoOO oooOoOO, V v, int i);
}
