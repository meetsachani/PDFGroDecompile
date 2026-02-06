package oOOO0O0O.oOO0oo00;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;

/* renamed from: oOOO0O0O.oOO0oo00.OooOOOo  reason: case insensitive filesystem */
public final class C9172OooOOOo {
    private static final Map<Integer, C9172OooOOOo> paramsLookupTable;
    private final int height;
    private final int k;
    private final C9171OooOOOO oid;
    private final String treeDigest;
    private final C8812OooO treeDigestOID;
    private final int treeDigestSize;
    private final int winternitzParameter;
    private final C9161OooO0Oo wotsPlusParams;

    static {
        HashMap hashMap = new HashMap();
        C8812OooO oooO = Wja3o2vx62.HISPj7KHQ7;
        hashMap.put(1, new C9172OooOOOo(10, oooO));
        hashMap.put(2, new C9172OooOOOo(16, oooO));
        hashMap.put(3, new C9172OooOOOo(20, oooO));
        C8812OooO oooO2 = Wja3o2vx62.eyd3OXAZgV;
        hashMap.put(4, new C9172OooOOOo(10, oooO2));
        hashMap.put(5, new C9172OooOOOo(16, oooO2));
        hashMap.put(6, new C9172OooOOOo(20, oooO2));
        C8812OooO oooO3 = Wja3o2vx62.OooO0O0;
        hashMap.put(7, new C9172OooOOOo(10, oooO3));
        hashMap.put(8, new C9172OooOOOo(16, oooO3));
        hashMap.put(9, new C9172OooOOOo(20, oooO3));
        C8812OooO oooO4 = Wja3o2vx62.OooO0OO;
        hashMap.put(10, new C9172OooOOOo(10, oooO4));
        hashMap.put(11, new C9172OooOOOo(16, oooO4));
        hashMap.put(12, new C9172OooOOOo(20, oooO4));
        paramsLookupTable = Collections.unmodifiableMap(hashMap);
    }

    public C9172OooOOOo(int i, C8812OooO oooO) {
        if (i < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        } else if (oooO != null) {
            this.height = i;
            int i2 = 2;
            while (true) {
                int i3 = this.height;
                if (i2 > i3) {
                    throw new IllegalStateException("should never happen...");
                } else if ((i3 - i2) % 2 == 0) {
                    this.k = i2;
                    String Wja3o2vx62 = C9183eyd3OXAZgV.Wja3o2vx62(oooO);
                    this.treeDigest = Wja3o2vx62;
                    this.treeDigestOID = oooO;
                    C9161OooO0Oo oooO0Oo = new C9161OooO0Oo(oooO);
                    this.wotsPlusParams = oooO0Oo;
                    int eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
                    this.treeDigestSize = eyd3OXAZgV;
                    int DxDJysLV5r = oooO0Oo.DxDJysLV5r();
                    this.winternitzParameter = DxDJysLV5r;
                    this.oid = C9181Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62, eyd3OXAZgV, DxDJysLV5r, oooO0Oo.HISPj7KHQ7(), i);
                    return;
                } else {
                    i2++;
                }
            }
        } else {
            throw new NullPointerException("digest == null");
        }
    }

    public static C9172OooOOOo OooO00o(int i) {
        return paramsLookupTable.get(Integer.valueOf(i));
    }

    public final String BsUTWEAMAI() {
        return this.treeDigest;
    }

    public final C9171OooOOOO DxDJysLV5r() {
        return this.oid;
    }

    public final int HISPj7KHQ7() {
        return this.height;
    }

    public final int OyIbF7L6XB() {
        return this.winternitzParameter;
    }

    public final C8812OooO R7N8DF4OVS() {
        return this.treeDigestOID;
    }

    public final C9159OooO0O0 SJowARcXwM() {
        return new C9159OooO0O0(this.wotsPlusParams);
    }

    public final int Wja3o2vx62() {
        return this.k;
    }

    public final int cWbN6pumKk() {
        return this.treeDigestSize;
    }

    public final int eyd3OXAZgV() {
        return this.wotsPlusParams.HISPj7KHQ7();
    }

    public C9172OooOOOo(int i, C8940OooO0O0 oooO0O0) {
        this(i, C9183eyd3OXAZgV.eyd3OXAZgV(oooO0O0.eyd3OXAZgV()));
    }
}
