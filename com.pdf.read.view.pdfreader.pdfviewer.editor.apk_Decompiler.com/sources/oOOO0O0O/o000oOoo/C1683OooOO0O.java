package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.OooO0O0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: oOOO0O0O.o000oOoo.OooOO0O  reason: case insensitive filesystem */
public final class C1683OooOO0O {
    private final OooO0O0 output;

    public C1683OooOO0O(OooO0O0 oooO0O0) {
        C1703OooOooo.HISPj7KHQ7(oooO0O0, "output");
        this.output = oooO0O0;
        oooO0O0.HISPj7KHQ7 = this;
    }

    public final void BsUTWEAMAI(int i, double d) {
        OooO0O0 oooO0O0 = this.output;
        oooO0O0.getClass();
        oooO0O0.OooOoo(i, Double.doubleToRawLongBits(d));
    }

    public final void DxDJysLV5r(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.output.OooOoO0(i, (ByteString) list.get(i2));
        }
    }

    public final void HISPj7KHQ7(int i, boolean z) {
        this.output.OooOo0o(i, z);
    }

    public final void OooO(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    i3 += OooO0O0.OooOOo((long) oooOoO.getInt(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    this.output.Oooo000(oooOoO.getInt(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                this.output.OooOooo(i, oooOoO.getInt(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOOo((long) ((Integer) list.get(i6)).intValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                this.output.Oooo000(((Integer) list.get(i2)).intValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOooo(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public final void OooO00o(int i, int i2) {
        this.output.OooOoOO(i, i2);
    }

    public final void OooO0O0(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    oooOoO.getInt(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 4;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    this.output.OooOoo0(oooOoO.getInt(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                this.output.OooOoOO(i, oooOoO.getInt(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 4;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                this.output.OooOoo0(((Integer) list.get(i2)).intValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOoOO(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public final void OooO0OO(int i, long j) {
        this.output.OooOoo(i, j);
    }

    public final void OooO0Oo(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooo0OO.size(); i4++) {
                    oooo0OO.getLong(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 8;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooo0OO.size()) {
                    this.output.OooOooO(oooo0OO.getLong(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooo0OO.size()) {
                this.output.OooOoo(i, oooo0OO.getLong(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Long) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 8;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                this.output.OooOooO(((Long) list.get(i2)).longValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOoo(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public final void OooO0o(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1695OooOo0O) {
            C1695OooOo0O oooOo0O = (C1695OooOo0O) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOo0O.size(); i4++) {
                    oooOo0O.getFloat(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 4;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOo0O.size()) {
                    OooO0O0 oooO0O0 = this.output;
                    float f = oooOo0O.getFloat(i2);
                    oooO0O0.getClass();
                    oooO0O0.OooOoo0(Float.floatToRawIntBits(f));
                    i2++;
                }
                return;
            }
            while (i2 < oooOo0O.size()) {
                OooO0O0 oooO0O02 = this.output;
                float f2 = oooOo0O.getFloat(i2);
                oooO0O02.getClass();
                oooO0O02.OooOoOO(i, Float.floatToRawIntBits(f2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Float) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 4;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                OooO0O0 oooO0O03 = this.output;
                float floatValue = ((Float) list.get(i2)).floatValue();
                oooO0O03.getClass();
                oooO0O03.OooOoo0(Float.floatToRawIntBits(floatValue));
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                OooO0O0 oooO0O04 = this.output;
                float floatValue2 = ((Float) list.get(i2)).floatValue();
                oooO0O04.getClass();
                oooO0O04.OooOoOO(i, Float.floatToRawIntBits(floatValue2));
                i2++;
            }
        }
    }

    public final void OooO0o0(int i, float f) {
        OooO0O0 oooO0O0 = this.output;
        oooO0O0.getClass();
        oooO0O0.OooOoOO(i, Float.floatToRawIntBits(f));
    }

    public final void OooO0oO(int i, Object obj, C1731Oooooo0 oooooo0) {
        OooO0O0 oooO0O0 = this.output;
        oooO0O0.Oooo0OO(i, 3);
        oooooo0.HISPj7KHQ7((C1740o000oOoO) obj, oooO0O0.HISPj7KHQ7);
        oooO0O0.Oooo0OO(i, 4);
    }

    public final void OooO0oo(int i, int i2) {
        this.output.OooOooo(i, i2);
    }

    public final void OooOO0(int i, long j) {
        this.output.Oooo0oO(i, j);
    }

    public final void OooOO0O(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooo0OO.size(); i4++) {
                    i3 += OooO0O0.OooOOo(oooo0OO.getLong(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooo0OO.size()) {
                    this.output.Oooo0oo(oooo0OO.getLong(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooo0OO.size()) {
                this.output.Oooo0oO(i, oooo0OO.getLong(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOOo(((Long) list.get(i6)).longValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                this.output.Oooo0oo(((Long) list.get(i2)).longValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.Oooo0oO(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public final void OooOO0o(int i, C1704Oooo oooo, Map map) {
        if (this.output.OooOo00()) {
            int i2 = 0;
            switch (C1682OooOO0.HISPj7KHQ7[oooo.HISPj7KHQ7.ordinal()]) {
                case 1:
                    Boolean bool = Boolean.FALSE;
                    Object obj = map.get(bool);
                    if (obj != null) {
                        this.output.Oooo0OO(i, 2);
                        this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, bool, obj));
                        C1717OoooO00.DxDJysLV5r(this.output, oooo, bool, obj);
                    }
                    Boolean bool2 = Boolean.TRUE;
                    Object obj2 = map.get(bool2);
                    if (obj2 != null) {
                        this.output.Oooo0OO(i, 2);
                        this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, bool2, obj2));
                        C1717OoooO00.DxDJysLV5r(this.output, oooo, bool2, obj2);
                        return;
                    }
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    int size = map.size();
                    int[] iArr = new int[size];
                    int i3 = 0;
                    for (Integer intValue : map.keySet()) {
                        iArr[i3] = intValue.intValue();
                        i3++;
                    }
                    Arrays.sort(iArr);
                    while (i2 < size) {
                        int i4 = iArr[i2];
                        Object obj3 = map.get(Integer.valueOf(i4));
                        this.output.Oooo0OO(i, 2);
                        this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, Integer.valueOf(i4), obj3));
                        C1717OoooO00.DxDJysLV5r(this.output, oooo, Integer.valueOf(i4), obj3);
                        i2++;
                    }
                    return;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    int size2 = map.size();
                    long[] jArr = new long[size2];
                    int i5 = 0;
                    for (Long longValue : map.keySet()) {
                        jArr[i5] = longValue.longValue();
                        i5++;
                    }
                    Arrays.sort(jArr);
                    while (i2 < size2) {
                        long j = jArr[i2];
                        Object obj4 = map.get(Long.valueOf(j));
                        this.output.Oooo0OO(i, 2);
                        this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, Long.valueOf(j), obj4));
                        C1717OoooO00.DxDJysLV5r(this.output, oooo, Long.valueOf(j), obj4);
                        i2++;
                    }
                    return;
                case 12:
                    int size3 = map.size();
                    String[] strArr = new String[size3];
                    int i6 = 0;
                    for (String str : map.keySet()) {
                        strArr[i6] = str;
                        i6++;
                    }
                    Arrays.sort(strArr);
                    while (i2 < size3) {
                        String str2 = strArr[i2];
                        Object obj5 = map.get(str2);
                        this.output.Oooo0OO(i, 2);
                        this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, str2, obj5));
                        C1717OoooO00.DxDJysLV5r(this.output, oooo, str2, obj5);
                        i2++;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("does not support key type: " + oooo.HISPj7KHQ7);
            }
        } else {
            for (Map.Entry entry : map.entrySet()) {
                this.output.Oooo0OO(i, 2);
                this.output.Oooo0o(C1717OoooO00.Wja3o2vx62(oooo, entry.getKey(), entry.getValue()));
                C1717OoooO00.DxDJysLV5r(this.output, oooo, entry.getKey(), entry.getValue());
            }
        }
    }

    public final void OooOOO(int i, int i2) {
        this.output.OooOoOO(i, i2);
    }

    public final void OooOOO0(int i, Object obj, C1731Oooooo0 oooooo0) {
        this.output.Oooo00O(i, (C1740o000oOoO) obj, oooooo0);
    }

    public final void OooOOOO(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    oooOoO.getInt(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 4;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    this.output.OooOoo0(oooOoO.getInt(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                this.output.OooOoOO(i, oooOoO.getInt(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 4;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                this.output.OooOoo0(((Integer) list.get(i2)).intValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOoOO(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public final void OooOOOo(int i, long j) {
        this.output.OooOoo(i, j);
    }

    public final void OooOOo(int i, int i2) {
        this.output.Oooo0o0(i, (i2 >> 31) ^ (i2 << 1));
    }

    public final void OooOOo0(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooo0OO.size(); i4++) {
                    oooo0OO.getLong(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 8;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooo0OO.size()) {
                    this.output.OooOooO(oooo0OO.getLong(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooo0OO.size()) {
                this.output.OooOoo(i, oooo0OO.getLong(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Long) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 8;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                this.output.OooOooO(((Long) list.get(i2)).longValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOoo(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public final void OooOOoo(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    i3 += OooO0O0.OooO(oooOoO.getInt(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    OooO0O0 oooO0O0 = this.output;
                    int i5 = oooOoO.getInt(i2);
                    oooO0O0.Oooo0o((i5 >> 31) ^ (i5 << 1));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                OooO0O0 oooO0O02 = this.output;
                int i6 = oooOoO.getInt(i2);
                oooO0O02.Oooo0o0(i, (i6 >> 31) ^ (i6 << 1));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += OooO0O0.OooO(((Integer) list.get(i8)).intValue());
            }
            this.output.Oooo0o(i7);
            while (i2 < list.size()) {
                OooO0O0 oooO0O03 = this.output;
                int intValue = ((Integer) list.get(i2)).intValue();
                oooO0O03.Oooo0o((intValue >> 31) ^ (intValue << 1));
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                OooO0O0 oooO0O04 = this.output;
                int intValue2 = ((Integer) list.get(i2)).intValue();
                oooO0O04.Oooo0o0(i, (intValue2 >> 31) ^ (intValue2 << 1));
                i2++;
            }
        }
    }

    public final void OooOo(int i, List list) {
        int i2 = 0;
        if (list instanceof C1707Oooo00O) {
            C1707Oooo00O oooo00O = (C1707Oooo00O) list;
            while (i2 < list.size()) {
                Object OooOOoo = oooo00O.OooOOoo();
                if (OooOOoo instanceof String) {
                    this.output.Oooo0(i, (String) OooOOoo);
                } else {
                    this.output.OooOoO0(i, (ByteString) OooOOoo);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.output.Oooo0(i, (String) list.get(i2));
            i2++;
        }
    }

    public final void OooOo0(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooo0OO.size(); i4++) {
                    i3 += OooO0O0.OooOO0O(oooo0OO.getLong(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooo0OO.size()) {
                    OooO0O0 oooO0O0 = this.output;
                    long j = oooo0OO.getLong(i2);
                    oooO0O0.Oooo0oo((j >> 63) ^ (j << 1));
                    i2++;
                }
                return;
            }
            while (i2 < oooo0OO.size()) {
                OooO0O0 oooO0O02 = this.output;
                long j2 = oooo0OO.getLong(i2);
                oooO0O02.Oooo0oO(i, (j2 >> 63) ^ (j2 << 1));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOO0O(((Long) list.get(i6)).longValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                OooO0O0 oooO0O03 = this.output;
                long longValue = ((Long) list.get(i2)).longValue();
                oooO0O03.Oooo0oo((longValue >> 63) ^ (longValue << 1));
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                OooO0O0 oooO0O04 = this.output;
                long longValue2 = ((Long) list.get(i2)).longValue();
                oooO0O04.Oooo0oO(i, (longValue2 >> 63) ^ (longValue2 << 1));
                i2++;
            }
        }
    }

    public final void OooOo00(int i, long j) {
        this.output.Oooo0oO(i, (j >> 63) ^ (j << 1));
    }

    public final void OooOo0O(int i) {
        this.output.Oooo0OO(i, 3);
    }

    public final void OooOo0o(int i, String str) {
        this.output.Oooo0(i, str);
    }

    public final void OooOoO(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    i3 += OooO0O0.OooOOOo(oooOoO.getInt(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    this.output.Oooo0o(oooOoO.getInt(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                this.output.Oooo0o0(i, oooOoO.getInt(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOOOo(((Integer) list.get(i6)).intValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                this.output.Oooo0o(((Integer) list.get(i2)).intValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.Oooo0o0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public final void OooOoO0(int i, int i2) {
        this.output.Oooo0o0(i, i2);
    }

    public final void OooOoOO(int i, long j) {
        this.output.Oooo0oO(i, j);
    }

    public final void OooOoo0(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1710Oooo0OO) {
            C1710Oooo0OO oooo0OO = (C1710Oooo0OO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooo0OO.size(); i4++) {
                    i3 += OooO0O0.OooOOo(oooo0OO.getLong(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooo0OO.size()) {
                    this.output.Oooo0oo(oooo0OO.getLong(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooo0OO.size()) {
                this.output.Oooo0oO(i, oooo0OO.getLong(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOOo(((Long) list.get(i6)).longValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                this.output.Oooo0oo(((Long) list.get(i2)).longValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.Oooo0oO(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public final void OyIbF7L6XB(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1697OooOoO) {
            C1697OooOoO oooOoO = (C1697OooOoO) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOoO.size(); i4++) {
                    i3 += OooO0O0.OooOOo((long) oooOoO.getInt(i4));
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOoO.size()) {
                    this.output.Oooo000(oooOoO.getInt(i2));
                    i2++;
                }
                return;
            }
            while (i2 < oooOoO.size()) {
                this.output.OooOooo(i, oooOoO.getInt(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                i5 += OooO0O0.OooOOo((long) ((Integer) list.get(i6)).intValue());
            }
            this.output.Oooo0o(i5);
            while (i2 < list.size()) {
                this.output.Oooo000(((Integer) list.get(i2)).intValue());
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOooo(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public final void R7N8DF4OVS(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1686OooOOO0) {
            C1686OooOOO0 oooOOO0 = (C1686OooOOO0) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < oooOOO0.size(); i4++) {
                    oooOOO0.getDouble(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3 += 8;
                }
                this.output.Oooo0o(i3);
                while (i2 < oooOOO0.size()) {
                    OooO0O0 oooO0O0 = this.output;
                    double d = oooOOO0.getDouble(i2);
                    oooO0O0.getClass();
                    oooO0O0.OooOooO(Double.doubleToRawLongBits(d));
                    i2++;
                }
                return;
            }
            while (i2 < oooOOO0.size()) {
                OooO0O0 oooO0O02 = this.output;
                double d2 = oooOOO0.getDouble(i2);
                oooO0O02.getClass();
                oooO0O02.OooOoo(i, Double.doubleToRawLongBits(d2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Double) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6 += 8;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                OooO0O0 oooO0O03 = this.output;
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                oooO0O03.getClass();
                oooO0O03.OooOooO(Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                OooO0O0 oooO0O04 = this.output;
                double doubleValue2 = ((Double) list.get(i2)).doubleValue();
                oooO0O04.getClass();
                oooO0O04.OooOoo(i, Double.doubleToRawLongBits(doubleValue2));
                i2++;
            }
        }
    }

    public final void SJowARcXwM(int i, int i2) {
        this.output.OooOooo(i, i2);
    }

    public final void Wja3o2vx62(int i, List list, boolean z) {
        int i2 = 0;
        if (list instanceof C1738cWbN6pumKk) {
            C1738cWbN6pumKk cwbn6pumkk = (C1738cWbN6pumKk) list;
            if (z) {
                this.output.Oooo0OO(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < cwbn6pumkk.size(); i4++) {
                    cwbn6pumkk.getBoolean(i4);
                    int i5 = OooO0O0.Wja3o2vx62;
                    i3++;
                }
                this.output.Oooo0o(i3);
                while (i2 < cwbn6pumkk.size()) {
                    this.output.OooOo0O(cwbn6pumkk.getBoolean(i2) ? (byte) 1 : 0);
                    i2++;
                }
                return;
            }
            while (i2 < cwbn6pumkk.size()) {
                this.output.OooOo0o(i, cwbn6pumkk.getBoolean(i2));
                i2++;
            }
        } else if (z) {
            this.output.Oooo0OO(i, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Boolean) list.get(i7)).getClass();
                int i8 = OooO0O0.Wja3o2vx62;
                i6++;
            }
            this.output.Oooo0o(i6);
            while (i2 < list.size()) {
                this.output.OooOo0O(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : 0);
                i2++;
            }
        } else {
            while (i2 < list.size()) {
                this.output.OooOo0o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
        }
    }

    public final void cWbN6pumKk(int i) {
        this.output.Oooo0OO(i, 4);
    }

    public final void eyd3OXAZgV(int i, ByteString byteString) {
        this.output.OooOoO0(i, byteString);
    }
}
