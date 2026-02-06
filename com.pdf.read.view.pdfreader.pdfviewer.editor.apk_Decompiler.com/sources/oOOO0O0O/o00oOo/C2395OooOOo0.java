package oOOO0O0O.o00OoO;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: oOOO0O0O.o00OoO.OooOOo0  reason: case insensitive filesystem */
public final class C2395OooOOo0 {
    private static final int FLAG_CHANGED = 2;
    private static final int FLAG_MASK = 15;
    private static final int FLAG_MOVED = 12;
    private static final int FLAG_MOVED_CHANGED = 4;
    private static final int FLAG_MOVED_NOT_CHANGED = 8;
    private static final int FLAG_NOT_CHANGED = 1;
    private static final int FLAG_OFFSET = 4;
    private final C2390OooOOO mCallback;
    private final boolean mDetectMoves = true;
    private final List<C2393OooOOOo> mDiagonals;
    private final int[] mNewItemStatuses;
    private final int mNewListSize;
    private final int[] mOldItemStatuses;
    private final int mOldListSize;

    public C2395OooOOo0(C2375BsUTWEAMAI bsUTWEAMAI, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i;
        C2393OooOOOo oooOOOo;
        int i2;
        this.mDiagonals = arrayList;
        this.mOldItemStatuses = iArr;
        this.mNewItemStatuses = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.mCallback = bsUTWEAMAI;
        C2440R7N8DF4OVS r7n8df4ovs = bsUTWEAMAI.HISPj7KHQ7;
        int size = ((List) r7n8df4ovs.o0000OOO).size();
        this.mOldListSize = size;
        int size2 = ((List) r7n8df4ovs.o0000OOo).size();
        this.mNewListSize = size2;
        C2393OooOOOo oooOOOo2 = arrayList.isEmpty() ? null : (C2393OooOOOo) arrayList.get(0);
        if (!(oooOOOo2 != null && oooOOOo2.HISPj7KHQ7 == 0 && oooOOOo2.Wja3o2vx62 == 0)) {
            arrayList.add(0, new C2393OooOOOo(0, 0, 0));
        }
        arrayList.add(new C2393OooOOOo(size, size2, 0));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C2393OooOOOo oooOOOo3 = (C2393OooOOOo) it2.next();
            for (int i3 = 0; i3 < oooOOOo3.eyd3OXAZgV; i3++) {
                int i4 = oooOOOo3.HISPj7KHQ7 + i3;
                int i5 = oooOOOo3.Wja3o2vx62 + i3;
                int i6 = this.mCallback.HISPj7KHQ7(i4, i5) ? 1 : 2;
                this.mOldItemStatuses[i4] = (i5 << 4) | i6;
                this.mNewItemStatuses[i5] = (i4 << 4) | i6;
            }
        }
        if (this.mDetectMoves) {
            int i7 = 0;
            for (C2393OooOOOo next : this.mDiagonals) {
                while (true) {
                    i = next.HISPj7KHQ7;
                    if (i7 >= i) {
                        break;
                    }
                    if (this.mOldItemStatuses[i7] == 0) {
                        int size3 = this.mDiagonals.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            if (i8 >= size3) {
                                break;
                            }
                            oooOOOo = this.mDiagonals.get(i8);
                            while (true) {
                                i2 = oooOOOo.Wja3o2vx62;
                                if (i9 >= i2) {
                                    break;
                                } else if (this.mNewItemStatuses[i9] != 0 || !this.mCallback.Wja3o2vx62(i7, i9)) {
                                    i9++;
                                } else {
                                    int i10 = this.mCallback.HISPj7KHQ7(i7, i9) ? 8 : 4;
                                    this.mOldItemStatuses[i7] = (i9 << 4) | i10;
                                    this.mNewItemStatuses[i9] = i10 | (i7 << 4);
                                }
                            }
                            i9 = oooOOOo.eyd3OXAZgV + i2;
                            i8++;
                        }
                    }
                    i7++;
                }
                i7 = next.eyd3OXAZgV + i;
            }
        }
    }

    public static C2396OooOOoo Wja3o2vx62(ArrayDeque arrayDeque, int i, boolean z) {
        C2396OooOOoo oooOOoo;
        Iterator it2 = arrayDeque.iterator();
        while (true) {
            if (!it2.hasNext()) {
                oooOOoo = null;
                break;
            }
            oooOOoo = (C2396OooOOoo) it2.next();
            if (oooOOoo.HISPj7KHQ7 == i && oooOOoo.eyd3OXAZgV == z) {
                it2.remove();
                break;
            }
        }
        while (it2.hasNext()) {
            C2396OooOOoo oooOOoo2 = (C2396OooOOoo) it2.next();
            if (z) {
                oooOOoo2.Wja3o2vx62--;
            } else {
                oooOOoo2.Wja3o2vx62++;
            }
        }
        return oooOOoo;
    }

    public final void HISPj7KHQ7(C2422OoooO00 ooooO00) {
        int i;
        C2379OooO00o oooO00o = ooooO00 instanceof C2379OooO00o ? (C2379OooO00o) ooooO00 : new C2379OooO00o(ooooO00);
        int i2 = this.mOldListSize;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i3 = this.mOldListSize;
        int i4 = this.mNewListSize;
        int size = this.mDiagonals.size() - 1;
        while (size >= 0) {
            C2393OooOOOo oooOOOo = this.mDiagonals.get(size);
            int i5 = oooOOOo.HISPj7KHQ7;
            int i6 = oooOOOo.eyd3OXAZgV;
            int i7 = i5 + i6;
            int i8 = oooOOOo.Wja3o2vx62;
            int i9 = i8 + i6;
            while (true) {
                if (i3 <= i7) {
                    break;
                }
                i3--;
                int i10 = this.mOldItemStatuses[i3];
                if ((i10 & 12) != 0) {
                    int i11 = i10 >> 4;
                    C2396OooOOoo Wja3o2vx62 = Wja3o2vx62(arrayDeque, i11, false);
                    if (Wja3o2vx62 != null) {
                        int i12 = (i2 - Wja3o2vx62.Wja3o2vx62) - 1;
                        oooO00o.DxDJysLV5r(i3, i12);
                        if ((i10 & 4) != 0) {
                            this.mCallback.eyd3OXAZgV(i3, i11);
                            oooO00o.eyd3OXAZgV(i12, 1);
                        }
                    } else {
                        arrayDeque.add(new C2396OooOOoo(i3, (i2 - i3) - 1, true));
                    }
                } else {
                    oooO00o.Wja3o2vx62(i3, 1);
                    i2--;
                }
            }
            while (i4 > i9) {
                i4--;
                int i13 = this.mNewItemStatuses[i4];
                if ((i13 & 12) != 0) {
                    int i14 = i13 >> 4;
                    C2396OooOOoo Wja3o2vx622 = Wja3o2vx62(arrayDeque, i14, true);
                    if (Wja3o2vx622 == null) {
                        arrayDeque.add(new C2396OooOOoo(i4, i2 - i3, false));
                    } else {
                        oooO00o.DxDJysLV5r((i2 - Wja3o2vx622.Wja3o2vx62) - 1, i3);
                        if ((i13 & 4) != 0) {
                            this.mCallback.eyd3OXAZgV(i14, i4);
                            oooO00o.eyd3OXAZgV(i3, 1);
                        }
                    }
                } else {
                    oooO00o.HISPj7KHQ7(i3, 1);
                    i2++;
                }
            }
            i3 = oooOOOo.HISPj7KHQ7;
            int i15 = i3;
            int i16 = i8;
            for (i = 0; i < i6; i++) {
                if ((this.mOldItemStatuses[i15] & 15) == 2) {
                    this.mCallback.eyd3OXAZgV(i15, i16);
                    oooO00o.eyd3OXAZgV(i15, 1);
                }
                i15++;
                i16++;
            }
            size--;
            i4 = i8;
        }
        oooO00o.BsUTWEAMAI();
    }
}
