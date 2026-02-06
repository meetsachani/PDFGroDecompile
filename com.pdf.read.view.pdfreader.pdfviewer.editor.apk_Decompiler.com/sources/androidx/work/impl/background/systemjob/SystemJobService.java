package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00o0Oo.C2806DxDJysLV5r;
import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo.OooO0o;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;

public class SystemJobService extends JobService implements C2806DxDJysLV5r {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("SystemJobService");
    private final Map<C2904OyIbF7L6XB, JobParameters> mJobParameters = new HashMap();
    private final OooO0o mStartStopTokens = new OooO0o();
    private OooOOO0 mWorkManagerImpl;

    public static C2904OyIbF7L6XB HISPj7KHQ7(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C2904OyIbF7L6XB(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        JobParameters remove;
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, oyIbF7L6XB.Wja3o2vx62() + " executed on JobScheduler");
        synchronized (this.mJobParameters) {
            remove = this.mJobParameters.remove(oyIbF7L6XB);
        }
        this.mStartStopTokens.eyd3OXAZgV(oyIbF7L6XB);
        if (remove != null) {
            jobFinished(remove, z);
        }
    }

    public final void onCreate() {
        super.onCreate();
        try {
            OooOOO0 Ooooooo = OooOOO0.Ooooooo(getApplicationContext());
            this.mWorkManagerImpl = Ooooooo;
            Ooooooo.ooOO().eyd3OXAZgV(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                C2830OooO0oo.BsUTWEAMAI().OooO0O0(TAG, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        OooOOO0 oooOOO0 = this.mWorkManagerImpl;
        if (oooOOO0 != null) {
            oooOOO0.ooOO().OyIbF7L6XB(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006a, code lost:
        r0 = new oOOO0O0O.o00o0Oo0.C2841OooOo0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0073, code lost:
        if (oOOO0O0O.o00o0o00.C2876DxDJysLV5r.Wja3o2vx62(r8) == null) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0075, code lost:
        r0.Wja3o2vx62 = java.util.Arrays.asList(oOOO0O0O.o00o0o00.C2876DxDJysLV5r.Wja3o2vx62(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0083, code lost:
        if (oOOO0O0O.o00o0o00.C2876DxDJysLV5r.HISPj7KHQ7(r8) == null) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0085, code lost:
        r0.HISPj7KHQ7 = java.util.Arrays.asList(oOOO0O0O.o00o0o00.C2876DxDJysLV5r.HISPj7KHQ7(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008f, code lost:
        r0.eyd3OXAZgV = oOOO0O0O.o00o0o00.C2875BsUTWEAMAI.HISPj7KHQ7(r8);
        r7.mWorkManagerImpl.o0ooOO0(r7.mStartStopTokens.DxDJysLV5r(r2), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a0, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onStartJob(android.app.job.JobParameters r8) {
        /*
            r7 = this;
            java.lang.String r0 = "onStartJob for "
            java.lang.String r1 = "Job is already being executed by SystemJobService: "
            oOOO0O0O.o00o0Oo.OooOOO0 r2 = r7.mWorkManagerImpl
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x0019
            oOOO0O0O.o00o0Oo0.OooO0oo r0 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r1 = TAG
            java.lang.String r2 = "WorkManager is not initialized; requesting retry."
            r0.HISPj7KHQ7(r1, r2)
            r7.jobFinished(r8, r3)
            return r4
        L_0x0019:
            oOOO0O0O.o00o0oO.OyIbF7L6XB r2 = HISPj7KHQ7(r8)
            if (r2 != 0) goto L_0x002b
            oOOO0O0O.o00o0Oo0.OooO0oo r8 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r0 = TAG
            java.lang.String r1 = "WorkSpec id not found!"
            r8.eyd3OXAZgV(r0, r1)
            return r4
        L_0x002b:
            java.util.Map<oOOO0O0O.o00o0oO.OyIbF7L6XB, android.app.job.JobParameters> r5 = r7.mJobParameters
            monitor-enter(r5)
            java.util.Map<oOOO0O0O.o00o0oO.OyIbF7L6XB, android.app.job.JobParameters> r6 = r7.mJobParameters     // Catch:{ all -> 0x004d }
            boolean r6 = r6.containsKey(r2)     // Catch:{ all -> 0x004d }
            if (r6 == 0) goto L_0x004f
            oOOO0O0O.o00o0Oo0.OooO0oo r8 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x004d }
            java.lang.String r0 = TAG     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r3.<init>(r1)     // Catch:{ all -> 0x004d }
            r3.append(r2)     // Catch:{ all -> 0x004d }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x004d }
            r8.HISPj7KHQ7(r0, r1)     // Catch:{ all -> 0x004d }
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            return r4
        L_0x004d:
            r8 = move-exception
            goto L_0x00a1
        L_0x004f:
            oOOO0O0O.o00o0Oo0.OooO0oo r1 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x004d }
            java.lang.String r4 = TAG     // Catch:{ all -> 0x004d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x004d }
            r6.<init>(r0)     // Catch:{ all -> 0x004d }
            r6.append(r2)     // Catch:{ all -> 0x004d }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x004d }
            r1.HISPj7KHQ7(r4, r0)     // Catch:{ all -> 0x004d }
            java.util.Map<oOOO0O0O.o00o0oO.OyIbF7L6XB, android.app.job.JobParameters> r0 = r7.mJobParameters     // Catch:{ all -> 0x004d }
            r0.put(r2, r8)     // Catch:{ all -> 0x004d }
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            oOOO0O0O.o00o0Oo0.OooOo0 r0 = new oOOO0O0O.o00o0Oo0.OooOo0
            r0.<init>()
            android.net.Uri[] r1 = oOOO0O0O.o00o0o00.C2876DxDJysLV5r.Wja3o2vx62(r8)
            if (r1 == 0) goto L_0x007f
            android.net.Uri[] r1 = oOOO0O0O.o00o0o00.C2876DxDJysLV5r.Wja3o2vx62(r8)
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.Wja3o2vx62 = r1
        L_0x007f:
            java.lang.String[] r1 = oOOO0O0O.o00o0o00.C2876DxDJysLV5r.HISPj7KHQ7(r8)
            if (r1 == 0) goto L_0x008f
            java.lang.String[] r1 = oOOO0O0O.o00o0o00.C2876DxDJysLV5r.HISPj7KHQ7(r8)
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.HISPj7KHQ7 = r1
        L_0x008f:
            android.net.Network r8 = oOOO0O0O.o00o0o00.C2875BsUTWEAMAI.HISPj7KHQ7(r8)
            r0.eyd3OXAZgV = r8
            oOOO0O0O.o00o0Oo.OooOOO0 r8 = r7.mWorkManagerImpl
            oOOO0O0O.o00o0Oo.OooO0o r1 = r7.mStartStopTokens
            oOOO0O0O.o00o0Oo.OooO0o0 r1 = r1.DxDJysLV5r(r2)
            r8.o0ooOO0(r1, r0)
            return r3
        L_0x00a1:
            monitor-exit(r5)     // Catch:{ all -> 0x004d }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemjob.SystemJobService.onStartJob(android.app.job.JobParameters):boolean");
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        if (this.mWorkManagerImpl == null) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C2904OyIbF7L6XB HISPj7KHQ7 = HISPj7KHQ7(jobParameters);
        if (HISPj7KHQ7 == null) {
            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(TAG, "WorkSpec id not found!");
            return false;
        }
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "onStopJob for " + HISPj7KHQ7);
        synchronized (this.mJobParameters) {
            this.mJobParameters.remove(HISPj7KHQ7);
        }
        C2809OooO0o0 eyd3OXAZgV = this.mStartStopTokens.eyd3OXAZgV(HISPj7KHQ7);
        if (eyd3OXAZgV != null) {
            this.mWorkManagerImpl.o0ooOoO(eyd3OXAZgV);
        }
        return !this.mWorkManagerImpl.ooOO().R7N8DF4OVS(HISPj7KHQ7.Wja3o2vx62());
    }
}
