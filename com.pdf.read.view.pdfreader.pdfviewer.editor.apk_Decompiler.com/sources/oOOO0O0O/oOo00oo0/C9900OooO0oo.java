package oOOO0O0O.oOo00oO0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00oO0.OooO0oo  reason: case insensitive filesystem */
public final class C9900OooO0oo implements C9903SJowARcXwM {
    @NotNull
    public static final C9898OooO0o0 Companion = new C9898OooO0o0((C8263OyIbF7L6XB) null);
    private static final String TAG = C9900OooO0oo.class.getSimpleName();
    @NotNull
    private static final Handler handler = new Handler(Looper.getMainLooper());
    @NotNull
    private final C9906eyd3OXAZgV creator;
    @NotNull
    private final Executor executor;
    private long nextCheck = Long.MAX_VALUE;
    @NotNull
    private final List<C9897OooO0o> pendingJobs = new CopyOnWriteArrayList();
    @NotNull
    private final Runnable pendingRunnable = new C9899OooO0oO(new WeakReference(this));
    @Nullable
    private final C9895OooO0OO threadPriorityHelper;

    public C9900OooO0oo(@NotNull C9906eyd3OXAZgV eyd3oxazgv, @NotNull Executor executor2, @Nullable C9895OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "creator");
        C8255OooO0o0.OooOOO0(executor2, "executor");
        this.creator = eyd3oxazgv;
        this.executor = executor2;
        this.threadPriorityHelper = oooO0OO;
    }

    /* access modifiers changed from: private */
    public final synchronized void executePendingJobs() {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = Long.MAX_VALUE;
            for (C9897OooO0o next : this.pendingJobs) {
                if (uptimeMillis >= next.getUptimeMillis()) {
                    this.pendingJobs.remove(next);
                    C9890BsUTWEAMAI info = next.getInfo();
                    if (info != null) {
                        this.executor.execute(new C9905cWbN6pumKk(info, this.creator, this, this.threadPriorityHelper));
                    }
                } else {
                    j = Math.min(j, next.getUptimeMillis());
                }
            }
            if (!(j == Long.MAX_VALUE || j == this.nextCheck)) {
                Handler handler2 = handler;
                handler2.removeCallbacks(this.pendingRunnable);
                handler2.postAtTime(this.pendingRunnable, TAG, j);
            }
            this.nextCheck = j;
        } finally {
        }
    }

    public synchronized void cancelPendingJob(@NotNull String str) {
        try {
            C8255OooO0o0.OooOOO0(str, "tag");
            ArrayList arrayList = new ArrayList();
            for (C9897OooO0o next : this.pendingJobs) {
                C9890BsUTWEAMAI info = next.getInfo();
                if (C8255OooO0o0.OooO0o(info != null ? info.getJobTag() : null, str)) {
                    arrayList.add(next);
                }
            }
            this.pendingJobs.removeAll(arrayList);
        } finally {
        }
    }

    public synchronized void execute(@NotNull C9890BsUTWEAMAI bsUTWEAMAI) {
        try {
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "jobInfo");
            C9890BsUTWEAMAI copy = bsUTWEAMAI.copy();
            if (copy != null) {
                String jobTag = copy.getJobTag();
                long delay = copy.getDelay();
                copy.setDelay(0);
                if (copy.getUpdateCurrent()) {
                    for (C9897OooO0o next : this.pendingJobs) {
                        C9890BsUTWEAMAI info = next.getInfo();
                        if (C8255OooO0o0.OooO0o(info != null ? info.getJobTag() : null, jobTag)) {
                            C7754OooO0oo oooO0oo = OooO.Companion;
                            String str = TAG;
                            C8255OooO0o0.OooOO0o(str, "TAG");
                            oooO0oo.d(str, "replacing pending job with new " + jobTag);
                            this.pendingJobs.remove(next);
                        }
                    }
                }
                this.pendingJobs.add(new C9897OooO0o(SystemClock.uptimeMillis() + delay, copy));
                executePendingJobs();
            }
        } finally {
        }
    }

    public final int getPendingJobSize$vungle_ads_release() {
        return this.pendingJobs.size();
    }
}
