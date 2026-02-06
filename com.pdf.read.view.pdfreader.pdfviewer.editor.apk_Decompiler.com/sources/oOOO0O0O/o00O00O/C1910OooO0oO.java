package oOOO0O0O.o00O00O;

import android.os.Looper;
import com.facebook.login.BsUTWEAMAI;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00O.OooO0oO  reason: case insensitive filesystem */
public final class C1910OooO0oO {
    private static final int MSG_ITERATION_FINISHED = 1;
    private final Wja3o2vx62 clock;
    private final ArrayDeque<Runnable> flushingEvents;
    private final OooO0O0 handler;
    private final C1909OooO0o0 iterationFinishedEvent;
    private final CopyOnWriteArraySet<OooO0o> listeners;
    private final ArrayDeque<Runnable> queuedEvents;
    private boolean released;
    private final Object releasedLock;
    private boolean throwsWhenUsingWrongThread;

    public C1910OooO0oO(Looper looper, Wja3o2vx62 wja3o2vx62, C1909OooO0o0 oooO0o0) {
        this(new CopyOnWriteArraySet(), looper, wja3o2vx62, oooO0o0, true);
    }

    public static void HISPj7KHQ7(C1910OooO0oO oooO0oO) {
        Iterator<OooO0o> it2 = oooO0oO.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().Wja3o2vx62(oooO0oO.iterationFinishedEvent);
            if (((OooOo00) oooO0oO.handler).eyd3OXAZgV()) {
                return;
            }
        }
    }

    public final void BsUTWEAMAI(int i, C1908OooO0Oo oooO0Oo) {
        SJowARcXwM();
        this.queuedEvents.add(new C0588OooO0o0((Object) new CopyOnWriteArraySet(this.listeners), i, (Object) oooO0Oo, 3));
    }

    public final void DxDJysLV5r() {
        SJowARcXwM();
        if (!this.queuedEvents.isEmpty()) {
            if (!((OooOo00) this.handler).eyd3OXAZgV()) {
                OooOo00 oooOo00 = (OooOo00) this.handler;
                oooOo00.OooO0Oo(oooOo00.DxDJysLV5r(1));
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
        SJowARcXwM();
        synchronized (this.releasedLock) {
            this.released = true;
        }
        Iterator<OooO0o> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            it2.next().eyd3OXAZgV(this.iterationFinishedEvent);
        }
        this.listeners.clear();
    }

    public final void SJowARcXwM() {
        if (this.throwsWhenUsingWrongThread) {
            C8253OooO0Oo.OooOOO0(Thread.currentThread() == ((OooOo00) this.handler).Wja3o2vx62().getThread());
        }
    }

    public final void Wja3o2vx62(Object obj) {
        obj.getClass();
        synchronized (this.releasedLock) {
            try {
                if (!this.released) {
                    this.listeners.add(new OooO0o(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cWbN6pumKk(int i, C1908OooO0Oo oooO0Oo) {
        BsUTWEAMAI(i, oooO0Oo);
        DxDJysLV5r();
    }

    public final C1910OooO0oO eyd3OXAZgV(Looper looper, BsUTWEAMAI bsUTWEAMAI) {
        return new C1910OooO0oO(this.listeners, looper, this.clock, bsUTWEAMAI, this.throwsWhenUsingWrongThread);
    }

    public C1910OooO0oO(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Wja3o2vx62 wja3o2vx62, C1909OooO0o0 oooO0o0, boolean z) {
        this.clock = wja3o2vx62;
        this.listeners = copyOnWriteArraySet;
        this.iterationFinishedEvent = oooO0o0;
        this.releasedLock = new Object();
        this.flushingEvents = new ArrayDeque<>();
        this.queuedEvents = new ArrayDeque<>();
        this.handler = ((C1914OooOOo) wja3o2vx62).HISPj7KHQ7(looper, new OooO0OO(this, 0));
        this.throwsWhenUsingWrongThread = z;
    }
}
