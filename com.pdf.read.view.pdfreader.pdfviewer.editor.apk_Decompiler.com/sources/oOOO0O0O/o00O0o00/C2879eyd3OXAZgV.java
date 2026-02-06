package oOOO0O0O.o00o0o00;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00o0Oo.OooO0OO;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oO.C2906SJowARcXwM;
import oOOO0O0O.o00o0oOO.C2935OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0o00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2879eyd3OXAZgV implements OooO0OO {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("SystemJobScheduler");
    public static final /* synthetic */ int o0000OO0 = 0;
    private final Context mContext;
    private final JobScheduler mJobScheduler;
    private final C2878Wja3o2vx62 mSystemJobInfoConverter;
    private final OooOOO0 mWorkManager;

    public C2879eyd3OXAZgV(Context context, OooOOO0 oooOOO0) {
        C2878Wja3o2vx62 wja3o2vx62 = new C2878Wja3o2vx62(context);
        this.mContext = context;
        this.mWorkManager = oooOOO0;
        this.mJobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        this.mSystemJobInfoConverter = wja3o2vx62;
    }

    public static void HISPj7KHQ7(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(TAG, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(i)}), th);
        }
    }

    public static C2904OyIbF7L6XB R7N8DF4OVS(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C2904OyIbF7L6XB(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static ArrayList Wja3o2vx62(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(TAG, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo next : list) {
            if (componentName.equals(next.getService())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static boolean cWbN6pumKk(Context context, OooOOO0 oooOOO0) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList Wja3o2vx62 = Wja3o2vx62(context, jobScheduler);
        ArrayList eyd3OXAZgV = ((C2906SJowARcXwM) oooOOO0.o00Ooo().OooOoO0()).eyd3OXAZgV();
        boolean z = false;
        HashSet hashSet = new HashSet(Wja3o2vx62 != null ? Wja3o2vx62.size() : 0);
        if (Wja3o2vx62 != null && !Wja3o2vx62.isEmpty()) {
            Iterator it2 = Wja3o2vx62.iterator();
            while (it2.hasNext()) {
                JobInfo jobInfo = (JobInfo) it2.next();
                C2904OyIbF7L6XB R7N8DF4OVS = R7N8DF4OVS(jobInfo);
                if (R7N8DF4OVS != null) {
                    hashSet.add(R7N8DF4OVS.Wja3o2vx62());
                } else {
                    HISPj7KHQ7(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it3 = eyd3OXAZgV.iterator();
        while (true) {
            if (it3.hasNext()) {
                if (!hashSet.contains((String) it3.next())) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Reconciling jobs");
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (z) {
            WorkDatabase o00Ooo = oooOOO0.o00Ooo();
            o00Ooo.R7N8DF4OVS();
            try {
                C2898OooO0o OooOoo0 = o00Ooo.OooOoo0();
                Iterator it4 = eyd3OXAZgV.iterator();
                while (it4.hasNext()) {
                    ((C2901OooO0oo) OooOoo0).OooO0oo(-1, (String) it4.next());
                }
                o00Ooo.OooOo0();
                o00Ooo.OooO00o();
            } catch (Throwable th) {
                o00Ooo.OooO00o();
                throw th;
            }
        }
        return z;
    }

    public final boolean BsUTWEAMAI() {
        return true;
    }

    public final void DxDJysLV5r(WorkSpec... workSpecArr) {
        int i;
        WorkDatabase o00Ooo = this.mWorkManager.o00Ooo();
        C2935OyIbF7L6XB oyIbF7L6XB = new C2935OyIbF7L6XB(o00Ooo);
        int length = workSpecArr.length;
        int i2 = 0;
        while (i2 < length) {
            WorkSpec workSpec = workSpecArr[i2];
            o00Ooo.R7N8DF4OVS();
            try {
                WorkSpec OooO0O0 = ((C2901OooO0oo) o00Ooo.OooOoo0()).OooO0O0(workSpec.HISPj7KHQ7);
                String str = workSpec.HISPj7KHQ7;
                if (OooO0O0 == null) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String str2 = TAG;
                    BsUTWEAMAI.OooO0O0(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    o00Ooo.OooOo0();
                } else if (OooO0O0.Wja3o2vx62 != WorkInfo$State.ENQUEUED) {
                    C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                    String str3 = TAG;
                    BsUTWEAMAI2.OooO0O0(str3, "Skipping scheduling " + str + " because it is no longer enqueued");
                    o00Ooo.OooOo0();
                } else {
                    C2904OyIbF7L6XB OooOo0O = C8258OooOO0.OooOo0O(workSpec);
                    SystemIdInfo Wja3o2vx62 = ((C2906SJowARcXwM) o00Ooo.OooOoO0()).Wja3o2vx62(OooOo0O);
                    if (Wja3o2vx62 != null) {
                        i = Wja3o2vx62.Wja3o2vx62;
                    } else {
                        this.mWorkManager.OoooooO().getClass();
                        i = oyIbF7L6XB.DxDJysLV5r(this.mWorkManager.OoooooO().cWbN6pumKk);
                    }
                    if (Wja3o2vx62 == null) {
                        ((C2906SJowARcXwM) this.mWorkManager.o00Ooo().OooOoO0()).DxDJysLV5r(new SystemIdInfo(OooOo0O.Wja3o2vx62(), OooOo0O.HISPj7KHQ7(), i));
                    }
                    SJowARcXwM(workSpec, i);
                    o00Ooo.OooOo0();
                }
                i2++;
            } finally {
                o00Ooo.OooO00o();
            }
        }
    }

    public final void SJowARcXwM(WorkSpec workSpec, int i) {
        JobInfo HISPj7KHQ7 = this.mSystemJobInfoConverter.HISPj7KHQ7(workSpec, i);
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str2 = workSpec.HISPj7KHQ7;
        sb.append(str2);
        sb.append("Job ID ");
        sb.append(i);
        BsUTWEAMAI.HISPj7KHQ7(str, sb.toString());
        int i2 = 0;
        try {
            if (this.mJobScheduler.schedule(HISPj7KHQ7) == 0) {
                C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                BsUTWEAMAI2.OooO0O0(str, "Unable to schedule work ID " + str2);
                if (workSpec.OooO0oo && workSpec.OooO == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.OooO0oo = false;
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(str, "Scheduling a non-expedited job (work ID " + str2 + ")");
                    SJowARcXwM(workSpec, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList Wja3o2vx62 = Wja3o2vx62(this.mContext, this.mJobScheduler);
            if (Wja3o2vx62 != null) {
                i2 = Wja3o2vx62.size();
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", new Object[]{Integer.valueOf(i2), Integer.valueOf(((C2901OooO0oo) this.mWorkManager.o00Ooo().OooOoo0()).cWbN6pumKk().size()), Integer.valueOf(this.mWorkManager.OoooooO().SJowARcXwM)});
            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(TAG, format);
            IllegalStateException illegalStateException = new IllegalStateException(format, e);
            this.mWorkManager.OoooooO().getClass();
            throw illegalStateException;
        } catch (Throwable th) {
            C2830OooO0oo BsUTWEAMAI3 = C2830OooO0oo.BsUTWEAMAI();
            String str3 = TAG;
            BsUTWEAMAI3.DxDJysLV5r(str3, "Unable to schedule " + workSpec, th);
        }
    }

    public final void eyd3OXAZgV(String str) {
        ArrayList arrayList;
        ArrayList Wja3o2vx62 = Wja3o2vx62(this.mContext, this.mJobScheduler);
        if (Wja3o2vx62 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it2 = Wja3o2vx62.iterator();
            while (it2.hasNext()) {
                JobInfo jobInfo = (JobInfo) it2.next();
                C2904OyIbF7L6XB R7N8DF4OVS = R7N8DF4OVS(jobInfo);
                if (R7N8DF4OVS != null && str.equals(R7N8DF4OVS.Wja3o2vx62())) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                HISPj7KHQ7(this.mJobScheduler, ((Integer) it3.next()).intValue());
            }
            ((C2906SJowARcXwM) this.mWorkManager.o00Ooo().OooOoO0()).R7N8DF4OVS(str);
        }
    }
}
