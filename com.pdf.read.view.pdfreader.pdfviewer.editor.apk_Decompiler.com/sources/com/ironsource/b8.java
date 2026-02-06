package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.environment.workerthread.WorkerManager;
import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class b8 {

    public class a implements WorkerManager.WorkEndedListener<c8> {
        final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        public void onWorkCompleted(List<WorkerResult<c8>> list, long j) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (WorkerResult next : list) {
                if (next instanceof WorkerResult.Completed) {
                    arrayList2.add((c8) ((WorkerResult.Completed) next).data);
                } else if (next instanceof WorkerResult.Canceled) {
                    arrayList.add(((y7) ((WorkerResult.Canceled) next).callable).c());
                } else if (next instanceof WorkerResult.Failed) {
                    WorkerResult.Failed failed = (WorkerResult.Failed) next;
                    y7 y7Var = (y7) failed.callable;
                    arrayList2.add(new c8(y7Var.d(), y7Var.c(), (Map<String, Object>) null, 0, failed.exception.getMessage()));
                }
            }
            b8.this.a(arrayList2, arrayList, j);
            this.a.a(arrayList2, j, arrayList);
        }

        public void onWorkFailed(String str) {
            String OooO0o = C0810OooO0o.OooO0o("failed to collect bidding data, error= ", str);
            IronLog.INTERNAL.verbose(OooO0o);
            this.a.onFailure(OooO0o);
        }
    }

    public interface b {
        void a(@NotNull List<c8> list, long j, @NotNull List<String> list2);

        void onFailure(String str);
    }

    public void a(@NotNull List<y7> list, @NotNull b bVar, long j, @NotNull TimeUnit timeUnit) {
        try {
            if (list.isEmpty()) {
                IronLog.INTERNAL.verbose("BiddingDataCallable list is empty");
                return;
            }
            WorkerManager workerManager = new WorkerManager(IronSourceThreadManager.INSTANCE.getThreadPoolExecutor());
            for (y7 addCallable : list) {
                workerManager.addCallable(addCallable);
            }
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("instances=" + list.size() + ", timeout=" + j + " millis");
            workerManager.startWork(new a(bVar), j, timeUnit);
        } catch (Throwable th) {
            String OooO0o0 = OooOOO0.OooO0o0(th, C5436HISPj7KHQ7.OyIbF7L6XB("Exception - failed to collect bidding data, error= ", th));
            IronLog.INTERNAL.error(OooO0o0);
            bVar.onFailure(OooO0o0);
        }
    }

    /* access modifiers changed from: private */
    public void a(List<c8> list, List<String> list2, long j) {
        IronLog ironLog;
        StringBuilder sb;
        String b2;
        IronLog ironLog2 = IronLog.INTERNAL;
        ironLog2.verbose("tokens received=" + list.size() + ", reached timeout=" + list2.size() + ", total duration=" + j + " millis");
        for (c8 next : list) {
            if (next.a() != null) {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(next.c());
                sb.append(" - success (");
                sb.append(next.e());
                b2 = " millis)";
            } else {
                ironLog = IronLog.INTERNAL;
                sb = new StringBuilder();
                sb.append(next.c());
                sb.append(" - failed (");
                sb.append(next.e());
                sb.append(" millis) error: ");
                b2 = next.b();
            }
            sb.append(b2);
            ironLog.verbose(sb.toString());
        }
        for (String str : list2) {
            IronLog ironLog3 = IronLog.INTERNAL;
            ironLog3.verbose(str + " reached timeout");
        }
    }
}
