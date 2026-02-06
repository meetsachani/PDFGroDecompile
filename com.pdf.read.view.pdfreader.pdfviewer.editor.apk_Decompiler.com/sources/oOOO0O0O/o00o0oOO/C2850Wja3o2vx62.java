package oOOO0O0O.o00o0OoO;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o00o0Oo.C2806DxDJysLV5r;
import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo.OooO0OO;
import oOOO0O0O.o00o0Oo.OooO0o;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0o.C2868OooO0Oo;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.o00o0o0O.C2883Wja3o2vx62;
import oOOO0O0O.o00o0o0O.C2884eyd3OXAZgV;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oOO.C2917HISPj7KHQ7;
import oOOO0O0O.o00o0oOO.C2923OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2850Wja3o2vx62 implements OooO0OO, C2883Wja3o2vx62, C2806DxDJysLV5r {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("GreedyScheduler");
    private final Set<WorkSpec> mConstrainedWorkSpecs = new HashSet();
    private final Context mContext;
    private C2849HISPj7KHQ7 mDelayedWorkTracker;
    private final Object mLock;
    private boolean mRegisteredExecutionListener;
    private final OooO0o mStartStopTokens = new OooO0o();
    private final C2884eyd3OXAZgV mWorkConstraintsTracker;
    private final OooOOO0 mWorkManagerImpl;
    public Boolean o0000OO0;

    public C2850Wja3o2vx62(Context context, C2846Wja3o2vx62 wja3o2vx62, C2868OooO0Oo oooO0Oo, OooOOO0 oooOOO0) {
        this.mContext = context;
        this.mWorkManagerImpl = oooOOO0;
        this.mWorkConstraintsTracker = new C2881DxDJysLV5r(oooO0Oo, this);
        this.mDelayedWorkTracker = new C2849HISPj7KHQ7(this, wja3o2vx62.BsUTWEAMAI);
        this.mLock = new Object();
    }

    public final boolean BsUTWEAMAI() {
        return false;
    }

    public final void DxDJysLV5r(WorkSpec... workSpecArr) {
        if (this.o0000OO0 == null) {
            C2846Wja3o2vx62 OoooooO = this.mWorkManagerImpl.OoooooO();
            Context context = this.mContext;
            int i = C2923OooO0o.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(OoooooO, "configuration");
            this.o0000OO0 = Boolean.valueOf(C8255OooO0o0.OooO0o(C2917HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(), context.getApplicationInfo().processName));
        }
        if (!this.o0000OO0.booleanValue()) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(TAG, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.mRegisteredExecutionListener) {
            this.mWorkManagerImpl.ooOO().eyd3OXAZgV(this);
            this.mRegisteredExecutionListener = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkSpec workSpec : workSpecArr) {
            if (!this.mStartStopTokens.HISPj7KHQ7(C8258OooOO0.OooOo0O(workSpec))) {
                long HISPj7KHQ7 = workSpec.HISPj7KHQ7();
                long currentTimeMillis = System.currentTimeMillis();
                if (workSpec.Wja3o2vx62 == WorkInfo$State.ENQUEUED) {
                    if (currentTimeMillis < HISPj7KHQ7) {
                        C2849HISPj7KHQ7 hISPj7KHQ7 = this.mDelayedWorkTracker;
                        if (hISPj7KHQ7 != null) {
                            hISPj7KHQ7.HISPj7KHQ7(workSpec);
                        }
                    } else if (workSpec.DxDJysLV5r()) {
                        if (workSpec.OooO00o.SJowARcXwM()) {
                            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Ignoring " + workSpec + ". Requires device idle.");
                        } else if (workSpec.OooO00o.BsUTWEAMAI()) {
                            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Ignoring " + workSpec + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(workSpec);
                            hashSet2.add(workSpec.HISPj7KHQ7);
                        }
                    } else if (!this.mStartStopTokens.HISPj7KHQ7(C8258OooOO0.OooOo0O(workSpec))) {
                        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Starting work for " + workSpec.HISPj7KHQ7);
                        OooOOO0 oooOOO0 = this.mWorkManagerImpl;
                        OooO0o oooO0o = this.mStartStopTokens;
                        oooO0o.getClass();
                        oooOOO0.o0ooOO0(oooO0o.DxDJysLV5r(C8258OooOO0.OooOo0O(workSpec)), (C2841OooOo0) null);
                    }
                }
            }
        }
        synchronized (this.mLock) {
            try {
                if (!hashSet.isEmpty()) {
                    String join = TextUtils.join(",", hashSet2);
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Starting tracking for " + join);
                    this.mConstrainedWorkSpecs.addAll(hashSet);
                    ((C2881DxDJysLV5r) this.mWorkConstraintsTracker).DxDJysLV5r(this.mConstrainedWorkSpecs);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void HISPj7KHQ7(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C2904OyIbF7L6XB OooOo0O = C8258OooOO0.OooOo0O((WorkSpec) it2.next());
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Constraints not met: Cancelling work ID " + OooOo0O);
            C2809OooO0o0 eyd3OXAZgV = this.mStartStopTokens.eyd3OXAZgV(OooOo0O);
            if (eyd3OXAZgV != null) {
                this.mWorkManagerImpl.o0ooOoO(eyd3OXAZgV);
            }
        }
    }

    public final void R7N8DF4OVS(List list) {
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            C2904OyIbF7L6XB OooOo0O = C8258OooOO0.OooOo0O((WorkSpec) it2.next());
            if (!this.mStartStopTokens.HISPj7KHQ7(OooOo0O)) {
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str = TAG;
                BsUTWEAMAI.HISPj7KHQ7(str, "Constraints met: Scheduling work ID " + OooOo0O);
                this.mWorkManagerImpl.o0ooOO0(this.mStartStopTokens.DxDJysLV5r(OooOo0O), (C2841OooOo0) null);
            }
        }
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        this.mStartStopTokens.eyd3OXAZgV(oyIbF7L6XB);
        synchronized (this.mLock) {
            try {
                Iterator<WorkSpec> it2 = this.mConstrainedWorkSpecs.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    WorkSpec next = it2.next();
                    if (C8258OooOO0.OooOo0O(next).equals(oyIbF7L6XB)) {
                        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                        String str = TAG;
                        BsUTWEAMAI.HISPj7KHQ7(str, "Stopping tracking for " + oyIbF7L6XB);
                        this.mConstrainedWorkSpecs.remove(next);
                        ((C2881DxDJysLV5r) this.mWorkConstraintsTracker).DxDJysLV5r(this.mConstrainedWorkSpecs);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV(String str) {
        if (this.o0000OO0 == null) {
            C2846Wja3o2vx62 OoooooO = this.mWorkManagerImpl.OoooooO();
            Context context = this.mContext;
            int i = C2923OooO0o.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(OoooooO, "configuration");
            this.o0000OO0 = Boolean.valueOf(C8255OooO0o0.OooO0o(C2917HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(), context.getApplicationInfo().processName));
        }
        if (!this.o0000OO0.booleanValue()) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(TAG, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.mRegisteredExecutionListener) {
            this.mWorkManagerImpl.ooOO().eyd3OXAZgV(this);
            this.mRegisteredExecutionListener = true;
        }
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str2 = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str2, "Cancelling work ID " + str);
        C2849HISPj7KHQ7 hISPj7KHQ7 = this.mDelayedWorkTracker;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.Wja3o2vx62(str);
        }
        for (C2809OooO0o0 o0ooOoO : this.mStartStopTokens.Wja3o2vx62(str)) {
            this.mWorkManagerImpl.o0ooOoO(o0ooOoO);
        }
    }
}
