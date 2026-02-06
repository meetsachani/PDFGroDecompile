package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.OoooOo0.C0777OooO0o0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.o00o0O  reason: case insensitive filesystem */
public final class C3066o00o0O {
    /* access modifiers changed from: private */
    public ArrayList<C3060Wja3o2vx62> anchors;
    private C0777OooO0o0 calledByMap;
    private boolean closed;
    /* access modifiers changed from: private */
    public int currentGroup;
    private int currentGroupEnd;
    /* access modifiers changed from: private */
    public int currentSlot;
    private int currentSlotEnd;
    private final C3025OooOoo endStack = new C3025OooOoo();
    private int groupGapLen;
    /* access modifiers changed from: private */
    public int groupGapStart;
    /* access modifiers changed from: private */
    public int[] groups;
    private int insertCount;
    /* access modifiers changed from: private */
    public int nodeCount;
    private final C3025OooOoo nodeCountStack = new C3025OooOoo();
    private int parent;
    private C3042OoooOO0 pendingRecalculateMarks;
    /* access modifiers changed from: private */
    public Object[] slots;
    /* access modifiers changed from: private */
    public int slotsGapLen;
    /* access modifiers changed from: private */
    public int slotsGapOwner;
    /* access modifiers changed from: private */
    public int slotsGapStart;
    /* access modifiers changed from: private */
    public HashMap<C3060Wja3o2vx62, C3026OooOoo0> sourceInformationMap;
    private final C3025OooOoo startStack = new C3025OooOoo();
    private final o00O0O table;

    public C3066o00o0O(o00O0O o00o0o) {
        this.table = o00o0o;
        this.groups = o00o0o.OooO0Oo();
        this.slots = o00o0o.OooO0o();
        this.anchors = o00o0o.OooO0O0();
        this.sourceInformationMap = o00o0o.OooO0oo();
        this.calledByMap = o00o0o.OooO0OO();
        this.groupGapStart = o00o0o.OooO0o0();
        this.groupGapLen = (this.groups.length / 5) - o00o0o.OooO0o0();
        this.slotsGapStart = o00o0o.OooO0oO();
        this.slotsGapLen = this.slots.length - o00o0o.OooO0oO();
        this.slotsGapOwner = o00o0o.OooO0o0();
        this.currentGroupEnd = o00o0o.OooO0o0();
        this.parent = -1;
    }

    public static final boolean HISPj7KHQ7(C3066o00o0O o00o0o, int i) {
        if (i < 0) {
            o00o0o.getClass();
        } else if ((o00o0o.groups[(o00o0o.OooOooO(i) * 5) + 1] & 201326592) != 0) {
            return true;
        }
        return false;
    }

    public static int OooOOOo(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void Oooo0oo(C3066o00o0O o00o0o) {
        int i = o00o0o.parent;
        int OooOooO = o00o0o.OooOooO(i);
        int[] iArr = o00o0o.groups;
        int i2 = (OooOooO * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) == 0) {
            iArr[i2] = i3 | 134217728;
            if (!o00Ooo.HISPj7KHQ7(OooOooO, iArr)) {
                o00o0o.o0ooOO0(o00o0o.OoooOOo(i, o00o0o.groups));
            }
        }
    }

    public final int OooO(C3060Wja3o2vx62 wja3o2vx62) {
        int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        return HISPj7KHQ7 < 0 ? HISPj7KHQ7 + OooOoO() : HISPj7KHQ7;
    }

    public final void OooO0oO(int i) {
        boolean z = false;
        if (i >= 0) {
            if (!(this.insertCount <= 0)) {
                SJowARcXwM.Oooo00o("Cannot call seek() while inserting");
                throw null;
            } else if (i != 0) {
                int i2 = this.currentGroup + i;
                if (i2 >= this.parent && i2 <= this.currentGroupEnd) {
                    z = true;
                }
                if (z) {
                    this.currentGroup = i2;
                    int OooOOO = OooOOO(OooOooO(i2), this.groups);
                    this.currentSlot = OooOOO;
                    this.currentSlotEnd = OooOOO;
                    return;
                }
                C3000OooO0O0.DxDJysLV5r("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
                throw null;
            }
        } else {
            C3000OooO0O0.DxDJysLV5r("Cannot seek backwards");
            throw null;
        }
    }

    public final C3060Wja3o2vx62 OooO0oo(int i) {
        ArrayList<C3060Wja3o2vx62> arrayList = this.anchors;
        int OooO0o0 = o00Ooo.OooO0o0(arrayList, i, OooOoO());
        if (OooO0o0 >= 0) {
            return arrayList.get(OooO0o0);
        }
        if (i > this.groupGapStart) {
            i = -(OooOoO() - i);
        }
        C3060Wja3o2vx62 wja3o2vx62 = new C3060Wja3o2vx62(i);
        arrayList.add(-(OooO0o0 + 1), wja3o2vx62);
        return wja3o2vx62;
    }

    public final void OooOO0(C3060Wja3o2vx62 wja3o2vx62, Object obj) {
        if (this.insertCount == 0) {
            int i = this.currentSlot;
            int i2 = this.currentSlotEnd;
            int OooO = OooO(wja3o2vx62);
            int OooOOO = OooOOO(OooOooO(OooO + 1), this.groups);
            this.currentSlot = OooOOO;
            this.currentSlotEnd = OooOOO;
            Oooo0o0(1, OooO);
            if (i >= OooOOO) {
                i++;
                i2++;
            }
            this.slots[OooOOO] = obj;
            this.currentSlot = i;
            this.currentSlotEnd = i2;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Can only append a slot if not current inserting");
        throw null;
    }

    public final void OooOO0O() {
        int i = this.insertCount;
        this.insertCount = i + 1;
        if (i == 0) {
            this.endStack.OooO00o((OooOo0() - this.groupGapLen) - this.currentGroupEnd);
        }
    }

    public final void OooOO0o(boolean z) {
        this.closed = true;
        if (z && this.startStack.DxDJysLV5r()) {
            OoooO0(OooOoO());
            OoooO(this.slots.length - this.slotsGapLen, this.groupGapStart);
            int i = this.slotsGapStart;
            C8179OooO0oO.o00O0O(i, this.slotsGapLen + i, (Object) null, this.slots);
            OoooOo0();
        }
        this.table.R7N8DF4OVS(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    public final int OooOOO(int i, int[] iArr) {
        if (i >= OooOo0()) {
            return this.slots.length - this.slotsGapLen;
        }
        int Wja3o2vx62 = o00Ooo.Wja3o2vx62(i, iArr);
        return Wja3o2vx62 < 0 ? (this.slots.length - this.slotsGapLen) + Wja3o2vx62 + 1 : Wja3o2vx62;
    }

    public final int OooOOO0(int i) {
        return OooOOO(OooOooO(i), this.groups);
    }

    public final int OooOOOO(int i) {
        return i < this.slotsGapStart ? i : i + this.slotsGapLen;
    }

    public final void OooOOo() {
        int i = this.insertCount;
        if (i > 0) {
            int i2 = i - 1;
            this.insertCount = i2;
            if (i2 != 0) {
                return;
            }
            if (this.nodeCountStack.Wja3o2vx62() == this.startStack.Wja3o2vx62()) {
                this.currentGroupEnd = (OooOo0() - this.groupGapLen) - this.endStack.OyIbF7L6XB();
            } else {
                C3000OooO0O0.DxDJysLV5r("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        } else {
            SJowARcXwM.Oooo00o("Unbalanced begin/end insert");
            throw null;
        }
    }

    public final void OooOOo0() {
        int i = 0;
        boolean z = this.insertCount > 0;
        int i2 = this.currentGroup;
        int i3 = this.currentGroupEnd;
        int i4 = this.parent;
        int OooOooO = OooOooO(i4);
        int i5 = this.nodeCount;
        int i6 = i2 - i4;
        boolean R7N8DF4OVS = o00Ooo.R7N8DF4OVS(OooOooO, this.groups);
        if (z) {
            o00Ooo.OooO0O0(OooOooO, i6, this.groups);
            o00Ooo.OooO0OO(OooOooO, i5, this.groups);
            int OyIbF7L6XB = this.nodeCountStack.OyIbF7L6XB();
            if (R7N8DF4OVS) {
                i5 = 1;
            }
            this.nodeCount = OyIbF7L6XB + i5;
            int OoooOOo = OoooOOo(i4, this.groups);
            this.parent = OoooOOo;
            int OooOoO = OoooOOo < 0 ? OooOoO() : OooOooO(OoooOOo + 1);
            if (OooOoO >= 0) {
                i = OooOOO(OooOoO, this.groups);
            }
            this.currentSlot = i;
            this.currentSlotEnd = i;
        } else if (i2 == i3) {
            int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(OooOooO, this.groups);
            int SJowARcXwM = o00Ooo.SJowARcXwM(OooOooO, this.groups);
            o00Ooo.OooO0O0(OooOooO, i6, this.groups);
            o00Ooo.OooO0OO(OooOooO, i5, this.groups);
            int OyIbF7L6XB2 = this.startStack.OyIbF7L6XB();
            this.currentGroupEnd = (OooOo0() - this.groupGapLen) - this.endStack.OyIbF7L6XB();
            this.parent = OyIbF7L6XB2;
            int OoooOOo2 = OoooOOo(i4, this.groups);
            int OyIbF7L6XB3 = this.nodeCountStack.OyIbF7L6XB();
            this.nodeCount = OyIbF7L6XB3;
            if (OoooOOo2 == OyIbF7L6XB2) {
                if (!R7N8DF4OVS) {
                    i = i5 - SJowARcXwM;
                }
                this.nodeCount = OyIbF7L6XB3 + i;
                return;
            }
            int i7 = i6 - eyd3OXAZgV;
            int i8 = R7N8DF4OVS ? 0 : i5 - SJowARcXwM;
            if (!(i7 == 0 && i8 == 0)) {
                while (OoooOOo2 != 0 && OoooOOo2 != OyIbF7L6XB2 && (i8 != 0 || i7 != 0)) {
                    int OooOooO2 = OooOooO(OoooOOo2);
                    if (i7 != 0) {
                        o00Ooo.OooO0O0(OooOooO2, o00Ooo.eyd3OXAZgV(OooOooO2, this.groups) + i7, this.groups);
                    }
                    if (i8 != 0) {
                        int[] iArr = this.groups;
                        o00Ooo.OooO0OO(OooOooO2, o00Ooo.SJowARcXwM(OooOooO2, iArr) + i8, iArr);
                    }
                    if (o00Ooo.R7N8DF4OVS(OooOooO2, this.groups)) {
                        i8 = 0;
                    }
                    OoooOOo2 = OoooOOo(OoooOOo2, this.groups);
                }
            }
            this.nodeCount += i8;
        } else {
            C3000OooO0O0.DxDJysLV5r("Expected to be at the end of a group");
            throw null;
        }
    }

    public final void OooOOoo(int i) {
        boolean z = false;
        if (this.insertCount <= 0) {
            int i2 = this.parent;
            if (i2 != i) {
                if (i >= i2 && i < this.currentGroupEnd) {
                    z = true;
                }
                if (z) {
                    int i3 = this.currentGroup;
                    int i4 = this.currentSlot;
                    int i5 = this.currentSlotEnd;
                    this.currentGroup = i;
                    o00Ooo();
                    this.currentGroup = i3;
                    this.currentSlot = i4;
                    this.currentSlotEnd = i5;
                    return;
                }
                C3000OooO0O0.DxDJysLV5r("Started group at " + i + " must be a subgroup of the group at " + i2);
                throw null;
            }
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot call ensureStarted() while inserting");
        throw null;
    }

    public final int OooOo() {
        return this.currentGroupEnd;
    }

    public final int OooOo0() {
        return this.groups.length / 5;
    }

    public final void OooOo00(int i, int i2, int i3) {
        if (i >= this.groupGapStart) {
            i = -((OooOoO() - i) + 2);
        }
        while (i3 < i2) {
            this.groups[(OooOooO(i3) * 5) + 2] = i;
            int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(OooOooO(i3), this.groups) + i3;
            OooOo00(i3, eyd3OXAZgV, i3 + 1);
            i3 = eyd3OXAZgV;
        }
    }

    public final boolean OooOo0O() {
        return this.closed;
    }

    public final int OooOo0o() {
        return this.currentGroup;
    }

    public final int OooOoO() {
        return OooOo0() - this.groupGapLen;
    }

    public final int OooOoO0() {
        return this.parent;
    }

    public final int OooOoOO() {
        return this.slots.length - this.slotsGapLen;
    }

    public final Object OooOoo(int i) {
        int OooOooO = OooOooO(i);
        if (!o00Ooo.DxDJysLV5r(OooOooO, this.groups)) {
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        Object[] objArr = this.slots;
        int[] iArr = this.groups;
        return objArr[o00Ooo.OooO0Oo(iArr[(OooOooO * 5) + 1] >> 29) + OooOOO(OooOooO, iArr)];
    }

    public final o00O0O OooOoo0() {
        return this.table;
    }

    public final int OooOooO(int i) {
        return i < this.groupGapStart ? i : i + this.groupGapLen;
    }

    public final int OooOooo(int i) {
        return this.groups[OooOooO(i) * 5];
    }

    public final void Oooo(o00O0O o00o0o, int i) {
        int i2 = i;
        C3000OooO0O0.OooO0Oo(this.insertCount > 0);
        if (i2 == 0 && this.currentGroup == 0 && this.table.OooO0o0() == 0 && o00Ooo.eyd3OXAZgV(i2, o00o0o.OooO0Oo()) == o00o0o.OooO0o0()) {
            int[] iArr = this.groups;
            Object[] objArr = this.slots;
            ArrayList<C3060Wja3o2vx62> arrayList = this.anchors;
            HashMap<C3060Wja3o2vx62, C3026OooOoo0> hashMap = this.sourceInformationMap;
            C0777OooO0o0 oooO0o0 = this.calledByMap;
            int[] OooO0Oo = o00o0o.OooO0Oo();
            int OooO0o0 = o00o0o.OooO0o0();
            Object[] OooO0o = o00o0o.OooO0o();
            int OooO0oO = o00o0o.OooO0oO();
            HashMap<C3060Wja3o2vx62, C3026OooOoo0> OooO0oo = o00o0o.OooO0oo();
            C0777OooO0o0 OooO0OO = o00o0o.OooO0OO();
            this.groups = OooO0Oo;
            this.slots = OooO0o;
            this.anchors = o00o0o.OooO0O0();
            this.groupGapStart = OooO0o0;
            this.groupGapLen = (OooO0Oo.length / 5) - OooO0o0;
            this.slotsGapStart = OooO0oO;
            this.slotsGapLen = OooO0o.length - OooO0oO;
            this.slotsGapOwner = OooO0o0;
            this.sourceInformationMap = OooO0oo;
            this.calledByMap = OooO0OO;
            o00o0o.OooOOOO(iArr, 0, objArr, 0, arrayList, hashMap, oooO0o0);
            return;
        }
        C3066o00o0O OooOOO0 = o00o0o.OooOOO0();
        try {
            OooO0O0.OooOo0(OooOOO0, i, this, true, true, false);
            OooOOO0.OooOO0o(true);
        } catch (Throwable th) {
            Throwable th2 = th;
            OooOOO0.OooOO0o(false);
            throw th2;
        }
    }

    public final boolean Oooo0(int i, int i2) {
        int i3;
        int Oooo00O;
        if (i2 == this.parent) {
            i3 = this.currentGroupEnd;
        } else {
            if (i2 > this.startStack.SJowARcXwM(0)) {
                Oooo00O = Oooo00O(i2);
            } else {
                int eyd3OXAZgV = this.startStack.eyd3OXAZgV(i2);
                if (eyd3OXAZgV < 0) {
                    Oooo00O = Oooo00O(i2);
                } else {
                    i3 = (OooOo0() - this.groupGapLen) - this.endStack.R7N8DF4OVS(eyd3OXAZgV);
                }
            }
            i3 = Oooo00O + i2;
        }
        return i > i2 && i < i3;
    }

    public final Object Oooo000(int i) {
        int OooOooO = OooOooO(i);
        if (!o00Ooo.BsUTWEAMAI(OooOooO, this.groups)) {
            return null;
        }
        Object[] objArr = this.slots;
        int[] iArr = this.groups;
        int i2 = OooOooO * 5;
        return objArr[o00Ooo.OooO0Oo(iArr[i2 + 1] >> 30) + iArr[i2 + 4]];
    }

    public final int Oooo00O(int i) {
        return o00Ooo.eyd3OXAZgV(OooOooO(i), this.groups);
    }

    public final boolean Oooo00o(int i) {
        return Oooo0(i, this.currentGroup);
    }

    public final boolean Oooo0O0(int i) {
        int i2 = this.parent;
        return (i > i2 && i < this.currentGroupEnd) || (i2 == 0 && i == 0);
    }

    public final void Oooo0OO(int i) {
        if (i > 0) {
            int i2 = this.currentGroup;
            OoooO0(i2);
            int i3 = this.groupGapStart;
            int i4 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i5 = length - i4;
            int i6 = 0;
            if (i4 < i) {
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[(max * 5)];
                int i7 = max - i5;
                C8179OooO0oO.OooooO0(0, 0, i3 * 5, iArr, iArr2);
                C8179OooO0oO.OooooO0((i3 + i7) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.groups = iArr2;
                i4 = i7;
            }
            int i8 = this.currentGroupEnd;
            if (i8 >= i3) {
                this.currentGroupEnd = i8 + i;
            }
            int i9 = i3 + i;
            this.groupGapStart = i9;
            this.groupGapLen = i4 - i;
            int OooOOO0 = i5 > 0 ? OooOOO0(i2 + i) : 0;
            if (this.slotsGapOwner >= i3) {
                i6 = this.slotsGapStart;
            }
            int OooOOOo = OooOOOo(OooOOO0, i6, this.slotsGapLen, this.slots.length);
            for (int i10 = i3; i10 < i9; i10++) {
                this.groups[(i10 * 5) + 4] = OooOOOo;
            }
            int i11 = this.slotsGapOwner;
            if (i11 >= i3) {
                this.slotsGapOwner = i11 + i;
            }
        }
    }

    public final boolean Oooo0o() {
        int i = this.currentGroup;
        if (i < this.currentGroupEnd) {
            if (o00Ooo.R7N8DF4OVS(OooOooO(i), this.groups)) {
                return true;
            }
        }
        return false;
    }

    public final void Oooo0o0(int i, int i2) {
        if (i > 0) {
            OoooO(this.currentSlot, i2);
            int i3 = this.slotsGapStart;
            int i4 = this.slotsGapLen;
            if (i4 < i) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i5 = length - i4;
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[max];
                for (int i6 = 0; i6 < max; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = max - i5;
                C8179OooO0oO.Oooooo0(objArr, 0, objArr2, 0, i3);
                C8179OooO0oO.Oooooo0(objArr, i3 + i7, objArr2, i4 + i3, length);
                this.slots = objArr2;
                i4 = i7;
            }
            int i8 = this.currentSlotEnd;
            if (i8 >= i3) {
                this.currentSlotEnd = i8 + i;
            }
            this.slotsGapStart = i3 + i;
            this.slotsGapLen = i4 - i;
        }
    }

    public final boolean Oooo0oO(int i) {
        return o00Ooo.R7N8DF4OVS(OooOooO(i), this.groups);
    }

    public final void OoooO(int i, int i2) {
        int i3 = this.slotsGapLen;
        int i4 = this.slotsGapStart;
        int i5 = this.slotsGapOwner;
        if (i4 != i) {
            Object[] objArr = this.slots;
            if (i < i4) {
                C8179OooO0oO.Oooooo0(objArr, i + i3, objArr, i, i4);
            } else {
                C8179OooO0oO.Oooooo0(objArr, i4, objArr, i4 + i3, i + i3);
            }
        }
        int min = Math.min(i2 + 1, OooOoO());
        if (i5 != min) {
            int length = this.slots.length - i3;
            if (min < i5) {
                int OooOooO = OooOooO(min);
                int OooOooO2 = OooOooO(i5);
                int i6 = this.groupGapStart;
                while (OooOooO < OooOooO2) {
                    int Wja3o2vx62 = o00Ooo.Wja3o2vx62(OooOooO, this.groups);
                    if (Wja3o2vx62 >= 0) {
                        this.groups[(OooOooO * 5) + 4] = -((length - Wja3o2vx62) + 1);
                        OooOooO++;
                        if (OooOooO == i6) {
                            OooOooO += this.groupGapLen;
                        }
                    } else {
                        C3000OooO0O0.DxDJysLV5r("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                }
            } else {
                int OooOooO3 = OooOooO(i5);
                int OooOooO4 = OooOooO(min);
                while (OooOooO3 < OooOooO4) {
                    int Wja3o2vx622 = o00Ooo.Wja3o2vx62(OooOooO3, this.groups);
                    if (Wja3o2vx622 < 0) {
                        this.groups[(OooOooO3 * 5) + 4] = Wja3o2vx622 + length + 1;
                        OooOooO3++;
                        if (OooOooO3 == this.groupGapStart) {
                            OooOooO3 += this.groupGapLen;
                        }
                    } else {
                        C3000OooO0O0.DxDJysLV5r("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                }
            }
            this.slotsGapOwner = min;
        }
        this.slotsGapStart = i;
    }

    public final void OoooO0(int i) {
        int i2;
        int HISPj7KHQ7;
        int i3;
        int i4 = this.groupGapLen;
        int i5 = this.groupGapStart;
        if (i5 != i) {
            boolean z = true;
            if (!this.anchors.isEmpty()) {
                int OooOo0 = OooOo0() - this.groupGapLen;
                if (i5 < i) {
                    for (int cWbN6pumKk = o00Ooo.cWbN6pumKk(this.anchors, i5, OooOo0); cWbN6pumKk < this.anchors.size() && (r6 = r5.HISPj7KHQ7()) < 0 && (i3 = r6 + OooOo0) < i; cWbN6pumKk++) {
                        (r5 = this.anchors.get(cWbN6pumKk)).eyd3OXAZgV(i3);
                    }
                } else {
                    for (int cWbN6pumKk2 = o00Ooo.cWbN6pumKk(this.anchors, i, OooOo0); cWbN6pumKk2 < this.anchors.size() && (HISPj7KHQ7 = r5.HISPj7KHQ7()) >= 0; cWbN6pumKk2++) {
                        (r5 = this.anchors.get(cWbN6pumKk2)).eyd3OXAZgV(-(OooOo0 - HISPj7KHQ7));
                    }
                }
            }
            if (i4 > 0) {
                int[] iArr = this.groups;
                int i6 = i * 5;
                int i7 = i4 * 5;
                int i8 = i5 * 5;
                if (i < i5) {
                    C8179OooO0oO.OooooO0(i7 + i6, i6, i8, iArr, iArr);
                } else {
                    C8179OooO0oO.OooooO0(i8, i8 + i7, i6 + i7, iArr, iArr);
                }
            }
            if (i < i5) {
                i5 = i + i4;
            }
            int OooOo02 = OooOo0();
            if (i2 >= OooOo02) {
                z = false;
            }
            C3000OooO0O0.OooO0Oo(z);
            while (i2 < OooOo02) {
                int OyIbF7L6XB = o00Ooo.OyIbF7L6XB(i2, this.groups);
                int OooOoO = OyIbF7L6XB > -2 ? OyIbF7L6XB : (OooOoO() + OyIbF7L6XB) - -2;
                if (OooOoO >= i) {
                    OooOoO = -((OooOoO() - OooOoO) - -2);
                }
                if (OooOoO != OyIbF7L6XB) {
                    this.groups[(i2 * 5) + 2] = OooOoO;
                }
                i2++;
                if (i2 == i) {
                    i2 += i4;
                }
            }
        }
        this.groupGapStart = i;
    }

    public final void OoooO00(int i) {
        if (this.insertCount == 0) {
            if (!(i >= 0)) {
                C3000OooO0O0.DxDJysLV5r("Parameter offset is out of bounds");
                throw null;
            } else if (i != 0) {
                int i2 = this.currentGroup;
                int i3 = this.parent;
                int i4 = this.currentGroupEnd;
                int i5 = i;
                int i6 = i2;
                while (i5 > 0) {
                    i6 += o00Ooo.eyd3OXAZgV(OooOooO(i6), this.groups);
                    if (i6 <= i4) {
                        i5--;
                    } else {
                        C3000OooO0O0.DxDJysLV5r("Parameter offset is out of bounds");
                        throw null;
                    }
                }
                int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(OooOooO(i6), this.groups);
                int OooOOO = OooOOO(OooOooO(this.currentGroup), this.groups);
                int OooOOO2 = OooOOO(OooOooO(i6), this.groups);
                int i7 = i6 + eyd3OXAZgV;
                int OooOOO3 = OooOOO(OooOooO(i7), this.groups);
                int i8 = OooOOO3 - OooOOO2;
                Oooo0o0(i8, Math.max(this.currentGroup - 1, 0));
                Oooo0OO(eyd3OXAZgV);
                int[] iArr = this.groups;
                int OooOooO = OooOooO(i7) * 5;
                C8179OooO0oO.OooooO0(OooOooO(i2) * 5, OooOooO, (eyd3OXAZgV * 5) + OooOooO, iArr, iArr);
                if (i8 > 0) {
                    Object[] objArr = this.slots;
                    C8179OooO0oO.Oooooo0(objArr, OooOOO, objArr, OooOOOO(OooOOO2 + i8), OooOOOO(OooOOO3 + i8));
                }
                int i9 = OooOOO2 + i8;
                int i10 = i9 - OooOOO;
                int i11 = this.slotsGapStart;
                int i12 = this.slotsGapLen;
                int length = this.slots.length;
                int i13 = this.slotsGapOwner;
                int i14 = i2 + eyd3OXAZgV;
                int i15 = i2;
                while (i15 < i14) {
                    int OooOooO2 = OooOooO(i15);
                    int i16 = i14;
                    int i17 = i10;
                    iArr[(OooOooO2 * 5) + 4] = OooOOOo(OooOOOo(OooOOO(OooOooO2, iArr) - i10, i13 < OooOooO2 ? 0 : i11, i12, length), this.slotsGapStart, this.slotsGapLen, this.slots.length);
                    i15++;
                    i14 = i16;
                    i10 = i17;
                    i11 = i11;
                    i12 = i12;
                }
                int i18 = i7 + eyd3OXAZgV;
                int OooOoO = OooOoO();
                int cWbN6pumKk = o00Ooo.cWbN6pumKk(this.anchors, i7, OooOoO);
                ArrayList arrayList = new ArrayList();
                if (cWbN6pumKk >= 0) {
                    while (cWbN6pumKk < this.anchors.size() && (r12 = OooO(r10)) >= i7 && r12 < i18) {
                        arrayList.add((r10 = this.anchors.get(cWbN6pumKk)));
                        this.anchors.remove(cWbN6pumKk);
                    }
                }
                int i19 = i2 - i7;
                int size = arrayList.size();
                for (int i20 = 0; i20 < size; i20++) {
                    C3060Wja3o2vx62 wja3o2vx62 = (C3060Wja3o2vx62) arrayList.get(i20);
                    int OooO = OooO(wja3o2vx62) + i19;
                    if (OooO >= this.groupGapStart) {
                        wja3o2vx62.eyd3OXAZgV(-(OooOoO - OooO));
                    } else {
                        wja3o2vx62.eyd3OXAZgV(OooO);
                    }
                    this.anchors.add(o00Ooo.cWbN6pumKk(this.anchors, OooO, OooOoO), wja3o2vx62);
                }
                if (!OoooOoo(i7, eyd3OXAZgV)) {
                    OooOo00(i3, this.currentGroupEnd, i2);
                    if (i8 > 0) {
                        Ooooo00(i9, i8, i7 - 1);
                        return;
                    }
                    return;
                }
                C3000OooO0O0.DxDJysLV5r("Unexpectedly removed anchors");
                throw null;
            }
        } else {
            C3000OooO0O0.DxDJysLV5r("Cannot move a group while inserting");
            throw null;
        }
    }

    /* JADX INFO: finally extract failed */
    public final List OoooO0O(o00O0O o00o0o) {
        C3000OooO0O0.OooO0Oo(this.insertCount <= 0 && Oooo00O(this.currentGroup + 1) == 1);
        int i = this.currentGroup;
        int i2 = this.currentSlot;
        int i3 = this.currentSlotEnd;
        OooO0oO(1);
        o00Ooo();
        OooOO0O();
        C3066o00o0O OooOOO0 = o00o0o.OooOOO0();
        try {
            List OooOo0 = OooO0O0.OooOo0(OooOOO0, 2, this, false, true, true);
            OooOOO0.OooOO0o(true);
            OooOOo();
            OooOOo0();
            this.currentGroup = i;
            this.currentSlot = i2;
            this.currentSlotEnd = i3;
            return OooOo0;
        } catch (Throwable th) {
            OooOOO0.OooOO0o(false);
            throw th;
        }
    }

    public final Object OoooOO0(int i) {
        int OooOooO = OooOooO(i);
        if (o00Ooo.R7N8DF4OVS(OooOooO, this.groups)) {
            return this.slots[OooOOOO(OooOOO(OooOooO, this.groups))];
        }
        return null;
    }

    public final int OoooOOO(int i) {
        return OoooOOo(i, this.groups);
    }

    public final int OoooOOo(int i, int[] iArr) {
        int OyIbF7L6XB = o00Ooo.OyIbF7L6XB(OooOooO(i), iArr);
        return OyIbF7L6XB > -2 ? OyIbF7L6XB : OooOoO() + OyIbF7L6XB + 2;
    }

    public final void OoooOo0() {
        boolean z;
        C3042OoooOO0 ooooOO0 = this.pendingRecalculateMarks;
        if (ooooOO0 != null) {
            while (ooooOO0.Wja3o2vx62()) {
                int DxDJysLV5r = ooooOO0.DxDJysLV5r();
                int OooOooO = OooOooO(DxDJysLV5r);
                int i = DxDJysLV5r + 1;
                int Oooo00O = Oooo00O(DxDJysLV5r) + DxDJysLV5r;
                while (true) {
                    if (i >= Oooo00O) {
                        z = false;
                        break;
                    } else if ((this.groups[(OooOooO(i) * 5) + 1] & 201326592) != 0) {
                        z = true;
                        break;
                    } else {
                        i += Oooo00O(i);
                    }
                }
                if (o00Ooo.HISPj7KHQ7(OooOooO, this.groups) != z) {
                    int[] iArr = this.groups;
                    int i2 = (OooOooO * 5) + 1;
                    if (z) {
                        iArr[i2] = iArr[i2] | 67108864;
                    } else {
                        iArr[i2] = iArr[i2] & -67108865;
                    }
                    int OoooOOo = OoooOOo(DxDJysLV5r, iArr);
                    if (OoooOOo >= 0) {
                        ooooOO0.HISPj7KHQ7(OoooOOo);
                    }
                }
            }
        }
    }

    public final boolean OoooOoO() {
        if (this.insertCount == 0) {
            int i = this.currentGroup;
            int i2 = this.currentSlot;
            int OooOOO = OooOOO(OooOooO(i), this.groups);
            int OooooOo = OooooOo();
            o00Oo0(this.parent);
            C3042OoooOO0 ooooOO0 = this.pendingRecalculateMarks;
            if (ooooOO0 != null) {
                while (ooooOO0.Wja3o2vx62() && ooooOO0.eyd3OXAZgV() >= i) {
                    ooooOO0.DxDJysLV5r();
                }
            }
            boolean OoooOoo = OoooOoo(i, this.currentGroup - i);
            Ooooo00(OooOOO, this.currentSlot - OooOOO, i - 1);
            this.currentGroup = i;
            this.currentSlot = i2;
            this.nodeCount -= OooooOo;
            return OoooOoo;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot remove group while inserting");
        throw null;
    }

    public final boolean OoooOoo(int i, int i2) {
        boolean z = false;
        if (i2 > 0) {
            ArrayList<C3060Wja3o2vx62> arrayList = this.anchors;
            OoooO0(i);
            if (!arrayList.isEmpty()) {
                HashMap<C3060Wja3o2vx62, C3026OooOoo0> hashMap = this.sourceInformationMap;
                int i3 = i + i2;
                int cWbN6pumKk = o00Ooo.cWbN6pumKk(this.anchors, i3, OooOo0() - this.groupGapLen);
                if (cWbN6pumKk >= this.anchors.size()) {
                    cWbN6pumKk--;
                }
                int i4 = cWbN6pumKk + 1;
                int i5 = 0;
                while (cWbN6pumKk >= 0) {
                    C3060Wja3o2vx62 wja3o2vx62 = this.anchors.get(cWbN6pumKk);
                    int OooO = OooO(wja3o2vx62);
                    if (OooO < i) {
                        break;
                    }
                    if (OooO < i3) {
                        wja3o2vx62.eyd3OXAZgV(Integer.MIN_VALUE);
                        if (hashMap != null) {
                            C3026OooOoo0 remove = hashMap.remove(wja3o2vx62);
                        }
                        if (i5 == 0) {
                            i5 = cWbN6pumKk + 1;
                        }
                        i4 = cWbN6pumKk;
                    }
                    cWbN6pumKk--;
                }
                if (i4 < i5) {
                    z = true;
                }
                if (z) {
                    this.anchors.subList(i4, i5).clear();
                }
            }
            this.groupGapStart = i;
            this.groupGapLen += i2;
            int i6 = this.slotsGapOwner;
            if (i6 > i) {
                this.slotsGapOwner = Math.max(i, i6 - i2);
            }
            int i7 = this.currentGroupEnd;
            if (i7 >= this.groupGapStart) {
                this.currentGroupEnd = i7 - i2;
            }
            int i8 = this.parent;
            if (i8 >= 0) {
                if (o00Ooo.HISPj7KHQ7(OooOooO(i8), this.groups)) {
                    o0ooOO0(i8);
                }
            }
        }
        return z;
    }

    public final void Ooooo00(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.slotsGapLen;
            int i5 = i + i2;
            OoooO(i5, i3);
            this.slotsGapStart = i;
            this.slotsGapLen = i4 + i2;
            C8179OooO0oO.o00O0O(i, i5, (Object) null, this.slots);
            int i6 = this.currentSlotEnd;
            if (i6 >= i) {
                this.currentSlotEnd = i6 - i2;
            }
        }
    }

    public final void Ooooo0o() {
        if (this.insertCount == 0) {
            OoooOo0();
            this.currentGroup = 0;
            this.currentGroupEnd = OooOo0() - this.groupGapLen;
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
            this.nodeCount = 0;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Cannot reset when inserting");
        throw null;
    }

    public final Object OooooO0(int i, int i2, Object obj) {
        int OooOOOO = OooOOOO(Ooooooo(i, i2));
        Object[] objArr = this.slots;
        Object obj2 = objArr[OooOOOO];
        objArr[OooOOOO] = obj;
        return obj2;
    }

    public final Object OooooOO(int i, Object obj) {
        return OooooO0(this.currentGroup, i, obj);
    }

    public final int OooooOo() {
        int OooOooO = OooOooO(this.currentGroup);
        int eyd3OXAZgV = o00Ooo.eyd3OXAZgV(OooOooO, this.groups) + this.currentGroup;
        this.currentGroup = eyd3OXAZgV;
        this.currentSlot = OooOOO(OooOooO(eyd3OXAZgV), this.groups);
        if (o00Ooo.R7N8DF4OVS(OooOooO, this.groups)) {
            return 1;
        }
        return o00Ooo.SJowARcXwM(OooOooO, this.groups);
    }

    public final Object Oooooo(C3060Wja3o2vx62 wja3o2vx62) {
        int OooO = OooO(wja3o2vx62);
        int OoooooO = OoooooO(OooOooO(OooO), this.groups);
        if (OoooooO >= OooOOO(OooOooO(OooO + 1), this.groups)) {
            return C3058R7N8DF4OVS.HISPj7KHQ7();
        }
        return this.slots[OooOOOO(OoooooO)];
    }

    public final void Oooooo0() {
        int i = this.currentGroupEnd;
        this.currentGroup = i;
        this.currentSlot = OooOOO(OooOooO(i), this.groups);
    }

    public final int OoooooO(int i, int[] iArr) {
        if (i >= OooOo0()) {
            return this.slots.length - this.slotsGapLen;
        }
        int OooO00o = o00Ooo.OooO00o(i, iArr);
        return OooO00o < 0 ? (this.slots.length - this.slotsGapLen) + OooO00o + 1 : OooO00o;
    }

    public final int Ooooooo(int i, int i2) {
        int OoooooO = OoooooO(OooOooO(i), this.groups);
        int i3 = OoooooO + i2;
        if (i3 >= OoooooO && i3 < OooOOO(OooOooO(i + 1), this.groups)) {
            return i3;
        }
        C3000OooO0O0.DxDJysLV5r("Write to an invalid slot index " + i2 + " for group " + i);
        throw null;
    }

    public final int o000oOoO(int i) {
        return o00Ooo.SJowARcXwM(OooOooO(i), this.groups);
    }

    public final int o00O0O(int i) {
        return OoooooO(OooOooO(i), this.groups);
    }

    public final C3026OooOoo0 o00Oo0(int i) {
        C3060Wja3o2vx62 oo000o;
        HashMap<C3060Wja3o2vx62, C3026OooOoo0> hashMap = this.sourceInformationMap;
        if (hashMap == null || (oo000o = oo000o(i)) == null) {
            return null;
        }
        return hashMap.get(oo000o);
    }

    public final void o00Ooo() {
        if (this.insertCount == 0) {
            o00o0O(C3058R7N8DF4OVS.HISPj7KHQ7(), 0, C3058R7N8DF4OVS.HISPj7KHQ7(), false);
        } else {
            C3000OooO0O0.DxDJysLV5r("Key must be supplied when inserting");
            throw null;
        }
    }

    public final void o00o0O(Object obj, int i, Object obj2, boolean z) {
        int i2;
        Object obj3 = obj;
        Object obj4 = obj2;
        int i3 = this.parent;
        boolean z2 = this.insertCount > 0;
        this.nodeCountStack.OooO00o(this.nodeCount);
        if (z2) {
            int i4 = this.currentGroup;
            int OooOOO = OooOOO(OooOooO(i4), this.groups);
            Oooo0OO(1);
            this.currentSlot = OooOOO;
            this.currentSlotEnd = OooOOO;
            int OooOooO = OooOooO(i4);
            boolean z3 = obj3 != C3058R7N8DF4OVS.HISPj7KHQ7();
            int i5 = (z || obj4 == C3058R7N8DF4OVS.HISPj7KHQ7()) ? 0 : 1;
            int OooOOOo = OooOOOo(OooOOO, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (OooOOOo >= 0 && this.slotsGapOwner < i4) {
                OooOOOo = -(((this.slots.length - this.slotsGapLen) - OooOOOo) + 1);
            }
            int[] iArr = this.groups;
            int i6 = this.parent;
            int i7 = z ? 1073741824 : 0;
            int i8 = z3 ? 536870912 : 0;
            int i9 = i5 != 0 ? 268435456 : 0;
            int i10 = OooOooO * 5;
            iArr[i10] = i;
            iArr[i10 + 1] = i7 | i8 | i9;
            iArr[i10 + 2] = i6;
            iArr[i10 + 3] = 0;
            iArr[i10 + 4] = OooOOOo;
            int i11 = (z ? 1 : 0) + (z3 ? 1 : 0) + i5;
            if (i11 > 0) {
                Oooo0o0(i11, i4);
                Object[] objArr = this.slots;
                int i12 = this.currentSlot;
                if (z) {
                    objArr[i12] = obj4;
                    i12++;
                }
                if (z3) {
                    objArr[i12] = obj3;
                    i12++;
                }
                if (i5 != 0) {
                    objArr[i12] = obj4;
                    i12++;
                }
                this.currentSlot = i12;
            }
            this.nodeCount = 0;
            i2 = i4 + 1;
            this.parent = i4;
            this.currentGroup = i2;
            if (i3 >= 0) {
                o00Oo0(i3);
            }
        } else {
            this.startStack.OooO00o(i3);
            this.endStack.OooO00o((OooOo0() - this.groupGapLen) - this.currentGroupEnd);
            int i13 = this.currentGroup;
            int OooOooO2 = OooOooO(i13);
            if (!C8255OooO0o0.OooO0o(obj4, C3058R7N8DF4OVS.HISPj7KHQ7())) {
                if (z) {
                    o0ooOOo(this.currentGroup, obj4);
                } else {
                    o00oO0O(obj4);
                }
            }
            this.currentSlot = OoooooO(OooOooO2, this.groups);
            this.currentSlotEnd = OooOOO(OooOooO(this.currentGroup + 1), this.groups);
            this.nodeCount = o00Ooo.SJowARcXwM(OooOooO2, this.groups);
            this.parent = i13;
            this.currentGroup = i13 + 1;
            i2 = i13 + o00Ooo.eyd3OXAZgV(OooOooO2, this.groups);
        }
        this.currentGroupEnd = i2;
    }

    public final void o00oO0O(Object obj) {
        int OooOooO = OooOooO(this.currentGroup);
        if (o00Ooo.DxDJysLV5r(OooOooO, this.groups)) {
            Object[] objArr = this.slots;
            int[] iArr = this.groups;
            objArr[OooOOOO(o00Ooo.OooO0Oo(iArr[(OooOooO * 5) + 1] >> 29) + OooOOO(OooOooO, iArr))] = obj;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Updating the data of a group that was not created with a data slot");
        throw null;
    }

    public final void o00oO0o(Object obj) {
        if (this.insertCount > 0) {
            Oooo0o0(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i = this.currentSlot;
        this.currentSlot = i + 1;
        Object obj2 = objArr[OooOOOO(i)];
        int i2 = this.currentSlot;
        if (i2 <= this.currentSlotEnd) {
            this.slots[OooOOOO(i2 - 1)] = obj;
        } else {
            C3000OooO0O0.DxDJysLV5r("Writing to an invalid slot");
            throw null;
        }
    }

    public final void o00ooo(int i) {
        boolean z = false;
        C3000OooO0O0.OooO0Oo(i > 0);
        int i2 = this.parent;
        int OoooooO = OoooooO(OooOooO(i2), this.groups);
        int OooOOO = OooOOO(OooOooO(i2 + 1), this.groups) - i;
        if (OooOOO >= OoooooO) {
            z = true;
        }
        C3000OooO0O0.OooO0Oo(z);
        Ooooo00(OooOOO, i, i2);
        int i3 = this.currentSlot;
        if (i3 >= OoooooO) {
            this.currentSlot = i3 - i;
        }
    }

    public final int o0OoOo0(int i) {
        return OooOOO(OooOooO(Oooo00O(i) + i), this.groups);
    }

    public final void o0ooOO0(int i) {
        if (i >= 0) {
            C3042OoooOO0 ooooOO0 = this.pendingRecalculateMarks;
            if (ooooOO0 == null) {
                ooooOO0 = new C3042OoooOO0();
                this.pendingRecalculateMarks = ooooOO0;
            }
            ooooOO0.HISPj7KHQ7(i);
        }
    }

    public final void o0ooOOo(int i, Object obj) {
        int OooOooO = OooOooO(i);
        int[] iArr = this.groups;
        if (OooOooO < iArr.length && o00Ooo.R7N8DF4OVS(OooOooO, iArr)) {
            this.slots[OooOOOO(OooOOO(OooOooO, this.groups))] = obj;
            return;
        }
        C3000OooO0O0.DxDJysLV5r("Updating the node of a group at " + i + " that was not created with as a node group");
        throw null;
    }

    public final void o0ooOoO() {
        this.sourceInformationMap = this.table.OooO0oo();
        this.calledByMap = this.table.OooO0OO();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r1 = r3.anchors;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oO0o.C3060Wja3o2vx62 oo000o(int r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 < 0) goto L_0x001c
            int r1 = r3.OooOoO()
            if (r4 >= r1) goto L_0x001c
            java.util.ArrayList<oOOO0O0O.o00oO0o.Wja3o2vx62> r1 = r3.anchors
            int r2 = r3.OooOoO()
            int r4 = oOOO0O0O.o00oO0o.o00Ooo.OooO0o0(r1, r4, r2)
            if (r4 < 0) goto L_0x001c
            java.lang.Object r4 = r1.get(r4)
            r0 = r4
            oOOO0O0O.o00oO0o.Wja3o2vx62 r0 = (oOOO0O0O.o00oO0o.C3060Wja3o2vx62) r0
        L_0x001c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.C3066o00o0O.oo000o(int):oOOO0O0O.o00oO0o.Wja3o2vx62");
    }

    public final int ooOO(int i) {
        return OooOOO(OooOooO(i + 1), this.groups);
    }

    public final String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + OooOoO() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }
}
