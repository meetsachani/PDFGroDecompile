package oOOO0O0O.o00o0Ooo;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.model.WorkSpec;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2841OooOo0;
import oOOO0O0O.o00o0o.C2868OooO0Oo;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.o00o0o0O.C2883Wja3o2vx62;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oOO.C2927OooOO0;
import oOOO0O0O.o00o0oOO.C2932OooOOOO;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2860cWbN6pumKk implements C2883Wja3o2vx62, C2932OooOOOO {
    private static final int STATE_INITIAL = 0;
    private static final int STATE_START_REQUESTED = 1;
    private static final int STATE_STOP_REQUESTED = 2;
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("DelayMetCommandHandler");
    private final Context mContext;
    private int mCurrentState = 0;
    private final C2855OooO0O0 mDispatcher;
    private boolean mHasConstraints = false;
    private final Object mLock = new Object();
    private final Executor mMainThreadExecutor;
    private final Executor mSerialExecutor;
    private final int mStartId;
    private final C2809OooO0o0 mToken;
    private PowerManager.WakeLock mWakeLock;
    private final C2881DxDJysLV5r mWorkConstraintsTracker;
    private final C2904OyIbF7L6XB mWorkGenerationalId;

    public C2860cWbN6pumKk(Context context, int i, C2855OooO0O0 oooO0O0, C2809OooO0o0 oooO0o0) {
        this.mContext = context;
        this.mStartId = i;
        this.mDispatcher = oooO0O0;
        this.mWorkGenerationalId = oooO0o0.HISPj7KHQ7();
        this.mToken = oooO0o0;
        C2868OooO0Oo o00Oo0 = oooO0O0.R7N8DF4OVS().o00Oo0();
        C2951Wja3o2vx62 wja3o2vx62 = (C2951Wja3o2vx62) oooO0O0.o0000OO;
        this.mSerialExecutor = wja3o2vx62.eyd3OXAZgV();
        this.mMainThreadExecutor = wja3o2vx62.Wja3o2vx62();
        this.mWorkConstraintsTracker = new C2881DxDJysLV5r(o00Oo0, this);
    }

    public static void Wja3o2vx62(C2860cWbN6pumKk cwbn6pumkk) {
        String Wja3o2vx62 = cwbn6pumkk.mWorkGenerationalId.Wja3o2vx62();
        if (cwbn6pumkk.mCurrentState < 2) {
            cwbn6pumkk.mCurrentState = 2;
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Stopping work for WorkSpec " + Wja3o2vx62);
            Context context = cwbn6pumkk.mContext;
            C2904OyIbF7L6XB oyIbF7L6XB = cwbn6pumkk.mWorkGenerationalId;
            Class<SystemAlarmService> cls = SystemAlarmService.class;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_STOP_WORK");
            C2861eyd3OXAZgV.BsUTWEAMAI(intent, oyIbF7L6XB);
            cwbn6pumkk.mMainThreadExecutor.execute(new C2858SJowARcXwM(cwbn6pumkk.mStartId, intent, cwbn6pumkk.mDispatcher));
            if (cwbn6pumkk.mDispatcher.BsUTWEAMAI().cWbN6pumKk(cwbn6pumkk.mWorkGenerationalId.Wja3o2vx62())) {
                C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                BsUTWEAMAI2.HISPj7KHQ7(str, "WorkSpec " + Wja3o2vx62 + " needs to be rescheduled");
                Context context2 = cwbn6pumkk.mContext;
                C2904OyIbF7L6XB oyIbF7L6XB2 = cwbn6pumkk.mWorkGenerationalId;
                Intent intent2 = new Intent(context2, cls);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                C2861eyd3OXAZgV.BsUTWEAMAI(intent2, oyIbF7L6XB2);
                cwbn6pumkk.mMainThreadExecutor.execute(new C2858SJowARcXwM(cwbn6pumkk.mStartId, intent2, cwbn6pumkk.mDispatcher));
                return;
            }
            C2830OooO0oo BsUTWEAMAI3 = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI3.HISPj7KHQ7(str, "Processor does not have WorkSpec " + Wja3o2vx62 + ". No need to reschedule");
            return;
        }
        C2830OooO0oo BsUTWEAMAI4 = C2830OooO0oo.BsUTWEAMAI();
        String str2 = TAG;
        BsUTWEAMAI4.HISPj7KHQ7(str2, "Already stopped work for " + Wja3o2vx62);
    }

    public static void eyd3OXAZgV(C2860cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk.mCurrentState == 0) {
            cwbn6pumkk.mCurrentState = 1;
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "onAllConstraintsMet for " + cwbn6pumkk.mWorkGenerationalId);
            if (cwbn6pumkk.mDispatcher.BsUTWEAMAI().OooO0O0(cwbn6pumkk.mToken, (C2841OooOo0) null)) {
                cwbn6pumkk.mDispatcher.cWbN6pumKk().HISPj7KHQ7(cwbn6pumkk.mWorkGenerationalId, cwbn6pumkk);
            } else {
                cwbn6pumkk.DxDJysLV5r();
            }
        } else {
            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            BsUTWEAMAI2.HISPj7KHQ7(str2, "Already started work for " + cwbn6pumkk.mWorkGenerationalId);
        }
    }

    public final void BsUTWEAMAI() {
        String Wja3o2vx62 = this.mWorkGenerationalId.Wja3o2vx62();
        Context context = this.mContext;
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(Wja3o2vx62, " (");
        OooOO0o.append(this.mStartId);
        OooOO0o.append(")");
        this.mWakeLock = C2927OooOO0.Wja3o2vx62(context, OooOO0o.toString());
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "Acquiring wakelock " + this.mWakeLock + "for WorkSpec " + Wja3o2vx62);
        this.mWakeLock.acquire();
        WorkSpec OooO0O0 = ((C2901OooO0oo) this.mDispatcher.R7N8DF4OVS().o00Ooo().OooOoo0()).OooO0O0(Wja3o2vx62);
        if (OooO0O0 == null) {
            this.mSerialExecutor.execute(new C2857R7N8DF4OVS(this, 0));
            return;
        }
        boolean DxDJysLV5r = OooO0O0.DxDJysLV5r();
        this.mHasConstraints = DxDJysLV5r;
        if (!DxDJysLV5r) {
            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI2.HISPj7KHQ7(str, "No constraints for " + Wja3o2vx62);
            R7N8DF4OVS(Collections.singletonList(OooO0O0));
            return;
        }
        this.mWorkConstraintsTracker.DxDJysLV5r(Collections.singletonList(OooO0O0));
    }

    public final void DxDJysLV5r() {
        synchronized (this.mLock) {
            try {
                this.mWorkConstraintsTracker.BsUTWEAMAI();
                this.mDispatcher.cWbN6pumKk().Wja3o2vx62(this.mWorkGenerationalId);
                PowerManager.WakeLock wakeLock = this.mWakeLock;
                if (wakeLock != null && wakeLock.isHeld()) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String str = TAG;
                    BsUTWEAMAI.HISPj7KHQ7(str, "Releasing wakelock " + this.mWakeLock + "for WorkSpec " + this.mWorkGenerationalId);
                    this.mWakeLock.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void HISPj7KHQ7(List list) {
        this.mSerialExecutor.execute(new C2857R7N8DF4OVS(this, 0));
    }

    public final void R7N8DF4OVS(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (C8258OooOO0.OooOo0O((WorkSpec) it2.next()).equals(this.mWorkGenerationalId)) {
                this.mSerialExecutor.execute(new C2857R7N8DF4OVS(this, 1));
                return;
            }
        }
    }

    public final void SJowARcXwM(C2904OyIbF7L6XB oyIbF7L6XB) {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "Exceeded time limits on execution for " + oyIbF7L6XB);
        this.mSerialExecutor.execute(new C2857R7N8DF4OVS(this, 0));
    }

    public final void cWbN6pumKk(boolean z) {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "onExecuted " + this.mWorkGenerationalId + ", " + z);
        DxDJysLV5r();
        Class<SystemAlarmService> cls = SystemAlarmService.class;
        if (z) {
            Context context = this.mContext;
            C2904OyIbF7L6XB oyIbF7L6XB = this.mWorkGenerationalId;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C2861eyd3OXAZgV.BsUTWEAMAI(intent, oyIbF7L6XB);
            this.mMainThreadExecutor.execute(new C2858SJowARcXwM(this.mStartId, intent, this.mDispatcher));
        }
        if (this.mHasConstraints) {
            Intent intent2 = new Intent(this.mContext, cls);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            this.mMainThreadExecutor.execute(new C2858SJowARcXwM(this.mStartId, intent2, this.mDispatcher));
        }
    }
}
