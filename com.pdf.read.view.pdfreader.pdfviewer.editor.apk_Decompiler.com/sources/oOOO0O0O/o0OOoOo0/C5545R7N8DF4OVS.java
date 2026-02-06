package oOOO0O0O.o0Ooooo0;

import com.google.common.util.concurrent.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooooo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5545R7N8DF4OVS extends C5518HISPj7KHQ7 {
    public final C5520OooO0O0 BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        C5520OooO0O0 SJowARcXwM;
        C5520OooO0O0 oooO0O0 = C5520OooO0O0.eyd3OXAZgV;
        synchronized (wja3o2vx62) {
            try {
                SJowARcXwM = wja3o2vx62.waiters;
                if (SJowARcXwM != oooO0O0) {
                    wja3o2vx62.waiters = oooO0O0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return SJowARcXwM;
    }

    public final C5549eyd3OXAZgV DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        C5549eyd3OXAZgV R7N8DF4OVS;
        C5549eyd3OXAZgV eyd3oxazgv = C5549eyd3OXAZgV.DxDJysLV5r;
        synchronized (wja3o2vx62) {
            try {
                R7N8DF4OVS = wja3o2vx62.listeners;
                if (R7N8DF4OVS != eyd3oxazgv) {
                    wja3o2vx62.listeners = eyd3oxazgv;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return R7N8DF4OVS;
    }

    public final boolean HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C5549eyd3OXAZgV eyd3oxazgv, C5549eyd3OXAZgV eyd3oxazgv2) {
        synchronized (wja3o2vx62) {
            try {
                if (wja3o2vx62.listeners != eyd3oxazgv) {
                    return false;
                }
                wja3o2vx62.listeners = eyd3oxazgv2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R7N8DF4OVS(C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        oooO0O0.Wja3o2vx62 = oooO0O02;
    }

    public final boolean Wja3o2vx62(Wja3o2vx62 wja3o2vx62, Object obj, Object obj2) {
        synchronized (wja3o2vx62) {
            try {
                if (wja3o2vx62.value != obj) {
                    return false;
                }
                wja3o2vx62.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cWbN6pumKk(C5520OooO0O0 oooO0O0, Thread thread) {
        oooO0O0.HISPj7KHQ7 = thread;
    }

    public final boolean eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        synchronized (wja3o2vx62) {
            try {
                if (wja3o2vx62.waiters != oooO0O0) {
                    return false;
                }
                wja3o2vx62.waiters = oooO0O02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
