package com.ping.comed.cache;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooOo;

public abstract class DxDJysLV5r implements Iterator {
    public AtomicReferenceArray o0000OO;
    public LocalCache$Segment o0000OO0;
    public OooOo o0000OOO;
    public OooO o0000OOo;
    public int o0000Oo;
    public OooOo o0000Oo0;
    public int o0000OoO = -1;
    public final /* synthetic */ R7N8DF4OVS o0000o0;

    public DxDJysLV5r(R7N8DF4OVS r7n8df4ovs) {
        this.o0000o0 = r7n8df4ovs;
        this.o0000Oo = r7n8df4ovs.o0000ooO.length - 1;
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
            OooO oooO = (OooO) atomicReferenceArray.get(i);
            this.o0000OOo = oooO;
            if (oooO != null) {
                if (Wja3o2vx62(oooO)) {
                    return true;
                }
                OooO oooO2 = this.o0000OOo;
                if (oooO2 != null) {
                    while (true) {
                        OooO next = oooO2.getNext();
                        this.o0000OOo = next;
                        if (next == null) {
                            continue;
                            break;
                        } else if (Wja3o2vx62(next)) {
                            return true;
                        } else {
                            oooO2 = this.o0000OOo;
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
        OooO oooO = this.o0000OOo;
        if (oooO != null) {
            while (true) {
                OooO next = oooO.getNext();
                this.o0000OOo = next;
                if (next == null) {
                    break;
                } else if (!Wja3o2vx62(next)) {
                    oooO = this.o0000OOo;
                } else {
                    return;
                }
            }
        }
        if (!DxDJysLV5r()) {
            while (true) {
                int i = this.o0000Oo;
                if (i >= 0) {
                    LocalCache$Segment[] localCache$SegmentArr = this.o0000o0.o0000ooO;
                    this.o0000Oo = i - 1;
                    LocalCache$Segment localCache$Segment = localCache$SegmentArr[i];
                    this.o0000OO0 = localCache$Segment;
                    if (localCache$Segment.count != 0) {
                        AtomicReferenceArray<OooO> atomicReferenceArray = this.o0000OO0.table;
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

    public final boolean Wja3o2vx62(OooO oooO) {
        boolean z;
        R7N8DF4OVS r7n8df4ovs = this.o0000o0;
        try {
            long HISPj7KHQ7 = r7n8df4ovs.o000.HISPj7KHQ7();
            Object key = oooO.getKey();
            Object obj = null;
            if (oooO.getKey() != null) {
                Object obj2 = oooO.getValueReference().get();
                if (obj2 != null) {
                    if (!r7n8df4ovs.cWbN6pumKk(oooO, HISPj7KHQ7)) {
                        obj = obj2;
                    }
                }
            }
            if (obj != null) {
                this.o0000Oo0 = new OooOo(key, obj);
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            this.o0000OO0.postReadCleanup();
        }
    }

    public final OooOo eyd3OXAZgV() {
        OooOo oooOo = this.o0000Oo0;
        if (oooOo != null) {
            this.o0000OOO = oooOo;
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
        C6887OooO0oo.OooOOo0(this.o0000OOO != null);
        this.o0000o0.remove(this.o0000OOO.o0000OO0);
        this.o0000OOO = null;
    }
}
