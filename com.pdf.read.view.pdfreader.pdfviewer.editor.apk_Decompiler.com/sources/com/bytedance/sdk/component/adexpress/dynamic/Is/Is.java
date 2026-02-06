package com.bytedance.sdk.component.adexpress.dynamic.Is;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.component.adexpress.Is.vDE.vDE;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jT;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.Da;
import com.bytedance.sdk.component.adexpress.vDE.EM;
import com.bytedance.sdk.component.adexpress.vDE.PLq;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.VH;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class Is implements EM<DynamicRootView>, PLq {
    private AtomicBoolean Da = new AtomicBoolean(false);
    private bTR EM;
    private Context Eq;
    /* access modifiers changed from: private */
    public DynamicRootView Is;
    private ScheduledFuture<?> bTR;
    private Da eV;
    /* access modifiers changed from: private */
    public vZ rJU;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.component.adexpress.dynamic.eV.Da vDE;

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.Is.Is$Is  reason: collision with other inner class name */
    public class C0049Is implements Runnable {
        private int vDE;

        public C0049Is(int i) {
            this.vDE = i;
        }

        public void run() {
            if (this.vDE == 2) {
                Is.this.Is.callBackRenderFail(Is.this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? 127 : 117, (String) null);
            }
        }
    }

    public Is(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.eV.Da da, vZ vZVar, com.bytedance.sdk.component.adexpress.dynamic.rJU.Is is) {
        this.Eq = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, vZVar, is);
        this.Is = dynamicRootView;
        this.vDE = da;
        this.rJU = vZVar;
        dynamicRootView.setRenderListener(this);
        this.rJU = vZVar;
    }

    /* access modifiers changed from: private */
    public void Da() {
        try {
            ScheduledFuture<?> scheduledFuture = this.bTR;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.bTR.cancel(false);
                this.bTR = null;
            }
        } catch (Throwable unused) {
        }
    }

    private boolean bTR() {
        DynamicRootView dynamicRootView = this.Is;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* access modifiers changed from: private */
    public void rJU() {
        this.rJU.eV().vDE(Eq());
        JSONObject Eq2 = this.rJU.Eq();
        if (!vDE.Is(Eq2)) {
            int i = this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE : 113;
            DynamicRootView dynamicRootView = this.Is;
            StringBuilder sb = new StringBuilder("data null is ");
            sb.append(Eq2 == null);
            dynamicRootView.callBackRenderFail(i, sb.toString());
            return;
        }
        this.vDE.Is((com.bytedance.sdk.component.adexpress.dynamic.rJU.vDE) new com.bytedance.sdk.component.adexpress.dynamic.rJU.vDE() {
            public void Is(final com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
                Is.this.Da();
                Is.this.rJU.eV().Eq(Is.this.Eq());
                Is.this.Is(da);
                Is.this.vDE(da);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    Is.this.Eq(da);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            Is.this.Eq(da);
                        }
                    });
                }
                if (Is.this.Is != null && da != null) {
                    Is.this.Is.setBgColor(da.Is());
                    Is.this.Is.setBgMaterialCenterCalcColor(da.vDE());
                }
            }
        });
        this.vDE.Is(this.rJU);
    }

    public DynamicRootView EM() {
        return this.Is;
    }

    /* access modifiers changed from: private */
    public void vDE(com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
        float f;
        float f2;
        List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da> PLq;
        if (da != null) {
            List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da> PLq2 = da.PLq();
            if (PLq2 == null || PLq2.size() <= 0) {
                f = 0.0f;
            } else {
                f = 0.0f;
                for (com.bytedance.sdk.component.adexpress.dynamic.EM.Da next : PLq2) {
                    if (next.bTR() > da.bTR() - next.VH() || (PLq = next.PLq()) == null || PLq.size() <= 0) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        for (com.bytedance.sdk.component.adexpress.dynamic.EM.Da next2 : PLq) {
                            if (next2.nO().vDE().equals("logo-union")) {
                                f2 = (float) next2.nO().rJU();
                                f = ((da.bTR() + (-f2)) - next.bTR()) + ((float) next.nO().eV().ob());
                            }
                        }
                    }
                    vDE(next);
                    if (f2 <= -15.0f) {
                        next.rJU(next.VH() - f2);
                        next.EM(next.bTR() + f2);
                        for (com.bytedance.sdk.component.adexpress.dynamic.EM.Da next3 : next.PLq()) {
                            next3.EM(next3.bTR() - f2);
                        }
                    }
                }
            }
            com.bytedance.sdk.component.adexpress.dynamic.EM.Da eAq = da.eAq();
            if (eAq != null) {
                da.Eq(da.rJU() - eAq.rJU());
                da.EM(da.bTR() - eAq.bTR());
                if (f > 0.0f) {
                    da.EM(da.bTR() - f);
                    da.rJU(da.VH() + f);
                    for (com.bytedance.sdk.component.adexpress.dynamic.EM.Da next4 : da.PLq()) {
                        next4.EM(next4.bTR() + f);
                    }
                }
            }
        }
    }

    public int Eq() {
        return this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? 3 : 2;
    }

    public void Is(bTR btr) {
        this.EM = btr;
        int rJU2 = this.rJU.rJU();
        if (rJU2 < 0) {
            this.Is.callBackRenderFail(this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? 127 : 117, "time is ".concat(String.valueOf(rJU2)));
            return;
        }
        this.bTR = com.bytedance.sdk.component.adexpress.EM.EM.Is(new C0049Is(2), (long) rJU2, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() != Looper.myLooper() || this.rJU.VH() > 0) {
            VH.vDE().postDelayed(new Runnable() {
                public void run() {
                    Is.this.rJU();
                }
            }, this.rJU.VH());
        } else {
            rJU();
        }
    }

    /* access modifiers changed from: private */
    public void Eq(com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
        if (da == null) {
            this.Is.callBackRenderFail(this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE : 113, "layoutUnit is null");
            return;
        }
        this.rJU.eV().EM(Eq());
        try {
            this.Is.render(da, Eq());
        } catch (Exception e) {
            int i = this.vDE instanceof com.bytedance.sdk.component.adexpress.dynamic.eV.bTR ? 128 : 118;
            DynamicRootView dynamicRootView = this.Is;
            dynamicRootView.callBackRenderFail(i, "exception is " + e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.Da da) {
        List<com.bytedance.sdk.component.adexpress.dynamic.EM.Da> PLq;
        if (da != null && (PLq = da.PLq()) != null && PLq.size() > 0) {
            Collections.sort(PLq, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.EM.Da>() {
                /* renamed from: Is */
                public int compare(com.bytedance.sdk.component.adexpress.dynamic.EM.Da da, com.bytedance.sdk.component.adexpress.dynamic.EM.Da da2) {
                    rJU eV = da.nO().eV();
                    rJU eV2 = da2.nO().eV();
                    if (eV == null || eV2 == null) {
                        return 0;
                    }
                    return eV.cq() >= eV2.cq() ? 1 : -1;
                }
            });
            for (com.bytedance.sdk.component.adexpress.dynamic.EM.Da next : PLq) {
                if (next != null) {
                    Is(next);
                }
            }
        }
    }

    /* renamed from: Is */
    public DynamicRootView eV() {
        return EM();
    }

    private void Is(View view) {
        if (view != null) {
            if (view instanceof ViewGroup) {
                int i = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i >= viewGroup.getChildCount()) {
                        break;
                    }
                    Is(viewGroup.getChildAt(i));
                    i++;
                }
            }
            if (view instanceof jT) {
                ((jT) view).vDE();
            }
        }
    }

    public void Is(Da da) {
        this.eV = da;
    }

    public void Is(Bm bm) {
        if (!this.Da.get()) {
            this.Da.set(true);
            if (!bm.Eq() || !bTR()) {
                this.EM.Is(bm.PLq(), bm.nO());
                return;
            }
            this.Is.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.EM.Is((View) eV(), bm);
        }
    }

    public void vDE() {
        Is((View) eV());
    }

    public void Is(View view, int i, Eq eq) {
        Da da = this.eV;
        if (da != null) {
            da.Is(view, i, eq);
        }
    }
}
