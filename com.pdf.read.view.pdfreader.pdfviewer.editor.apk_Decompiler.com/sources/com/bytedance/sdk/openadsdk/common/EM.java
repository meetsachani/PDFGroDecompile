package com.bytedance.sdk.openadsdk.common;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.VH.vDE;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class EM implements zN.Is {
    /* access modifiers changed from: private */
    public boolean Bm;
    private float Da;
    private int Dv;
    private final rJU EM;
    private WebView Eq;
    private long ID = -1;
    /* access modifiers changed from: private */
    public final feP Is;
    /* access modifiers changed from: private */
    public final AtomicBoolean PLq = new AtomicBoolean(false);
    private int VH;
    private boolean YWK;
    private final Handler bTR = new zN(Bm.vDE().getLooper(), this);
    private Pattern eAq = null;
    /* access modifiers changed from: private */
    public Eq eV;
    /* access modifiers changed from: private */
    public long nO;
    /* access modifiers changed from: private */
    public String rJU = "landingpage";
    /* access modifiers changed from: private */
    public long sWS;
    private final List<Integer> uQ;
    private final boolean vDE;
    /* access modifiers changed from: private */
    public int vZ;
    /* access modifiers changed from: private */
    public String ySz;

    public EM(feP fep, rJU rju, String str, boolean z) {
        this.Is = fep;
        this.EM = rju;
        this.vDE = z;
        this.uQ = new ArrayList();
        vDE();
    }

    private void Da() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.ID);
            jSONObject.put("loading_show_timestamp", this.sWS);
            WebView webView = this.Eq;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        Eq.vDE(this.Is, this.rJU, jSONObject);
    }

    private void EM() {
        Handler handler = this.bTR;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
    }

    private int bTR() {
        try {
            return this.Eq.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public void eV() {
        this.Bm = false;
        if (!this.PLq.getAndSet(true)) {
            this.nO = SystemClock.elapsedRealtime();
            this.sWS = System.currentTimeMillis();
            Da();
            if (this.eV != null) {
                WebView webView = this.Eq;
                if (webView != null) {
                    this.ySz = webView.getUrl();
                }
                this.eV.setVisibility(0);
                this.eV.Is(this.Is);
                this.eV.Is();
                this.eV.setAlpha(this.Da);
                this.eV.setOnTouchListener(new View.OnTouchListener() {
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        return true;
                    }
                });
                EM();
                Eq();
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean rJU() {
        return bTR() > 0 && !this.PLq.get();
    }

    private void vDE() {
        rJU rju = this.EM;
        if (rju != null) {
            this.Eq = rju.getWebView();
            View arbitrageLoadingView = this.EM.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof Eq) {
                this.eV = (Eq) arbitrageLoadingView;
            }
        }
        this.VH = vZ.eC().cq();
        this.Da = vZ.eC().cXu();
    }

    public void Eq(WebView webView, String str, boolean z) {
        this.uQ.clear();
        this.YWK = z;
        if (z) {
            this.Bm = true;
        }
        this.Dv = bTR();
    }

    public void Is(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.rJU = str;
        }
    }

    public void Is(WebView webView, String str, boolean z) {
        if (z && rJU()) {
            Is();
        }
    }

    private void Eq() {
        Handler handler = this.bTR;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, (long) this.VH);
        }
    }

    public void Is(WebView webView, String str) {
        feP fep = this.Is;
        if (fep != null && vDE.Is(fep.Dv().vDE(), str)) {
            this.vZ++;
            VH.vDE().post(new Runnable() {
                public void run() {
                    if (EM.this.rJU()) {
                        EM.this.Is();
                    }
                }
            });
        }
    }

    public void vDE(WebView webView, String str, boolean z) {
        if (z && this.eV != null) {
            Is(1);
        }
    }

    public void Is(WebView webView, int i) {
        Eq eq = this.eV;
        if (eq != null) {
            eq.Is(i);
        }
        if (this.YWK) {
            if (Is(i, 30)) {
                Is(30, webView);
            }
            if (Is(i, 50)) {
                Is(50, webView);
            }
            if (Is(i, 70)) {
                Is(70, webView);
            }
        }
        if (this.eV != null && i == 100) {
            Is(1);
        }
    }

    public void Is() {
        if (jT.rJU()) {
            eV();
        } else {
            VH.vDE().post(new Runnable() {
                public void run() {
                    EM.this.eV();
                }
            });
        }
    }

    private void Is(final int i) {
        WebView webView = this.Eq;
        if (webView != null && i == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.ySz)) {
                return;
            }
        }
        VH.vDE().post(new Runnable() {
            public void run() {
                if (EM.this.eV != null) {
                    EM.this.PLq.set(false);
                    EM.this.eV.Is(EM.this.Is, EM.this.rJU, i, EM.this.ySz, EM.this.nO, EM.this.Bm, EM.this.vZ, EM.this.sWS);
                    int unused = EM.this.vZ = 0;
                }
            }
        });
        EM();
    }

    public void Is(Message message) {
        if (message.what == 1) {
            Is(0);
        }
    }

    public void Is(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.ID = SystemClock.elapsedRealtime();
        }
    }

    private boolean Is(int i, int i2) {
        if (i < i2 || this.uQ.contains(Integer.valueOf(i2)) || this.Dv < 2) {
            return false;
        }
        this.uQ.add(Integer.valueOf(i2));
        return true;
    }

    private void Is(int i, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        Eq.Eq(this.Is, this.rJU, jSONObject);
    }
}
