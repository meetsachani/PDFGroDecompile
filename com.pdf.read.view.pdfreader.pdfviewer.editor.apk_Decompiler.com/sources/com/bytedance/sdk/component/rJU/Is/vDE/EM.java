package com.bytedance.sdk.component.rJU.Is.vDE;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.bytedance.sdk.component.rJU.Is.vDE;
import com.bytedance.sdk.component.rJU.Is.vDE.Eq.Eq;
import com.bytedance.sdk.component.rJU.Is.vDE.Is.Is;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

public class EM {
    public static long Da = 0;
    public static final Is EM = new Is();
    public static final EM Is = new EM();
    public static final long bTR = System.currentTimeMillis();
    public static final AtomicLong eV = new AtomicLong(0);
    public static final AtomicLong rJU = new AtomicLong(0);
    public volatile boolean Eq = false;
    private final Comparator<com.bytedance.sdk.component.rJU.Is.EM.Is> PLq;
    private volatile Eq VH;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.rJU.Is.EM.Is> eAq;
    private volatile Handler nO;
    public volatile boolean vDE = false;

    private EM() {
        AnonymousClass1 r0 = new Comparator<com.bytedance.sdk.component.rJU.Is.EM.Is>() {
            /* renamed from: Is */
            public int compare(com.bytedance.sdk.component.rJU.Is.EM.Is is, com.bytedance.sdk.component.rJU.Is.EM.Is is2) {
                return EM.this.Is(is, is2);
            }
        };
        this.PLq = r0;
        this.eAq = new PriorityBlockingQueue<>(8, r0);
    }

    public boolean EM() {
        try {
            if (this.VH != null || vDE.vDE()) {
                return false;
            }
            synchronized (this) {
                if (this.VH != null) {
                    return false;
                }
                this.VH = new Eq(this.eAq);
                this.VH.start();
                return true;
            }
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void Eq() {
        if (this.VH != null && this.VH.isAlive()) {
            synchronized (this) {
                try {
                    if (this.VH != null && this.VH.isAlive()) {
                        if (this.nO != null) {
                            this.nO.removeCallbacksAndMessages((Object) null);
                        }
                        this.VH.Is(false);
                        this.VH.quitSafely();
                        this.VH = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void eV() {
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(EM.jT(), 1);
        final Eq eq = this.VH;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            eV YWK = Da.bTR().YWK();
            if (YWK != null) {
                Executor EM2 = YWK.EM();
                if (EM2 == null) {
                    EM2 = YWK.eV();
                }
                if (EM2 != null) {
                    EM2.execute(new com.bytedance.sdk.component.rJU.Is.eV.eV("flush") {
                        public void run() {
                            Eq eq = eq;
                            if (eq != null) {
                                eq.Eq(2);
                            }
                        }
                    });
                }
            }
        } else if (eq != null) {
            eq.Eq(2);
        }
    }

    public void vDE() {
        EM();
        eV();
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.rJU.Is.EM.Is> Is() {
        return this.eAq;
    }

    /* access modifiers changed from: private */
    public int Is(com.bytedance.sdk.component.rJU.Is.EM.Is is, com.bytedance.sdk.component.rJU.Is.EM.Is is2) {
        long j;
        long j2;
        long j3;
        long j4;
        if (is == null) {
            return is2 == null ? 0 : -1;
        }
        if (is2 == null) {
            return 1;
        }
        if (is.eV() != is2.eV()) {
            return is.eV() - is2.eV();
        }
        if (is.Is() != null) {
            j2 = is.Is().Is();
            j = is.Is().vDE();
        } else {
            j2 = 0;
            j = 0;
        }
        if (is2.Is() != null) {
            j4 = is2.Is().Is();
            j3 = is2.Is().vDE();
        } else {
            j3 = 0;
            j4 = 0;
        }
        if (j2 == 0 || j4 == 0) {
            return 0;
        }
        long j5 = j2 - j4;
        if (Math.abs(j5) > 2147483647L) {
            return 0;
        }
        if (j5 != 0) {
            return (int) j5;
        }
        if (j == 0 || j3 == 0) {
            return 0;
        }
        return (int) (j - j3);
    }

    public void Is(Handler handler) {
        this.nO = handler;
    }

    public void Is(com.bytedance.sdk.component.rJU.Is.EM.Is is, int i) {
        EM();
        eV YWK = Da.bTR().YWK();
        Eq eq = this.VH;
        if (eq != null) {
            Is(YWK, is);
            eq.Is(is, is.eV() == 4);
        }
    }

    private void Is(eV eVVar, com.bytedance.sdk.component.rJU.Is.EM.Is is) {
        if (eVVar != null) {
            try {
                if (eVVar.bTR()) {
                    final long vDE2 = (is == null || is.Is() == null) ? 0 : is.Is().vDE();
                    if (vDE2 == 1) {
                        Da = System.currentTimeMillis();
                    }
                    AtomicLong lc = EM.lc();
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(lc, 1);
                    if (lc.get() != 200) {
                        return;
                    }
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        Executor EM2 = eVVar.EM();
                        if (EM2 == null) {
                            EM2 = eVVar.eV();
                        }
                        if (EM2 != null) {
                            final eV eVVar2 = eVVar;
                            EM2.execute(new com.bytedance.sdk.component.rJU.Is.eV.eV("report") {
                                public void run() {
                                    EM.this.Is(eVVar2, vDE2);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    Is(eVVar, vDE2);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(eV eVVar, long j) {
        Eq eq = this.VH;
        if (eVVar != null && eq != null) {
            Is is = EM;
            eq.Is(eVVar.Is(is.vDE(j)), true);
            is.OD();
        }
    }
}
