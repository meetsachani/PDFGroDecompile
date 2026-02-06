package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import oOOO0O0O.OoooOo0.C0777OooO0o0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class o00O0O implements Iterable, C8271HISPj7KHQ7 {
    private ArrayList<C3060Wja3o2vx62> anchors = new ArrayList<>();
    private C0777OooO0o0 calledByMap;
    private int[] groups = new int[0];
    private int groupsSize;
    private int readers;
    private Object[] slots = new Object[0];
    private int slotsSize;
    private HashMap<C3060Wja3o2vx62, C3026OooOoo0> sourceInformationMap;
    private int version;
    private boolean writer;

    public final void BsUTWEAMAI(C3071ooOO oooo, HashMap hashMap) {
        int i;
        if (oooo.OooOOOo() != this || (i = this.readers) <= 0) {
            C3000OooO0O0.DxDJysLV5r("Unexpected reader close()");
            throw null;
        }
        this.readers = i - 1;
        if (hashMap != null) {
            synchronized (this) {
                try {
                    HashMap<C3060Wja3o2vx62, C3026OooOoo0> hashMap2 = this.sourceInformationMap;
                    if (hashMap2 != null) {
                        hashMap2.putAll(hashMap);
                    } else {
                        this.sourceInformationMap = hashMap;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final int DxDJysLV5r(C3060Wja3o2vx62 wja3o2vx62) {
        if (!(!this.writer)) {
            C3000OooO0O0.DxDJysLV5r("Use active SlotWriter to determine anchor location instead");
            throw null;
        } else if (wja3o2vx62.Wja3o2vx62()) {
            return wja3o2vx62.HISPj7KHQ7();
        } else {
            SJowARcXwM.Oooo00O("Anchor refers to a group that was removed");
            throw null;
        }
    }

    public final C3060Wja3o2vx62 HISPj7KHQ7(int i) {
        if (!this.writer) {
            boolean z = false;
            if (i >= 0 && i < this.groupsSize) {
                z = true;
            }
            if (z) {
                ArrayList<C3060Wja3o2vx62> arrayList = this.anchors;
                int OooO0o0 = o00Ooo.OooO0o0(arrayList, i, this.groupsSize);
                if (OooO0o0 >= 0) {
                    return arrayList.get(OooO0o0);
                }
                C3060Wja3o2vx62 wja3o2vx62 = new C3060Wja3o2vx62(i);
                arrayList.add(-(OooO0o0 + 1), wja3o2vx62);
                return wja3o2vx62;
            }
            SJowARcXwM.Oooo00O("Parameter index is out of range");
            throw null;
        }
        C3000OooO0O0.DxDJysLV5r("use active SlotWriter to create an anchor location instead");
        throw null;
    }

    public final int OooO() {
        return this.version;
    }

    public final boolean OooO00o() {
        return this.groupsSize > 0 && o00Ooo.HISPj7KHQ7(0, this.groups);
    }

    public final ArrayList OooO0O0() {
        return this.anchors;
    }

    public final C0777OooO0o0 OooO0OO() {
        return this.calledByMap;
    }

    public final int[] OooO0Oo() {
        return this.groups;
    }

    public final Object[] OooO0o() {
        return this.slots;
    }

    public final int OooO0o0() {
        return this.groupsSize;
    }

    public final int OooO0oO() {
        return this.slotsSize;
    }

    public final HashMap OooO0oo() {
        return this.sourceInformationMap;
    }

    public final boolean OooOO0() {
        return this.writer;
    }

    public final boolean OooOO0O(int i, C3060Wja3o2vx62 wja3o2vx62) {
        if (!(!this.writer)) {
            C3000OooO0O0.DxDJysLV5r("Writer is active");
            throw null;
        } else if (i < 0 || i >= this.groupsSize) {
            C3000OooO0O0.DxDJysLV5r("Invalid group index");
            throw null;
        } else {
            if (OooOOO(wja3o2vx62)) {
                int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(i, this.groups) + i;
                int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
                return i <= HISPj7KHQ7 && HISPj7KHQ7 < eyd3OXAZgV;
            }
        }
    }

    public final C3071ooOO OooOO0o() {
        if (!this.writer) {
            this.readers++;
            return new C3071ooOO(this);
        }
        throw new IllegalStateException("Cannot read while a writer is pending".toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = oOOO0O0O.o00oO0o.o00Ooo.OooO0o0(r3.anchors, r4.HISPj7KHQ7(), r3.groupsSize);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOO(oOOO0O0O.o00oO0o.C3060Wja3o2vx62 r4) {
        /*
            r3 = this;
            boolean r0 = r4.Wja3o2vx62()
            if (r0 == 0) goto L_0x0022
            java.util.ArrayList<oOOO0O0O.o00oO0o.Wja3o2vx62> r0 = r3.anchors
            int r1 = r4.HISPj7KHQ7()
            int r2 = r3.groupsSize
            int r0 = oOOO0O0O.o00oO0o.o00Ooo.OooO0o0(r0, r1, r2)
            if (r0 < 0) goto L_0x0022
            java.util.ArrayList<oOOO0O0O.o00oO0o.Wja3o2vx62> r1 = r3.anchors
            java.lang.Object r0 = r1.get(r0)
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r4)
            if (r4 == 0) goto L_0x0022
            r4 = 1
            goto L_0x0023
        L_0x0022:
            r4 = 0
        L_0x0023:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.o00O0O.OooOOO(oOOO0O0O.o00oO0o.Wja3o2vx62):boolean");
    }

    public final C3066o00o0O OooOOO0() {
        if (!this.writer) {
            if (this.readers <= 0) {
                this.writer = true;
                this.version++;
                return new C3066o00o0O(this);
            }
            C3000OooO0O0.DxDJysLV5r("Cannot start a writer when a reader is pending");
            throw null;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot start a writer when another writer is pending");
        throw null;
    }

    public final void OooOOOO(int[] iArr, int i, Object[] objArr, int i2, ArrayList arrayList, HashMap hashMap, C0777OooO0o0 oooO0o0) {
        this.groups = iArr;
        this.groupsSize = i;
        this.slots = objArr;
        this.slotsSize = i2;
        this.anchors = arrayList;
        this.sourceInformationMap = hashMap;
        this.calledByMap = oooO0o0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        r2 = r4.groupsSize;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0011, code lost:
        r3 = r4.anchors;
        r5 = oOOO0O0O.o00oO0o.o00Ooo.OooO0o0(r3, r5, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oO0o.C3026OooOoo0 OooOOOo(int r5) {
        /*
            r4 = this;
            java.util.HashMap<oOOO0O0O.o00oO0o.Wja3o2vx62, oOOO0O0O.o00oO0o.OooOoo0> r0 = r4.sourceInformationMap
            r1 = 0
            if (r0 == 0) goto L_0x0031
            boolean r2 = r4.writer
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x002b
            if (r5 < 0) goto L_0x0020
            int r2 = r4.groupsSize
            if (r5 >= r2) goto L_0x0020
            java.util.ArrayList<oOOO0O0O.o00oO0o.Wja3o2vx62> r3 = r4.anchors
            int r5 = oOOO0O0O.o00oO0o.o00Ooo.OooO0o0(r3, r5, r2)
            if (r5 < 0) goto L_0x0020
            java.lang.Object r5 = r3.get(r5)
            oOOO0O0O.o00oO0o.Wja3o2vx62 r5 = (oOOO0O0O.o00oO0o.C3060Wja3o2vx62) r5
            goto L_0x0021
        L_0x0020:
            r5 = r1
        L_0x0021:
            if (r5 == 0) goto L_0x0031
            java.lang.Object r5 = r0.get(r5)
            r1 = r5
            oOOO0O0O.o00oO0o.OooOoo0 r1 = (oOOO0O0O.o00oO0o.C3026OooOoo0) r1
            goto L_0x0031
        L_0x002b:
            java.lang.String r5 = "use active SlotWriter to crate an anchor for location instead"
            oOOO0O0O.o00oO0o.C3000OooO0O0.DxDJysLV5r(r5)
            throw r1
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.o00O0O.OooOOOo(int):oOOO0O0O.o00oO0o.OooOoo0");
    }

    public final void R7N8DF4OVS(C3066o00o0O o00o0o, int[] iArr, int i, Object[] objArr, int i2, ArrayList arrayList, HashMap hashMap, C0777OooO0o0 oooO0o0) {
        if (o00o0o.OooOoo0() != this || !this.writer) {
            SJowARcXwM.Oooo00O("Unexpected writer close()");
            throw null;
        }
        this.writer = false;
        OooOOOO(iArr, i, objArr, i2, arrayList, hashMap, oooO0o0);
    }

    public final void SJowARcXwM() {
        this.sourceInformationMap = new HashMap<>();
    }

    public final void cWbN6pumKk() {
        this.calledByMap = new C0777OooO0o0();
    }

    public final boolean isEmpty() {
        return this.groupsSize == 0;
    }

    public final Iterator iterator() {
        return new C3022OooOoO(this, 0, this.groupsSize);
    }
}
