package oOOO0O0O.o0OOO0O0;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;

public final class eyd3OXAZgV implements Runnable {
    public final /* synthetic */ BsUTWEAMAI o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ DxDJysLV5r o0000OOO;

    public /* synthetic */ eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, BsUTWEAMAI bsUTWEAMAI, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = dxDJysLV5r;
        this.o0000OO = bsUTWEAMAI;
    }

    public final void run() {
        cWbN6pumKk cwbn6pumkk;
        String str;
        switch (this.o0000OO0) {
            case 0:
                BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
                Iterator it2 = bsUTWEAMAI.eyd3OXAZgV.iterator();
                while (it2.hasNext()) {
                    ((R7N8DF4OVS) it2.next()).cWbN6pumKk.remove(bsUTWEAMAI.HISPj7KHQ7);
                }
                this.o0000OOO.eyd3OXAZgV(bsUTWEAMAI);
                return;
            default:
                BsUTWEAMAI bsUTWEAMAI2 = this.o0000OO;
                Iterator it3 = bsUTWEAMAI2.eyd3OXAZgV.iterator();
                while (true) {
                    boolean hasNext = it3.hasNext();
                    DxDJysLV5r dxDJysLV5r = this.o0000OOO;
                    if (hasNext) {
                        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it3.next();
                        if (r7n8df4ovs.BsUTWEAMAI.isEmpty()) {
                            int i = r7n8df4ovs.HISPj7KHQ7.o0000OO0;
                            dxDJysLV5r.getClass();
                            int HISPj7KHQ7 = C3968OooO0oO.HISPj7KHQ7(i);
                            if (HISPj7KHQ7 == 0) {
                                cwbn6pumkk = dxDJysLV5r.OyIbF7L6XB;
                            } else if (HISPj7KHQ7 == 1) {
                                cwbn6pumkk = dxDJysLV5r.OooO00o;
                            } else {
                                if (i == 1) {
                                    str = "LOADED";
                                } else if (i == 2) {
                                    str = "PLAYING";
                                } else {
                                    throw null;
                                }
                                throw new RuntimeException("Unknown DownloadRequesterPriority: ".concat(str));
                            }
                            cwbn6pumkk.Wja3o2vx62.addFirst(r7n8df4ovs);
                        }
                        ArrayList arrayList = r7n8df4ovs.cWbN6pumKk;
                        C3979cWbN6pumKk cwbn6pumkk2 = bsUTWEAMAI2.HISPj7KHQ7;
                        arrayList.remove(cwbn6pumkk2);
                        r7n8df4ovs.BsUTWEAMAI.addLast(cwbn6pumkk2);
                    } else {
                        dxDJysLV5r.eyd3OXAZgV(bsUTWEAMAI2);
                        return;
                    }
                }
        }
    }
}
