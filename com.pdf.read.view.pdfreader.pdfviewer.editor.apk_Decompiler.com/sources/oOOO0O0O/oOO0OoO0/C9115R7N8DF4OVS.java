package oOOO0O0O.oOO0oOO0;

import com.ironsource.f9;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oOO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9115R7N8DF4OVS implements C8949eyd3OXAZgV {
    public static final C9115R7N8DF4OVS o0000OO = new C9115R7N8DF4OVS("sntrup761", 761, 4591, 286, 1158, 1007, 1158, 1763, 16);
    public static final C9115R7N8DF4OVS o0000OO0 = new C9115R7N8DF4OVS("sntrup653", 653, 4621, 288, 994, 865, 994, 1518, 16);
    public static final C9115R7N8DF4OVS o0000OOO = new C9115R7N8DF4OVS("sntrup857", 857, 5167, 322, 1322, 1152, 1322, 1999, 16);
    public static final C9115R7N8DF4OVS o0000OOo = new C9115R7N8DF4OVS("sntrup953", 953, 6343, 396, 1505, 1317, 1505, 2254, 24);
    public static final C9115R7N8DF4OVS o0000Oo = new C9115R7N8DF4OVS("sntrup1277", 1277, 7879, 492, 2067, 1815, 2067, 3059, 32);
    public static final C9115R7N8DF4OVS o0000Oo0 = new C9115R7N8DF4OVS("sntrup1013", f9.i, 7177, 448, 1623, 1423, 1623, 2417, 24);
    private final String name;
    private final int p;
    private final int privateKeyBytes;
    private final int publicKeyBytes;
    private final int q;
    private final int roundedPolynomialBytes;
    private final int rqPolynomialBytes;
    private final int sharedKeyBytes;
    private final int w;

    public C9115R7N8DF4OVS(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.name = str;
        this.p = i;
        this.q = i2;
        this.w = i3;
        this.rqPolynomialBytes = i4;
        this.roundedPolynomialBytes = i5;
        this.publicKeyBytes = i6;
        this.privateKeyBytes = i7;
        this.sharedKeyBytes = i8;
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final int Wja3o2vx62() {
        return this.privateKeyBytes;
    }
}
