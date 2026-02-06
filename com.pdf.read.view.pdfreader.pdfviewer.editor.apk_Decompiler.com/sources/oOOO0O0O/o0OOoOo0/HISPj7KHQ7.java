package oOOO0O0O.o0OOOOO0;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0OO0o00.BsUTWEAMAI;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;

public final class HISPj7KHQ7 implements DefaultLifecycleObserver {
    public boolean o0000OO = false;
    public final R7N8DF4OVS o0000OO0 = new R7N8DF4OVS();

    public final void onPause(LifecycleOwner lifecycleOwner) {
        this.o0000OO = false;
        R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.getClass();
        ArrayList arrayList = new ArrayList();
        r7n8df4ovs.Wja3o2vx62(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next();
            boolean z = bsUTWEAMAI.Wja3o2vx62 && bsUTWEAMAI.eyd3OXAZgV;
            if (bsUTWEAMAI.eyd3OXAZgV) {
                bsUTWEAMAI.eyd3OXAZgV = false;
                if (z) {
                    bsUTWEAMAI.HISPj7KHQ7.cWbN6pumKk();
                }
            }
        }
    }

    public final void onResume(LifecycleOwner lifecycleOwner) {
        this.o0000OO = true;
        R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.getClass();
        ArrayList arrayList = new ArrayList();
        r7n8df4ovs.Wja3o2vx62(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) it2.next();
            if (!bsUTWEAMAI.eyd3OXAZgV) {
                bsUTWEAMAI.eyd3OXAZgV = true;
                if (bsUTWEAMAI.Wja3o2vx62) {
                    bsUTWEAMAI.HISPj7KHQ7.R7N8DF4OVS();
                }
            }
        }
    }
}
