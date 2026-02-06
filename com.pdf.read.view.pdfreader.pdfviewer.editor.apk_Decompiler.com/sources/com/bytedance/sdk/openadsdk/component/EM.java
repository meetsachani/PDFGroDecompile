package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.Is.EM.vDE;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.aidl.Is;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.aW;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class EM extends PAGAppOpenAd {
    private boolean Da;
    /* access modifiers changed from: private */
    public vDE EM;
    /* access modifiers changed from: private */
    public final AdSlot Eq;
    /* access modifiers changed from: private */
    public final Context Is;
    private boolean VH;
    private final boolean bTR;
    private final AtomicBoolean eV = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final String rJU;
    /* access modifiers changed from: private */
    public final feP vDE;

    public EM(Context context, @NonNull feP fep, boolean z, AdSlot adSlot) {
        this.Is = context;
        this.vDE = fep;
        this.bTR = z;
        this.rJU = Xfp.Is();
        this.Eq = adSlot;
    }

    public Object getExtraInfo(String str) {
        feP fep = this.vDE;
        if (fep == null || fep.XLR() == null) {
            return null;
        }
        try {
            return this.vDE.XLR().get(str);
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        feP fep = this.vDE;
        if (fep != null) {
            return fep.XLR();
        }
        return null;
    }

    public void loss(Double d, String str, String str2) {
        if (!this.VH) {
            aW.Is(this.vDE, d, str, str2);
            this.VH = true;
        }
    }

    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.EM = new eV(pAGAppOpenAdInteractionCallback);
        Is();
    }

    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.EM = new eV(pAGAppOpenAdInteractionListener);
        Is();
    }

    public void show(Activity activity) {
        int i;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        int i2 = 1;
        if (!this.eV.getAndSet(true)) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                IPMiBroadcastReceiver.Is(this.Is, this.vDE);
                Context context = activity != null ? activity : this.Is;
                if (context == null) {
                    context = uQ.Is();
                }
                try {
                    i = activity.getWindowManager().getDefaultDisplay().getRotation();
                } catch (Exception unused) {
                    i = 0;
                }
                Intent intent = new Intent(context, TTAppOpenAdActivity.class);
                intent.putExtra("orientation_angle", i);
                if (!this.bTR) {
                    i2 = 2;
                }
                intent.putExtra(FirebaseAnalytics.Param.AD_SOURCE, i2);
                if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.vDE.FWH().toString());
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.rJU);
                } else {
                    DaZ.Is().eV();
                    intent.putExtra("meta_index", DaZ.Is().Is(this.vDE));
                    DaZ.Is().Is(this.EM);
                    this.EM = null;
                }
                intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                com.bytedance.sdk.component.utils.vDE.Is(context, intent, new vDE.C0060vDE() {
                    public void Is() {
                    }

                    public void Is(Throwable th) {
                    }
                });
                Bm.vDE().post(new Runnable() {
                    public void run() {
                        if (EM.this.Eq != null) {
                            try {
                                if (vZ.eC().Xfp(EM.this.Eq.getCodeId()) == 1 && !feP.bTR(EM.this.vDE) && !EM.this.vDE.ij()) {
                                    rJU Is2 = rJU.Is(EM.this.Is);
                                    Is2.bTR(Integer.parseInt(EM.this.Eq.getCodeId()));
                                    Is2.Is(EM.this.Eq);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
    }

    public void win(Double d) {
        if (!this.Da) {
            aW.Is(this.vDE, d);
            this.Da = true;
        }
    }

    private void Is() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            jT.Eq(new Da("AppOpenAd_registerMultiProcessListener") {
                public void run() {
                    IListenerManager asInterface;
                    Is Is2 = Is.Is();
                    if (EM.this.EM != null && (asInterface = IListenerManager.Stub.asInterface(Is2.Is(7))) != null) {
                        try {
                            asInterface.registerAppOpenAdListener(EM.this.rJU, new com.bytedance.sdk.openadsdk.multipro.aidl.vDE.Is(EM.this.EM));
                            com.bytedance.sdk.openadsdk.Is.EM.vDE unused = EM.this.EM = null;
                        } catch (RemoteException e) {
                            ySz.Eq("TTAppOpenAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }
}
