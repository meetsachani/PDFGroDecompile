package oOOO0O0O.o00OoOO0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import oOOO0O0O.o00Ooo0o.C2625OyIbF7L6XB;
import oOOO0O0O.o00Ooo0o.C2627SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooOooO  reason: case insensitive filesystem */
public final class C2484OooOooO implements C2625OyIbF7L6XB, C2627SJowARcXwM {
    private static final int BLOB = 5;
    private static final int DOUBLE = 3;
    private static final int LONG = 2;
    private static final int NULL = 1;
    private static final int STRING = 4;
    public static final TreeMap o0000Oo0 = new TreeMap();
    private int argCount;
    private final int[] bindingTypes;
    private final int capacity;
    public final double[] o0000OO;
    public final long[] o0000OO0;
    public final String[] o0000OOO;
    public final byte[][] o0000OOo;
    private volatile String query;

    public C2484OooOooO(int i) {
        this.capacity = i;
        int i2 = i + 1;
        this.bindingTypes = new int[i2];
        this.o0000OO0 = new long[i2];
        this.o0000OO = new double[i2];
        this.o0000OOO = new String[i2];
        this.o0000OOo = new byte[i2][];
    }

    public static final C2484OooOooO Wja3o2vx62(int i, String str) {
        TreeMap treeMap = o0000Oo0;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                C2484OooOooO oooOooO = (C2484OooOooO) ceilingEntry.getValue();
                oooOooO.query = str;
                oooOooO.argCount = i;
                return oooOooO;
            }
            Unit unit = Unit.INSTANCE;
            C2484OooOooO oooOooO2 = new C2484OooOooO(i);
            oooOooO2.query = str;
            oooOooO2.argCount = i;
            return oooOooO2;
        }
    }

    public final void DxDJysLV5r(C2627SJowARcXwM sJowARcXwM) {
        int i = this.argCount;
        if (1 <= i) {
            int i2 = 1;
            while (true) {
                int i3 = this.bindingTypes[i2];
                if (i3 == 1) {
                    sJowARcXwM.o0OO00O(i2);
                } else if (i3 == 2) {
                    sJowARcXwM.ooOO(i2, this.o0000OO0[i2]);
                } else if (i3 == 3) {
                    sJowARcXwM.OooOOO0(i2, this.o0000OO[i2]);
                } else if (i3 == 4) {
                    String str = this.o0000OOO[i2];
                    if (str != null) {
                        sJowARcXwM.OoooOo0(i2, str);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else if (i3 == 5) {
                    byte[] bArr = this.o0000OOo[i2];
                    if (bArr != null) {
                        sJowARcXwM.o00o0O(i2, bArr);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final void OooOOO0(int i, double d) {
        this.bindingTypes[i] = 3;
        this.o0000OO[i] = d;
    }

    public final void OoooOo0(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.bindingTypes[i] = 4;
        this.o0000OOO[i] = str;
    }

    public final String OyIbF7L6XB() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void close() {
    }

    public final void o00o0O(int i, byte[] bArr) {
        this.bindingTypes[i] = 5;
        this.o0000OOo[i] = bArr;
    }

    public final void o0OO00O(int i) {
        this.bindingTypes[i] = 1;
    }

    public final void ooOO(int i, long j) {
        this.bindingTypes[i] = 2;
        this.o0000OO0[i] = j;
    }

    public final void release() {
        TreeMap treeMap = o0000Oo0;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.capacity), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it2 = treeMap.descendingKeySet().iterator();
                C8255OooO0o0.OooOO0o(it2, "iterator(...)");
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it2.next();
                    it2.remove();
                    size = i;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
