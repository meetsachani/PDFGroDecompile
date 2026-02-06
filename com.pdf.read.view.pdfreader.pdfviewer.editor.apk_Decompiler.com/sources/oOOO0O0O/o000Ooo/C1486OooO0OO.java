package oOOO0O0O.o000Ooo;

/* renamed from: oOOO0O0O.o000Ooo.OooO0OO  reason: case insensitive filesystem */
public final class C1486OooO0OO {
    /* access modifiers changed from: private */
    public static final long Em = 8589934592L;
    /* access modifiers changed from: private */
    public static final long Sp = 4294967296L;
    /* access modifiers changed from: private */
    public static final long Unspecified = 0;
    private final long type;

    public /* synthetic */ C1486OooO0OO(long j) {
        this.type = j;
    }

    public static String BsUTWEAMAI(long j) {
        return DxDJysLV5r(j, Unspecified) ? "Unspecified" : DxDJysLV5r(j, Sp) ? "Sp" : DxDJysLV5r(j, Em) ? "Em" : "Invalid";
    }

    public static final boolean DxDJysLV5r(long j, long j2) {
        return j == j2;
    }

    public final /* synthetic */ long R7N8DF4OVS() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1486OooO0OO) && this.type == ((C1486OooO0OO) obj).type;
    }

    public final int hashCode() {
        return Long.hashCode(this.type);
    }

    public final String toString() {
        return BsUTWEAMAI(this.type);
    }
}
