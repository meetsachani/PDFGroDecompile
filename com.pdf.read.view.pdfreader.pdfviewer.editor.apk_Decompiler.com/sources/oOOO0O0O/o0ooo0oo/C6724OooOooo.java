package oOOO0O0O.o0ooO0OO;

import com.facebook.internal.NativeProtocol;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOooo  reason: case insensitive filesystem */
public final class C6724OooOooo implements Cloneable {
    private transient int count;
    private float loadFactor;
    private transient C6723OooOooO[] table;
    private int threshold;

    public C6724OooOooo() {
        this(150, 0);
    }

    public final void BsUTWEAMAI(int i, int i2) {
        C6723OooOooO[] oooOooOArr = this.table;
        int i3 = i & Integer.MAX_VALUE;
        int length = i3 % oooOooOArr.length;
        for (C6723OooOooO oooOooO = oooOooOArr[length]; oooOooO != null; oooOooO = oooOooO.DxDJysLV5r) {
            if (oooOooO.HISPj7KHQ7 == i && oooOooO.Wja3o2vx62 == i) {
                oooOooO.eyd3OXAZgV = i2;
                return;
            }
        }
        if (this.count >= this.threshold) {
            C6723OooOooO[] oooOooOArr2 = this.table;
            int length2 = oooOooOArr2.length;
            int i4 = (length2 * 2) + 1;
            C6723OooOooO[] oooOooOArr3 = new C6723OooOooO[i4];
            this.threshold = (int) (((float) i4) * this.loadFactor);
            this.table = oooOooOArr3;
            while (true) {
                int i5 = length2 - 1;
                if (length2 <= 0) {
                    break;
                }
                C6723OooOooO oooOooO2 = oooOooOArr2[i5];
                while (oooOooO2 != null) {
                    C6723OooOooO oooOooO3 = oooOooO2.DxDJysLV5r;
                    int i6 = (oooOooO2.HISPj7KHQ7 & Integer.MAX_VALUE) % i4;
                    oooOooO2.DxDJysLV5r = oooOooOArr3[i6];
                    oooOooOArr3[i6] = oooOooO2;
                    oooOooO2 = oooOooO3;
                }
                length2 = i5;
            }
            oooOooOArr = this.table;
            length = i3 % oooOooOArr.length;
        }
        oooOooOArr[length] = new C6723OooOooO(i, i, i2, oooOooOArr[length]);
        this.count++;
    }

    public final int[] DxDJysLV5r() {
        int i;
        int[] iArr = new int[this.count];
        int length = this.table.length;
        int i2 = 0;
        C6723OooOooO oooOooO = null;
        while (true) {
            if (oooOooO == null) {
                while (true) {
                    i = length - 1;
                    if (length <= 0 || (oooOooO = this.table[i]) != null) {
                        length = i;
                    } else {
                        length = i;
                    }
                }
                length = i;
            }
            if (oooOooO == null) {
                return iArr;
            }
            C6723OooOooO oooOooO2 = oooOooO.DxDJysLV5r;
            iArr[i2] = oooOooO.Wja3o2vx62;
            oooOooO = oooOooO2;
            i2++;
        }
    }

    public final void HISPj7KHQ7() {
        C6723OooOooO[] oooOooOArr = this.table;
        int length = oooOooOArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                oooOooOArr[length] = null;
            } else {
                this.count = 0;
                return;
            }
        }
    }

    public final void R7N8DF4OVS(int i) {
        C6723OooOooO[] oooOooOArr = this.table;
        int length = (Integer.MAX_VALUE & i) % oooOooOArr.length;
        C6723OooOooO oooOooO = null;
        for (C6723OooOooO oooOooO2 = oooOooOArr[length]; oooOooO2 != null; oooOooO2 = oooOooO2.DxDJysLV5r) {
            if (oooOooO2.HISPj7KHQ7 == i && oooOooO2.Wja3o2vx62 == i) {
                if (oooOooO != null) {
                    oooOooO.DxDJysLV5r = oooOooO2.DxDJysLV5r;
                } else {
                    oooOooOArr[length] = oooOooO2.DxDJysLV5r;
                }
                this.count--;
                oooOooO2.eyd3OXAZgV = 0;
                return;
            }
            oooOooO = oooOooO2;
        }
    }

    public final boolean Wja3o2vx62(int i) {
        C6723OooOooO[] oooOooOArr = this.table;
        for (C6723OooOooO oooOooO = oooOooOArr[(Integer.MAX_VALUE & i) % oooOooOArr.length]; oooOooO != null; oooOooO = oooOooO.DxDJysLV5r) {
            if (oooOooO.HISPj7KHQ7 == i && oooOooO.Wja3o2vx62 == i) {
                return true;
            }
        }
        return false;
    }

    public final Object clone() {
        try {
            C6724OooOooo oooOooo = (C6724OooOooo) super.clone();
            oooOooo.table = new C6723OooOooO[this.table.length];
            int length = this.table.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    return oooOooo;
                }
                C6723OooOooO[] oooOooOArr = oooOooo.table;
                C6723OooOooO oooOooO = this.table[i];
                oooOooOArr[i] = oooOooO != null ? (C6723OooOooO) oooOooO.clone() : null;
                length = i;
            }
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final int eyd3OXAZgV(int i) {
        C6723OooOooO[] oooOooOArr = this.table;
        for (C6723OooOooO oooOooO = oooOooOArr[(Integer.MAX_VALUE & i) % oooOooOArr.length]; oooOooO != null; oooOooO = oooOooO.DxDJysLV5r) {
            if (oooOooO.HISPj7KHQ7 == i && oooOooO.Wja3o2vx62 == i) {
                return oooOooO.eyd3OXAZgV;
            }
        }
        return 0;
    }

    public C6724OooOooo(int i) {
        this(NativeProtocol.MESSAGE_GET_ACCESS_TOKEN_REPLY, 0);
    }

    public C6724OooOooo(int i, int i2) {
        if (i >= 0) {
            i = i == 0 ? 1 : i;
            this.loadFactor = 0.75f;
            this.table = new C6723OooOooO[i];
            this.threshold = (int) (((float) i) * 0.75f);
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.HISPj7KHQ7(i, "illegal.capacity.1"));
    }
}
