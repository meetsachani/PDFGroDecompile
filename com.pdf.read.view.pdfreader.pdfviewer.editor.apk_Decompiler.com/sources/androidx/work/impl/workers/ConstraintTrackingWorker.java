package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import com.facebook.HISPj7KHQ7;
import com.facebook.appevents.DxDJysLV5r;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2824OooO0O0;
import oOOO0O0O.o00o0Oo0.C2827OooO0o;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o.C2868OooO0Oo;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.o00o0o0O.C2883Wja3o2vx62;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7;
import oOOO0O0O.o00o0oo.C2948HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class ConstraintTrackingWorker extends C2827OooO0o implements C2883Wja3o2vx62 {
    private volatile boolean areConstraintsUnmet;
    private C2827OooO0o delegate;
    private final Wja3o2vx62 future = new Object();
    private final Object lock = new Object();
    private final WorkerParameters workerParameters;

    /* JADX WARNING: type inference failed for: r2v2, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters2) {
        super(context, workerParameters2);
        C8255OooO0o0.OooOOO0(context, "appContext");
        C8255OooO0o0.OooOOO0(workerParameters2, "workerParameters");
        this.workerParameters = workerParameters2;
    }

    public static void Wja3o2vx62(ConstraintTrackingWorker constraintTrackingWorker) {
        C8255OooO0o0.OooOOO0(constraintTrackingWorker, "this$0");
        if (!(constraintTrackingWorker.future.o0000OO0 instanceof C2943HISPj7KHQ7)) {
            String Wja3o2vx62 = constraintTrackingWorker.getInputData().Wja3o2vx62("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            C8255OooO0o0.OooOO0o(BsUTWEAMAI, "get()");
            if (Wja3o2vx62 == null || Wja3o2vx62.length() == 0) {
                BsUTWEAMAI.eyd3OXAZgV(C2948HISPj7KHQ7.TAG, "No worker to delegate to.");
                Wja3o2vx62 wja3o2vx62 = constraintTrackingWorker.future;
                C8255OooO0o0.OooOO0o(wja3o2vx62, "future");
                wja3o2vx62.OooO00o(new C2824OooO0O0());
                return;
            }
            C2827OooO0o HISPj7KHQ7 = constraintTrackingWorker.getWorkerFactory().HISPj7KHQ7(constraintTrackingWorker.getApplicationContext(), Wja3o2vx62, constraintTrackingWorker.workerParameters);
            constraintTrackingWorker.delegate = HISPj7KHQ7;
            if (HISPj7KHQ7 == null) {
                BsUTWEAMAI.HISPj7KHQ7(C2948HISPj7KHQ7.TAG, "No worker to delegate to.");
                Wja3o2vx62 wja3o2vx622 = constraintTrackingWorker.future;
                C8255OooO0o0.OooOO0o(wja3o2vx622, "future");
                wja3o2vx622.OooO00o(new C2824OooO0O0());
                return;
            }
            OooOOO0 Ooooooo = OooOOO0.Ooooooo(constraintTrackingWorker.getApplicationContext());
            C2898OooO0o OooOoo0 = Ooooooo.o00Ooo().OooOoo0();
            String uuid = constraintTrackingWorker.getId().toString();
            C8255OooO0o0.OooOO0o(uuid, "id.toString()");
            WorkSpec OooO0O0 = ((C2901OooO0oo) OooOoo0).OooO0O0(uuid);
            if (OooO0O0 == null) {
                Wja3o2vx62 wja3o2vx623 = constraintTrackingWorker.future;
                C8255OooO0o0.OooOO0o(wja3o2vx623, "future");
                int i = C2948HISPj7KHQ7.HISPj7KHQ7;
                wja3o2vx623.OooO00o(new C2824OooO0O0());
                return;
            }
            C2868OooO0Oo o00Oo0 = Ooooooo.o00Oo0();
            C8255OooO0o0.OooOO0o(o00Oo0, "workManagerImpl.trackers");
            C2881DxDJysLV5r dxDJysLV5r = new C2881DxDJysLV5r(o00Oo0, constraintTrackingWorker);
            dxDJysLV5r.DxDJysLV5r(C8368OooOo0o.Oooo0o0(OooO0O0));
            String uuid2 = constraintTrackingWorker.getId().toString();
            C8255OooO0o0.OooOO0o(uuid2, "id.toString()");
            if (dxDJysLV5r.HISPj7KHQ7(uuid2)) {
                BsUTWEAMAI.HISPj7KHQ7(C2948HISPj7KHQ7.TAG, "Constraints met for delegate ".concat(Wja3o2vx62));
                try {
                    C2827OooO0o oooO0o = constraintTrackingWorker.delegate;
                    C8255OooO0o0.OooOO0(oooO0o);
                    C5537OooOoOO startWork = oooO0o.startWork();
                    C8255OooO0o0.OooOO0o(startWork, "delegate!!.startWork()");
                    startWork.addListener(new HISPj7KHQ7(28, constraintTrackingWorker, startWork), constraintTrackingWorker.getBackgroundExecutor());
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                String HISPj7KHQ72 = C2948HISPj7KHQ7.TAG;
                BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ72, "Constraints not met for delegate " + Wja3o2vx62 + ". Requesting retry.");
                Wja3o2vx62 wja3o2vx624 = constraintTrackingWorker.future;
                C8255OooO0o0.OooOO0o(wja3o2vx624, "future");
                wja3o2vx624.OooO00o(new Object());
            }
        }
    }

    public static void eyd3OXAZgV(ConstraintTrackingWorker constraintTrackingWorker, C5537OooOoOO oooOoOO) {
        C8255OooO0o0.OooOOO0(constraintTrackingWorker, "this$0");
        synchronized (constraintTrackingWorker.lock) {
            try {
                if (constraintTrackingWorker.areConstraintsUnmet) {
                    Wja3o2vx62 wja3o2vx62 = constraintTrackingWorker.future;
                    C8255OooO0o0.OooOO0o(wja3o2vx62, "future");
                    int i = C2948HISPj7KHQ7.HISPj7KHQ7;
                    wja3o2vx62.OooO00o(new Object());
                } else {
                    constraintTrackingWorker.future.OooO0OO(oooOoOO);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void HISPj7KHQ7(List list) {
        C8255OooO0o0.OooOOO0(list, "workSpecs");
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String HISPj7KHQ7 = C2948HISPj7KHQ7.TAG;
        BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7, "Constraints changed for " + list);
        synchronized (this.lock) {
            this.areConstraintsUnmet = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void R7N8DF4OVS(List list) {
    }

    public final void onStopped() {
        super.onStopped();
        C2827OooO0o oooO0o = this.delegate;
        if (oooO0o != null && !oooO0o.isStopped()) {
            oooO0o.stop();
        }
    }

    public final C5537OooOoOO startWork() {
        getBackgroundExecutor().execute(new DxDJysLV5r(this, 26));
        Wja3o2vx62 wja3o2vx62 = this.future;
        C8255OooO0o0.OooOO0o(wja3o2vx62, "future");
        return wja3o2vx62;
    }
}
