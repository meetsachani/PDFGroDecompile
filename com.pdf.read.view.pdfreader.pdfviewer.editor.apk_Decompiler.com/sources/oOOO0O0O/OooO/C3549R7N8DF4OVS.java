package oOOO0O0O.ooOO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.ooOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3549R7N8DF4OVS extends C3548HISPj7KHQ7 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3549R7N8DF4OVS(C3550Wja3o2vx62 wja3o2vx62, C3550Wja3o2vx62 wja3o2vx622, C3550Wja3o2vx62 wja3o2vx623, C3550Wja3o2vx62 wja3o2vx624) {
        super(wja3o2vx62, wja3o2vx622, wja3o2vx623, wja3o2vx624);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "topStart");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "topEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx623, "bottomEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx624, "bottomStart");
    }

    public final C3549R7N8DF4OVS Wja3o2vx62(C3550Wja3o2vx62 wja3o2vx62, C3550Wja3o2vx62 wja3o2vx622, C3550Wja3o2vx62 wja3o2vx623, C3550Wja3o2vx62 wja3o2vx624) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "topStart");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "topEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx623, "bottomEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx624, "bottomStart");
        return new C3549R7N8DF4OVS(wja3o2vx62, wja3o2vx622, wja3o2vx623, wja3o2vx624);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3549R7N8DF4OVS)) {
            return false;
        }
        C3549R7N8DF4OVS r7n8df4ovs = (C3549R7N8DF4OVS) obj;
        return C8255OooO0o0.OooO0o(cWbN6pumKk(), r7n8df4ovs.cWbN6pumKk()) && C8255OooO0o0.OooO0o(R7N8DF4OVS(), r7n8df4ovs.R7N8DF4OVS()) && C8255OooO0o0.OooO0o(DxDJysLV5r(), r7n8df4ovs.DxDJysLV5r()) && C8255OooO0o0.OooO0o(BsUTWEAMAI(), r7n8df4ovs.BsUTWEAMAI());
    }

    public final int hashCode() {
        int hashCode = R7N8DF4OVS().hashCode();
        int hashCode2 = DxDJysLV5r().hashCode();
        return BsUTWEAMAI().hashCode() + ((hashCode2 + ((hashCode + (cWbN6pumKk().hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + cWbN6pumKk() + ", topEnd = " + R7N8DF4OVS() + ", bottomEnd = " + DxDJysLV5r() + ", bottomStart = " + BsUTWEAMAI() + ')';
    }
}
