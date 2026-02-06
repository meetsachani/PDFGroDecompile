package oOOO0O0O.o000OO;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.o00000OO.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000OO.OooO0oO  reason: case insensitive filesystem */
public final class C1415OooO0oO {
    private List<DxDJysLV5r> _historical;
    private eyd3OXAZgV consumed;
    private final long id;
    private final long position;
    private final boolean pressed;
    private final long previousPosition;
    private final boolean previousPressed;
    private final long previousUptimeMillis;
    private final long scrollDelta;
    private final int type;
    private final long uptimeMillis;

    public C1415OooO0oO(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.id = j;
        this.uptimeMillis = j2;
        this.position = j3;
        this.pressed = z;
        this.previousUptimeMillis = j4;
        this.previousPosition = j5;
        this.previousPressed = z2;
        this.type = i;
        this.scrollDelta = j6;
        boolean z4 = z3;
        this.consumed = new eyd3OXAZgV(z4, z4);
    }

    public static C1415OooO0oO Wja3o2vx62(C1415OooO0oO oooO0oO, long j, long j2, ArrayList arrayList) {
        C1415OooO0oO oooO0oO2 = oooO0oO;
        C1415OooO0oO oooO0oO3 = r1;
        C1415OooO0oO oooO0oO4 = new C1415OooO0oO(oooO0oO2.id, oooO0oO2.uptimeMillis, j, oooO0oO2.pressed, oooO0oO2.previousUptimeMillis, j2, oooO0oO2.previousPressed, oooO0oO2.type, (List) arrayList, oooO0oO2.scrollDelta);
        C1415OooO0oO oooO0oO5 = oooO0oO3;
        oooO0oO5.consumed = oooO0oO2.consumed;
        return oooO0oO5;
    }

    public final long BsUTWEAMAI() {
        return this.position;
    }

    public final long DxDJysLV5r() {
        return this.id;
    }

    public final void HISPj7KHQ7() {
        this.consumed.eyd3OXAZgV();
        this.consumed.DxDJysLV5r();
    }

    public final int OooO00o() {
        return this.type;
    }

    public final long OooO0O0() {
        return this.uptimeMillis;
    }

    public final boolean OooO0OO() {
        return this.consumed.HISPj7KHQ7() || this.consumed.Wja3o2vx62();
    }

    public final long OyIbF7L6XB() {
        return this.scrollDelta;
    }

    public final boolean R7N8DF4OVS() {
        return this.pressed;
    }

    public final boolean SJowARcXwM() {
        return this.previousPressed;
    }

    public final long cWbN6pumKk() {
        return this.previousPosition;
    }

    public final List eyd3OXAZgV() {
        List<DxDJysLV5r> list = this._historical;
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append(OooO0o.Wja3o2vx62(this.id));
        sb.append(", uptimeMillis=");
        sb.append(this.uptimeMillis);
        sb.append(", position=");
        sb.append(eyd3OXAZgV.OooO0O0(this.position));
        sb.append(", pressed=");
        sb.append(this.pressed);
        sb.append(", previousUptimeMillis=");
        sb.append(this.previousUptimeMillis);
        sb.append(", previousPosition=");
        sb.append(eyd3OXAZgV.OooO0O0(this.previousPosition));
        sb.append(", previousPressed=");
        sb.append(this.previousPressed);
        sb.append(", isConsumed=");
        sb.append(OooO0OO());
        sb.append(", type=");
        int i = this.type;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch");
        sb.append(", historical=");
        sb.append(eyd3OXAZgV());
        sb.append(",scrollDelta=");
        sb.append(eyd3OXAZgV.OooO0O0(this.scrollDelta));
        sb.append(')');
        return sb.toString();
    }

    public C1415OooO0oO(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i, List list, long j6) {
        this(j, j2, j3, z, j4, j5, z2, false, i, j6);
        this._historical = list;
    }
}
