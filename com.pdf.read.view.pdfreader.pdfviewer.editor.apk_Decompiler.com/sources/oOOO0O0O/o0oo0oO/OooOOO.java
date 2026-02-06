package oOOO0O0O.o0Oo0Oo;

import android.os.Looper;
import com.facebook.login.BsUTWEAMAI;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.o00O00O.OooO0OO;

public final class OooOOO {
    private static final int MSG_ITERATION_FINISHED = 0;
    private final C4652eyd3OXAZgV clock;
    private final ArrayDeque<Runnable> flushingEvents;
    private final OooOO0 handler;
    private final C4631OooOO0o iterationFinishedEvent;
    private final CopyOnWriteArraySet<OooOOO0> listeners;
    private final ArrayDeque<Runnable> queuedEvents;
    private boolean released;

    public OooOOO(Looper looper, C4652eyd3OXAZgV eyd3oxazgv, C4631OooOO0o oooOO0o) {
        this(new CopyOnWriteArraySet(), looper, eyd3oxazgv, oooOO0o);
    }

    public static void HISPj7KHQ7(OooOOO oooOOO) {
        Iterator<OooOOO0> it2 = oooOOO.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().Wja3o2vx62(oooOOO.iterationFinishedEvent);
            if (((Oooo0) oooOOO.handler).Wja3o2vx62()) {
                return;
            }
        }
    }

    public final void BsUTWEAMAI(int i, OooOO0O oooOO0O) {
        this.queuedEvents.add(new C0588OooO0o0((Object) new CopyOnWriteArraySet(this.listeners), i, (Object) oooOO0O, 10));
    }

    public final void DxDJysLV5r() {
        if (!this.queuedEvents.isEmpty()) {
            if (!((Oooo0) this.handler).Wja3o2vx62()) {
                Oooo0 oooo0 = (Oooo0) this.handler;
                oooo0.OooO0OO(oooo0.eyd3OXAZgV(0));
            }
            boolean z = !this.flushingEvents.isEmpty();
            this.flushingEvents.addAll(this.queuedEvents);
            this.queuedEvents.clear();
            if (!z) {
                while (!this.flushingEvents.isEmpty()) {
                    this.flushingEvents.peekFirst().run();
                    this.flushingEvents.removeFirst();
                }
            }
        }
    }

    public final void R7N8DF4OVS() {
        Iterator<OooOOO0> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().eyd3OXAZgV(this.iterationFinishedEvent);
        }
        this.listeners.clear();
        this.released = true;
    }

    public final void SJowARcXwM(int i, OooOO0O oooOO0O) {
        BsUTWEAMAI(i, oooOO0O);
        DxDJysLV5r();
    }

    public final void Wja3o2vx62(Object obj) {
        if (!this.released) {
            obj.getClass();
            this.listeners.add(new OooOOO0(obj));
        }
    }

    public final void cWbN6pumKk(Object obj) {
        Iterator<OooOOO0> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            OooOOO0 next = it2.next();
            if (next.HISPj7KHQ7.equals(obj)) {
                next.eyd3OXAZgV(this.iterationFinishedEvent);
                this.listeners.remove(next);
            }
        }
    }

    public final OooOOO eyd3OXAZgV(Looper looper, BsUTWEAMAI bsUTWEAMAI) {
        return new OooOOO(this.listeners, looper, this.clock, bsUTWEAMAI);
    }

    public OooOOO(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, C4652eyd3OXAZgV eyd3oxazgv, C4631OooOO0o oooOO0o) {
        this.clock = eyd3oxazgv;
        this.listeners = copyOnWriteArraySet;
        this.iterationFinishedEvent = oooOO0o;
        this.flushingEvents = new ArrayDeque<>();
        this.queuedEvents = new ArrayDeque<>();
        this.handler = ((C4646Oooo00O) eyd3oxazgv).HISPj7KHQ7(looper, new OooO0OO(this, 1));
    }
}
