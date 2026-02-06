package oOOO0O0O.oO00ooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0O000.C7670OooOO0o;

/* renamed from: oOOO0O0O.oO00ooOo.OooooOO  reason: case insensitive filesystem */
public final class C7605OooooOO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C7605OooooOO NO_RESULT = new C7605OooooOO((C7609OoooooO) null, (C7670OooOO0o) null, C7622o0000oO.HISPj7KHQ7, false);
    private final boolean drop;
    private final C7622o0000oO status;
    private final C7560OooO0oo streamTracerFactory;
    private final C7609OoooooO subchannel;

    public C7605OooooOO(C7609OoooooO ooooooO, C7670OooOO0o oooOO0o, C7622o0000oO o0000oo, boolean z) {
        this.subchannel = ooooooO;
        this.streamTracerFactory = oooOO0o;
        C5505OooOOO0.OoooO0O(o0000oo, "status");
        this.status = o0000oo;
        this.drop = z;
    }

    public static C7605OooooOO BsUTWEAMAI(C7622o0000oO o0000oo) {
        C5505OooOOO0.Oooo0oO(!o0000oo.OooO00o(), "error status shouldn't be OK");
        return new C7605OooooOO((C7609OoooooO) null, (C7670OooOO0o) null, o0000oo, false);
    }

    public static C7605OooooOO R7N8DF4OVS() {
        return NO_RESULT;
    }

    public static C7605OooooOO cWbN6pumKk(C7609OoooooO ooooooO, C7670OooOO0o oooOO0o) {
        C5505OooOOO0.OoooO0O(ooooooO, "subchannel");
        return new C7605OooooOO(ooooooO, oooOO0o, C7622o0000oO.HISPj7KHQ7, false);
    }

    public final boolean DxDJysLV5r() {
        return this.drop;
    }

    public final C7622o0000oO HISPj7KHQ7() {
        return this.status;
    }

    public final C7560OooO0oo Wja3o2vx62() {
        return this.streamTracerFactory;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7605OooooOO)) {
            return false;
        }
        C7605OooooOO oooooOO = (C7605OooooOO) obj;
        return C4651Wja3o2vx62.OooOo00(this.subchannel, oooooOO.subchannel) && C4651Wja3o2vx62.OooOo00(this.status, oooooOO.status) && C4651Wja3o2vx62.OooOo00(this.streamTracerFactory, oooooOO.streamTracerFactory) && this.drop == oooooOO.drop;
    }

    public final C7609OoooooO eyd3OXAZgV() {
        return this.subchannel;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.subchannel, this.status, this.streamTracerFactory, Boolean.valueOf(this.drop)});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.subchannel, "subchannel");
        o000oOoO.eyd3OXAZgV(this.streamTracerFactory, "streamTracerFactory");
        o000oOoO.eyd3OXAZgV(this.status, "status");
        o000oOoO.BsUTWEAMAI("drop", this.drop);
        return o000oOoO.toString();
    }
}
