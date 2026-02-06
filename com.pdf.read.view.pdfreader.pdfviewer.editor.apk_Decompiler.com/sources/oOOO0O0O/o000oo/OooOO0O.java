package oOOO0O0O.o000OO;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O {
    private final boolean down;
    private final List<DxDJysLV5r> historical;
    private final long id;
    private final boolean issuesEnterExit;
    private final long position;
    private final long positionOnScreen;
    private final long scrollDelta;
    private final int type;
    private final long uptime;

    public OooOO0O(long j, long j2, long j3, long j4, boolean z, int i, boolean z2, ArrayList arrayList, long j5) {
        this.id = j;
        this.uptime = j2;
        this.positionOnScreen = j3;
        this.position = j4;
        this.down = z;
        this.type = i;
        this.issuesEnterExit = z2;
        this.historical = arrayList;
        this.scrollDelta = j5;
    }

    public final long BsUTWEAMAI() {
        return this.position;
    }

    public final boolean DxDJysLV5r() {
        return this.issuesEnterExit;
    }

    public final boolean HISPj7KHQ7() {
        return this.down;
    }

    public final long OyIbF7L6XB() {
        return this.uptime;
    }

    public final long R7N8DF4OVS() {
        return this.positionOnScreen;
    }

    public final int SJowARcXwM() {
        return this.type;
    }

    public final List Wja3o2vx62() {
        return this.historical;
    }

    public final long cWbN6pumKk() {
        return this.scrollDelta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0O)) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return OooO0o.HISPj7KHQ7(this.id, oooOO0O.id) && this.uptime == oooOO0O.uptime && eyd3OXAZgV.DxDJysLV5r(this.positionOnScreen, oooOO0O.positionOnScreen) && eyd3OXAZgV.DxDJysLV5r(this.position, oooOO0O.position) && this.down == oooOO0O.down && C1420OooOOo0.R7N8DF4OVS(this.type, oooOO0O.type) && this.issuesEnterExit == oooOO0O.issuesEnterExit && C8255OooO0o0.OooO0o(this.historical, oooOO0O.historical) && eyd3OXAZgV.DxDJysLV5r(this.scrollDelta, oooOO0O.scrollDelta);
    }

    public final long eyd3OXAZgV() {
        return this.id;
    }

    public final int hashCode() {
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(Long.hashCode(this.id) * 31, 31, this.uptime);
        long j = this.positionOnScreen;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        int DxDJysLV5r2 = C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(DxDJysLV5r, 31, j), 31, this.position);
        boolean z = this.down;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.type, (DxDJysLV5r2 + (z ? 1 : 0)) * 31, 31);
        boolean z3 = this.issuesEnterExit;
        if (!z3) {
            z2 = z3;
        }
        return Long.hashCode(this.scrollDelta) + C0810OooO0o.BsUTWEAMAI((Wja3o2vx62 + (z2 ? 1 : 0)) * 31, 31, this.historical);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append(OooO0o.Wja3o2vx62(this.id));
        sb.append(", uptime=");
        sb.append(this.uptime);
        sb.append(", positionOnScreen=");
        sb.append(eyd3OXAZgV.OooO0O0(this.positionOnScreen));
        sb.append(", position=");
        sb.append(eyd3OXAZgV.OooO0O0(this.position));
        sb.append(", down=");
        sb.append(this.down);
        sb.append(", type=");
        int i = this.type;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch");
        sb.append(", issuesEnterExit=");
        sb.append(this.issuesEnterExit);
        sb.append(", historical=");
        sb.append(this.historical);
        sb.append(", scrollDelta=");
        sb.append(eyd3OXAZgV.OooO0O0(this.scrollDelta));
        sb.append(')');
        return sb.toString();
    }
}
