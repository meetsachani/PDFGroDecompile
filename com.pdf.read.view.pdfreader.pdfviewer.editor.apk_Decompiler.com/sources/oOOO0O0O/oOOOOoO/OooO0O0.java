package oOOO0O0O.OooOOoo;

import android.content.Context;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o00o0Oo.OooO00o;
import oOOO0O0O.o00o0Oo0.C2845SJowARcXwM;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO0.C2914eyd3OXAZgV;
import oOOO0O0O.o00o0oOO.C2931OooOOO0;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOo0000O.C9665o0000oO0;
import oOOO0O0O.oOo0000O.o00;
import oOOO0O0O.oOo0000O.o0000O;
import oOOO0O0O.oOo0000O.o0O0ooO;

public final class OooO0O0 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ OooO0O0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.o0000OO0 = i;
        this.o0000Oo = obj;
        this.o0000OO = obj2;
        this.o0000OOO = obj3;
        this.o0000OOo = obj4;
        this.o0000Oo0 = obj5;
    }

    public final void run() {
        C7622o0000oO o0000oo;
        switch (this.o0000OO0) {
            case 0:
                try {
                    ((AtomicReference) this.o0000OOo).set(((Callable) this.o0000OO).call());
                } catch (Exception unused) {
                }
                ReentrantLock reentrantLock = (ReentrantLock) this.o0000Oo0;
                reentrantLock.lock();
                try {
                    ((AtomicBoolean) this.o0000Oo).set(false);
                    ((Condition) this.o0000OOO).signal();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 1:
                try {
                    if (!(((Wja3o2vx62) this.o0000OO).o0000OO0 instanceof C2943HISPj7KHQ7)) {
                        String uuid = ((UUID) this.o0000OOO).toString();
                        WorkSpec OooO0O0 = ((C2901OooO0oo) ((C2931OooOOO0) this.o0000Oo).Wja3o2vx62).OooO0O0(uuid);
                        if (OooO0O0 == null || OooO0O0.Wja3o2vx62.isFinished()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((OooO00o) ((C2931OooOOO0) this.o0000Oo).HISPj7KHQ7).OooO00o(uuid, (C2845SJowARcXwM) this.o0000OOo);
                        ((Context) this.o0000Oo0).startService(C2914eyd3OXAZgV.DxDJysLV5r((Context) this.o0000Oo0, C8258OooOO0.OooOo0O(OooO0O0), (C2845SJowARcXwM) this.o0000OOo));
                    }
                    ((Wja3o2vx62) this.o0000OO).OooO00o((Object) null);
                    return;
                } catch (Throwable th) {
                    ((Wja3o2vx62) this.o0000OO).OooO0O0(th);
                    return;
                }
            default:
                for (o00 o00 : (Collection) this.o0000OO) {
                    if (o00 != ((o00) this.o0000OOO)) {
                        o00.HISPj7KHQ7.SJowARcXwM(o0O0ooO.CANCELLED_BECAUSE_COMMITTED);
                    }
                }
                Future future = (Future) this.o0000OOo;
                if (future != null) {
                    future.cancel(false);
                }
                Future future2 = (Future) this.o0000Oo0;
                if (future2 != null) {
                    future2.cancel(false);
                }
                o0000O o0000o = (o0000O) ((o0O0ooO) this.o0000Oo);
                C9665o0000oO0 OooOO0O = o0000o.o0000Oo.Wja3o2vx62.uncommittedRetriableStreamsRegistry;
                synchronized (OooOO0O.HISPj7KHQ7) {
                    try {
                        OooOO0O.Wja3o2vx62.remove(o0000o);
                        if (OooOO0O.Wja3o2vx62.isEmpty()) {
                            o0000oo = OooOO0O.eyd3OXAZgV;
                            OooOO0O.Wja3o2vx62 = new HashSet();
                        } else {
                            o0000oo = null;
                        }
                    } catch (Throwable th2) {
                        while (true) {
                            throw th2;
                            break;
                        }
                    }
                }
                if (o0000oo != null) {
                    OooOO0O.DxDJysLV5r.delayedTransport.DxDJysLV5r(o0000oo);
                    return;
                }
                return;
        }
    }

    public OooO0O0(AtomicReference atomicReference, C0433Wja3o2vx62 wja3o2vx62, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
        this.o0000OO0 = 0;
        this.o0000OOo = atomicReference;
        this.o0000OO = wja3o2vx62;
        this.o0000Oo0 = reentrantLock;
        this.o0000Oo = atomicBoolean;
        this.o0000OOO = condition;
    }
}
