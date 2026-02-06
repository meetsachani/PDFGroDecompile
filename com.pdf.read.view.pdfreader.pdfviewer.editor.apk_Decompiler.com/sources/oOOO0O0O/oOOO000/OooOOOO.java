package oOOO0O0O.Oooo000;

import com.facebook.appevents.DxDJysLV5r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOOO {
    private final Executor executor;
    private final Object lock = new Object();
    private final List<Function0<Unit>> onReportCallbacks = new ArrayList();
    private final Function0<Unit> reportFullyDrawn;
    private boolean reportPosted;
    private final Runnable reportRunnable = new DxDJysLV5r(this, 15);
    private boolean reportedFullyDrawn;
    private int reporterCount;

    public OooOOOO(OooO0OO oooO0OO, Function0 function0) {
        C8255OooO0o0.OooOOO0(oooO0OO, "executor");
        this.executor = oooO0OO;
        this.reportFullyDrawn = function0;
    }

    public static void HISPj7KHQ7(OooOOOO oooOOOO) {
        synchronized (oooOOOO.lock) {
            try {
                oooOOOO.reportPosted = false;
                if (oooOOOO.reporterCount == 0 && !oooOOOO.reportedFullyDrawn) {
                    oooOOOO.reportFullyDrawn.invoke();
                    oooOOOO.DxDJysLV5r();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean BsUTWEAMAI() {
        boolean z;
        synchronized (this.lock) {
            z = this.reportedFullyDrawn;
        }
        return z;
    }

    public final void DxDJysLV5r() {
        synchronized (this.lock) {
            try {
                this.reportedFullyDrawn = true;
                for (Function0 invoke : this.onReportCallbacks) {
                    invoke.invoke();
                }
                this.onReportCallbacks.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void R7N8DF4OVS() {
        int i;
        synchronized (this.lock) {
            try {
                if (!this.reportedFullyDrawn && (i = this.reporterCount) > 0) {
                    int i2 = i - 1;
                    this.reporterCount = i2;
                    if (!this.reportPosted && i2 == 0) {
                        this.reportPosted = true;
                        this.executor.execute(this.reportRunnable);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Wja3o2vx62(Function0 function0) {
        boolean z;
        C8255OooO0o0.OooOOO0(function0, "callback");
        synchronized (this.lock) {
            if (this.reportedFullyDrawn) {
                z = true;
            } else {
                this.onReportCallbacks.add(function0);
                z = false;
            }
        }
        if (z) {
            function0.invoke();
        }
    }

    public final void eyd3OXAZgV() {
        synchronized (this.lock) {
            try {
                if (!this.reportedFullyDrawn) {
                    this.reporterCount++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
