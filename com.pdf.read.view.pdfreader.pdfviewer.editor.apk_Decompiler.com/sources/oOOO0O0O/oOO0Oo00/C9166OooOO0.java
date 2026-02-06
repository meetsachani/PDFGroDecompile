package oOOO0O0O.oOO0oo00;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOO00Ooo.C8940OooO0O0;

/* renamed from: oOOO0O0O.oOO0oo00.OooOO0  reason: case insensitive filesystem */
public final class C9166OooOO0 {
    private static final Map<Integer, C9166OooOO0> paramsLookupTable;
    private final int height;
    private final int layers;
    private final C9171OooOOOO oid;
    private final C9172OooOOOo xmssParams;

    static {
        HashMap hashMap = new HashMap();
        C8812OooO oooO = Wja3o2vx62.HISPj7KHQ7;
        hashMap.put(1, new C9166OooOO0(20, 2, oooO));
        C8900eyd3OXAZgV.OyIbF7L6XB(20, 4, oooO, hashMap, 2);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 2, oooO, hashMap, 3);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 4, oooO, hashMap, 4);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 8, oooO, hashMap, 5);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 3, oooO, hashMap, 6);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 6, oooO, hashMap, 7);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 12, oooO, hashMap, 8);
        C8812OooO oooO2 = Wja3o2vx62.eyd3OXAZgV;
        hashMap.put(9, new C9166OooOO0(20, 2, oooO2));
        C8900eyd3OXAZgV.OyIbF7L6XB(20, 4, oooO2, hashMap, 10);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 2, oooO2, hashMap, 11);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 4, oooO2, hashMap, 12);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 8, oooO2, hashMap, 13);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 3, oooO2, hashMap, 14);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 6, oooO2, hashMap, 15);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 12, oooO2, hashMap, 16);
        C8812OooO oooO3 = Wja3o2vx62.OooO0O0;
        hashMap.put(17, new C9166OooOO0(20, 2, oooO3));
        C8900eyd3OXAZgV.OyIbF7L6XB(20, 4, oooO3, hashMap, 18);
        hashMap.put(19, new C9166OooOO0(40, 2, oooO3));
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 4, oooO3, hashMap, 20);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 8, oooO3, hashMap, 21);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 3, oooO3, hashMap, 22);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 6, oooO3, hashMap, 23);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 12, oooO3, hashMap, 24);
        C8812OooO oooO4 = Wja3o2vx62.OooO0OO;
        hashMap.put(25, new C9166OooOO0(20, 2, oooO4));
        C8900eyd3OXAZgV.OyIbF7L6XB(20, 4, oooO4, hashMap, 26);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 2, oooO4, hashMap, 27);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 4, oooO4, hashMap, 28);
        C8900eyd3OXAZgV.OyIbF7L6XB(40, 8, oooO4, hashMap, 29);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 3, oooO4, hashMap, 30);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 6, oooO4, hashMap, 31);
        C8900eyd3OXAZgV.OyIbF7L6XB(60, 12, oooO4, hashMap, 32);
        paramsLookupTable = Collections.unmodifiableMap(hashMap);
    }

    public C9166OooOO0(int i, int i2, C8812OooO oooO) {
        this.height = i;
        this.layers = i2;
        if (i < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        } else if (i % i2 == 0) {
            int i3 = i / i2;
            if (i3 != 1) {
                C9172OooOOOo oooOOOo = new C9172OooOOOo(i3, oooO);
                this.xmssParams = oooOOOo;
                this.oid = C9156HISPj7KHQ7.eyd3OXAZgV(oooOOOo.BsUTWEAMAI(), oooOOOo.cWbN6pumKk(), oooOOOo.OyIbF7L6XB(), oooOOOo.eyd3OXAZgV(), i, i2);
                return;
            }
            throw new IllegalArgumentException("height / layers must be greater than 1");
        } else {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
    }

    public static C9166OooOO0 cWbN6pumKk(int i) {
        return paramsLookupTable.get(Integer.valueOf(i));
    }

    public final int BsUTWEAMAI() {
        return this.xmssParams.cWbN6pumKk();
    }

    public final String DxDJysLV5r() {
        return this.xmssParams.BsUTWEAMAI();
    }

    public final int HISPj7KHQ7() {
        return this.height;
    }

    public final C9172OooOOOo R7N8DF4OVS() {
        return this.xmssParams;
    }

    public final int Wja3o2vx62() {
        return this.layers;
    }

    public final C9171OooOOOO eyd3OXAZgV() {
        return this.oid;
    }

    public C9166OooOO0(int i, int i2, C8940OooO0O0 oooO0O0) {
        this(i, i2, C9183eyd3OXAZgV.eyd3OXAZgV(oooO0O0.eyd3OXAZgV()));
    }
}
