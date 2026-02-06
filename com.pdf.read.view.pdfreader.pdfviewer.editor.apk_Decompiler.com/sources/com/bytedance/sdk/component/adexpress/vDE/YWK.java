package com.bytedance.sdk.component.adexpress.vDE;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM.EM;
import com.bytedance.sdk.component.adexpress.vDE.nO;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class YWK implements nO {
    private vZ EM;
    private Da Eq;
    private Context Is;
    private ScheduledFuture<?> eV;
    private AtomicBoolean rJU = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public com.bytedance.sdk.component.adexpress.eV.Is vDE;

    public class Is implements Runnable {
        private int Eq;
        nO.Is Is;

        public Is(int i, nO.Is is) {
            this.Eq = i;
            this.Is = is;
        }

        public void run() {
            if (this.Eq == 1) {
                YWK.this.vDE.Is(true);
                YWK.this.Is(this.Is, 107, (String) null);
            }
        }
    }

    public YWK(Context context, vZ vZVar, com.bytedance.sdk.component.adexpress.eV.Is is, Da da) {
        this.Is = context;
        this.EM = vZVar;
        this.Eq = da;
        this.vDE = is;
        is.Is(this.Eq);
    }

    /* access modifiers changed from: private */
    public void Eq() {
        try {
            ScheduledFuture<?> scheduledFuture = this.eV;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.eV.cancel(false);
                this.eV = null;
            }
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.eV.Is vDE() {
        return this.vDE;
    }

    public boolean Is(final nO.Is is) {
        int rJU2 = this.EM.rJU();
        if (rJU2 < 0) {
            Is(is, 107, "time is ".concat(String.valueOf(rJU2)));
        } else {
            this.eV = EM.Is(new Is(1, is), (long) rJU2, TimeUnit.MILLISECONDS);
            this.vDE.Is((bTR) new bTR() {
                public void Is(View view, Bm bm) {
                    sWS vDE2;
                    YWK.this.Eq();
                    if (!is.Eq() && (vDE2 = is.vDE()) != null) {
                        vDE2.Is(YWK.this.vDE, bm);
                        is.Is(true);
                    }
                }

                public void Is(int i, String str) {
                    YWK.this.Is(is, i, str);
                }
            });
        }
        return true;
    }

    public void Is() {
        this.vDE.EM();
        Eq();
    }

    /* access modifiers changed from: private */
    public void Is(nO.Is is, int i, String str) {
        sWS vDE2;
        if (!is.Eq() && !this.rJU.get()) {
            Eq();
            this.EM.eV().Is(i, str);
            if (is.vDE(this)) {
                is.Is((nO) this);
            } else if (!is.Eq() && (vDE2 = is.vDE()) != null) {
                is.Is(true);
                vDE2.a_(i);
            } else {
                return;
            }
            this.rJU.getAndSet(true);
        }
    }
}
