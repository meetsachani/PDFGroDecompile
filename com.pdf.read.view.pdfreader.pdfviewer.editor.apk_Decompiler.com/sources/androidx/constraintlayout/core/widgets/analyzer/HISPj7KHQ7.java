package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000O0oO.R7N8DF4OVS;

public class HISPj7KHQ7 implements R7N8DF4OVS {
    public DependencyNode$Type BsUTWEAMAI = DependencyNode$Type.UNKNOWN;
    public final SJowARcXwM DxDJysLV5r;
    public SJowARcXwM HISPj7KHQ7 = null;
    public boolean OooO00o = false;
    public final ArrayList OooO0O0 = new ArrayList();
    public final ArrayList OooO0OO = new ArrayList();
    public Wja3o2vx62 OyIbF7L6XB = null;
    public int R7N8DF4OVS;
    public int SJowARcXwM = 1;
    public boolean Wja3o2vx62 = false;
    public int cWbN6pumKk;
    public boolean eyd3OXAZgV = false;

    public HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        this.DxDJysLV5r = sJowARcXwM;
    }

    public void DxDJysLV5r(int i) {
        if (!this.OooO00o) {
            this.OooO00o = true;
            this.cWbN6pumKk = i;
            Iterator it2 = this.OooO0O0.iterator();
            while (it2.hasNext()) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
                r7n8df4ovs.HISPj7KHQ7(r7n8df4ovs);
            }
        }
    }

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        ArrayList arrayList = this.OooO0OO;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((HISPj7KHQ7) it2.next()).OooO00o) {
                return;
            }
        }
        this.eyd3OXAZgV = true;
        SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7(this);
        }
        if (this.Wja3o2vx62) {
            this.DxDJysLV5r.HISPj7KHQ7(this);
            return;
        }
        Iterator it3 = arrayList.iterator();
        HISPj7KHQ7 hISPj7KHQ7 = null;
        int i = 0;
        while (it3.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) it3.next();
            if (!(hISPj7KHQ72 instanceof Wja3o2vx62)) {
                i++;
                hISPj7KHQ7 = hISPj7KHQ72;
            }
        }
        if (hISPj7KHQ7 != null && i == 1 && hISPj7KHQ7.OooO00o) {
            Wja3o2vx62 wja3o2vx62 = this.OyIbF7L6XB;
            if (wja3o2vx62 != null) {
                if (wja3o2vx62.OooO00o) {
                    this.R7N8DF4OVS = this.SJowARcXwM * wja3o2vx62.cWbN6pumKk;
                } else {
                    return;
                }
            }
            DxDJysLV5r(hISPj7KHQ7.cWbN6pumKk + this.R7N8DF4OVS);
        }
        SJowARcXwM sJowARcXwM2 = this.HISPj7KHQ7;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.HISPj7KHQ7(this);
        }
    }

    public final void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        this.OooO0O0.add(r7n8df4ovs);
        if (this.OooO00o) {
            r7n8df4ovs.HISPj7KHQ7(r7n8df4ovs);
        }
    }

    public final void eyd3OXAZgV() {
        this.OooO0OO.clear();
        this.OooO0O0.clear();
        this.OooO00o = false;
        this.cWbN6pumKk = 0;
        this.eyd3OXAZgV = false;
        this.Wja3o2vx62 = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.DxDJysLV5r.Wja3o2vx62.OooO0O0());
        sb.append(":");
        sb.append(this.BsUTWEAMAI);
        sb.append("(");
        sb.append(this.OooO00o ? Integer.valueOf(this.cWbN6pumKk) : "unresolved");
        sb.append(") <t=");
        sb.append(this.OooO0OO.size());
        sb.append(":d=");
        sb.append(this.OooO0O0.size());
        sb.append(">");
        return sb.toString();
    }
}
