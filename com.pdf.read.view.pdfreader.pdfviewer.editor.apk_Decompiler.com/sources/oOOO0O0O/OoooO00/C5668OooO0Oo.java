package oOOO0O0O.oOOOo00;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOo00.OooO0Oo  reason: case insensitive filesystem */
public final class C5668OooO0Oo {
    private final C5662DxDJysLV5r requestInfo;

    public C5668OooO0Oo(C5662DxDJysLV5r dxDJysLV5r) {
        this.requestInfo = dxDJysLV5r;
    }

    public final String BsUTWEAMAI() {
        return this.requestInfo.DxDJysLV5r().HISPj7KHQ7();
    }

    public final ArrayList DxDJysLV5r() {
        List<C5685Wja3o2vx62> HISPj7KHQ7 = this.requestInfo.HISPj7KHQ7();
        if (HISPj7KHQ7 == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(HISPj7KHQ7.size());
        for (C5685Wja3o2vx62 Wja3o2vx62 : HISPj7KHQ7) {
            arrayList.add(Wja3o2vx62.Wja3o2vx62());
        }
        return arrayList;
    }

    public final String HISPj7KHQ7() {
        return cWbN6pumKk() ? ((C5685Wja3o2vx62) this.requestInfo.HISPj7KHQ7().get(0)).HISPj7KHQ7() : "";
    }

    public final boolean OyIbF7L6XB() {
        return C7546HISPj7KHQ7.BsUTWEAMAI(this.requestInfo.Wja3o2vx62());
    }

    public final Date R7N8DF4OVS() {
        return this.requestInfo.BsUTWEAMAI();
    }

    public final boolean SJowARcXwM() {
        return this.requestInfo.OyIbF7L6XB();
    }

    public final String Wja3o2vx62() {
        return this.requestInfo.eyd3OXAZgV().HISPj7KHQ7();
    }

    public final boolean cWbN6pumKk() {
        return C7546HISPj7KHQ7.BsUTWEAMAI(this.requestInfo.HISPj7KHQ7());
    }

    public final long eyd3OXAZgV() {
        String R7N8DF4OVS = this.requestInfo.R7N8DF4OVS();
        return (long) (C7545DxDJysLV5r.HISPj7KHQ7(R7N8DF4OVS) ? R7N8DF4OVS.hashCode() : this.requestInfo.cWbN6pumKk().hashCode());
    }
}
