package oOOO0O0O.o0O0O0Oo;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV;
import oOOO0O0O.o0O0OO0O.OooO0o;

public final class OooOO0 {
    private static final String TAG = "RequestTracker";
    private boolean isPaused;
    private final Set<C3768eyd3OXAZgV> pendingRequests = new HashSet();
    private final Set<C3768eyd3OXAZgV> requests = Collections.newSetFromMap(new WeakHashMap());

    public final void BsUTWEAMAI() {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.requests).iterator();
        while (it2.hasNext()) {
            C3768eyd3OXAZgV eyd3oxazgv = (C3768eyd3OXAZgV) it2.next();
            if (!eyd3oxazgv.isComplete() && !eyd3oxazgv.BsUTWEAMAI()) {
                eyd3oxazgv.clear();
                if (!this.isPaused) {
                    eyd3oxazgv.begin();
                } else {
                    this.pendingRequests.add(eyd3oxazgv);
                }
            }
        }
    }

    public final void DxDJysLV5r() {
        this.isPaused = true;
        Iterator it2 = OooO0o.BsUTWEAMAI(this.requests).iterator();
        while (it2.hasNext()) {
            C3768eyd3OXAZgV eyd3oxazgv = (C3768eyd3OXAZgV) it2.next();
            if (eyd3oxazgv.isRunning()) {
                eyd3oxazgv.pause();
                this.pendingRequests.add(eyd3oxazgv);
            }
        }
    }

    public final boolean HISPj7KHQ7(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z = true;
        if (eyd3oxazgv == null) {
            return true;
        }
        boolean remove = this.requests.remove(eyd3oxazgv);
        if (!this.pendingRequests.remove(eyd3oxazgv) && !remove) {
            z = false;
        }
        if (z) {
            eyd3oxazgv.clear();
        }
        return z;
    }

    public final void R7N8DF4OVS() {
        this.isPaused = false;
        Iterator it2 = OooO0o.BsUTWEAMAI(this.requests).iterator();
        while (it2.hasNext()) {
            C3768eyd3OXAZgV eyd3oxazgv = (C3768eyd3OXAZgV) it2.next();
            if (!eyd3oxazgv.isComplete() && !eyd3oxazgv.isRunning()) {
                eyd3oxazgv.begin();
            }
        }
        this.pendingRequests.clear();
    }

    public final void Wja3o2vx62() {
        Iterator it2 = OooO0o.BsUTWEAMAI(this.requests).iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7((C3768eyd3OXAZgV) it2.next());
        }
        this.pendingRequests.clear();
    }

    public final void cWbN6pumKk(C3768eyd3OXAZgV eyd3oxazgv) {
        this.requests.add(eyd3oxazgv);
        if (!this.isPaused) {
            eyd3oxazgv.begin();
            return;
        }
        eyd3oxazgv.clear();
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "Paused, delaying request");
        }
        this.pendingRequests.add(eyd3oxazgv);
    }

    public final void eyd3OXAZgV() {
        this.isPaused = true;
        Iterator it2 = OooO0o.BsUTWEAMAI(this.requests).iterator();
        while (it2.hasNext()) {
            C3768eyd3OXAZgV eyd3oxazgv = (C3768eyd3OXAZgV) it2.next();
            if (eyd3oxazgv.isRunning() || eyd3oxazgv.isComplete()) {
                eyd3oxazgv.clear();
                this.pendingRequests.add(eyd3oxazgv);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{numRequests=");
        sb.append(this.requests.size());
        sb.append(", isPaused=");
        return C2371HISPj7KHQ7.OooO0O0("}", sb, this.isPaused);
    }
}
