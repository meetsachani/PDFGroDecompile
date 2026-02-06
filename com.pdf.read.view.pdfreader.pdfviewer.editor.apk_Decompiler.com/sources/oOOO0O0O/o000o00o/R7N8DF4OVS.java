package oOOO0O0O.o000O00O;

public final class R7N8DF4OVS extends HISPj7KHQ7 {
    public final void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, Thread thread) {
        cwbn6pumkk.HISPj7KHQ7 = thread;
    }

    public final void DxDJysLV5r(cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        cwbn6pumkk.Wja3o2vx62 = cwbn6pumkk2;
    }

    public final boolean HISPj7KHQ7(SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        synchronized (sJowARcXwM) {
            try {
                if (sJowARcXwM.listeners != eyd3oxazgv) {
                    return false;
                }
                sJowARcXwM.listeners = eyd3oxazgv2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean Wja3o2vx62(SJowARcXwM sJowARcXwM, Object obj, Object obj2) {
        synchronized (sJowARcXwM) {
            try {
                if (sJowARcXwM.value != obj) {
                    return false;
                }
                sJowARcXwM.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean eyd3OXAZgV(SJowARcXwM sJowARcXwM, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        synchronized (sJowARcXwM) {
            try {
                if (sJowARcXwM.waiters != cwbn6pumkk) {
                    return false;
                }
                sJowARcXwM.waiters = cwbn6pumkk2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
