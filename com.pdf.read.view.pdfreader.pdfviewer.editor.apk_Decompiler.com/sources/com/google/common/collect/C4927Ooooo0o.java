package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.o0Ooo.o0000OO;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: com.google.common.collect.Ooooo0o  reason: case insensitive filesystem */
public abstract class C4927Ooooo0o implements Iterator {
    public int o0000OO = -1;
    public int o0000OO0;
    public MapMakerInternalMap.Segment o0000OOO;
    public AtomicReferenceArray o0000OOo;
    public C4943o00ooo o0000Oo;
    public o0000OO o0000Oo0;
    public C4943o00ooo o0000OoO;
    public final /* synthetic */ MapMakerInternalMap o0000o0;

    public C4927Ooooo0o(MapMakerInternalMap mapMakerInternalMap) {
        this.o0000o0 = mapMakerInternalMap;
        this.o0000OO0 = mapMakerInternalMap.segments.length - 1;
        HISPj7KHQ7();
    }

    public final boolean BsUTWEAMAI() {
        while (true) {
            int i = this.o0000OO;
            if (i < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.o0000OOo;
            this.o0000OO = i - 1;
            o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(i);
            this.o0000Oo0 = o0000oo;
            if (o0000oo != null && (Wja3o2vx62(o0000oo) || DxDJysLV5r())) {
                return true;
            }
        }
    }

    public final boolean DxDJysLV5r() {
        o0000OO o0000oo = this.o0000Oo0;
        if (o0000oo == null) {
            return false;
        }
        while (true) {
            this.o0000Oo0 = o0000oo.getNext();
            o0000OO o0000oo2 = this.o0000Oo0;
            if (o0000oo2 == null) {
                return false;
            }
            if (Wja3o2vx62(o0000oo2)) {
                return true;
            }
            o0000oo = this.o0000Oo0;
        }
    }

    public final void HISPj7KHQ7() {
        this.o0000Oo = null;
        if (!DxDJysLV5r() && !BsUTWEAMAI()) {
            while (true) {
                int i = this.o0000OO0;
                if (i >= 0) {
                    MapMakerInternalMap.Segment<K, V, E, S>[] segmentArr = this.o0000o0.segments;
                    this.o0000OO0 = i - 1;
                    MapMakerInternalMap.Segment<K, V, E, S> segment = segmentArr[i];
                    this.o0000OOO = segment;
                    if (segment.count != 0) {
                        AtomicReferenceArray<E> atomicReferenceArray = this.o0000OOO.table;
                        this.o0000OOo = atomicReferenceArray;
                        this.o0000OO = atomicReferenceArray.length() - 1;
                        if (BsUTWEAMAI()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean Wja3o2vx62(o0000OO o0000oo) {
        MapMakerInternalMap mapMakerInternalMap = this.o0000o0;
        try {
            Object key = o0000oo.getKey();
            Object liveValue = mapMakerInternalMap.getLiveValue(o0000oo);
            if (liveValue != null) {
                this.o0000Oo = new C4943o00ooo(mapMakerInternalMap, key, liveValue);
                this.o0000OOO.postReadCleanup();
                return true;
            }
            this.o0000OOO.postReadCleanup();
            return false;
        } catch (Throwable th) {
            this.o0000OOO.postReadCleanup();
            throw th;
        }
    }

    public final C4943o00ooo eyd3OXAZgV() {
        C4943o00ooo o00ooo = this.o0000Oo;
        if (o00ooo != null) {
            this.o0000OoO = o00ooo;
            HISPj7KHQ7();
            return this.o0000OoO;
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.o0000Oo != null;
    }

    public Object next() {
        return eyd3OXAZgV();
    }

    public final void remove() {
        C8275HISPj7KHQ7.OooOO0o(this.o0000OoO != null);
        this.o0000o0.remove(this.o0000OoO.o0000OO0);
        this.o0000OoO = null;
    }
}
