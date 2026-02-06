package oOOO0O0O.o000Ooo;

/* renamed from: oOOO0O0O.o000Ooo.OooO00o  reason: case insensitive filesystem */
public final class C1484OooO00o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C1486OooO0OO[] TextUnitTypes = {new C1486OooO0OO(C1486OooO0OO.Unspecified), new C1486OooO0OO(C1486OooO0OO.Sp), new C1486OooO0OO(C1486OooO0OO.Em)};
    /* access modifiers changed from: private */
    public static final long Unspecified = C1485OooO0O0.BsUTWEAMAI(0, Float.NaN);
    private final long packedValue;

    public /* synthetic */ C1484OooO00o(long j) {
        this.packedValue = j;
    }

    public static String BsUTWEAMAI(long j) {
        long eyd3OXAZgV = eyd3OXAZgV(j);
        if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Unspecified)) {
            return "Unspecified";
        }
        if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Sp)) {
            return DxDJysLV5r(j) + ".sp";
        } else if (!C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Em)) {
            return "Invalid";
        } else {
            return DxDJysLV5r(j) + ".em";
        }
    }

    public static final float DxDJysLV5r(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final boolean Wja3o2vx62(long j, long j2) {
        return j == j2;
    }

    public static final long eyd3OXAZgV(long j) {
        return TextUnitTypes[(int) ((j & 1095216660480L) >>> 32)].R7N8DF4OVS();
    }

    public final /* synthetic */ long R7N8DF4OVS() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1484OooO00o) && this.packedValue == ((C1484OooO00o) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return BsUTWEAMAI(this.packedValue);
    }
}
