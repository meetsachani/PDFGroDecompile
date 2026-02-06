package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import com.facebook.appevents.DxDJysLV5r;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.OyIbF7L6XB;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00o0Oo0.C2827OooO0o;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class CoroutineWorker extends C2827OooO0o {
    private final eyd3OXAZgV coroutineContext;
    private final Wja3o2vx62 future;
    private final C8355OooOO0O job = SJowARcXwM.eyd3OXAZgV();

    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object, oOOO0O0O.o00o0oOo.cWbN6pumKk] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C8255OooO0o0.OooOOO0(context, "appContext");
        C8255OooO0o0.OooOOO0(workerParameters, "params");
        ? obj = new Object();
        this.future = obj;
        obj.addListener(new DxDJysLV5r(this, 25), ((C2951Wja3o2vx62) getTaskExecutor()).eyd3OXAZgV());
        this.coroutineContext = C8374OooOooO.HISPj7KHQ7();
    }

    public static void Wja3o2vx62(CoroutineWorker coroutineWorker) {
        C8255OooO0o0.OooOOO0(coroutineWorker, "this$0");
        if (coroutineWorker.future.o0000OO0 instanceof C2943HISPj7KHQ7) {
            ((OyIbF7L6XB) coroutineWorker.job).Wja3o2vx62((CancellationException) null);
        }
    }

    public final Wja3o2vx62 DxDJysLV5r() {
        return this.future;
    }

    public abstract Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv);

    public final C5537OooOoOO getForegroundInfoAsync() {
        C8397Ooooo00 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(this.coroutineContext.plus(eyd3OXAZgV));
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(eyd3OXAZgV);
        HISPj7KHQ7.SJowARcXwM(HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new CoroutineWorker$getForegroundInfoAsync$1(hISPj7KHQ7, this, (C9872eyd3OXAZgV<? super CoroutineWorker$getForegroundInfoAsync$1>) null), 3);
        return hISPj7KHQ7;
    }

    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final C5537OooOoOO startWork() {
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(this.coroutineContext.plus(this.job)), (C9869SJowARcXwM) null, (CoroutineStart) null, new CoroutineWorker$startWork$1(this, (C9872eyd3OXAZgV<? super CoroutineWorker$startWork$1>) null), 3);
        return this.future;
    }
}
