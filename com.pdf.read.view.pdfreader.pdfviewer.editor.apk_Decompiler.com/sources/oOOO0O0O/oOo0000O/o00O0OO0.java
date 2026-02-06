package oOOO0O0O.oOo0000O;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o00O0OO0 {
    private static final o00O0OO0 holder = new o00O0OO0(new C9674o000O0oo(12));
    /* access modifiers changed from: private */
    public ScheduledExecutorService destroyer;
    private final C9717o00O0O0o destroyerFactory;
    /* access modifiers changed from: private */
    public final IdentityHashMap<o00O0O0O, o00O0O0> instances = new IdentityHashMap<>();

    public o00O0OO0(C9674o000O0oo o000o0oo) {
        this.destroyerFactory = o000o0oo;
    }

    public static void BsUTWEAMAI(o00O0O0O o00o0o0o, Object obj) {
        o00O0OO0 o00o0oo0 = holder;
        synchronized (o00o0oo0) {
            try {
                o00O0O0 o00o0o0 = o00o0oo0.instances.get(o00o0o0o);
                if (o00o0o0 != null) {
                    boolean z = false;
                    C5505OooOOO0.Oooo0oO(obj == o00o0o0.HISPj7KHQ7, "Releasing the wrong instance");
                    C5505OooOOO0.OoooOoO(o00o0o0.Wja3o2vx62 > 0, "Refcount has already reached zero");
                    int i = o00o0o0.Wja3o2vx62 - 1;
                    o00o0o0.Wja3o2vx62 = i;
                    if (i == 0) {
                        if (o00o0o0.eyd3OXAZgV == null) {
                            z = true;
                        }
                        C5505OooOOO0.OoooOoO(z, "Destroy task already scheduled");
                        if (o00o0oo0.destroyer == null) {
                            ((C9674o000O0oo) o00o0oo0.destroyerFactory).getClass();
                            o00o0oo0.destroyer = Executors.newSingleThreadScheduledExecutor(oo000o.R7N8DF4OVS("grpc-shared-destroyer-%d"));
                        }
                        o00o0o0.eyd3OXAZgV = o00o0oo0.destroyer.schedule(new o0000O00(new BsUTWEAMAI(o00o0oo0, o00o0o0, o00o0o0o, obj, 7)), 1, TimeUnit.SECONDS);
                    }
                } else {
                    throw new IllegalArgumentException("No cached instance found for " + o00o0o0o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Object DxDJysLV5r(o00O0O0O o00o0o0o) {
        Object obj;
        o00O0OO0 o00o0oo0 = holder;
        synchronized (o00o0oo0) {
            try {
                o00O0O0 o00o0o0 = o00o0oo0.instances.get(o00o0o0o);
                if (o00o0o0 == null) {
                    o00o0o0 = new o00O0O0(o00o0o0o.Wja3o2vx62());
                    o00o0oo0.instances.put(o00o0o0o, o00o0o0);
                }
                ScheduledFuture scheduledFuture = o00o0o0.eyd3OXAZgV;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    o00o0o0.eyd3OXAZgV = null;
                }
                o00o0o0.Wja3o2vx62++;
                obj = o00o0o0.HISPj7KHQ7;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
