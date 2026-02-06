package oOOO0O0O.o0O0ooO;

import android.os.Binder;
import android.os.Process;
import androidx.core.os.OperationCanceledException;

public final class cWbN6pumKk extends OooO0OO {
    public final /* synthetic */ C3454OooO0Oo o0000OO;

    public cWbN6pumKk(C3454OooO0Oo oooO0Oo) {
        this.o0000OO = oooO0Oo;
    }

    public final Object call() {
        HISPj7KHQ7 hISPj7KHQ7;
        C3454OooO0Oo oooO0Oo = this.o0000OO;
        oooO0Oo.o0000OO.set(true);
        Object obj = null;
        try {
            Process.setThreadPriority(10);
            hISPj7KHQ7 = (HISPj7KHQ7) oooO0Oo;
            Void[] voidArr = (Void[]) this.o0000OO0;
            obj = hISPj7KHQ7.o0000OOo.DxDJysLV5r();
        } catch (OperationCanceledException e) {
            if (!hISPj7KHQ7.o0000OO0.get()) {
                throw e;
            }
        } catch (Throwable th) {
            try {
                oooO0Oo.o0000OO0.set(true);
                throw th;
            } catch (Throwable th2) {
                oooO0Oo.R7N8DF4OVS((Object) null);
                throw th2;
            }
        }
        Binder.flushPendingCommands();
        oooO0Oo.R7N8DF4OVS(obj);
        return obj;
    }
}
