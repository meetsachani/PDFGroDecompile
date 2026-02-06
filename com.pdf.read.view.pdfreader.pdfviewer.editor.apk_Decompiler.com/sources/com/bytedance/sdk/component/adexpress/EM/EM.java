package com.bytedance.sdk.component.adexpress.EM;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.Da.rJU;
import com.bytedance.sdk.component.adexpress.Is.Is.Eq;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class EM {
    public static void Is(Da da, int i) {
        if (da != null) {
            Eq Eq = Is.Is().Eq();
            ExecutorService Bm = Eq != null ? Eq.Bm() : null;
            if (Bm != null) {
                da.setPriority(i);
                Bm.execute(da);
                return;
            }
            rJU.Is(da, i);
        }
    }

    public static void vDE(Da da, int i) {
        if (da != null) {
            Eq Eq = Is.Is().Eq();
            ExecutorService vZ = Eq != null ? Eq.vZ() : null;
            if (vZ != null) {
                da.setPriority(i);
                vZ.execute(da);
                return;
            }
            rJU.Is(da);
        }
    }

    public static ScheduledFuture Is(Runnable runnable, long j, TimeUnit timeUnit) {
        return rJU.rJU().schedule(runnable, j, timeUnit);
    }
}
