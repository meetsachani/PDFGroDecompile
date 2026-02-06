package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.C1229OooOo0;
import oOOO0O0O.o0000Oo0.C1230OooOo0O;
import oOOO0O0O.o0000Oo0.C1231OooOo0o;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class cWbN6pumKk extends eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final C8218SJowARcXwM Main$delegate = HISPj7KHQ7.Wja3o2vx62(AndroidUiDispatcher$Companion$Main$2.INSTANCE);
    /* access modifiers changed from: private */
    public static final ThreadLocal<C9869SJowARcXwM> currentThread = new C1229OooOo0(0);
    public static final /* synthetic */ int o0000OO0 = 0;
    private final Choreographer choreographer;
    private final C1230OooOo0O dispatchCallback = new C1230OooOo0O(this);
    private final Oooo0 frameClock;
    /* access modifiers changed from: private */
    public final Handler handler;
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    /* access modifiers changed from: private */
    public boolean scheduledFrameDispatch;
    private boolean scheduledTrampolineDispatch;
    private List<Choreographer.FrameCallback> spareToRunOnFrame = new ArrayList();
    /* access modifiers changed from: private */
    public List<Choreographer.FrameCallback> toRunOnFrame = new ArrayList();
    private final OooO0o toRunTrampolined = new OooO0o();

    public cWbN6pumKk(Choreographer choreographer2, Handler handler2) {
        this.choreographer = choreographer2;
        this.handler = handler2;
        this.frameClock = new SJowARcXwM(choreographer2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        r4 = r2.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        if (r1 >= r4) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        r2.get(r1).doFrame(r5);
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        r2.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o00ooo(androidx.compose.ui.platform.cWbN6pumKk r4, long r5) {
        /*
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            boolean r1 = r4.scheduledFrameDispatch     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)
            goto L_0x002a
        L_0x0009:
            r1 = 0
            r4.scheduledFrameDispatch = r1     // Catch:{ all -> 0x002b }
            java.util.List<android.view.Choreographer$FrameCallback> r2 = r4.toRunOnFrame     // Catch:{ all -> 0x002b }
            java.util.List<android.view.Choreographer$FrameCallback> r3 = r4.spareToRunOnFrame     // Catch:{ all -> 0x002b }
            r4.toRunOnFrame = r3     // Catch:{ all -> 0x002b }
            r4.spareToRunOnFrame = r2     // Catch:{ all -> 0x002b }
            monitor-exit(r0)
            int r4 = r2.size()
        L_0x0019:
            if (r1 >= r4) goto L_0x0027
            java.lang.Object r0 = r2.get(r1)
            android.view.Choreographer$FrameCallback r0 = (android.view.Choreographer.FrameCallback) r0
            r0.doFrame(r5)
            int r1 = r1 + 1
            goto L_0x0019
        L_0x0027:
            r2.clear()
        L_0x002a:
            return
        L_0x002b:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.cWbN6pumKk.o00ooo(androidx.compose.ui.platform.cWbN6pumKk, long):void");
    }

    public static final void o0OOO0o(cWbN6pumKk cwbn6pumkk) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (cwbn6pumkk.lock) {
                OooO0o oooO0o = cwbn6pumkk.toRunTrampolined;
                runnable = (Runnable) (oooO0o.isEmpty() ? null : oooO0o.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (cwbn6pumkk.lock) {
                    OooO0o oooO0o2 = cwbn6pumkk.toRunTrampolined;
                    runnable = (Runnable) (oooO0o2.isEmpty() ? null : oooO0o2.removeFirst());
                }
            }
            synchronized (cwbn6pumkk.lock) {
                if (cwbn6pumkk.toRunTrampolined.isEmpty()) {
                    z = false;
                    cwbn6pumkk.scheduledTrampolineDispatch = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(runnable, "block");
        synchronized (this.lock) {
            try {
                this.toRunTrampolined.addLast(runnable);
                if (!this.scheduledTrampolineDispatch) {
                    this.scheduledTrampolineDispatch = true;
                    this.handler.post(this.dispatchCallback);
                    if (!this.scheduledFrameDispatch) {
                        this.scheduledFrameDispatch = true;
                        this.choreographer.postFrameCallback(this.dispatchCallback);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Choreographer o000000() {
        return this.choreographer;
    }

    public final void o0000O0(C1231OooOo0o oooOo0o) {
        synchronized (this.lock) {
            try {
                this.toRunOnFrame.add(oooOo0o);
                if (!this.scheduledFrameDispatch) {
                    this.scheduledFrameDispatch = true;
                    this.choreographer.postFrameCallback(this.dispatchCallback);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o0000O0O(Choreographer.FrameCallback frameCallback) {
        C8255OooO0o0.OooOOO0(frameCallback, "callback");
        synchronized (this.lock) {
            this.toRunOnFrame.remove(frameCallback);
        }
    }

    public final Oooo0 o0000oO() {
        return this.frameClock;
    }
}
