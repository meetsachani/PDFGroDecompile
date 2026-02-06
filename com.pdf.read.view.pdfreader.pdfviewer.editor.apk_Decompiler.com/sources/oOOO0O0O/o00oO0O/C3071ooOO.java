package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oO0o.ooOO  reason: case insensitive filesystem */
public final class C3071ooOO {
    private boolean closed;
    private int currentEnd;
    private int currentGroup;
    private int currentSlot;
    private int currentSlotEnd;
    private final C3025OooOoo currentSlotStack = new C3025OooOoo();
    private int emptyCount;
    private final int[] groups;
    private final int groupsSize;
    private boolean hadNext;
    private int parent = -1;
    private final Object[] slots;
    private final int slotsSize;
    private HashMap<C3060Wja3o2vx62, C3026OooOoo0> sourceInformationMap;
    private final o00O0O table;

    public C3071ooOO(o00O0O o00o0o) {
        this.table = o00o0o;
        this.groups = o00o0o.OooO0Oo();
        int OooO0o0 = o00o0o.OooO0o0();
        this.groupsSize = OooO0o0;
        this.slots = o00o0o.OooO0o();
        this.slotsSize = o00o0o.OooO0oO();
        this.currentEnd = OooO0o0;
    }

    public final boolean BsUTWEAMAI(int i) {
        return o00Ooo.HISPj7KHQ7(i, this.groups);
    }

    public final void DxDJysLV5r() {
        this.closed = true;
        this.table.BsUTWEAMAI(this, this.sourceInformationMap);
    }

    public final C3060Wja3o2vx62 HISPj7KHQ7(int i) {
        ArrayList OooO0O0 = this.table.OooO0O0();
        int OooO0o0 = o00Ooo.OooO0o0(OooO0O0, i, this.groupsSize);
        if (OooO0o0 >= 0) {
            return (C3060Wja3o2vx62) OooO0O0.get(OooO0o0);
        }
        C3060Wja3o2vx62 wja3o2vx62 = new C3060Wja3o2vx62(i);
        OooO0O0.add(-(OooO0o0 + 1), wja3o2vx62);
        return wja3o2vx62;
    }

    public final boolean OooO() {
        return this.hadNext;
    }

    public final int OooO00o() {
        return this.currentEnd;
    }

    public final int OooO0O0() {
        return this.currentGroup;
    }

    public final Object OooO0OO() {
        int i = this.currentGroup;
        if (i < this.currentEnd) {
            return Wja3o2vx62(i, this.groups);
        }
        return 0;
    }

    public final int OooO0Oo() {
        return this.currentEnd;
    }

    public final Object OooO0o() {
        int i = this.currentGroup;
        if (i >= this.currentEnd) {
            return null;
        }
        int[] iArr = this.groups;
        if (!o00Ooo.BsUTWEAMAI(i, iArr)) {
            return null;
        }
        int i2 = i * 5;
        return this.slots[o00Ooo.OooO0Oo(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final int OooO0o0() {
        int i = this.currentGroup;
        if (i < this.currentEnd) {
            return this.groups[i * 5];
        }
        return 0;
    }

    public final int OooO0oO() {
        return o00Ooo.eyd3OXAZgV(this.currentGroup, this.groups);
    }

    public final int OooO0oo() {
        return this.currentSlot - o00Ooo.OooO00o(this.parent, this.groups);
    }

    public final boolean OooOO0() {
        int i = this.currentGroup;
        return i < this.currentEnd && o00Ooo.BsUTWEAMAI(i, this.groups);
    }

    public final boolean OooOO0O() {
        return this.emptyCount > 0;
    }

    public final int OooOO0o() {
        return this.parent;
    }

    public final int OooOOO() {
        return this.currentSlotEnd - this.currentSlot;
    }

    public final int OooOOO0() {
        int i = this.parent;
        if (i >= 0) {
            return o00Ooo.SJowARcXwM(i, this.groups);
        }
        return 0;
    }

    public final int OooOOOO() {
        return this.groupsSize;
    }

    public final o00O0O OooOOOo() {
        return this.table;
    }

    public final Object OooOOo(int i) {
        return OooOOoo(this.currentGroup, i);
    }

    public final Object OooOOo0(int i) {
        return Wja3o2vx62(i, this.groups);
    }

    public final Object OooOOoo(int i, int i2) {
        int OooO00o = o00Ooo.OooO00o(i, this.groups);
        int i3 = i + 1;
        int i4 = OooO00o + i2;
        return i4 < (i3 < this.groupsSize ? o00Ooo.Wja3o2vx62(i3, this.groups) : this.slotsSize) ? this.slots[i4] : C3058R7N8DF4OVS.HISPj7KHQ7();
    }

    public final boolean OooOo(int i) {
        return o00Ooo.BsUTWEAMAI(i, this.groups);
    }

    public final Object OooOo0(int i) {
        int[] iArr = this.groups;
        if (!o00Ooo.BsUTWEAMAI(i, iArr)) {
            return null;
        }
        int i2 = i * 5;
        return this.slots[o00Ooo.OooO0Oo(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final int OooOo00(int i) {
        return this.groups[i * 5];
    }

    public final int OooOo0O(int i) {
        return o00Ooo.eyd3OXAZgV(i, this.groups);
    }

    public final boolean OooOo0o(int i) {
        return (this.groups[(i * 5) + 1] & 134217728) != 0;
    }

    public final boolean OooOoO() {
        return o00Ooo.R7N8DF4OVS(this.currentGroup, this.groups);
    }

    public final boolean OooOoO0() {
        return OooOO0O() || this.currentGroup == this.currentEnd;
    }

    public final boolean OooOoOO(int i) {
        return o00Ooo.R7N8DF4OVS(i, this.groups);
    }

    public final Object OooOoo(int i) {
        if (!o00Ooo.R7N8DF4OVS(i, this.groups)) {
            return null;
        }
        int[] iArr = this.groups;
        return o00Ooo.R7N8DF4OVS(i, iArr) ? this.slots[iArr[(i * 5) + 4]] : C3058R7N8DF4OVS.HISPj7KHQ7();
    }

    public final Object OooOoo0() {
        int i;
        if (this.emptyCount > 0 || (i = this.currentSlot) >= this.currentSlotEnd) {
            this.hadNext = false;
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        this.hadNext = true;
        Object[] objArr = this.slots;
        this.currentSlot = i + 1;
        return objArr[i];
    }

    public final int OooOooO(int i) {
        return o00Ooo.SJowARcXwM(i, this.groups);
    }

    public final int OooOooo(int i) {
        return o00Ooo.OyIbF7L6XB(i, this.groups);
    }

    public final void Oooo0() {
        if (this.emptyCount == 0) {
            this.currentGroup = this.currentEnd;
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot skip the enclosing group while in an empty region");
        throw null;
    }

    public final void Oooo000(int i) {
        if (this.emptyCount == 0) {
            this.currentGroup = i;
            int OyIbF7L6XB = i < this.groupsSize ? o00Ooo.OyIbF7L6XB(i, this.groups) : -1;
            this.parent = OyIbF7L6XB;
            if (OyIbF7L6XB < 0) {
                this.currentEnd = this.groupsSize;
            } else {
                this.currentEnd = o00Ooo.eyd3OXAZgV(OyIbF7L6XB, this.groups) + OyIbF7L6XB;
            }
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot reposition while in an empty region");
        throw null;
    }

    public final void Oooo00O(int i) {
        int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(i, this.groups) + i;
        int i2 = this.currentGroup;
        if (i2 >= i && i2 <= eyd3OXAZgV) {
            this.parent = i;
            this.currentEnd = eyd3OXAZgV;
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Index " + i + " is not a parent of " + i2);
        throw null;
    }

    public final int Oooo00o() {
        int i = 1;
        if (this.emptyCount == 0) {
            if (!o00Ooo.R7N8DF4OVS(this.currentGroup, this.groups)) {
                i = o00Ooo.SJowARcXwM(this.currentGroup, this.groups);
            }
            int i2 = this.currentGroup;
            this.currentGroup = o00Ooo.eyd3OXAZgV(i2, this.groups) + i2;
            return i;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot skip while in an empty region");
        throw null;
    }

    public final void Oooo0O0() {
        if (this.emptyCount <= 0) {
            int i = this.parent;
            int i2 = this.currentGroup;
            if (o00Ooo.OyIbF7L6XB(i2, this.groups) == i) {
                HashMap<C3060Wja3o2vx62, C3026OooOoo0> hashMap = this.sourceInformationMap;
                if (hashMap != null) {
                    C3026OooOoo0 oooOoo0 = hashMap.get(HISPj7KHQ7(i));
                }
                C3025OooOoo oooOoo = this.currentSlotStack;
                int i3 = this.currentSlot;
                int i4 = this.currentSlotEnd;
                if (i3 == 0 && i4 == 0) {
                    oooOoo.OooO00o(-1);
                } else {
                    oooOoo.OooO00o(i3);
                }
                this.parent = i2;
                this.currentEnd = o00Ooo.eyd3OXAZgV(i2, this.groups) + i2;
                int i5 = i2 + 1;
                this.currentGroup = i5;
                this.currentSlot = o00Ooo.OooO00o(i2, this.groups);
                this.currentSlotEnd = i2 >= this.groupsSize - 1 ? this.slotsSize : o00Ooo.Wja3o2vx62(i5, this.groups);
                return;
            }
            SJowARcXwM.Oooo00O("Invalid slot table detected");
            throw null;
        }
    }

    public final void Oooo0OO() {
        if (this.emptyCount <= 0) {
            if (o00Ooo.R7N8DF4OVS(this.currentGroup, this.groups)) {
                Oooo0O0();
            } else {
                SJowARcXwM.Oooo00O("Expected a node group");
                throw null;
            }
        }
    }

    public final boolean OyIbF7L6XB() {
        return this.closed;
    }

    public final void R7N8DF4OVS() {
        int i = this.emptyCount;
        if (i > 0) {
            this.emptyCount = i - 1;
        } else {
            SJowARcXwM.Oooo00O("Unbalanced begin/end empty");
            throw null;
        }
    }

    public final ArrayList SJowARcXwM() {
        ArrayList arrayList = new ArrayList();
        if (this.emptyCount > 0) {
            return arrayList;
        }
        int i = this.currentGroup;
        int i2 = 0;
        while (i < this.currentEnd) {
            int[] iArr = this.groups;
            int i3 = i * 5;
            arrayList.add(new Oooo000(o00Ooo.BsUTWEAMAI(i, iArr) ? this.slots[o00Ooo.OooO0Oo(iArr[i3 + 1] >> 30) + iArr[i3 + 4]] : null, iArr[i3], i, o00Ooo.R7N8DF4OVS(i, this.groups) ? 1 : o00Ooo.SJowARcXwM(i, this.groups), i2));
            i += o00Ooo.eyd3OXAZgV(i, this.groups);
            i2++;
        }
        return arrayList;
    }

    public final Object Wja3o2vx62(int i, int[] iArr) {
        int i2;
        if (!o00Ooo.DxDJysLV5r(i, iArr)) {
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        Object[] objArr = this.slots;
        int i3 = i * 5;
        if (i3 >= iArr.length) {
            i2 = iArr.length;
        } else {
            i2 = o00Ooo.OooO0Oo(iArr[i3 + 1] >> 29) + iArr[i3 + 4];
        }
        return objArr[i2];
    }

    public final void cWbN6pumKk() {
        if (this.emptyCount == 0) {
            if (this.currentGroup == this.currentEnd) {
                int OyIbF7L6XB = o00Ooo.OyIbF7L6XB(this.parent, this.groups);
                this.parent = OyIbF7L6XB;
                this.currentEnd = OyIbF7L6XB < 0 ? this.groupsSize : o00Ooo.eyd3OXAZgV(OyIbF7L6XB, this.groups) + OyIbF7L6XB;
                int OyIbF7L6XB2 = this.currentSlotStack.OyIbF7L6XB();
                if (OyIbF7L6XB2 < 0) {
                    this.currentSlot = 0;
                    this.currentSlotEnd = 0;
                    return;
                }
                this.currentSlot = OyIbF7L6XB2;
                this.currentSlotEnd = OyIbF7L6XB >= this.groupsSize - 1 ? this.slotsSize : o00Ooo.Wja3o2vx62(OyIbF7L6XB + 1, this.groups);
                return;
            }
            C3000OooO0O0.DxDJysLV5r("endGroup() not called at the end of a group");
            throw null;
        }
    }

    public final void eyd3OXAZgV() {
        this.emptyCount++;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.currentGroup);
        sb.append(", key=");
        sb.append(OooO0o0());
        sb.append(", parent=");
        sb.append(this.parent);
        sb.append(", end=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.currentEnd, ')');
    }
}
