package oOOO0O0O.oOo000oo;

import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o00oo000.C3243Wja3o2vx62;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okio.ByteString;

/* renamed from: oOOO0O0O.oOo000oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9746DxDJysLV5r {
    public C9753Wja3o2vx62[] HISPj7KHQ7 = new C9753Wja3o2vx62[8];
    public int Wja3o2vx62;
    private int dynamicTableByteCount;
    private boolean emitDynamicTableSizeUpdate;
    private int maxDynamicTableByteCount = 4096;
    private int nextDynamicTableIndex = 7;
    private final C8803OyIbF7L6XB out;
    private int smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
    private boolean useCompression = false;

    public C9746DxDJysLV5r(C8803OyIbF7L6XB oyIbF7L6XB) {
        this.out = oyIbF7L6XB;
    }

    public final void DxDJysLV5r(int i, int i2, int i3) {
        if (i < i2) {
            this.out.o00000o0(i | i3);
            return;
        }
        this.out.o00000o0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            this.out.o00000o0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        this.out.o00000o0(i4);
    }

    public final void HISPj7KHQ7(C9753Wja3o2vx62 wja3o2vx62) {
        int i;
        int i2 = this.maxDynamicTableByteCount;
        int i3 = wja3o2vx62.eyd3OXAZgV;
        if (i3 > i2) {
            Arrays.fill(this.HISPj7KHQ7, (Object) null);
            this.nextDynamicTableIndex = this.HISPj7KHQ7.length - 1;
            this.Wja3o2vx62 = 0;
            this.dynamicTableByteCount = 0;
            return;
        }
        int i4 = (this.dynamicTableByteCount + i3) - i2;
        if (i4 > 0) {
            int length = this.HISPj7KHQ7.length - 1;
            int i5 = 0;
            while (true) {
                i = this.nextDynamicTableIndex;
                if (length < i || i4 <= 0) {
                    C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
                    int i6 = i + 1;
                    System.arraycopy(wja3o2vx62Arr, i6, wja3o2vx62Arr, i6 + i5, this.Wja3o2vx62);
                    this.nextDynamicTableIndex += i5;
                } else {
                    int i7 = this.HISPj7KHQ7[length].eyd3OXAZgV;
                    i4 -= i7;
                    this.dynamicTableByteCount -= i7;
                    this.Wja3o2vx62--;
                    i5++;
                    length--;
                }
            }
            C9753Wja3o2vx62[] wja3o2vx62Arr2 = this.HISPj7KHQ7;
            int i62 = i + 1;
            System.arraycopy(wja3o2vx62Arr2, i62, wja3o2vx62Arr2, i62 + i5, this.Wja3o2vx62);
            this.nextDynamicTableIndex += i5;
        }
        int i8 = this.Wja3o2vx62 + 1;
        C9753Wja3o2vx62[] wja3o2vx62Arr3 = this.HISPj7KHQ7;
        if (i8 > wja3o2vx62Arr3.length) {
            C9753Wja3o2vx62[] wja3o2vx62Arr4 = new C9753Wja3o2vx62[(wja3o2vx62Arr3.length * 2)];
            System.arraycopy(wja3o2vx62Arr3, 0, wja3o2vx62Arr4, wja3o2vx62Arr3.length, wja3o2vx62Arr3.length);
            this.nextDynamicTableIndex = this.HISPj7KHQ7.length - 1;
            this.HISPj7KHQ7 = wja3o2vx62Arr4;
        }
        int i9 = this.nextDynamicTableIndex;
        this.nextDynamicTableIndex = i9 - 1;
        this.HISPj7KHQ7[i9] = wja3o2vx62;
        this.Wja3o2vx62++;
        this.dynamicTableByteCount += i3;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void Wja3o2vx62(ByteString byteString) {
        if (this.useCompression) {
            OooO0OO DxDJysLV5r = OooO0OO.DxDJysLV5r();
            byte[] byteArray = byteString.toByteArray();
            DxDJysLV5r.getClass();
            if (OooO0OO.eyd3OXAZgV(byteArray) < byteString.size()) {
                ? obj = new Object();
                OooO0OO DxDJysLV5r2 = OooO0OO.DxDJysLV5r();
                byte[] byteArray2 = byteString.toByteArray();
                C3243Wja3o2vx62 wja3o2vx62 = new C3243Wja3o2vx62(obj, 2);
                DxDJysLV5r2.getClass();
                OooO0OO.Wja3o2vx62(byteArray2, wja3o2vx62);
                ByteString o0ooOOo = obj.o0ooOOo();
                DxDJysLV5r(o0ooOOo.size(), 127, 128);
                this.out.o0Oo0oo(o0ooOOo);
                return;
            }
        }
        DxDJysLV5r(byteString.size(), 127, 0);
        this.out.o0Oo0oo(byteString);
    }

    public final void eyd3OXAZgV(List list) {
        int i;
        int i2;
        if (this.emitDynamicTableSizeUpdate) {
            int i3 = this.smallestHeaderTableSizeSetting;
            if (i3 < this.maxDynamicTableByteCount) {
                DxDJysLV5r(i3, 31, 32);
            }
            this.emitDynamicTableSizeUpdate = false;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            DxDJysLV5r(this.maxDynamicTableByteCount, 31, 32);
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C9753Wja3o2vx62 wja3o2vx62 = (C9753Wja3o2vx62) list.get(i4);
            ByteString asciiLowercase = wja3o2vx62.HISPj7KHQ7.toAsciiLowercase();
            Integer num = (Integer) C9745BsUTWEAMAI.NAME_TO_FIRST_INDEX.get(asciiLowercase);
            ByteString byteString = wja3o2vx62.Wja3o2vx62;
            if (num != null) {
                int intValue = num.intValue();
                i = intValue + 1;
                if (i >= 2 && i <= 7) {
                    if (C9745BsUTWEAMAI.STATIC_HEADER_TABLE[intValue].Wja3o2vx62.equals(byteString)) {
                        i2 = i;
                    } else if (C9745BsUTWEAMAI.STATIC_HEADER_TABLE[i].Wja3o2vx62.equals(byteString)) {
                        int i5 = i;
                        i = intValue + 2;
                        i2 = i5;
                    }
                }
                i2 = i;
                i = -1;
            } else {
                i2 = -1;
                i = -1;
            }
            if (i == -1) {
                int i6 = this.nextDynamicTableIndex;
                while (true) {
                    i6++;
                    C9753Wja3o2vx62[] wja3o2vx62Arr = this.HISPj7KHQ7;
                    if (i6 >= wja3o2vx62Arr.length) {
                        break;
                    } else if (wja3o2vx62Arr[i6].HISPj7KHQ7.equals(asciiLowercase)) {
                        if (this.HISPj7KHQ7[i6].Wja3o2vx62.equals(byteString)) {
                            i = C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length + (i6 - this.nextDynamicTableIndex);
                            break;
                        } else if (i2 == -1) {
                            i2 = (i6 - this.nextDynamicTableIndex) + C9745BsUTWEAMAI.STATIC_HEADER_TABLE.length;
                        }
                    }
                }
            }
            if (i != -1) {
                DxDJysLV5r(i, 127, 128);
            } else if (i2 == -1) {
                this.out.o00000o0(64);
                Wja3o2vx62(asciiLowercase);
                Wja3o2vx62(byteString);
                HISPj7KHQ7(wja3o2vx62);
            } else if (!asciiLowercase.startsWith(C9745BsUTWEAMAI.PSEUDO_PREFIX) || C9753Wja3o2vx62.SJowARcXwM.equals(asciiLowercase)) {
                DxDJysLV5r(i2, 63, 64);
                Wja3o2vx62(byteString);
                HISPj7KHQ7(wja3o2vx62);
            } else {
                DxDJysLV5r(i2, 15, 0);
                Wja3o2vx62(byteString);
            }
        }
    }
}
