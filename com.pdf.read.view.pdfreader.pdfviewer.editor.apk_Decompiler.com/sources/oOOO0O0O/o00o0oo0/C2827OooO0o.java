package oOOO0O0O.o00o0Oo0;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o00o0oOO.C2930OooOOO;
import oOOO0O0O.o00o0oOO.C2931OooOOO0;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

/* renamed from: oOOO0O0O.o00o0Oo0.OooO0o  reason: case insensitive filesystem */
public abstract class C2827OooO0o {
    private Context mAppContext;
    private volatile boolean mStopped;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public C2827OooO0o(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.mAppContext = context;
            this.mWorkerParams = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.work.impl.utils.futures.Wja3o2vx62, oOOO0O0O.o0Ooooo0.OooOoOO, java.lang.Object] */
    public C5537OooOoOO getForegroundInfoAsync() {
        ? obj = new Object();
        obj.OooO0O0(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return obj;
    }

    public final UUID getId() {
        return this.mWorkerParams.eyd3OXAZgV();
    }

    public final C2847cWbN6pumKk getInputData() {
        return this.mWorkerParams.DxDJysLV5r();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.BsUTWEAMAI();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.cWbN6pumKk();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.SJowARcXwM();
    }

    public C2950HISPj7KHQ7 getTaskExecutor() {
        return this.mWorkerParams.OyIbF7L6XB();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.OooO00o();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.OooO0O0();
    }

    public C2842OooOo00 getWorkerFactory() {
        return this.mWorkerParams.OooO0OO();
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final C5537OooOoOO setForegroundAsync(C2845SJowARcXwM sJowARcXwM) {
        return ((C2931OooOOO0) this.mWorkerParams.Wja3o2vx62()).HISPj7KHQ7(getApplicationContext(), getId(), sJowARcXwM);
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [oOOO0O0O.o0Ooooo0.OooOoOO, java.lang.Object] */
    public C5537OooOoOO setProgressAsync(C2847cWbN6pumKk cwbn6pumkk) {
        C2836OooOOOO R7N8DF4OVS = this.mWorkerParams.R7N8DF4OVS();
        getApplicationContext();
        UUID id = getId();
        C2930OooOOO oooOOO = (C2930OooOOO) R7N8DF4OVS;
        oooOOO.getClass();
        ? obj = new Object();
        oooOOO.Wja3o2vx62.HISPj7KHQ7(new BsUTWEAMAI(oooOOO, id, cwbn6pumkk, obj, 2));
        return obj;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract C5537OooOoOO startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
