package oOOO0O0O.o0O00OO;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DxDJysLV5r;
import com.bumptech.glide.load.engine.Wja3o2vx62;
import com.bumptech.glide.request.HISPj7KHQ7;
import java.util.Map;
import java.util.concurrent.Executor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3603R7N8DF4OVS;
import oOOO0O0O.o0O00Oo.C3638HISPj7KHQ7;
import oOOO0O0O.o0O00Oo.C3641OooO0O0;
import oOOO0O0O.o0O00Oo.C3642OooO0OO;
import oOOO0O0O.o0O00Oo.C3643OooO0Oo;
import oOOO0O0O.o0O0O0oO.C3767cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0oO0Ooo.C4819cWbN6pumKk;

public final class OooOOO implements C3620OooOOoo, C3642OooO0OO, C3622OooOo0O {
    private static final int JOB_POOL_SIZE = 150;
    private static final String TAG = "Engine";
    private static final boolean VERBOSE_IS_LOGGABLE = Log.isLoggable(TAG, 2);
    private final DxDJysLV5r activeResources;
    private final C3643OooO0Oo cache;
    private final OooOO0 decodeJobFactory;
    private final C3616OooOO0o diskCacheProvider;
    private final OooOO0O engineJobFactory;
    private final C3624OooOoO jobs = new C3624OooOoO();
    private final C3621OooOo0 keyFactory = new Object();
    private final Oooo000 resourceRecycler;

    /* JADX WARNING: type inference failed for: r10v2, types: [oOOO0O0O.o0O00OO.OooOo0, java.lang.Object] */
    public OooOOO(C3643OooO0Oo oooO0Oo, C3638HISPj7KHQ7 hISPj7KHQ7, C4819cWbN6pumKk cwbn6pumkk, C4819cWbN6pumKk cwbn6pumkk2, C4819cWbN6pumKk cwbn6pumkk3, C4819cWbN6pumKk cwbn6pumkk4, boolean z) {
        this.cache = oooO0Oo;
        C3616OooOO0o oooOO0o = new C3616OooOO0o(hISPj7KHQ7);
        this.diskCacheProvider = oooOO0o;
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(z);
        this.activeResources = dxDJysLV5r;
        dxDJysLV5r.DxDJysLV5r(this);
        this.engineJobFactory = new OooOO0O(cwbn6pumkk, cwbn6pumkk2, cwbn6pumkk3, cwbn6pumkk4, this, this);
        this.decodeJobFactory = new OooOO0(oooOO0o);
        this.resourceRecycler = new Oooo000();
        ((C3641OooO0O0) oooO0Oo).SJowARcXwM(this);
    }

    public static void SJowARcXwM(C3627OooOoo oooOoo) {
        if (oooOoo instanceof C3623OooOo0o) {
            ((C3623OooOo0o) oooOoo).R7N8DF4OVS();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public static void eyd3OXAZgV(String str, long j, C4724BsUTWEAMAI bsUTWEAMAI) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " in ");
        OooOO0o.append(OyIbF7L6XB.HISPj7KHQ7(j));
        OooOO0o.append("ms, key: ");
        OooOO0o.append(bsUTWEAMAI);
        Log.v(TAG, OooOO0o.toString());
    }

    public final synchronized void BsUTWEAMAI(DxDJysLV5r dxDJysLV5r, C4724BsUTWEAMAI bsUTWEAMAI, C3623OooOo0o oooOo0o) {
        if (oooOo0o != null) {
            try {
                if (oooOo0o.BsUTWEAMAI()) {
                    this.activeResources.HISPj7KHQ7(bsUTWEAMAI, oooOo0o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C3624OooOoO oooOoO = this.jobs;
        oooOoO.getClass();
        Map HISPj7KHQ7 = oooOoO.HISPj7KHQ7(dxDJysLV5r.OooO0O0());
        if (dxDJysLV5r.equals(HISPj7KHQ7.get(bsUTWEAMAI))) {
            HISPj7KHQ7.remove(bsUTWEAMAI);
        }
    }

    public final synchronized void DxDJysLV5r(DxDJysLV5r dxDJysLV5r, C4724BsUTWEAMAI bsUTWEAMAI) {
        C3624OooOoO oooOoO = this.jobs;
        oooOoO.getClass();
        Map HISPj7KHQ7 = oooOoO.HISPj7KHQ7(dxDJysLV5r.OooO0O0());
        if (dxDJysLV5r.equals(HISPj7KHQ7.get(bsUTWEAMAI))) {
            HISPj7KHQ7.remove(bsUTWEAMAI);
        }
    }

    public final OooOOO0 HISPj7KHQ7(C3603R7N8DF4OVS r7n8df4ovs, Object obj, C4724BsUTWEAMAI bsUTWEAMAI, int i, int i2, Class cls, Class cls2, Priority priority, OooO oooO, Map map, boolean z, boolean z2, C4731SJowARcXwM sJowARcXwM, boolean z3, boolean z4, boolean z5, boolean z6, C3767cWbN6pumKk cwbn6pumkk, Executor executor) {
        long j;
        if (VERBOSE_IS_LOGGABLE) {
            int i3 = OyIbF7L6XB.HISPj7KHQ7;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        long j2 = j;
        this.keyFactory.getClass();
        OooOo00 oooOo00 = new OooOo00(obj, bsUTWEAMAI, i, i2, map, cls, cls2, sJowARcXwM);
        synchronized (this) {
            try {
                C3623OooOo0o Wja3o2vx62 = Wja3o2vx62(oooOo00, z3, j2);
                if (Wja3o2vx62 == null) {
                    OooOOO0 OyIbF7L6XB = OyIbF7L6XB(r7n8df4ovs, obj, bsUTWEAMAI, i, i2, cls, cls2, priority, oooO, map, z, z2, sJowARcXwM, z3, z4, z5, z6, cwbn6pumkk, executor, oooOo00, j2);
                    return OyIbF7L6XB;
                }
                ((HISPj7KHQ7) cwbn6pumkk).OooO0O0(Wja3o2vx62, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final OooOOO0 OyIbF7L6XB(C3603R7N8DF4OVS r7n8df4ovs, Object obj, C4724BsUTWEAMAI bsUTWEAMAI, int i, int i2, Class cls, Class cls2, Priority priority, OooO oooO, Map map, boolean z, boolean z2, C4731SJowARcXwM sJowARcXwM, boolean z3, boolean z4, boolean z5, boolean z6, C3767cWbN6pumKk cwbn6pumkk, Executor executor, OooOo00 oooOo00, long j) {
        C3767cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Executor executor2 = executor;
        OooOo00 oooOo002 = oooOo00;
        long j2 = j;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.jobs.HISPj7KHQ7(z6).get(oooOo002);
        if (dxDJysLV5r != null) {
            dxDJysLV5r.HISPj7KHQ7(cwbn6pumkk2, executor2);
            if (VERBOSE_IS_LOGGABLE) {
                eyd3OXAZgV("Added to existing load", j2, oooOo002);
            }
            return new OooOOO0(this, cwbn6pumkk2, dxDJysLV5r);
        }
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) this.engineJobFactory.cWbN6pumKk.Wja3o2vx62();
        dxDJysLV5r2.cWbN6pumKk(oooOo00, z3, z4, z5, z6);
        DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r2;
        OooOo00 oooOo003 = oooOo002;
        Wja3o2vx62 HISPj7KHQ7 = this.decodeJobFactory.HISPj7KHQ7(r7n8df4ovs, obj, oooOo00, bsUTWEAMAI, i, i2, cls, cls2, priority, oooO, map, z, z2, z6, sJowARcXwM, dxDJysLV5r3);
        C3624OooOoO oooOoO = this.jobs;
        oooOoO.getClass();
        DxDJysLV5r dxDJysLV5r4 = dxDJysLV5r3;
        oooOoO.HISPj7KHQ7(dxDJysLV5r3.OooO0O0()).put(oooOo003, dxDJysLV5r4);
        OooOo00 oooOo004 = oooOo003;
        C3767cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
        dxDJysLV5r4.HISPj7KHQ7(cwbn6pumkk3, executor2);
        dxDJysLV5r4.OooO0o0(HISPj7KHQ7);
        if (VERBOSE_IS_LOGGABLE) {
            eyd3OXAZgV("Started new load", j, oooOo004);
        }
        return new OooOOO0(this, cwbn6pumkk3, dxDJysLV5r4);
    }

    public final void R7N8DF4OVS(C4724BsUTWEAMAI bsUTWEAMAI, C3623OooOo0o oooOo0o) {
        DxDJysLV5r dxDJysLV5r = this.activeResources;
        synchronized (dxDJysLV5r) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) dxDJysLV5r.HISPj7KHQ7.remove(bsUTWEAMAI);
            if (eyd3oxazgv != null) {
                eyd3oxazgv.eyd3OXAZgV = null;
                eyd3oxazgv.clear();
            }
        }
        if (oooOo0o.BsUTWEAMAI()) {
            C3627OooOoo oooOoo = (C3627OooOoo) ((C3641OooO0O0) this.cache).BsUTWEAMAI(bsUTWEAMAI, oooOo0o);
        } else {
            this.resourceRecycler.HISPj7KHQ7(oooOo0o, false);
        }
    }

    public final C3623OooOo0o Wja3o2vx62(OooOo00 oooOo00, boolean z, long j) {
        C3623OooOo0o oooOo0o;
        if (!z) {
            return null;
        }
        DxDJysLV5r dxDJysLV5r = this.activeResources;
        synchronized (dxDJysLV5r) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) dxDJysLV5r.HISPj7KHQ7.get(oooOo00);
            if (eyd3oxazgv == null) {
                oooOo0o = null;
            } else {
                oooOo0o = (C3623OooOo0o) eyd3oxazgv.get();
                if (oooOo0o == null) {
                    dxDJysLV5r.eyd3OXAZgV(eyd3oxazgv);
                }
            }
        }
        if (oooOo0o != null) {
            oooOo0o.Wja3o2vx62();
        }
        if (oooOo0o != null) {
            if (VERBOSE_IS_LOGGABLE) {
                eyd3OXAZgV("Loaded resource from active resources", j, oooOo00);
            }
            return oooOo0o;
        }
        C3627OooOoo oooOoo = (C3627OooOoo) ((C3641OooO0O0) this.cache).R7N8DF4OVS(oooOo00);
        C3623OooOo0o oooOo0o2 = oooOoo == null ? null : oooOoo instanceof C3623OooOo0o ? (C3623OooOo0o) oooOoo : new C3623OooOo0o(oooOoo, true, true, oooOo00, this);
        if (oooOo0o2 != null) {
            oooOo0o2.Wja3o2vx62();
            this.activeResources.HISPj7KHQ7(oooOo00, oooOo0o2);
        }
        if (oooOo0o2 == null) {
            return null;
        }
        if (VERBOSE_IS_LOGGABLE) {
            eyd3OXAZgV("Loaded resource from cache", j, oooOo00);
        }
        return oooOo0o2;
    }

    public final void cWbN6pumKk(C3627OooOoo oooOoo) {
        this.resourceRecycler.HISPj7KHQ7(oooOoo, true);
    }
}
