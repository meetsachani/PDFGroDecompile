package com.bytedance.sdk.openadsdk.ySz;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class vDE {
    /* access modifiers changed from: private */
    public int EM;
    /* access modifiers changed from: private */
    public long Eq = 0;
    /* access modifiers changed from: private */
    public ScheduledExecutorService Is = null;
    /* access modifiers changed from: private */
    public Is eV;
    /* access modifiers changed from: private */
    public Da vDE;

    public interface Is {
    }

    public vDE(Da da, int i) {
        this.vDE = da;
        this.EM = i;
    }

    public void Is(long j) {
        this.Eq = j;
    }

    public boolean vDE() {
        ScheduledExecutorService scheduledExecutorService = this.Is;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void Is(int i) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.Is = newScheduledThreadPool;
        newScheduledThreadPool.scheduleAtFixedRate(new Runnable() {
            public void run() {
                System.currentTimeMillis();
                long unused = vDE.this.Eq;
                if (System.currentTimeMillis() - vDE.this.Eq > ((long) vDE.this.EM)) {
                    vDE.this.Is.shutdown();
                    if (vDE.this.vDE != null) {
                        vDE.this.vDE.vDE(0, "Automatic detection of stuck");
                    }
                    if (vDE.this.eV != null) {
                        Is unused2 = vDE.this.eV;
                    }
                }
            }
        }, 0, (long) i, TimeUnit.MILLISECONDS);
    }

    public void Is() {
        ScheduledExecutorService scheduledExecutorService = this.Is;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
