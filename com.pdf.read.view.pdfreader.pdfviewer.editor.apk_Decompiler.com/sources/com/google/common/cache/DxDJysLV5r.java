package com.google.common.cache;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.o0Ooo0oo.C5425OooOoO0;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class DxDJysLV5r implements Iterator {
    public int o0000OO = -1;
    public int o0000OO0;
    public LocalCache$Segment o0000OOO;
    public AtomicReferenceArray o0000OOo;
    public C5425OooOoO0 o0000Oo;
    public C5426OooOoOO o0000Oo0;
    public C5425OooOoO0 o0000OoO;
    public final /* synthetic */ R7N8DF4OVS o0000o0;

    public DxDJysLV5r(R7N8DF4OVS r7n8df4ovs) {
        this.o0000o0 = r7n8df4ovs;
        this.o0000OO0 = r7n8df4ovs.o0000OOO.length - 1;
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
            C5426OooOoOO oooOoOO = (C5426OooOoOO) atomicReferenceArray.get(i);
            this.o0000Oo0 = oooOoOO;
            if (oooOoOO != null && (Wja3o2vx62(oooOoOO) || DxDJysLV5r())) {
                return true;
            }
        }
    }

    public final boolean DxDJysLV5r() {
        C5426OooOoOO oooOoOO = this.o0000Oo0;
        if (oooOoOO == null) {
            return false;
        }
        while (true) {
            this.o0000Oo0 = oooOoOO.getNext();
            C5426OooOoOO oooOoOO2 = this.o0000Oo0;
            if (oooOoOO2 == null) {
                return false;
            }
            if (Wja3o2vx62(oooOoOO2)) {
                return true;
            }
            oooOoOO = this.o0000Oo0;
        }
    }

    public final void HISPj7KHQ7() {
        this.o0000Oo = null;
        if (!DxDJysLV5r() && !BsUTWEAMAI()) {
            while (true) {
                int i = this.o0000OO0;
                if (i >= 0) {
                    LocalCache$Segment[] localCache$SegmentArr = this.o0000o0.o0000OOO;
                    this.o0000OO0 = i - 1;
                    LocalCache$Segment localCache$Segment = localCache$SegmentArr[i];
                    this.o0000OOO = localCache$Segment;
                    if (localCache$Segment.count != 0) {
                        AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.o0000OOO.table;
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
    public final boolean Wja3o2vx62(C5426OooOoOO oooOoOO) {
        R7N8DF4OVS r7n8df4ovs = this.o0000o0;
        try {
            long HISPj7KHQ7 = r7n8df4ovs.o0000oo0.HISPj7KHQ7();
            Object key = oooOoOO.getKey();
            r7n8df4ovs.getClass();
            Object obj = null;
            if (oooOoOO.getKey() != null) {
                Object obj2 = oooOoOO.getValueReference().get();
                if (obj2 != null) {
                    if (!r7n8df4ovs.SJowARcXwM(oooOoOO, HISPj7KHQ7)) {
                        obj = obj2;
                    }
                }
            }
            if (obj != null) {
                this.o0000Oo = new C5425OooOoO0(r7n8df4ovs, key, obj);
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

    public final C5425OooOoO0 eyd3OXAZgV() {
        C5425OooOoO0 oooOoO0 = this.o0000Oo;
        if (oooOoO0 != null) {
            this.o0000OoO = oooOoO0;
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
        C5505OooOOO0.OoooOo0(this.o0000OoO != null);
        this.o0000o0.remove(this.o0000OoO.o0000OO0);
        this.o0000OoO = null;
    }
}
