package oOOO0O0O.o000O0oO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000O0.DxDJysLV5r;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o000O0o0.Wja3o2vx62;
import oOOO0O0O.o000O0o0.cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OooOO.C8028SJowARcXwM;

public final class OooO0OO {
    public static int BsUTWEAMAI = 0;
    private static final boolean DEBUG = false;
    public ArrayList DxDJysLV5r = null;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public final int Wja3o2vx62;
    public int eyd3OXAZgV;
    private int mMoveTo = -1;

    public OooO0OO(int i) {
        int i2 = BsUTWEAMAI;
        BsUTWEAMAI = i2 + 1;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i;
    }

    public final void HISPj7KHQ7(ArrayList arrayList) {
        int size = this.HISPj7KHQ7.size();
        if (this.mMoveTo != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                OooO0OO oooO0OO = (OooO0OO) arrayList.get(i);
                if (this.mMoveTo == oooO0OO.Wja3o2vx62) {
                    eyd3OXAZgV(this.eyd3OXAZgV, oooO0OO);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int Wja3o2vx62(DxDJysLV5r dxDJysLV5r, int i) {
        int OooO0o0;
        int OooO0o02;
        ArrayList arrayList = this.HISPj7KHQ7;
        if (arrayList.size() == 0) {
            return 0;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) ((R7N8DF4OVS) arrayList.get(0)).OooOo;
        dxDJysLV5r.OooOO0O();
        cwbn6pumkk.Wja3o2vx62(dxDJysLV5r, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((R7N8DF4OVS) arrayList.get(i2)).Wja3o2vx62(dxDJysLV5r, false);
        }
        if (i == 0 && cwbn6pumkk.OoooOOo > 0) {
            Wja3o2vx62.HISPj7KHQ7(cwbn6pumkk, dxDJysLV5r, arrayList, 0);
        }
        if (i == 1 && cwbn6pumkk.OoooOo0 > 0) {
            Wja3o2vx62.HISPj7KHQ7(cwbn6pumkk, dxDJysLV5r, arrayList, 1);
        }
        try {
            dxDJysLV5r.OooO0oO();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace(d9.i.d, "   at ").replace(",", "\n   at").replace(d9.i.e, ""));
        }
        this.DxDJysLV5r = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayList.get(i3);
            C1303OooOO0o oooOO0o = new C1303OooOO0o(7);
            new WeakReference(r7n8df4ovs);
            DxDJysLV5r.OooO0o0(r7n8df4ovs.OooOOO0);
            DxDJysLV5r.OooO0o0(r7n8df4ovs.OooOOO);
            DxDJysLV5r.OooO0o0(r7n8df4ovs.OooOOOO);
            DxDJysLV5r.OooO0o0(r7n8df4ovs.OooOOOo);
            DxDJysLV5r.OooO0o0(r7n8df4ovs.OooOOo0);
            this.DxDJysLV5r.add(oooOO0o);
        }
        if (i == 0) {
            OooO0o0 = DxDJysLV5r.OooO0o0(cwbn6pumkk.OooOOO0);
            OooO0o02 = DxDJysLV5r.OooO0o0(cwbn6pumkk.OooOOOO);
            dxDJysLV5r.OooOO0O();
        } else {
            OooO0o0 = DxDJysLV5r.OooO0o0(cwbn6pumkk.OooOOO);
            OooO0o02 = DxDJysLV5r.OooO0o0(cwbn6pumkk.OooOOOo);
            dxDJysLV5r.OooOO0O();
        }
        return OooO0o02 - OooO0o0;
    }

    public final void eyd3OXAZgV(int i, OooO0OO oooO0OO) {
        Iterator it2 = this.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            ArrayList arrayList = oooO0OO.HISPj7KHQ7;
            if (!arrayList.contains(r7n8df4ovs)) {
                arrayList.add(r7n8df4ovs);
            }
            int i2 = oooO0OO.Wja3o2vx62;
            if (i == 0) {
                r7n8df4ovs.Oooo0oo = i2;
            } else {
                r7n8df4ovs.Oooo = i2;
            }
        }
        this.mMoveTo = oooO0OO.Wja3o2vx62;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.eyd3OXAZgV;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? C8028SJowARcXwM.o0000o0 : "Unknown");
        sb.append(" [");
        String OooO0o0 = C2371HISPj7KHQ7.OooO0o0(sb, this.Wja3o2vx62, "] <");
        Iterator it2 = this.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(OooO0o0, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            OooOO0o.append(((R7N8DF4OVS) it2.next()).OooO0O0());
            OooO0o0 = OooOO0o.toString();
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(OooO0o0, " >");
    }
}
