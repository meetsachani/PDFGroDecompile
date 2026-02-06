package com.bytedance.sdk.component.Da.Eq;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class rJU extends ThreadPoolExecutor {
    private LinkedHashMap<String, com.bytedance.sdk.component.Da.Eq.Is.Is> Da;
    private int EM;
    private int Eq;
    private final String Is;
    private boolean bTR;
    private int eV;
    private int rJU;
    private int vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public int Da = -1;
        /* access modifiers changed from: private */
        public int EM = 0;
        /* access modifiers changed from: private */
        public int Eq = 100;
        /* access modifiers changed from: private */
        public String Is = "cache";
        /* access modifiers changed from: private */
        public BlockingQueue<Runnable> PLq = new PriorityBlockingQueue();
        /* access modifiers changed from: private */
        public int VH = 20;
        /* access modifiers changed from: private */
        public TimeUnit bTR = TimeUnit.MILLISECONDS;
        /* access modifiers changed from: private */
        public ThreadFactory eAq = null;
        /* access modifiers changed from: private */
        public long eV = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        /* access modifiers changed from: private */
        public boolean nO = false;
        /* access modifiers changed from: private */
        public boolean rJU = false;
        /* access modifiers changed from: private */
        public int vDE = 4;

        public Is EM(int i) {
            this.VH = i;
            return this;
        }

        public Is Eq(int i) {
            this.EM = i;
            return this;
        }

        public Is Is(String str) {
            this.Is = str;
            return this;
        }

        public Is eV(int i) {
            this.Da = i;
            return this;
        }

        public Is vDE(int i) {
            this.Eq = i;
            return this;
        }

        public Is Is(int i) {
            this.vDE = i;
            return this;
        }

        public Is vDE(boolean z) {
            this.nO = z;
            return this;
        }

        public Is Is(long j) {
            this.eV = j;
            return this;
        }

        public Is Is(boolean z) {
            this.rJU = z;
            return this;
        }

        public rJU Is() {
            if (this.eAq == null) {
                this.eAq = new EM(this.Is);
            }
            if (this.vDE < 0) {
                this.vDE = 8;
            }
            if (this.vDE == 0) {
                this.PLq = new SynchronousQueue();
            }
            if (this.PLq == null) {
                this.PLq = new LinkedBlockingQueue();
            }
            if (this.Eq > 100) {
                this.Eq = 100;
            }
            int i = this.Eq;
            int i2 = this.vDE;
            if (i < i2) {
                this.Eq = i2;
            }
            if (this.VH < 0) {
                this.VH = 20;
            }
            if (this.VH > 100) {
                this.VH = 100;
            }
            return new rJU(this);
        }
    }

    private void EM() {
        try {
            if (this.EM != 0 && getCorePoolSize() < this.eV) {
                int size = getQueue().size();
                if (getActiveCount() >= this.EM && size >= this.rJU) {
                    setCorePoolSize(this.eV);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private boolean bTR() {
        return this.vDE > 0;
    }

    private void eV() {
        try {
            if (this.EM != 0 && getCorePoolSize() > this.EM && getQueue().size() == 0) {
                setCorePoolSize(this.EM);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void rJU() {
        if (getCompletedTaskCount() > ((long) this.vDE)) {
            eV Is2 = Eq.Is();
            if (Is2 != null) {
                Is2.Is(this);
            }
            this.vDE = -1;
        }
    }

    public boolean Eq() {
        return this.bTR;
    }

    public void Is(Is is) {
        try {
            if (is.vDE >= 0 && this.EM != is.vDE) {
                int Is2 = is.vDE;
                this.EM = Is2;
                setCorePoolSize(Is2);
            }
            this.eV = is.Eq;
            this.rJU = is.EM;
            allowCoreThreadTimeOut(is.rJU);
            this.vDE = is.Da;
            this.Eq = is.VH;
            this.bTR = is.nO;
        } catch (Throwable th) {
            th.getMessage();
        }
        String unused = is.Is;
        int unused2 = is.vDE;
        int unused3 = is.Eq;
        long unused4 = is.eV;
        int unused5 = is.EM;
        int unused6 = is.VH;
        boolean unused7 = is.nO;
        BlockingQueue unused8 = is.PLq;
    }

    public void afterExecute(Runnable runnable, Throwable th) {
        boolean z = runnable instanceof vDE;
        if (z) {
            ((vDE) runnable).Eq(SystemClock.elapsedRealtime());
            try {
                if (bTR() && this.Da != null) {
                    Is((vDE) runnable);
                    rJU();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        super.afterExecute(runnable, th);
        if (z) {
            vDE vde = (vDE) runnable;
            vde.vDE();
            vde.Is();
            vde.Eq();
            vde.EM();
            vde.eV();
        }
        eV();
    }

    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof vDE) {
            ((vDE) runnable).vDE(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    public void execute(Runnable runnable) {
        Is vDE2;
        if (!(runnable instanceof vDE)) {
            runnable = new vDE("unknown", runnable) {
                public void run() {
                    Runnable Da = Da();
                    if (Da != null) {
                        Da.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.Is)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(EM.Is(this.Is)) && (vDE2 = Eq.vDE()) != null) {
                vDE2.Is(this, (vDE) runnable);
            }
        }
        ((vDE) runnable).Is(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            EM();
        } catch (Throwable th) {
            Is(runnable, th);
        }
    }

    public void shutdown() {
        if (!"aidl".equals(this.Is)) {
            super.shutdown();
        }
    }

    public List<Runnable> shutdownNow() {
        return "aidl".equals(this.Is) ? Collections.emptyList() : super.shutdownNow();
    }

    public Future<?> submit(Runnable runnable) {
        String str;
        int i;
        runnable.getClass();
        final RunnableFuture newTaskFor = newTaskFor(runnable, (Object) null);
        if (runnable instanceof vDE) {
            vDE vde = (vDE) runnable;
            i = vde.Is();
            str = vde.vDE();
        } else {
            i = 6;
            str = "";
        }
        if (i == 0 || TextUtils.isEmpty(str)) {
            new RuntimeException();
        }
        execute(new vDE(i, str) {
            public void run() {
                newTaskFor.run();
            }
        });
        return newTaskFor;
    }

    public String vDE() {
        return this.Is;
    }

    private rJU(Is is) {
        super(is.vDE, Integer.MAX_VALUE, is.eV, is.bTR, is.PLq, is.eAq);
        this.bTR = false;
        String unused = is.Is;
        int unused2 = is.vDE;
        int unused3 = is.Eq;
        long unused4 = is.eV;
        int unused5 = is.EM;
        int unused6 = is.VH;
        boolean unused7 = is.nO;
        BlockingQueue unused8 = is.PLq;
        this.Is = is.Is;
        this.EM = is.vDE;
        this.eV = is.Eq;
        this.rJU = is.EM;
        allowCoreThreadTimeOut(is.rJU);
        this.vDE = is.Da;
        this.Eq = is.VH;
        this.bTR = is.nO;
        if (bTR()) {
            final int i = this.Eq + 4;
            this.Da = new LinkedHashMap<String, com.bytedance.sdk.component.Da.Eq.Is.Is>(i, 0.75f, true) {
                public boolean removeEldestEntry(Map.Entry entry) {
                    return size() > i;
                }
            };
        }
    }

    private void Is(Runnable runnable, Throwable th) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler Eq2 = Eq.Eq();
                if (Eq2 != null) {
                    Eq2.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable unused) {
        }
    }

    private void Is(vDE vde) {
        LinkedHashMap<String, com.bytedance.sdk.component.Da.Eq.Is.Is> linkedHashMap = this.Da;
        if (linkedHashMap != null) {
            com.bytedance.sdk.component.Da.Eq.Is.Is is = linkedHashMap.get(vde.vDE());
            if (is == null) {
                synchronized (linkedHashMap) {
                    try {
                        is = linkedHashMap.get(vde.vDE());
                        if (is == null) {
                            is = new com.bytedance.sdk.component.Da.Eq.Is.Is();
                            linkedHashMap.put(vde.vDE(), is);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            is.Is(vde);
        }
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.Da.Eq.Is.Is> Is() {
        return this.Da;
    }
}
