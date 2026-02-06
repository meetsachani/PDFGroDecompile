package oOOO0O0O.oOo00oO0;

import android.os.Bundle;
import android.os.Process;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00oO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9905cWbN6pumKk extends C9893OooO00o {
    @NotNull
    public static final C9902R7N8DF4OVS Companion = new C9902R7N8DF4OVS((C8263OyIbF7L6XB) null);
    private static final String TAG = C9905cWbN6pumKk.class.getSimpleName();
    @NotNull
    private final C9906eyd3OXAZgV creator;
    @NotNull
    private final C9903SJowARcXwM jobRunner;
    @NotNull
    private final C9890BsUTWEAMAI jobinfo;
    @Nullable
    private final C9895OooO0OO threadPriorityHelper;

    public C9905cWbN6pumKk(@NotNull C9890BsUTWEAMAI bsUTWEAMAI, @NotNull C9906eyd3OXAZgV eyd3oxazgv, @NotNull C9903SJowARcXwM sJowARcXwM, @Nullable C9895OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "jobinfo");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "creator");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "jobRunner");
        this.jobinfo = bsUTWEAMAI;
        this.creator = eyd3oxazgv;
        this.jobRunner = sJowARcXwM;
        this.threadPriorityHelper = oooO0OO;
    }

    public static /* synthetic */ void getPriority$annotations() {
    }

    public int getPriority() {
        return this.jobinfo.getPriority();
    }

    public void run() {
        C9895OooO0OO oooO0OO = this.threadPriorityHelper;
        if (oooO0OO != null) {
            try {
                int makeAndroidThreadPriority = ((C9901OyIbF7L6XB) oooO0OO).makeAndroidThreadPriority(this.jobinfo);
                Process.setThreadPriority(makeAndroidThreadPriority);
                C7754OooO0oo oooO0oo = OooO.Companion;
                String str = TAG;
                C8255OooO0o0.OooOO0o(str, "TAG");
                oooO0oo.d(str, "Setting process thread prio = " + makeAndroidThreadPriority + " for " + this.jobinfo.getJobTag());
            } catch (Throwable unused) {
                C7754OooO0oo oooO0oo2 = OooO.Companion;
                String str2 = TAG;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                oooO0oo2.e(str2, "Error on setting process thread priority");
            }
        }
        try {
            String jobTag = this.jobinfo.getJobTag();
            Bundle extras = this.jobinfo.getExtras();
            C7754OooO0oo oooO0oo3 = OooO.Companion;
            String str3 = TAG;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo3.d(str3, "Start job " + jobTag + "Thread " + Thread.currentThread().getName());
            int onRunJob = ((C9896OooO0Oo) this.creator).create(jobTag).onRunJob(extras, this.jobRunner);
            C8255OooO0o0.OooOO0o(str3, "TAG");
            oooO0oo3.d(str3, "On job finished " + jobTag + " with result " + onRunJob);
            if (onRunJob == 2) {
                long makeNextRescedule = this.jobinfo.makeNextRescedule();
                if (makeNextRescedule > 0) {
                    this.jobinfo.setDelay(makeNextRescedule);
                    ((C9900OooO0oo) this.jobRunner).execute(this.jobinfo);
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    oooO0oo3.d(str3, "Rescheduling " + jobTag + " in " + makeNextRescedule);
                }
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo4 = OooO.Companion;
            String str4 = TAG;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            oooO0oo4.e(str4, "Cannot create job" + e.getLocalizedMessage());
        }
    }
}
