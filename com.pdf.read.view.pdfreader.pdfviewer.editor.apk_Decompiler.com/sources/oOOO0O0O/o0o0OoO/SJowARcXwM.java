package oOOO0O0O.o0O0ooO;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public final class SJowARcXwM extends FutureTask {
    public final /* synthetic */ C3454OooO0Oo o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(C3454OooO0Oo oooO0Oo, cWbN6pumKk cwbn6pumkk) {
        super(cwbn6pumkk);
        this.o0000OO0 = oooO0Oo;
    }

    public final void done() {
        C3454OooO0Oo oooO0Oo = this.o0000OO0;
        try {
            Object obj = get();
            if (!oooO0Oo.o0000OO.get()) {
                oooO0Oo.R7N8DF4OVS(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (ExecutionException e2) {
            throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
        } catch (CancellationException unused) {
            if (!oooO0Oo.o0000OO.get()) {
                oooO0Oo.R7N8DF4OVS((Object) null);
            }
        } catch (Throwable th) {
            throw new RuntimeException("An error occurred while executing doInBackground()", th);
        }
    }
}
