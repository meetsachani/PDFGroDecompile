package oOOO0O0O.o000OO;

import java.util.Map;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class OooO00o {
    private final BsUTWEAMAI children = new BsUTWEAMAI(new OyIbF7L6XB[16]);

    public boolean BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs) {
        BsUTWEAMAI bsUTWEAMAI = this.children;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        boolean z = false;
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            boolean z2 = false;
            do {
                z2 = ((OyIbF7L6XB) OooO0OO[i]).BsUTWEAMAI(r7n8df4ovs) || z2;
                i++;
            } while (i < OooO0Oo);
            z = z2;
        }
        Wja3o2vx62(r7n8df4ovs);
        return z;
    }

    public void DxDJysLV5r() {
        BsUTWEAMAI bsUTWEAMAI = this.children;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                ((OyIbF7L6XB) OooO0OO[i]).DxDJysLV5r();
                i++;
            } while (i < OooO0Oo);
        }
    }

    public boolean HISPj7KHQ7(Map map, C1174OooO0Oo oooO0Oo, R7N8DF4OVS r7n8df4ovs, boolean z) {
        C8255OooO0o0.OooOOO0(map, "changes");
        C8255OooO0o0.OooOOO0(oooO0Oo, "parentCoordinates");
        BsUTWEAMAI bsUTWEAMAI = this.children;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo <= 0) {
            return false;
        }
        Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
        int i = 0;
        boolean z2 = false;
        do {
            z2 = ((OyIbF7L6XB) OooO0OO[i]).HISPj7KHQ7(map, oooO0Oo, r7n8df4ovs, z) || z2;
            i++;
        } while (i < OooO0Oo);
        return z2;
    }

    public boolean R7N8DF4OVS(Map map, C1174OooO0Oo oooO0Oo, R7N8DF4OVS r7n8df4ovs, boolean z) {
        C8255OooO0o0.OooOOO0(map, "changes");
        C8255OooO0o0.OooOOO0(oooO0Oo, "parentCoordinates");
        BsUTWEAMAI bsUTWEAMAI = this.children;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo <= 0) {
            return false;
        }
        Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
        int i = 0;
        boolean z2 = false;
        do {
            z2 = ((OyIbF7L6XB) OooO0OO[i]).R7N8DF4OVS(map, oooO0Oo, r7n8df4ovs, z) || z2;
            i++;
        } while (i < OooO0Oo);
        return z2;
    }

    public final void SJowARcXwM() {
        int i = 0;
        while (i < this.children.OooO0Oo()) {
            OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.children.OooO0OO()[i];
            if (!oyIbF7L6XB.OooO00o().OooooOo()) {
                this.children.OooOO0o(i);
                oyIbF7L6XB.DxDJysLV5r();
            } else {
                i++;
                oyIbF7L6XB.SJowARcXwM();
            }
        }
    }

    public void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        int OooO0Oo = this.children.OooO0Oo();
        while (true) {
            OooO0Oo--;
            if (-1 >= OooO0Oo) {
                return;
            }
            if (((OyIbF7L6XB) this.children.OooO0OO()[OooO0Oo]).OyIbF7L6XB().OooO0o()) {
                this.children.OooOO0o(OooO0Oo);
            }
        }
    }

    public final BsUTWEAMAI cWbN6pumKk() {
        return this.children;
    }

    public final void eyd3OXAZgV() {
        this.children.SJowARcXwM();
    }
}
