package com.bytedance.sdk.component.adexpress.eV;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.Da;
import com.bytedance.sdk.component.adexpress.vDE.EM;
import com.bytedance.sdk.component.adexpress.vDE.PLq;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.component.utils.Bm;
import com.bytedance.sdk.component.utils.vDE;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public abstract class Is implements com.bytedance.sdk.component.adexpress.Is, com.bytedance.sdk.component.adexpress.theme.Is, EM<rJU>, PLq {
    private int Bm;
    private String Da;
    protected rJU EM;
    protected boolean Eq;
    protected JSONObject Is;
    private Da PLq;
    private String VH;
    private Context bTR;
    private vZ eAq;
    protected int eV = 8;
    private volatile bTR nO;
    protected AtomicBoolean rJU = new AtomicBoolean(false);
    private boolean sWS = false;
    protected boolean vDE = false;
    private boolean vZ;

    public Is(Context context, vZ vZVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.bTR = context;
        this.eAq = vZVar;
        this.Da = vZVar.EM();
        themeStatusBroadcastReceiver.Is(this);
        if (com.bytedance.sdk.component.adexpress.EM.vDE()) {
            eAq();
            return;
        }
        rJU vZ2 = vZ();
        this.EM = vZ2;
        if (vZ2 == null) {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.EM.Is() != null) {
                this.EM = new rJU(com.bytedance.sdk.component.adexpress.EM.Is());
                return;
            }
            return;
        }
        this.vDE = true;
        Log.d("WebViewRender", "initWebView: reuse WebView");
    }

    private void Bm() {
        if (this.eAq.iEF()) {
            eV.Is().vDE(this.EM);
        } else {
            eV.Is().Eq(this.EM);
        }
    }

    private void eAq() {
        if (this.bTR == null && com.bytedance.sdk.component.adexpress.EM.Is() != null) {
            this.bTR = com.bytedance.sdk.component.adexpress.EM.Is();
        }
        if (this.bTR != null) {
            rJU vZ2 = vZ();
            this.EM = vZ2;
            if (vZ2 == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.EM = new rJU(new MutableContextWrapper(this.bTR.getApplicationContext()));
                return;
            }
            this.vDE = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        }
    }

    private rJU vZ() {
        return this.eAq.iEF() ? eV.Is().Is(this.bTR, this.Da) : eV.Is().vDE(this.bTR, this.Da);
    }

    public void Da() {
        VH();
        Activity Is2 = vDE.Is((View) this.EM);
        if (Is2 != null) {
            this.Bm = vDE(Is2);
        }
    }

    public void EM() {
        if (!this.rJU.get()) {
            this.rJU.set(true);
            bTR();
            if (this.EM.getParent() != null) {
                ((ViewGroup) this.EM.getParent()).removeView(this.EM);
            }
            if (this.Eq) {
                Bm();
            } else {
                eV.Is().eV(this.EM);
            }
        }
    }

    public int Eq() {
        return 0;
    }

    public abstract void Is(int i);

    public vZ PLq() {
        return this.eAq;
    }

    public void VH() {
    }

    public abstract void bTR();

    public void nO() {
    }

    public void rJU() {
        if (Is() != null) {
            try {
                Is().getWebView().resumeTimers();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: vDE */
    public rJU eV() {
        return Is();
    }

    private int vDE(Activity activity) {
        return activity.hashCode();
    }

    public void Is(String str) {
        this.VH = str;
    }

    public rJU Is() {
        return this.EM;
    }

    public void vDE(boolean z) {
        this.sWS = z;
    }

    public void Is(Da da) {
        this.PLq = da;
    }

    public void Is(bTR btr) {
        String str;
        this.nO = btr;
        boolean z = false;
        if (Is() == null || Is().getWebView() == null) {
            bTR btr2 = this.nO;
            StringBuilder sb = new StringBuilder("SSWebview null is ");
            if (Is() == null) {
                z = true;
            }
            sb.append(z);
            sb.append(" or Webview is null");
            btr2.Is(102, sb.toString());
        } else if (TextUtils.isEmpty(this.VH)) {
            this.nO.Is(102, "url is empty");
        } else {
            if (!this.eAq.iEF()) {
                if (!this.sWS && !com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Is(this.Is)) {
                    bTR btr3 = this.nO;
                    StringBuilder sb2 = new StringBuilder("data null is ");
                    if (this.Is == null) {
                        z = true;
                    }
                    sb2.append(z);
                    btr3.Is(103, sb2.toString());
                    return;
                } else if (this.sWS && !com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Eq(this.Is)) {
                    bTR btr4 = this.nO;
                    StringBuilder sb3 = new StringBuilder("choice ad data null is ");
                    if (this.Is == null) {
                        z = true;
                    }
                    sb3.append(z);
                    btr4.Is(103, sb3.toString());
                    return;
                }
            } else if (Eq() == 9 && !com.bytedance.sdk.component.adexpress.Is.vDE.vDE.vDE(this.Is)) {
                bTR btr5 = this.nO;
                StringBuilder sb4 = new StringBuilder("data null is ");
                if (this.Is == null) {
                    z = true;
                }
                sb4.append(z);
                btr5.Is(103, sb4.toString());
                return;
            }
            this.eAq.eV().Is(this.vDE);
            if (this.vDE) {
                try {
                    int DaZ = this.eAq.DaZ();
                    if (!this.eAq.iEF() || DaZ != 1) {
                        str = "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();";
                    } else {
                        this.eAq.Eq();
                        str = "javascript:window.SDK_RESET_RENDER();" + ("window.SDK_INJECT_DATA=" + this.eAq.Eq() + ";") + "window.SDK_TRIGGER_RENDER();";
                    }
                    this.EM.uQ();
                    this.eAq.eV();
                    Bm.Is(this.EM.getWebView(), str);
                } catch (Exception e) {
                    eV.Is().eV(this.EM);
                    this.nO.Is(102, "load exception is " + e.getMessage());
                }
            } else {
                rJU Is2 = Is();
                Is2.uQ();
                this.eAq.eV();
                Is2.a_(this.VH);
            }
        }
    }

    public void Is(boolean z) {
        this.vZ = z;
    }

    public void Is(final com.bytedance.sdk.component.adexpress.vDE.Bm bm) {
        if (bm != null) {
            boolean Eq2 = bm.Eq();
            final float EM2 = (float) bm.EM();
            final float eV2 = (float) bm.eV();
            if (Eq() != 0 || (EM2 > 0.0f && eV2 > 0.0f)) {
                this.Eq = Eq2;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    Is(bm, EM2, eV2);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() {
                        public void run() {
                            Is.this.Is(bm, EM2, eV2);
                        }
                    });
                }
            } else if (this.nO != null) {
                bTR btr = this.nO;
                btr.Is(105, "width is " + EM2 + "height is " + eV2);
            }
        } else if (this.nO != null) {
            this.nO.Is(105, "renderResult is null");
        }
    }

    /* access modifiers changed from: private */
    public void Is(com.bytedance.sdk.component.adexpress.vDE.Bm bm, float f, float f2) {
        bm.PLq();
        boolean z = this.Eq;
        if (!z || this.vZ) {
            if (!z) {
                eV.Is().eV(this.EM);
            }
            Is(bm.PLq(), bm.nO());
            return;
        }
        Is(f, f2);
        Is(this.eV);
        if (this.nO != null) {
            this.nO.Is((View) Is(), bm);
        }
    }

    public void Is(View view, int i, Eq eq) {
        Da da = this.PLq;
        if (da != null) {
            da.Is(view, i, eq);
        }
    }

    private void Is(float f, float f2) {
        this.eAq.eV().eV();
        if (Eq() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) Is().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            Is().setLayoutParams(layoutParams);
            return;
        }
        int Is2 = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.bTR, f);
        int Is3 = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.bTR, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) Is().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(Is2, Is3);
        }
        layoutParams2.width = Is2;
        layoutParams2.height = Is3;
        Is().setLayoutParams(layoutParams2);
    }

    private void Is(int i, String str) {
        if (this.nO != null) {
            this.nO.Is(i, str);
        }
    }

    public void Is(Activity activity) {
        if (this.Bm != 0 && activity != null && activity.hashCode() == this.Bm) {
            EM();
            nO();
        }
    }

    public void Is(JSONObject jSONObject) {
        this.Is = jSONObject;
    }
}
