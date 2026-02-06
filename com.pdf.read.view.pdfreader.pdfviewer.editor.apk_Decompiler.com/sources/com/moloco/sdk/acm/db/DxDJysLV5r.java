package com.moloco.sdk.acm.db;

import androidx.room.BsUTWEAMAI;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r extends C2494cWbN6pumKk {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ SJowARcXwM Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DxDJysLV5r(SJowARcXwM sJowARcXwM, BsUTWEAMAI bsUTWEAMAI, int i) {
        super(bsUTWEAMAI);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = sJowARcXwM;
    }

    public final void BsUTWEAMAI(C2624OooO00o oooO00o, Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                b bVar = (b) obj;
                oooO00o.ooOO(1, bVar.HISPj7KHQ7);
                String str = bVar.Wja3o2vx62;
                if (str == null) {
                    oooO00o.o0OO00O(2);
                } else {
                    oooO00o.OoooOo0(2, str);
                }
                oooO00o.ooOO(3, bVar.eyd3OXAZgV);
                SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
                sJowARcXwM.eyd3OXAZgV.getClass();
                c cVar = bVar.DxDJysLV5r;
                C8255OooO0o0.OooOOO0(cVar, "eventType");
                String name = cVar.name();
                if (name == null) {
                    oooO00o.o0OO00O(4);
                } else {
                    oooO00o.OoooOo0(4, name);
                }
                Long l = bVar.BsUTWEAMAI;
                if (l == null) {
                    oooO00o.o0OO00O(5);
                } else {
                    oooO00o.ooOO(5, l.longValue());
                }
                sJowARcXwM.eyd3OXAZgV.getClass();
                List list = bVar.R7N8DF4OVS;
                C8255OooO0o0.OooOOO0(list, "tags");
                String o0000O0O = OooOO0.o0000O0O(list, ",", (String) null, (String) null, (Function1) null, 62);
                if (o0000O0O == null) {
                    oooO00o.o0OO00O(6);
                    return;
                } else {
                    oooO00o.OoooOo0(6, o0000O0O);
                    return;
                }
            default:
                b bVar2 = (b) obj;
                oooO00o.ooOO(1, bVar2.HISPj7KHQ7);
                String str2 = bVar2.Wja3o2vx62;
                if (str2 == null) {
                    oooO00o.o0OO00O(2);
                } else {
                    oooO00o.OoooOo0(2, str2);
                }
                oooO00o.ooOO(3, bVar2.eyd3OXAZgV);
                SJowARcXwM sJowARcXwM2 = this.Wja3o2vx62;
                sJowARcXwM2.eyd3OXAZgV.getClass();
                c cVar2 = bVar2.DxDJysLV5r;
                C8255OooO0o0.OooOOO0(cVar2, "eventType");
                String name2 = cVar2.name();
                if (name2 == null) {
                    oooO00o.o0OO00O(4);
                } else {
                    oooO00o.OoooOo0(4, name2);
                }
                Long l2 = bVar2.BsUTWEAMAI;
                if (l2 == null) {
                    oooO00o.o0OO00O(5);
                } else {
                    oooO00o.ooOO(5, l2.longValue());
                }
                sJowARcXwM2.eyd3OXAZgV.getClass();
                List list2 = bVar2.R7N8DF4OVS;
                C8255OooO0o0.OooOOO0(list2, "tags");
                String o0000O0O2 = OooOO0.o0000O0O(list2, ",", (String) null, (String) null, (Function1) null, 62);
                if (o0000O0O2 == null) {
                    oooO00o.o0OO00O(6);
                    return;
                } else {
                    oooO00o.OoooOo0(6, o0000O0O2);
                    return;
                }
        }
    }

    public final String eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return "INSERT OR REPLACE INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
            default:
                return "INSERT OR ABORT INTO `events` (`id`,`name`,`timestamp`,`eventType`,`data`,`tags`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }
    }
}
