package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class o00Ooo {
    private static final int Aux_Mask = 268435456;
    private static final int Aux_Shift = 28;
    private static final int ContainsMark_Mask = 67108864;
    private static final int DataAnchor_Offset = 4;
    private static final int GroupInfo_Offset = 1;
    private static final int Group_Fields_Size = 5;
    private static final int Key_Offset = 0;
    private static final int LIVE_EDIT_INVALID_KEY = -3;
    private static final int Mark_Mask = 134217728;
    private static final int MinGroupGrowthSize = 32;
    private static final int MinSlotsGrowthSize = 32;
    private static final int NodeBit_Mask = 1073741824;
    private static final int NodeCount_Mask = 67108863;
    private static final int ObjectKey_Mask = 536870912;
    private static final int ObjectKey_Shift = 29;
    private static final int ParentAnchor_Offset = 2;
    private static final int Size_Offset = 3;
    private static final int Slots_Shift = 28;
    private static final int parentAnchorPivot = -2;

    public static final boolean BsUTWEAMAI(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & ObjectKey_Mask) != 0;
    }

    public static final boolean DxDJysLV5r(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & Aux_Mask) != 0;
    }

    public static final boolean HISPj7KHQ7(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & ContainsMark_Mask) != 0;
    }

    public static final int OooO00o(int i, int[] iArr) {
        int i2 = i * 5;
        return OooO0Oo(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final void OooO0O0(int i, int i2, int[] iArr) {
        C3000OooO0O0.OooO0Oo(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void OooO0OO(int i, int i2, int[] iArr) {
        C3000OooO0O0.OooO0Oo(i2 >= 0 && i2 < NodeCount_Mask);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & -67108864);
    }

    public static final int OooO0Oo(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final int OooO0o0(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int HISPj7KHQ7 = ((C3060Wja3o2vx62) arrayList.get(i4)).HISPj7KHQ7();
            if (HISPj7KHQ7 < 0) {
                HISPj7KHQ7 += i2;
            }
            int OooOOo = C8255OooO0o0.OooOOo(HISPj7KHQ7, i);
            if (OooOOo < 0) {
                i3 = i4 + 1;
            } else if (OooOOo <= 0) {
                return i4;
            } else {
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int OyIbF7L6XB(int i, int[] iArr) {
        return iArr[(i * 5) + 2];
    }

    public static final boolean R7N8DF4OVS(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int SJowARcXwM(int i, int[] iArr) {
        return iArr[(i * 5) + 1] & NodeCount_Mask;
    }

    public static final int Wja3o2vx62(int i, int[] iArr) {
        return iArr[(i * 5) + 4];
    }

    public static final int cWbN6pumKk(ArrayList arrayList, int i, int i2) {
        int OooO0o0 = OooO0o0(arrayList, i, i2);
        return OooO0o0 >= 0 ? OooO0o0 : -(OooO0o0 + 1);
    }

    public static final int eyd3OXAZgV(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }
}
