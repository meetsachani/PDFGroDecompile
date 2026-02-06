package com.ping.comed.collect;

import com.ping.comed.collect.MapMakerInternalMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o0000;

/* renamed from: com.ping.comed.collect.OoooO00  reason: case insensitive filesystem */
public abstract class C6993OoooO00 implements Iterator {
    public AtomicReferenceArray o0000OO;
    public MapMakerInternalMap.Segment o0000OO0;
    public C6995OoooOO0 o0000OOO;
    public o0000 o0000OOo;
    public int o0000Oo;
    public C6995OoooOO0 o0000Oo0;
    public int o0000OoO = -1;
    public final /* synthetic */ MapMakerInternalMap o0000o0;

    public C6993OoooO00(MapMakerInternalMap mapMakerInternalMap) {
        this.o0000o0 = mapMakerInternalMap;
        this.o0000Oo = mapMakerInternalMap.segments.length - 1;
        HISPj7KHQ7();
    }

    public final boolean DxDJysLV5r() {
        while (true) {
            int i = this.o0000OoO;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.o0000OO;
            this.o0000OoO = i - 1;
            o0000 o0000 = (o0000) atomicReferenceArray.get(i);
            this.o0000OOo = o0000;
            if (o0000 != null) {
                if (Wja3o2vx62(o0000)) {
                    return true;
                }
                o0000 o00002 = this.o0000OOo;
                if (o00002 != null) {
                    while (true) {
                        o0000 next = o00002.getNext();
                        this.o0000OOo = next;
                        if (next == null) {
                            continue;
                            break;
                        } else if (Wja3o2vx62(next)) {
                            return true;
                        } else {
                            o00002 = this.o0000OOo;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.o0000Oo0 = null;
        o0000 o0000 = this.o0000OOo;
        if (o0000 != null) {
            while (true) {
                o0000 next = o0000.getNext();
                this.o0000OOo = next;
                if (next == null) {
                    break;
                } else if (!Wja3o2vx62(next)) {
                    o0000 = this.o0000OOo;
                } else {
                    return;
                }
            }
        }
        if (!DxDJysLV5r()) {
            while (true) {
                int i = this.o0000Oo;
                if (i >= 0) {
                    MapMakerInternalMap.Segment<K, V>[] segmentArr = this.o0000o0.segments;
                    this.o0000Oo = i - 1;
                    MapMakerInternalMap.Segment<K, V> segment = segmentArr[i];
                    this.o0000OO0 = segment;
                    if (segment.count != 0) {
                        AtomicReferenceArray<o0000> atomicReferenceArray = this.o0000OO0.table;
                        this.o0000OO = atomicReferenceArray;
                        this.o0000OoO = atomicReferenceArray.length() - 1;
                        if (DxDJysLV5r()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final boolean Wja3o2vx62(o0000 o0000) {
        boolean z;
        MapMakerInternalMap mapMakerInternalMap = this.o0000o0;
        try {
            Object key = o0000.getKey();
            Object liveValue = mapMakerInternalMap.getLiveValue(o0000);
            if (liveValue != null) {
                this.o0000Oo0 = new C6995OoooOO0(mapMakerInternalMap, key, liveValue);
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            this.o0000OO0.postReadCleanup();
        }
    }

    public final C6995OoooOO0 eyd3OXAZgV() {
        C6995OoooOO0 ooooOO0 = this.o0000Oo0;
        if (ooooOO0 != null) {
            this.o0000OOO = ooooOO0;
            HISPj7KHQ7();
            return this.o0000OOO;
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.o0000Oo0 != null;
    }

    public Object next() {
        return eyd3OXAZgV();
    }

    public final void remove() {
        C9850o000Ooo.OooO00o(this.o0000OOO != null);
        this.o0000o0.remove(this.o0000OOO.o0000OO0);
        this.o0000OOO = null;
    }
}
