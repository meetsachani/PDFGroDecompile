package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.sWS.Eq.Is;
import com.bytedance.sdk.openadsdk.sWS.Is.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000oOoO.C1663OooOOO0;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;
import org.json.JSONObject;

public class AdActAction {
    /* access modifiers changed from: private */
    public long Bm = 0;
    /* access modifiers changed from: private */
    public ActServiceConnection Da;
    private String EM;
    /* access modifiers changed from: private */
    public feP Eq;
    private C1669eyd3OXAZgV ID = new PAGCustomTabsCallback();
    public C1663OooOOO0 Is = new PAGEngagementSignalsCallback();
    /* access modifiers changed from: private */
    public boolean PLq = false;
    /* access modifiers changed from: private */
    public boolean VH = false;
    private BindCustomTabsServiceCallback YWK;
    /* access modifiers changed from: private */
    public C1662OooOO0o bTR;
    /* access modifiers changed from: private */
    public boolean eAq = false;
    /* access modifiers changed from: private */
    public String eV;
    /* access modifiers changed from: private */
    public boolean nO = false;
    /* access modifiers changed from: private */
    public C1653OooO0O0 rJU = null;
    /* access modifiers changed from: private */
    public Long sWS;
    private vDE uQ = new vDE() {
        public void Is(final C1653OooO0O0 oooO0O0) {
            if (jT.rJU()) {
                AdActAction.this.Is(oooO0O0);
            } else {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        AdActAction.this.Is(oooO0O0);
                    }
                });
            }
        }

        public void Is() {
            C1653OooO0O0 unused = AdActAction.this.rJU = null;
            ActServiceConnection unused2 = AdActAction.this.Da = null;
            C1662OooOO0o unused3 = AdActAction.this.bTR = null;
        }
    };
    /* access modifiers changed from: private */
    public Context vDE;
    /* access modifiers changed from: private */
    public boolean vZ = false;

    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i, String str);

        void onBindSuccess(C1662OooOO0o oooOO0o);
    }

    public class PAGCustomTabsCallback extends C1669eyd3OXAZgV {
        public PAGCustomTabsCallback() {
        }

        public void onNavigationEvent(int i, @Nullable Bundle bundle) {
            if (i == 1) {
                Long unused = AdActAction.this.sWS = Long.valueOf(SystemClock.elapsedRealtime());
                if (!AdActAction.this.eAq && AdActAction.this.Eq != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("render_type", "h5");
                        jSONObject.putOpt("render_type_2", 0);
                        AdActAction.this.Is("load_start", jSONObject, 0);
                        boolean unused2 = AdActAction.this.eAq = true;
                    } catch (Throwable th) {
                        ySz.Eq("AdActAction", th.getMessage());
                    }
                }
            } else if (i != 2) {
                if (i != 3) {
                    if (i == 6) {
                        AdActAction.this.Is();
                        if (!AdActAction.this.vZ && AdActAction.this.Eq != null && !AdActAction.this.PLq && !AdActAction.this.nO && AdActAction.this.sWS != null) {
                            Eq.Is(AdActAction.this.Eq, sp.Is(AdActAction.this.Eq), SystemClock.elapsedRealtime() - AdActAction.this.sWS.longValue(), 0, 1);
                        }
                    }
                } else if (!AdActAction.this.PLq && AdActAction.this.Eq != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("render_type", "h5");
                        jSONObject2.putOpt("render_type_2", 0);
                        jSONObject2.put("url", AdActAction.this.eV);
                        jSONObject2.put("preload_h5_type", AdActAction.this.Eq.aW());
                        AdActAction.this.Is("load_fail", jSONObject2, 0);
                        boolean unused3 = AdActAction.this.PLq = true;
                    } catch (Throwable th2) {
                        ySz.Eq("AdActAction", th2.getMessage());
                    }
                }
            } else if (!AdActAction.this.nO && AdActAction.this.sWS != null && AdActAction.this.Eq != null) {
                long longValue = AdActAction.this.sWS.longValue() - SystemClock.elapsedRealtime();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("first_page", true);
                    jSONObject3.putOpt("render_type", "h5");
                    jSONObject3.putOpt("render_type_2", 0);
                    jSONObject3.put("url", AdActAction.this.eV);
                    jSONObject3.put("preload_h5_type", AdActAction.this.Eq.aW());
                    AdActAction.this.Is("load_finish", jSONObject3, longValue);
                    boolean unused4 = AdActAction.this.nO = true;
                } catch (Throwable th3) {
                    ySz.Eq("AdActAction", th3.getMessage());
                }
            }
        }
    }

    public class PAGEngagementSignalsCallback implements C1663OooOOO0 {
        public PAGEngagementSignalsCallback() {
        }

        public void onGreatestScrollPercentageIncreased(int i, @NonNull Bundle bundle) {
        }

        public void onSessionEnded(boolean z, @NonNull Bundle bundle) {
        }

        public void onVerticalScrollEvent(boolean z, @NonNull Bundle bundle) {
            long unused = AdActAction.this.Bm = System.currentTimeMillis();
            if (AdActAction.this.Eq != null && !AdActAction.this.VH) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", AdActAction.this.eV);
                    jSONObject.put("down_time", AdActAction.this.Bm);
                    long currentTimeMillis = System.currentTimeMillis();
                    jSONObject.put("up_time", currentTimeMillis);
                    Eq.vDE(AdActAction.this.Eq, "landingpage", "in_web_click", jSONObject, currentTimeMillis - AdActAction.this.Bm);
                } catch (Throwable th) {
                    ySz.Eq("AdActAction", th.getMessage());
                }
                if (!TextUtils.isEmpty(feP.Is(AdActAction.this.vDE, AdActAction.this.Eq))) {
                    Eq.Is("click", AdActAction.this.Eq, new nO.Is().vDE(AdActAction.this.Bm).Is(System.currentTimeMillis()).vDE(VH.vDE().Is() ? 1 : 2).Eq(Ayh.VH(AdActAction.this.vDE)).Is(Ayh.bTR(AdActAction.this.vDE)).vDE(Ayh.Da(AdActAction.this.vDE)).Is(), "landingpage", true, (Map<String, Object>) new HashMap(), 2);
                }
                boolean unused2 = AdActAction.this.VH = true;
            }
        }
    }

    public AdActAction(Context context, feP fep, String str, String str2) {
        this.vDE = context;
        this.Eq = fep;
        this.EM = str;
        this.eV = str2;
    }

    /* access modifiers changed from: private */
    public void Is(C1653OooO0O0 oooO0O0) {
        this.rJU = oooO0O0;
        this.bTR = oooO0O0.eyd3OXAZgV(this.ID);
        vDE Is2 = Is(9);
        try {
            C1662OooOO0o oooOO0o = this.bTR;
            Bundle bundle = Bundle.EMPTY;
            if (oooOO0o.BsUTWEAMAI(bundle)) {
                boolean OyIbF7L6XB = this.bTR.OyIbF7L6XB(this.Is, bundle);
                Is2.Eq(1);
                Is.Is(1);
                if (OyIbF7L6XB) {
                    Is2.EM(1);
                    Is.vDE(1);
                } else {
                    Is.vDE(0);
                }
            } else {
                Is2.Eq(0);
                Is.Is(0);
            }
            Eq.Is(Is2);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.YWK;
            if (bindCustomTabsServiceCallback != null) {
                bindCustomTabsServiceCallback.onBindSuccess(this.bTR);
            }
        } catch (Throwable th) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.YWK;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th.getMessage());
            }
        }
    }

    public void Is(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.YWK = bindCustomTabsServiceCallback;
        if (this.vDE != null && this.Eq != null) {
            try {
                Eq.Is(Is(8));
                String Is2 = Is.Is(this.vDE);
                if (Is2 != null) {
                    ActServiceConnection actServiceConnection = new ActServiceConnection(this.uQ);
                    this.Da = actServiceConnection;
                    C1653OooO0O0.HISPj7KHQ7(this.vDE, Is2, actServiceConnection);
                }
            } catch (Throwable th) {
                String message = th.getMessage();
                ySz.Eq("AdActAction", message);
                BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.YWK;
                if (bindCustomTabsServiceCallback2 != null) {
                    bindCustomTabsServiceCallback2.onBindFail(10, message);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is() {
        try {
            ActServiceConnection actServiceConnection = this.Da;
            if (actServiceConnection != null) {
                this.vDE.unbindService(actServiceConnection);
                this.rJU = null;
                this.bTR = null;
                this.Da = null;
            }
        } catch (Throwable th) {
            ySz.Eq("AdActAction", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void Is(String str, final JSONObject jSONObject, final long j) {
        if (this.Eq != null && !TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            feP fep = this.Eq;
            Eq.Is(currentTimeMillis, fep, sp.Is(fep), str, (Is) new Is() {
                public JSONObject Is() {
                    JSONObject jSONObject;
                    Throwable th;
                    try {
                        jSONObject.put("is_playable", SSI.vDE(AdActAction.this.Eq) ? 1 : 0);
                        jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().Is(AdActAction.this.Eq) ? 1 : 0);
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ad_extra_data", jSONObject.toString());
                            long j = j;
                            if (j > 0) {
                                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ySz.Eq("AdActAction", th.getMessage());
                            return jSONObject;
                        }
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        jSONObject = null;
                        th = th4;
                        ySz.Eq("AdActAction", th.getMessage());
                        return jSONObject;
                    }
                    return jSONObject;
                }
            });
        }
    }

    private vDE Is(int i) {
        vDE vde = new vDE();
        vde.Is(this.EM);
        vde.Is(this.Eq);
        vde.vDE(sp.Is(this.Eq));
        vde.Is(i);
        vde.Is(false);
        vde.vDE(8);
        return vde;
    }
}
