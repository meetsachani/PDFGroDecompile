package com.bytedance.sdk.openadsdk.core.nO.vDE;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.uQ;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.Da;
import com.bytedance.sdk.component.adexpress.vDE.nO;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.nO.rJU.Eq;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class bTR implements nO {
    private ScheduledFuture<?> EM;
    /* access modifiers changed from: private */
    public vZ Eq;
    private Context Is;
    private AtomicBoolean eV = new AtomicBoolean(false);
    private sWS rJU;
    /* access modifiers changed from: private */
    public Eq vDE;

    public class Is implements Runnable {
        private int Eq;
        nO.Is Is;

        public Is(int i, nO.Is is) {
            this.Eq = i;
            this.Is = is;
        }

        public void run() {
            if (this.Eq == 1) {
                bTR.this.vDE.Is(true);
                bTR btr = bTR.this;
                nO.Is is = this.Is;
                btr.Is(is, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "real time out" + bTR.this.Eq.rJU());
            }
        }
    }

    public bTR(Context context, Eq eq, Da da, vZ vZVar) {
        this.Is = context;
        this.vDE = eq;
        this.Eq = vZVar;
        this.vDE.Is(da);
    }

    public void Is() {
    }

    /* access modifiers changed from: private */
    public void vDE() {
        try {
            ScheduledFuture<?> scheduledFuture = this.EM;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.EM.cancel(false);
                this.EM = null;
            }
        } catch (Throwable th) {
            ySz.Eq("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public void Is(sWS sws) {
        this.rJU = sws;
        this.vDE.Is(sws);
    }

    public boolean Is(final nO.Is is) {
        int rJU2 = this.Eq.rJU();
        if (rJU2 < 0) {
            Is(is, Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "time is ".concat(String.valueOf(rJU2)));
        } else {
            this.EM = jT.Is().schedule(new Is(1, is), (long) rJU2, TimeUnit.MILLISECONDS);
            this.vDE.Is((com.bytedance.sdk.component.adexpress.vDE.bTR) new com.bytedance.sdk.component.adexpress.vDE.bTR() {
                public void Is(View view, Bm bm) {
                    bTR.this.vDE();
                    if (!is.Eq()) {
                        uQ uQVar = new uQ();
                        uQVar.Is(0);
                        ((com.bytedance.sdk.openadsdk.core.nO.rJU.Is) bTR.this.Eq).Tf().Is(uQVar);
                        bTR.this.Eq.eV().nO();
                        com.bytedance.sdk.component.adexpress.vDE.sWS vDE2 = is.vDE();
                        if (vDE2 != null) {
                            vDE2.Is(bTR.this.vDE, bm);
                            is.Is(true);
                        }
                    }
                }

                public void Is(int i, String str) {
                    bTR.this.Is(is, i, str);
                }
            });
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void Is(nO.Is is, int i, String str) {
        com.bytedance.sdk.component.adexpress.vDE.sWS vDE2;
        if (!is.Eq() && !this.eV.get()) {
            vDE();
            uQ uQVar = new uQ();
            uQVar.Is(i);
            uQVar.Is(str);
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Is) this.Eq).Tf().Is(uQVar);
            if (is.vDE(this)) {
                is.Is((nO) this);
            } else if (!is.Eq() && (vDE2 = is.vDE()) != null) {
                is.Is(true);
                vDE2.a_(i);
            } else {
                return;
            }
            this.eV.getAndSet(true);
        }
    }
}
