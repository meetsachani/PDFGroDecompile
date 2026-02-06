package oOOO0O0O.o000oo0o;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import oOOO0O0O.o000OoOO.C1459OyIbF7L6XB;
import oOOO0O0O.oO0Ooo0.C7992OooO0O0;

/* renamed from: oOOO0O0O.o000oo0o.OooOO0o  reason: case insensitive filesystem */
public final class C1774OooOO0o implements Runnable {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1774OooOO0o(int i) {
        this.o0000OO0 = i;
    }

    private final void HISPj7KHQ7() {
    }

    private final void Wja3o2vx62() {
    }

    private final void eyd3OXAZgV() {
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                try {
                    int i = C1459OyIbF7L6XB.HISPj7KHQ7;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C1772OooO0oO.cWbN6pumKk()) {
                        C1772OooO0oO.eyd3OXAZgV().OyIbF7L6XB();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = C1459OyIbF7L6XB.HISPj7KHQ7;
                    Trace.endSection();
                    throw th;
                }
            case 1:
            case 2:
                return;
            case 3:
                Iterator it2 = new ArrayList(C7992OooO0O0.DxDJysLV5r.keySet()).iterator();
                while (it2.hasNext()) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it2.next();
                    if (scheduledThreadPoolExecutor.isShutdown()) {
                        C7992OooO0O0.DxDJysLV5r.remove(scheduledThreadPoolExecutor);
                    } else {
                        scheduledThreadPoolExecutor.purge();
                    }
                }
                return;
            default:
                return;
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 2:
                return "EmptyRunnable";
            case 4:
                return "EmptyRunnable";
            default:
                return super.toString();
        }
    }
}
