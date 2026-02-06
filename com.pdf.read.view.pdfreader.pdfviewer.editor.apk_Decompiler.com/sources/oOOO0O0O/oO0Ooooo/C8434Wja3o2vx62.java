package oOOO0O0O.oO0oOoOo;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.debug.internal.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8434Wja3o2vx62 {
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    private static final /* synthetic */ AtomicIntegerFieldUpdater load$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8434Wja3o2vx62.class, "load$volatile");
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final int allocated;
    /* access modifiers changed from: private */
    public final /* synthetic */ AtomicReferenceArray keys;
    private volatile /* synthetic */ int load$volatile;
    private final int shift;
    private final int threshold;
    /* access modifiers changed from: private */
    public final /* synthetic */ AtomicReferenceArray values;

    public C8434Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.allocated = i;
        this.shift = Integer.numberOfLeadingZeros(i) + 1;
        this.threshold = (i * 2) / 3;
        this.keys = new AtomicReferenceArray(i);
        this.values = new AtomicReferenceArray(i);
    }

    public final Object BsUTWEAMAI(Object obj) {
        int hashCode = (obj.hashCode() * -1640531527) >>> this.shift;
        while (true) {
            C8428OooO00o oooO00o = (C8428OooO00o) this.keys.get(hashCode);
            if (oooO00o == null) {
                return null;
            }
            Object obj2 = oooO00o.get();
            if (obj.equals(obj2)) {
                Object obj3 = this.values.get(hashCode);
                return obj3 instanceof C8429OooO0O0 ? ((C8429OooO0O0) obj3).HISPj7KHQ7 : obj3;
            }
            if (obj2 == null) {
                SJowARcXwM(hashCode);
            }
            if (hashCode == 0) {
                hashCode = this.allocated;
            }
            hashCode--;
        }
    }

    public final void DxDJysLV5r(C8428OooO00o oooO00o) {
        int i = (oooO00o.HISPj7KHQ7 * -1640531527) >>> this.shift;
        while (true) {
            C8428OooO00o oooO00o2 = (C8428OooO00o) this.keys.get(i);
            if (oooO00o2 != null) {
                if (oooO00o2 == oooO00o) {
                    SJowARcXwM(i);
                    return;
                }
                if (i == 0) {
                    i = this.allocated;
                }
                i--;
            } else {
                return;
            }
        }
    }

    public final Object R7N8DF4OVS(Object obj, Object obj2, C8428OooO00o oooO00o) {
        int i;
        int hashCode = (obj.hashCode() * -1640531527) >>> this.shift;
        boolean z = false;
        loop0:
        while (true) {
            C8428OooO00o oooO00o2 = (C8428OooO00o) this.keys.get(hashCode);
            if (oooO00o2 == null) {
                if (obj2 != null) {
                    if (!z) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = load$volatile$FU;
                        do {
                            i = atomicIntegerFieldUpdater.get(this);
                            if (i >= this.threshold) {
                                return C8425BsUTWEAMAI.REHASH;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
                        z = true;
                    }
                    boolean z2 = z;
                    if (oooO00o == null) {
                        oooO00o = new C8428OooO00o(obj, this.HISPj7KHQ7.weakRefQueue);
                    }
                    C8428OooO00o oooO00o3 = oooO00o;
                    AtomicReferenceArray atomicReferenceArray = this.keys;
                    while (!atomicReferenceArray.compareAndSet(hashCode, (Object) null, oooO00o3)) {
                        if (atomicReferenceArray.get(hashCode) != null) {
                            z = z2;
                            oooO00o = oooO00o3;
                        }
                    }
                    break loop0;
                }
                return null;
            }
            Object obj3 = oooO00o2.get();
            if (!obj.equals(obj3)) {
                if (obj3 == null) {
                    SJowARcXwM(hashCode);
                }
                if (hashCode == 0) {
                    hashCode = this.allocated;
                }
                hashCode--;
            } else if (z) {
                load$volatile$FU.decrementAndGet(this);
            }
        }
        while (true) {
            Object obj4 = this.values.get(hashCode);
            if (obj4 instanceof C8429OooO0O0) {
                return C8425BsUTWEAMAI.REHASH;
            }
            AtomicReferenceArray atomicReferenceArray2 = this.values;
            while (true) {
                if (atomicReferenceArray2.compareAndSet(hashCode, obj4, obj2)) {
                    return obj4;
                }
                if (atomicReferenceArray2.get(hashCode) != obj4) {
                }
            }
        }
    }

    public final void SJowARcXwM(int i) {
        while (true) {
            Object obj = this.values.get(i);
            if (obj != null && !(obj instanceof C8429OooO0O0)) {
                AtomicReferenceArray atomicReferenceArray = this.values;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i, obj, (Object) null)) {
                        HISPj7KHQ7.cWbN6pumKk(this.HISPj7KHQ7);
                        return;
                    } else if (atomicReferenceArray.get(i) != obj) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final C8434Wja3o2vx62 cWbN6pumKk() {
        Object obj;
        while (true) {
            HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
            int BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
            if (BsUTWEAMAI < 4) {
                BsUTWEAMAI = 4;
            }
            C8434Wja3o2vx62 wja3o2vx62 = new C8434Wja3o2vx62(hISPj7KHQ7, Integer.highestOneBit(BsUTWEAMAI) * 4);
            int i = this.allocated;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    return wja3o2vx62;
                }
                C8428OooO00o oooO00o = (C8428OooO00o) this.keys.get(i2);
                Object obj2 = oooO00o != null ? oooO00o.get() : null;
                if (oooO00o != null && obj2 == null) {
                    SJowARcXwM(i2);
                }
                while (true) {
                    obj = this.values.get(i2);
                    if (obj instanceof C8429OooO0O0) {
                        obj = ((C8429OooO0O0) obj).HISPj7KHQ7;
                        break;
                    }
                    AtomicReferenceArray atomicReferenceArray = this.values;
                    C8429OooO0O0 Wja3o2vx622 = C8425BsUTWEAMAI.Wja3o2vx62(obj);
                    while (true) {
                        if (atomicReferenceArray.compareAndSet(i2, obj, Wja3o2vx622)) {
                            break;
                        } else if (atomicReferenceArray.get(i2) != obj) {
                        }
                    }
                }
                if (obj2 == null || obj == null || wja3o2vx62.R7N8DF4OVS(obj2, obj, oooO00o) != C8425BsUTWEAMAI.REHASH) {
                    i2++;
                }
            }
        }
    }
}
