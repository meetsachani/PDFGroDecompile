package oOOO0O0O.o00o0Oo;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0Oo0.C2823OooO00o;
import oOOO0O0O.o00o0Oo0.C2824OooO0O0;
import oOOO0O0O.o00o0Oo0.C2825OooO0OO;
import oOOO0O0O.o00o0Oo0.C2826OooO0Oo;
import oOOO0O0O.o00o0Oo0.C2827OooO0o;
import oOOO0O0O.o00o0Oo0.C2828OooO0o0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o00o0oO.C2892HISPj7KHQ7;
import oOOO0O0O.o00o0oO.C2897OooO0Oo;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2909eyd3OXAZgV;
import oOOO0O0O.o00o0oO0.C2912HISPj7KHQ7;
import oOOO0O0O.o00o0oOO.C2922OooO0Oo;
import oOOO0O0O.o00o0oOO.C2929OooOO0o;
import oOOO0O0O.o00o0oOO.C2930OooOOO;
import oOOO0O0O.o00o0oOO.C2931OooOOO0;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0Oo.OooOOOo  reason: case insensitive filesystem */
public final class C2813OooOOOo implements Runnable {
    public static final String o0000o0 = C2830OooO0oo.OyIbF7L6XB("WorkerWrapper");
    private C2846Wja3o2vx62 mConfiguration;
    private C2892HISPj7KHQ7 mDependencyDao;
    private C2912HISPj7KHQ7 mForegroundProcessor;
    private volatile boolean mInterrupted;
    private C2841OooOo0 mRuntimeExtras;
    private List<OooO0OO> mSchedulers;
    private List<String> mTags;
    private WorkDatabase mWorkDatabase;
    private String mWorkDescription;
    private C2898OooO0o mWorkSpecDao;
    private final String mWorkSpecId;
    public final WorkSpec o0000OO;
    public final Context o0000OO0;
    public C2827OooO0o o0000OOO;
    public final C2950HISPj7KHQ7 o0000OOo;
    public final Wja3o2vx62 o0000Oo = new Object();
    public C2828OooO0o0 o0000Oo0 = new C2824OooO0O0();
    public final Wja3o2vx62 o0000OoO = new Object();

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public C2813OooOOOo(OooOOOO oooOOOO) {
        this.o0000OO0 = oooOOOO.HISPj7KHQ7;
        this.o0000OOo = oooOOOO.eyd3OXAZgV;
        this.mForegroundProcessor = oooOOOO.Wja3o2vx62;
        WorkSpec workSpec = oooOOOO.R7N8DF4OVS;
        this.o0000OO = workSpec;
        this.mWorkSpecId = workSpec.HISPj7KHQ7;
        this.mSchedulers = oooOOOO.cWbN6pumKk;
        this.mRuntimeExtras = oooOOOO.SJowARcXwM;
        this.o0000OOO = null;
        this.mConfiguration = oooOOOO.DxDJysLV5r;
        WorkDatabase workDatabase = oooOOOO.BsUTWEAMAI;
        this.mWorkDatabase = workDatabase;
        this.mWorkSpecDao = workDatabase.OooOoo0();
        this.mDependencyDao = this.mWorkDatabase.OooOo0o();
        this.mTags = oooOOOO.mTags;
    }

    public final void BsUTWEAMAI() {
        this.mWorkDatabase.R7N8DF4OVS();
        try {
            ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.ENQUEUED, this.mWorkSpecId);
            C2898OooO0o oooO0o = this.mWorkSpecDao;
            C2901OooO0oo oooO0oo = (C2901OooO0oo) oooO0o;
            oooO0oo.OooOO0O(System.currentTimeMillis(), this.mWorkSpecId);
            ((C2901OooO0oo) this.mWorkSpecDao).OooO0oo(-1, this.mWorkSpecId);
            this.mWorkDatabase.OooOo0();
        } finally {
            this.mWorkDatabase.OooO00o();
            cWbN6pumKk(true);
        }
    }

    public final void DxDJysLV5r() {
        if (!OooO00o()) {
            this.mWorkDatabase.R7N8DF4OVS();
            try {
                WorkInfo$State SJowARcXwM = ((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(this.mWorkSpecId);
                ((C2897OooO0Oo) this.mWorkDatabase.OooOoOO()).HISPj7KHQ7(this.mWorkSpecId);
                if (SJowARcXwM == null) {
                    cWbN6pumKk(false);
                } else if (SJowARcXwM == WorkInfo$State.RUNNING) {
                    HISPj7KHQ7(this.o0000Oo0);
                } else if (!SJowARcXwM.isFinished()) {
                    BsUTWEAMAI();
                }
                this.mWorkDatabase.OooOo0();
                this.mWorkDatabase.OooO00o();
            } catch (Throwable th) {
                this.mWorkDatabase.OooO00o();
                throw th;
            }
        }
        List<OooO0OO> list = this.mSchedulers;
        if (list != null) {
            for (OooO0OO eyd3OXAZgV : list) {
                eyd3OXAZgV.eyd3OXAZgV(this.mWorkSpecId);
            }
            C2808OooO0Oo.Wja3o2vx62(this.mConfiguration, this.mWorkDatabase, this.mSchedulers);
        }
    }

    public final void HISPj7KHQ7(C2828OooO0o0 oooO0o0) {
        boolean z = oooO0o0 instanceof C2826OooO0Oo;
        WorkSpec workSpec = this.o0000OO;
        String str = o0000o0;
        if (z) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI.R7N8DF4OVS(str, "Worker result SUCCESS for " + this.mWorkDescription);
            if (workSpec.BsUTWEAMAI()) {
                R7N8DF4OVS();
                return;
            }
            this.mWorkDatabase.R7N8DF4OVS();
            try {
                ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.SUCCEEDED, this.mWorkSpecId);
                C2847cWbN6pumKk Wja3o2vx62 = ((C2826OooO0Oo) this.o0000Oo0).Wja3o2vx62();
                ((C2901OooO0oo) this.mWorkSpecDao).OooOO0o(this.mWorkSpecId, Wja3o2vx62);
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it2 = ((C2909eyd3OXAZgV) this.mDependencyDao).HISPj7KHQ7(this.mWorkSpecId).iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(str2) == WorkInfo$State.BLOCKED && ((C2909eyd3OXAZgV) this.mDependencyDao).Wja3o2vx62(str2)) {
                        C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                        BsUTWEAMAI2.R7N8DF4OVS(str, "Setting status to enqueued for " + str2);
                        ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.ENQUEUED, str2);
                        ((C2901OooO0oo) this.mWorkSpecDao).OooOO0O(currentTimeMillis, str2);
                    }
                }
                this.mWorkDatabase.OooOo0();
                this.mWorkDatabase.OooO00o();
                cWbN6pumKk(false);
            } catch (Throwable th) {
                this.mWorkDatabase.OooO00o();
                cWbN6pumKk(false);
                throw th;
            }
        } else if (oooO0o0 instanceof C2825OooO0OO) {
            C2830OooO0oo BsUTWEAMAI3 = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI3.R7N8DF4OVS(str, "Worker result RETRY for " + this.mWorkDescription);
            BsUTWEAMAI();
        } else {
            C2830OooO0oo BsUTWEAMAI4 = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI4.R7N8DF4OVS(str, "Worker result FAILURE for " + this.mWorkDescription);
            if (workSpec.BsUTWEAMAI()) {
                R7N8DF4OVS();
            } else {
                OyIbF7L6XB();
            }
        }
    }

    public final boolean OooO00o() {
        if (!this.mInterrupted) {
            return false;
        }
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = o0000o0;
        BsUTWEAMAI.HISPj7KHQ7(str, "Work interrupted for " + this.mWorkDescription);
        WorkInfo$State SJowARcXwM = ((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(this.mWorkSpecId);
        if (SJowARcXwM == null) {
            cWbN6pumKk(false);
        } else {
            cWbN6pumKk(!SJowARcXwM.isFinished());
        }
        return true;
    }

    public final void OyIbF7L6XB() {
        this.mWorkDatabase.R7N8DF4OVS();
        try {
            eyd3OXAZgV(this.mWorkSpecId);
            C2847cWbN6pumKk Wja3o2vx62 = ((C2824OooO0O0) this.o0000Oo0).Wja3o2vx62();
            ((C2901OooO0oo) this.mWorkSpecDao).OooOO0o(this.mWorkSpecId, Wja3o2vx62);
            this.mWorkDatabase.OooOo0();
        } finally {
            this.mWorkDatabase.OooO00o();
            cWbN6pumKk(false);
        }
    }

    public final void R7N8DF4OVS() {
        this.mWorkDatabase.R7N8DF4OVS();
        try {
            C2898OooO0o oooO0o = this.mWorkSpecDao;
            C2901OooO0oo oooO0oo = (C2901OooO0oo) oooO0o;
            oooO0oo.OooOO0O(System.currentTimeMillis(), this.mWorkSpecId);
            ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.ENQUEUED, this.mWorkSpecId);
            ((C2901OooO0oo) this.mWorkSpecDao).OooOO0(this.mWorkSpecId);
            ((C2901OooO0oo) this.mWorkSpecDao).OooO0o0(this.mWorkSpecId);
            ((C2901OooO0oo) this.mWorkSpecDao).OooO0oo(-1, this.mWorkSpecId);
            this.mWorkDatabase.OooOo0();
        } finally {
            this.mWorkDatabase.OooO00o();
            cWbN6pumKk(false);
        }
    }

    public final void SJowARcXwM() {
        WorkInfo$State SJowARcXwM = ((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(this.mWorkSpecId);
        WorkInfo$State workInfo$State = WorkInfo$State.RUNNING;
        String str = o0000o0;
        if (SJowARcXwM == workInfo$State) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI.HISPj7KHQ7(str, "Status for " + this.mWorkSpecId + " is RUNNING; not doing any work and rescheduling for later execution");
            cWbN6pumKk(true);
            return;
        }
        C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
        BsUTWEAMAI2.HISPj7KHQ7(str, "Status for " + this.mWorkSpecId + " is " + SJowARcXwM + " ; not doing any work");
        cWbN6pumKk(false);
    }

    public final void Wja3o2vx62() {
        this.mInterrupted = true;
        OooO00o();
        this.o0000OoO.cancel(true);
        if (this.o0000OOO == null || !(this.o0000OoO.o0000OO0 instanceof C2943HISPj7KHQ7)) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(o0000o0, "WorkSpec " + this.o0000OO + " is already done. Not interrupting.");
            return;
        }
        this.o0000OOO.stop();
    }

    public final void cWbN6pumKk(boolean z) {
        this.mWorkDatabase.R7N8DF4OVS();
        try {
            if (!((C2901OooO0oo) this.mWorkDatabase.OooOoo0()).OooO0Oo()) {
                C2922OooO0Oo.HISPj7KHQ7(this.o0000OO0, RescheduleReceiver.class, false);
            }
            if (z) {
                ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.ENQUEUED, this.mWorkSpecId);
                ((C2901OooO0oo) this.mWorkSpecDao).OooO0oo(-1, this.mWorkSpecId);
            }
            if (!(this.o0000OO == null || this.o0000OOO == null)) {
                if (((OooO00o) this.mForegroundProcessor).SJowARcXwM(this.mWorkSpecId)) {
                    ((OooO00o) this.mForegroundProcessor).OooO0Oo(this.mWorkSpecId);
                }
            }
            this.mWorkDatabase.OooOo0();
            this.mWorkDatabase.OooO00o();
            this.o0000Oo.OooO00o(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.mWorkDatabase.OooO00o();
            throw th;
        }
    }

    public final void eyd3OXAZgV(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(str2) != WorkInfo$State.CANCELLED) {
                ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.FAILED, str2);
            }
            linkedList.addAll(((C2909eyd3OXAZgV) this.mDependencyDao).HISPj7KHQ7(str2));
        }
    }

    public final void run() {
        C2847cWbN6pumKk Wja3o2vx62;
        boolean z;
        List<String> list = this.mTags;
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.mWorkSpecId);
        sb.append(", tags={ ");
        boolean z2 = true;
        for (String next : list) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(next);
        }
        sb.append(" } ]");
        this.mWorkDescription = sb.toString();
        WorkSpec workSpec = this.o0000OO;
        if (!OooO00o()) {
            this.mWorkDatabase.R7N8DF4OVS();
            try {
                WorkInfo$State workInfo$State = workSpec.Wja3o2vx62;
                WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                String str = workSpec.eyd3OXAZgV;
                String str2 = o0000o0;
                if (workInfo$State != workInfo$State2) {
                    SJowARcXwM();
                    this.mWorkDatabase.OooOo0();
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(str2, str + " is not in ENQUEUED state. Nothing more to do");
                } else if ((workSpec.BsUTWEAMAI() || (workSpec.Wja3o2vx62 == workInfo$State2 && workSpec.OooO0O0 > 0)) && System.currentTimeMillis() < workSpec.HISPj7KHQ7()) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(str2, "Delaying execution for " + str + " because it is being executed before schedule.");
                    cWbN6pumKk(true);
                    this.mWorkDatabase.OooOo0();
                } else {
                    this.mWorkDatabase.OooOo0();
                    this.mWorkDatabase.OooO00o();
                    if (workSpec.BsUTWEAMAI()) {
                        Wja3o2vx62 = workSpec.BsUTWEAMAI;
                    } else {
                        C2264OooO0o0 oooO0o0 = this.mConfiguration.DxDJysLV5r;
                        String str3 = workSpec.DxDJysLV5r;
                        oooO0o0.getClass();
                        C2823OooO00o HISPj7KHQ7 = C2823OooO00o.HISPj7KHQ7(str3);
                        if (HISPj7KHQ7 == null) {
                            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(str2, "Could not create Input Merger " + workSpec.DxDJysLV5r);
                            OyIbF7L6XB();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(workSpec.BsUTWEAMAI);
                        arrayList.addAll(((C2901OooO0oo) this.mWorkSpecDao).DxDJysLV5r(this.mWorkSpecId));
                        Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(arrayList);
                    }
                    C2847cWbN6pumKk cwbn6pumkk = Wja3o2vx62;
                    UUID fromString = UUID.fromString(this.mWorkSpecId);
                    List<String> list2 = this.mTags;
                    C2841OooOo0 oooOo0 = this.mRuntimeExtras;
                    int Wja3o2vx622 = workSpec.Wja3o2vx62();
                    C2846Wja3o2vx62 wja3o2vx62 = this.mConfiguration;
                    ExecutorService executorService = wja3o2vx62.HISPj7KHQ7;
                    WorkDatabase workDatabase = this.mWorkDatabase;
                    C2950HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOo;
                    C2930OooOOO oooOOO = new C2930OooOOO(workDatabase, hISPj7KHQ7);
                    C2931OooOOO0 oooOOO0 = new C2931OooOOO0(this.mWorkDatabase, this.mForegroundProcessor, hISPj7KHQ7);
                    WorkerParameters workerParameters = new WorkerParameters(fromString, cwbn6pumkk, list2, oooOo0, workSpec.OooO0O0, Wja3o2vx622, executorService, this.o0000OOo, wja3o2vx62.eyd3OXAZgV, oooOOO, oooOOO0);
                    if (this.o0000OOO == null) {
                        this.o0000OOO = this.mConfiguration.eyd3OXAZgV.HISPj7KHQ7(this.o0000OO0, str, workerParameters);
                    }
                    C2827OooO0o oooO0o = this.o0000OOO;
                    if (oooO0o == null) {
                        C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(str2, "Could not create Worker " + str);
                        OyIbF7L6XB();
                    } else if (oooO0o.isUsed()) {
                        C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(str2, "Received an already-used Worker " + str + "; Worker Factory should return new instances");
                        OyIbF7L6XB();
                    } else {
                        this.o0000OOO.setUsed();
                        this.mWorkDatabase.R7N8DF4OVS();
                        try {
                            if (((C2901OooO0oo) this.mWorkSpecDao).SJowARcXwM(this.mWorkSpecId) == workInfo$State2) {
                                ((C2901OooO0oo) this.mWorkSpecDao).OooOOO0(WorkInfo$State.RUNNING, this.mWorkSpecId);
                                ((C2901OooO0oo) this.mWorkSpecDao).OooO0o(this.mWorkSpecId);
                                z = true;
                            } else {
                                z = false;
                            }
                            this.mWorkDatabase.OooOo0();
                            this.mWorkDatabase.OooO00o();
                            if (!z) {
                                SJowARcXwM();
                            } else if (!OooO00o()) {
                                C2929OooOO0o oooOO0o = new C2929OooOO0o(this.o0000OO0, this.o0000OO, this.o0000OOO, workerParameters.Wja3o2vx62(), this.o0000OOo);
                                C2951Wja3o2vx62 wja3o2vx622 = (C2951Wja3o2vx62) hISPj7KHQ7;
                                wja3o2vx622.Wja3o2vx62().execute(oooOO0o);
                                Wja3o2vx62 wja3o2vx623 = oooOO0o.o0000OO0;
                                HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(25, this, wja3o2vx623);
                                com.facebook.bolts.HISPj7KHQ7 hISPj7KHQ73 = new com.facebook.bolts.HISPj7KHQ7(4);
                                Wja3o2vx62 wja3o2vx624 = this.o0000OoO;
                                wja3o2vx624.addListener(hISPj7KHQ72, hISPj7KHQ73);
                                wja3o2vx623.addListener(new R7N8DF4OVS(this, 6, wja3o2vx623, false), wja3o2vx622.Wja3o2vx62());
                                wja3o2vx624.addListener(new R7N8DF4OVS(this, 7, this.mWorkDescription, false), wja3o2vx622.eyd3OXAZgV());
                            }
                        } catch (Throwable th) {
                            this.mWorkDatabase.OooO00o();
                            throw th;
                        }
                    }
                }
            } finally {
                this.mWorkDatabase.OooO00o();
            }
        }
    }
}
