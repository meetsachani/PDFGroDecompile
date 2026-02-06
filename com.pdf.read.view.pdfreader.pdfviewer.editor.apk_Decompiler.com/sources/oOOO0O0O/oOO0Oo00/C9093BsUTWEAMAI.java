package oOOO0O0O.oOO0oO00;

import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO00o0.OooO0O0;

/* renamed from: oOOO0O0O.oOO0oO00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9093BsUTWEAMAI implements C8949eyd3OXAZgV {
    private static final short[] cdf_table1344;
    private static final short[] cdf_table640;
    private static final short[] cdf_table976;
    public static final C9093BsUTWEAMAI o0000OO;
    public static final C9093BsUTWEAMAI o0000OO0;
    public static final C9093BsUTWEAMAI o0000OOO;
    public static final C9093BsUTWEAMAI o0000OOo;
    public static final C9093BsUTWEAMAI o0000Oo;
    public static final C9093BsUTWEAMAI o0000Oo0;
    private final int B;
    private final int D;
    private final int defaultKeySize;
    private final C9095HISPj7KHQ7 engine;
    private final int n;
    private final String name;

    /* JADX WARNING: type inference failed for: r8v1, types: [oOOO0O0O.oOO0oO00.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v3, types: [oOOO0O0O.oOO0oO00.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v5, types: [oOOO0O0O.oOO0oO00.DxDJysLV5r, java.lang.Object] */
    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, Short.MAX_VALUE};
        cdf_table640 = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, Short.MAX_VALUE};
        cdf_table976 = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, Short.MAX_VALUE};
        cdf_table1344 = sArr3;
        o0000OO0 = new C9093BsUTWEAMAI("frodokem640aes", 640, 15, 2, sArr, new OooO0O0(128), new C9099eyd3OXAZgV());
        o0000OO = new C9093BsUTWEAMAI("frodokem640shake", 640, 15, 2, sArr, new OooO0O0(128), new Object());
        o0000OOO = new C9093BsUTWEAMAI("frodokem976aes", 976, 16, 3, sArr2, new OooO0O0(256), new C9099eyd3OXAZgV());
        o0000OOo = new C9093BsUTWEAMAI("frodokem976shake", 976, 16, 3, sArr2, new OooO0O0(256), new Object());
        o0000Oo0 = new C9093BsUTWEAMAI("frodokem1344aes", 1344, 16, 4, sArr3, new OooO0O0(256), new C9099eyd3OXAZgV());
        o0000Oo = new C9093BsUTWEAMAI("frodokem1344shake", 1344, 16, 4, sArr3, new OooO0O0(256), new Object());
    }

    public C9093BsUTWEAMAI(String str, int i, int i2, int i3, short[] sArr, OooO0O0 oooO0O0, C9094DxDJysLV5r dxDJysLV5r) {
        this.name = str;
        this.n = i;
        this.D = i2;
        this.B = i3;
        this.defaultKeySize = i3 * 64;
        this.engine = new C9095HISPj7KHQ7(i, i2, i3, sArr, oooO0O0, dxDJysLV5r);
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }
}
