package oOOO0O0O.ooOO;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00000OO.BsUTWEAMAI;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1098OooOo0;
import oOOO0O0O.o00000Oo.C1099OooOo0O;
import oOOO0O0O.o00000Oo.C1100OooOo0o;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.ooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3548HISPj7KHQ7 implements C1113Oooo0o {
    private final C3550Wja3o2vx62 bottomEnd;
    private final C3550Wja3o2vx62 bottomStart;
    private final C3550Wja3o2vx62 topEnd;
    private final C3550Wja3o2vx62 topStart;

    public C3548HISPj7KHQ7(C3550Wja3o2vx62 wja3o2vx62, C3550Wja3o2vx62 wja3o2vx622, C3550Wja3o2vx62 wja3o2vx623, C3550Wja3o2vx62 wja3o2vx624) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "topStart");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "topEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx623, "bottomEnd");
        C8255OooO0o0.OooOOO0(wja3o2vx624, "bottomStart");
        this.topStart = wja3o2vx62;
        this.topEnd = wja3o2vx622;
        this.bottomEnd = wja3o2vx623;
        this.bottomStart = wja3o2vx624;
    }

    public static /* synthetic */ C3549R7N8DF4OVS eyd3OXAZgV(C3548HISPj7KHQ7 hISPj7KHQ7, C3547DxDJysLV5r dxDJysLV5r, C3547DxDJysLV5r dxDJysLV5r2, C3550Wja3o2vx62 wja3o2vx62, C3550Wja3o2vx62 wja3o2vx622, int i) {
        C3550Wja3o2vx62 wja3o2vx623 = dxDJysLV5r;
        if ((i & 1) != 0) {
            wja3o2vx623 = hISPj7KHQ7.topStart;
        }
        C3550Wja3o2vx62 wja3o2vx624 = dxDJysLV5r2;
        if ((i & 2) != 0) {
            wja3o2vx624 = hISPj7KHQ7.topEnd;
        }
        if ((i & 4) != 0) {
            wja3o2vx62 = hISPj7KHQ7.bottomEnd;
        }
        if ((i & 8) != 0) {
            wja3o2vx622 = hISPj7KHQ7.bottomStart;
        }
        return hISPj7KHQ7.Wja3o2vx62(wja3o2vx623, wja3o2vx624, wja3o2vx62, wja3o2vx622);
    }

    public final C3550Wja3o2vx62 BsUTWEAMAI() {
        return this.bottomStart;
    }

    public final C3550Wja3o2vx62 DxDJysLV5r() {
        return this.bottomEnd;
    }

    public final C1100OooOo0o HISPj7KHQ7(long j, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        long j2 = j;
        LayoutDirection layoutDirection2 = layoutDirection;
        C1491Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "density");
        float OooO00o = this.topStart.OooO00o(wja3o2vx622, j2);
        float OooO00o2 = this.topEnd.OooO00o(wja3o2vx622, j2);
        float OooO00o3 = this.bottomEnd.OooO00o(wja3o2vx622, j2);
        float OooO00o4 = this.bottomStart.OooO00o(wja3o2vx622, j2);
        float R7N8DF4OVS = R7N8DF4OVS.R7N8DF4OVS(j);
        float f = OooO00o + OooO00o4;
        if (f > R7N8DF4OVS) {
            float f2 = R7N8DF4OVS / f;
            OooO00o *= f2;
            OooO00o4 *= f2;
        }
        float f3 = OooO00o2 + OooO00o3;
        if (f3 > R7N8DF4OVS) {
            float f4 = R7N8DF4OVS / f3;
            OooO00o2 *= f4;
            OooO00o3 *= f4;
        }
        if (OooO00o < 0.0f || OooO00o2 < 0.0f || OooO00o3 < 0.0f || OooO00o4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + OooO00o + ", topEnd = " + OooO00o2 + ", bottomEnd = " + OooO00o3 + ", bottomStart = " + OooO00o4 + ")!").toString());
        } else if (OooO00o + OooO00o2 + OooO00o3 + OooO00o4 == 0.0f) {
            return new C1098OooOo0(eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, j2));
        } else {
            DxDJysLV5r Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, j2);
            LayoutDirection layoutDirection3 = LayoutDirection.Ltr;
            float f5 = layoutDirection2 == layoutDirection3 ? OooO00o : OooO00o2;
            long HISPj7KHQ7 = C9591OooOO0o.HISPj7KHQ7(f5, f5);
            if (layoutDirection2 == layoutDirection3) {
                OooO00o = OooO00o2;
            }
            long HISPj7KHQ72 = C9591OooOO0o.HISPj7KHQ7(OooO00o, OooO00o);
            float f6 = layoutDirection2 == layoutDirection3 ? OooO00o3 : OooO00o4;
            long HISPj7KHQ73 = C9591OooOO0o.HISPj7KHQ7(f6, f6);
            if (layoutDirection2 != layoutDirection3) {
                OooO00o4 = OooO00o3;
            }
            return new C1099OooOo0O(new BsUTWEAMAI(Wja3o2vx62.OyIbF7L6XB(), Wja3o2vx62.OooO0O0(), Wja3o2vx62.OooO00o(), Wja3o2vx62.DxDJysLV5r(), HISPj7KHQ7, HISPj7KHQ72, HISPj7KHQ73, C9591OooOO0o.HISPj7KHQ7(OooO00o4, OooO00o4)));
        }
    }

    public final C3550Wja3o2vx62 R7N8DF4OVS() {
        return this.topEnd;
    }

    public abstract C3549R7N8DF4OVS Wja3o2vx62(C3550Wja3o2vx62 wja3o2vx62, C3550Wja3o2vx62 wja3o2vx622, C3550Wja3o2vx62 wja3o2vx623, C3550Wja3o2vx62 wja3o2vx624);

    public final C3550Wja3o2vx62 cWbN6pumKk() {
        return this.topStart;
    }
}
