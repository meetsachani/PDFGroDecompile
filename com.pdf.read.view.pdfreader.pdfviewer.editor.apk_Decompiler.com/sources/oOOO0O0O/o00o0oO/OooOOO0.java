package oOOO0O0O.o00o0Oo;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV;
import oOOO0O0O.o00OoOO0.OooOo00;
import oOOO0O0O.o00o0Oo0.C2829OooO0oO;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0OoO.C2850Wja3o2vx62;
import oOOO0O0O.o00o0o.C2868OooO0Oo;
import oOOO0O0O.o00o0o00.C2879eyd3OXAZgV;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oOO.C2918OooO;
import oOOO0O0O.o00o0oOO.C2924OooO0o0;
import oOOO0O0O.o00o0oOO.C2925OooO0oO;
import oOOO0O0O.o00o0oOO.C2926OooO0oo;
import oOOO0O0O.o00o0oOO.C2938Wja3o2vx62;
import oOOO0O0O.o00o0oOO.C2939cWbN6pumKk;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.o00o0ooo.C2952HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 extends C8255OooO0o0 {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WorkManagerImpl");
    private static OooOOO0 sDefaultInstance = null;
    private static OooOOO0 sDelegatedInstance = null;
    private static final Object sLock = new Object();
    private C2846Wja3o2vx62 mConfiguration;
    private Context mContext;
    private boolean mForceStopRunnableCompleted;
    private C2924OooO0o0 mPreferenceUtils;
    private OooO00o mProcessor;
    private volatile C2952HISPj7KHQ7 mRemoteWorkManager;
    private BroadcastReceiver.PendingResult mRescheduleReceiverResult;
    private List<OooO0OO> mSchedulers;
    private final C2868OooO0Oo mTrackers;
    private WorkDatabase mWorkDatabase;
    private C2950HISPj7KHQ7 mWorkTaskExecutor;

    public OooOOO0(Context context, C2846Wja3o2vx62 wja3o2vx62, C2951Wja3o2vx62 wja3o2vx622) {
        OooOo00 oooOo00;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        C2925OooO0oO eyd3OXAZgV = wja3o2vx622.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(applicationContext, "context");
        C8255OooO0o0.OooOOO0(eyd3OXAZgV, "queryExecutor");
        Class<WorkDatabase> cls = WorkDatabase.class;
        if (z) {
            oooOo00 = new OooOo00(applicationContext, cls, (String) null);
            oooOo00.eyd3OXAZgV();
        } else {
            oooOo00 = C2495eyd3OXAZgV.HISPj7KHQ7(applicationContext, cls, "androidx.work.workdb");
            oooOo00.R7N8DF4OVS(new C2811OooO0oo(applicationContext));
        }
        oooOo00.cWbN6pumKk(eyd3OXAZgV);
        oooOo00.HISPj7KHQ7();
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.cWbN6pumKk);
        oooOo00.Wja3o2vx62(new OooO0O0(applicationContext, 2, 3));
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.SJowARcXwM);
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.OyIbF7L6XB);
        oooOo00.Wja3o2vx62(new OooO0O0(applicationContext, 5, 6));
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.OooO00o);
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.OooO0O0);
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.OooO0OO);
        oooOo00.Wja3o2vx62(new OooOOO(applicationContext));
        oooOo00.Wja3o2vx62(new OooO0O0(applicationContext, 10, 11));
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.DxDJysLV5r);
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.BsUTWEAMAI);
        oooOo00.Wja3o2vx62(C2805BsUTWEAMAI.R7N8DF4OVS);
        oooOo00.BsUTWEAMAI();
        WorkDatabase workDatabase = (WorkDatabase) oooOo00.DxDJysLV5r();
        Context applicationContext2 = context.getApplicationContext();
        C2830OooO0oo.SJowARcXwM(new C2829OooO0oO(wja3o2vx62.R7N8DF4OVS));
        C2868OooO0Oo oooO0Oo = new C2868OooO0Oo(applicationContext2, wja3o2vx622);
        this.mTrackers = oooO0Oo;
        List<OooO0OO> asList = Arrays.asList(new OooO0OO[]{C2808OooO0Oo.HISPj7KHQ7(applicationContext2, this), new C2850Wja3o2vx62(applicationContext2, wja3o2vx62, oooO0Oo, this)});
        OooO00o oooO00o = new OooO00o(context, wja3o2vx62, wja3o2vx622, workDatabase, asList);
        Context applicationContext3 = context.getApplicationContext();
        this.mContext = applicationContext3;
        this.mConfiguration = wja3o2vx62;
        this.mWorkTaskExecutor = wja3o2vx622;
        this.mWorkDatabase = workDatabase;
        this.mSchedulers = asList;
        this.mProcessor = oooO00o;
        this.mPreferenceUtils = new C2924OooO0o0(workDatabase);
        this.mForceStopRunnableCompleted = false;
        if (!C2812OooOO0o.HISPj7KHQ7(applicationContext3)) {
            this.mWorkTaskExecutor.HISPj7KHQ7(new C2939cWbN6pumKk(applicationContext3, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static oOOO0O0O.o00o0Oo.OooOOO0 Ooooooo(android.content.Context r2) {
        /*
            java.lang.Object r0 = sLock
            monitor-enter(r0)
            monitor-enter(r0)     // Catch:{ all -> 0x0013 }
            oOOO0O0O.o00o0Oo.OooOOO0 r1 = sDelegatedInstance     // Catch:{ all -> 0x000a }
            if (r1 == 0) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            goto L_0x000f
        L_0x000a:
            r2 = move-exception
            goto L_0x0020
        L_0x000c:
            oOOO0O0O.o00o0Oo.OooOOO0 r1 = sDefaultInstance     // Catch:{ all -> 0x000a }
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
        L_0x000f:
            if (r1 == 0) goto L_0x0015
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return r1
        L_0x0013:
            r2 = move-exception
            goto L_0x0022
        L_0x0015:
            r2.getApplicationContext()     // Catch:{ all -> 0x0013 }
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."
            r2.<init>(r1)     // Catch:{ all -> 0x0013 }
            throw r2     // Catch:{ all -> 0x0013 }
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r2     // Catch:{ all -> 0x0013 }
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0Oo.OooOOO0.Ooooooo(android.content.Context):oOOO0O0O.o00o0Oo.OooOOO0");
    }

    public static void o00ooo(Context context, C2846Wja3o2vx62 wja3o2vx62) {
        synchronized (sLock) {
            try {
                OooOOO0 oooOOO0 = sDelegatedInstance;
                if (oooOOO0 != null) {
                    if (sDefaultInstance != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                }
                if (oooOOO0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (sDefaultInstance == null) {
                        sDefaultInstance = new OooOOO0(applicationContext, wja3o2vx62, new C2951Wja3o2vx62(wja3o2vx62.Wja3o2vx62));
                    }
                    sDelegatedInstance = sDefaultInstance;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C2814R7N8DF4OVS OooooOo() {
        C2938Wja3o2vx62 wja3o2vx62 = new C2938Wja3o2vx62(this);
        this.mWorkTaskExecutor.HISPj7KHQ7(wja3o2vx62);
        return wja3o2vx62.Wja3o2vx62();
    }

    public final Context Oooooo() {
        return this.mContext;
    }

    public final void Oooooo0(UUID uuid) {
        this.mWorkTaskExecutor.HISPj7KHQ7(new C2938Wja3o2vx62(this, uuid));
    }

    public final C2846Wja3o2vx62 OoooooO() {
        return this.mConfiguration;
    }

    public final List o00O0O() {
        return this.mSchedulers;
    }

    public final C2868OooO0Oo o00Oo0() {
        return this.mTrackers;
    }

    public final WorkDatabase o00Ooo() {
        return this.mWorkDatabase;
    }

    public final C2950HISPj7KHQ7 o00o0O() {
        return this.mWorkTaskExecutor;
    }

    public final void o00oO0O(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (sLock) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.mRescheduleReceiverResult;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.mRescheduleReceiverResult = pendingResult;
                if (this.mForceStopRunnableCompleted) {
                    pendingResult.finish();
                    this.mRescheduleReceiverResult = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o00oO0o() {
        ArrayList Wja3o2vx62;
        Context context = this.mContext;
        int i = C2879eyd3OXAZgV.o0000OO0;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (Wja3o2vx62 = C2879eyd3OXAZgV.Wja3o2vx62(context, jobScheduler)) == null || Wja3o2vx62.isEmpty())) {
            Iterator it2 = Wja3o2vx62.iterator();
            while (it2.hasNext()) {
                C2879eyd3OXAZgV.HISPj7KHQ7(jobScheduler, ((JobInfo) it2.next()).getId());
            }
        }
        ((C2901OooO0oo) this.mWorkDatabase.OooOoo0()).OooO();
        C2808OooO0Oo.Wja3o2vx62(this.mConfiguration, this.mWorkDatabase, this.mSchedulers);
    }

    public final C2924OooO0o0 o0OoOo0() {
        return this.mPreferenceUtils;
    }

    public final void o0ooOO0(C2809OooO0o0 oooO0o0, C2841OooOo0 oooOo0) {
        this.mWorkTaskExecutor.HISPj7KHQ7(new C2926OooO0oo(this, oooO0o0, oooOo0));
    }

    public final void o0ooOOo(C2904OyIbF7L6XB oyIbF7L6XB) {
        this.mWorkTaskExecutor.HISPj7KHQ7(new C2918OooO(this, new C2809OooO0o0(oyIbF7L6XB), true));
    }

    public final void o0ooOoO(C2809OooO0o0 oooO0o0) {
        this.mWorkTaskExecutor.HISPj7KHQ7(new C2918OooO(this, oooO0o0, false));
    }

    public final void oo000o() {
        synchronized (sLock) {
            try {
                this.mForceStopRunnableCompleted = true;
                BroadcastReceiver.PendingResult pendingResult = this.mRescheduleReceiverResult;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.mRescheduleReceiverResult = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final OooO00o ooOO() {
        return this.mProcessor;
    }
}
