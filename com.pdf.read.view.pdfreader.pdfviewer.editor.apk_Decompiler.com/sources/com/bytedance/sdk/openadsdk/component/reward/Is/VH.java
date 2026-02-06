package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.common.vDE;
import com.bytedance.sdk.openadsdk.core.eAq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.nO;
import com.bytedance.sdk.openadsdk.eAq.eV;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Bm;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.ySz.Da;
import com.bytedance.sdk.openadsdk.ySz.EM;
import com.bytedance.sdk.openadsdk.ySz.bTR;
import com.google.logging.type.LogSeverity;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.z8;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class VH implements Handler.Callback {
    private static final bTR.Is nO = new bTR.Is() {
    };
    /* access modifiers changed from: private */
    public final String Bm;
    private boolean Da = true;
    private boolean DaZ;
    /* access modifiers changed from: private */
    public nO Dv;
    long EM = 0;
    boolean Eq = false;
    private Da HO;
    private int ID = 1;
    protected final AtomicBoolean Is = new AtomicBoolean(false);
    private volatile boolean PLq;
    private boolean SSI;
    private boolean VH;
    private volatile boolean Xfp;
    /* access modifiers changed from: private */
    public final Handler YWK = new Handler(this);
    int bTR = 0;
    private final Activity eAq;
    int eV = 0;
    private HomeWatcherReceiver feP;
    private final eV hi = new eV() {
        public void Is() {
            if (!VH.this.sWS.Vf.isFinishing() && VH.this.sWS.vDE.EHB() && SSI.sWS(VH.this.sWS.vDE)) {
                VH.this.YWK.removeMessages(LogSeverity.EMERGENCY_VALUE);
                VH.this.YWK.sendMessage(VH.Is(1, 0));
            }
        }
    };
    private boolean iEF;
    int rJU = 0;
    /* access modifiers changed from: private */
    public final Is sWS;
    private uQ uQ;
    boolean vDE = false;
    /* access modifiers changed from: private */
    @NonNull
    public final feP vZ;
    /* access modifiers changed from: private */
    public boolean ySz = true;

    public VH(Is is) {
        this.sWS = is;
        this.eAq = is.Vf;
        this.Bm = is.eV;
        feP fep = is.vDE;
        this.vZ = fep;
        this.Da = SSI.bTR(fep);
    }

    private boolean HO() {
        if (this.Dv == null) {
            return false;
        }
        if (!this.vZ.EHB() || !SSI.uQ(this.vZ)) {
            this.Dv.Eq();
            return false;
        }
        this.Dv.vDE(this.vZ, this.ID);
        return true;
    }

    private void feP() {
        if (this.Da) {
            this.Dv = (nO) this.sWS.Ayh.findViewById(YWK.vAr);
        }
    }

    private String iEF() {
        String Xfp2 = uQ.EM().Xfp();
        if (TextUtils.isEmpty(Xfp2) || this.vZ.Ucx() == null) {
            return Xfp2;
        }
        String vDE2 = this.vZ.Ucx().vDE();
        double EM2 = this.vZ.Ucx().EM();
        int eV2 = this.vZ.Ucx().eV();
        String Is2 = (this.vZ.Kc() == null || TextUtils.isEmpty(this.vZ.Kc().Is())) ? "" : this.vZ.Kc().Is();
        String GVh = this.vZ.GVh();
        String Eq2 = this.vZ.Ucx().Eq();
        String Is3 = this.vZ.Ucx().Is();
        String vDE3 = this.vZ.Ucx().vDE();
        String qw = this.vZ.qw();
        StringBuilder sb = new StringBuilder("appname=");
        sb.append(URLEncoder.encode(vDE2));
        sb.append("&stars=");
        sb.append(EM2);
        sb.append("&comments=");
        sb.append(eV2);
        sb.append("&icon=");
        sb.append(URLEncoder.encode(Is2));
        sb.append("&downloading=true&id=");
        sb.append(URLEncoder.encode(GVh));
        sb.append("&packageName=");
        sb.append(URLEncoder.encode(Eq2));
        sb.append("&downloadUrl=");
        sb.append(URLEncoder.encode(Is3));
        sb.append("&name=");
        sb.append(URLEncoder.encode(vDE3));
        sb.append("&orientation=");
        sb.append(this.ID == 1 ? d9.h.D : d9.h.C);
        sb.append("&apptitle=");
        sb.append(URLEncoder.encode(qw));
        return Xfp2 + "?" + sb;
    }

    /* access modifiers changed from: private */
    @NonNull
    public static EM ySz() {
        String rJU2 = vDE.rJU();
        rJU2.getClass();
        char c = 65535;
        switch (rJU2.hashCode()) {
            case 1653:
                if (rJU2.equals("2g")) {
                    c = 0;
                    break;
                }
                break;
            case 1684:
                if (rJU2.equals(z8.a)) {
                    c = 1;
                    break;
                }
                break;
            case 1715:
                if (rJU2.equals("4g")) {
                    c = 2;
                    break;
                }
                break;
            case 1746:
                if (rJU2.equals("5g")) {
                    c = 3;
                    break;
                }
                break;
            case 3649301:
                if (rJU2.equals(z8.f5374b)) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return EM.TYPE_2G;
            case 1:
                return EM.TYPE_3G;
            case 2:
                return EM.TYPE_4G;
            case 3:
                return EM.TYPE_5G;
            case 4:
                return EM.TYPE_WIFI;
            default:
                return EM.TYPE_UNKNOWN;
        }
    }

    public eV Bm() {
        return this.hi;
    }

    public boolean Da() {
        return this.PLq;
    }

    public Da ID() {
        return this.HO;
    }

    public void PLq() {
        if (this.Da && this.HO != null && Ayh.EM((View) this.sWS.Tf.nO())) {
            this.HO.Eq(true);
        }
    }

    public int VH() {
        return this.rJU;
    }

    public boolean YWK() {
        return this.DaZ;
    }

    public void bTR() {
        if (this.Da && !this.Dv.isShown()) {
            nO nOVar = this.Dv;
            if (nOVar != null) {
                nOVar.vDE(this.vZ, this.ID);
                this.Dv.setProgress(this.sWS.Tf.nO() != null ? this.sWS.Tf.nO().getProgress() : 0);
            }
            Da da = this.HO;
            if (da != null) {
                da.vW();
            }
        }
    }

    public void eAq() {
        if (this.Da) {
            Da da = this.HO;
            if (da != null) {
                da.Eq(false);
            }
            this.YWK.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        }
    }

    public boolean handleMessage(Message message) {
        nO nOVar;
        uQ uQVar;
        int i = message.what;
        if (i == 900) {
            if (!this.PLq || !SSI.uQ(this.sWS.vDE)) {
                return true;
            }
            int i2 = message.arg1;
            if (i2 > 0) {
                this.sWS.jT.EM(true);
                int vDE2 = this.sWS.DaZ.vDE(i2);
                if (vDE2 == i2) {
                    this.sWS.jT.Is(String.valueOf(i2), (CharSequence) null);
                } else if (vDE2 > 0) {
                    this.sWS.jT.Is(String.valueOf(i2), String.format(iEF.Is(this.sWS.Vf.getApplicationContext(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(vDE2)}));
                } else if (!SSI.Da(this.vZ) || sWS()) {
                    this.sWS.Dv.set(true);
                    this.sWS.fbV.sWS();
                } else {
                    this.sWS.jT.Is(String.valueOf(i2), iEF.Is(this.sWS.Vf.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.sWS.jT.eV(true);
                }
                Message obtain = Message.obtain();
                obtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
                obtain.arg1 = i2 - 1;
                this.YWK.sendMessageDelayed(obtain, 1000);
                EM(i2);
            } else {
                if (!SSI.Da(this.vZ) || (SSI.HO(this.vZ) && this.sWS.DaZ.bTR())) {
                    this.sWS.jT.EM(false);
                    this.sWS.Dv.set(true);
                    this.sWS.fbV.sWS();
                } else {
                    this.sWS.jT.Eq();
                    this.sWS.jT.eV(true);
                }
                if (!this.VH) {
                    this.DaZ = true;
                }
            }
            this.sWS.Ki.Dv();
        } else if (i != 800 || ((nOVar = this.Dv) != null && (!nOVar.isShown() || this.Dv.EM()))) {
            return true;
        } else {
            JSONObject jSONObject = new JSONObject();
            long j = 0;
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i3 = message.arg2;
                if (i3 != 0) {
                    jSONObject.put("remove_loading_page_reason", i3);
                }
                String eAq2 = SSI.eAq(this.vZ);
                Is is = this.sWS;
                if (!(is == null || (uQVar = is.Tf) == null)) {
                    String DaZ2 = uQVar.DaZ();
                    if (!TextUtils.isEmpty(DaZ2)) {
                        eAq2 = DaZ2;
                    }
                }
                jSONObject.put("playable_url", eAq2);
                nO nOVar2 = this.Dv;
                if (nOVar2 != null) {
                    j = nOVar2.getDisplayDuration();
                }
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
            } catch (JSONException e) {
                ySz.Is("TTAD.RFPM", "handleMessage json error", e);
            }
            long j2 = j;
            Is is2 = this.sWS;
            Eq.Is(is2.vDE, is2.eV, "remove_loading_page", jSONObject, j2);
            this.YWK.removeMessages(LogSeverity.EMERGENCY_VALUE);
            if (!this.eAq.isFinishing()) {
                this.sWS.DaZ.eV();
            }
        }
        return true;
    }

    public int nO() {
        return this.eV;
    }

    public boolean sWS() {
        return this.Xfp;
    }

    public boolean uQ() {
        nO nOVar = this.Dv;
        return nOVar != null && nOVar.isShown();
    }

    public void vZ() {
        if (this.Da) {
            this.YWK.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            this.YWK.removeMessages(600);
        }
    }

    public void EM() {
        if (this.Da) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.feP = homeWatcherReceiver;
                homeWatcherReceiver.Is(new HomeWatcherReceiver.Is() {
                    public void Is() {
                        VH.this.Eq = true;
                    }

                    public void vDE() {
                        VH.this.Eq = true;
                    }
                });
                this.eAq.getApplicationContext().registerReceiver(this.feP, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public void Eq() {
        if (this.Da && !this.SSI) {
            this.SSI = true;
            Eq(false);
            Is(this.eAq.getApplicationContext());
            Da da = this.HO;
            if (da != null) {
                da.Zgl();
            }
            this.YWK.removeCallbacksAndMessages((Object) null);
        }
    }

    public void eV() {
        if (this.Da && this.EM <= 0) {
            this.EM = System.currentTimeMillis();
            Handler handler = this.YWK;
            handler.sendMessage(handler.obtainMessage(DescriptorProtos$Edition.EDITION_LEGACY_VALUE, VH(), 0));
            Eq(true);
        }
    }

    public void rJU() {
        Da da;
        Bm bm;
        if (this.Da) {
            if (!SSI.Da(this.vZ) && this.Dv.isShown() && (bm = this.sWS.mKm) != null) {
                bm.Is((long) (VH() * 1000));
            }
            if (SSI.ID(this.vZ) && this.Dv.isShown()) {
                Is is = this.sWS;
                is.Zgl.vDE(is.fbV);
            }
            nO nOVar = this.Dv;
            if (nOVar != null) {
                nOVar.Eq();
            }
            if (!this.Is.getAndSet(true)) {
                if (this.sWS.Tf.sp() && (da = this.HO) != null) {
                    da.Is(1);
                }
                if (SSI.bTR(this.vZ) && SSI.HO(this.vZ)) {
                    uQ uQVar = this.sWS.Tf;
                    if (uQVar == null || uQVar.sp()) {
                        Is is2 = this.sWS;
                        is2.Zgl.Is(is2.fbV);
                        return;
                    }
                    int i = !this.sWS.Tf.ID() ? 2 : 3;
                    Da da2 = this.HO;
                    if (da2 != null) {
                        da2.Is(i);
                    }
                    if (SSI.uQ(this.sWS.vDE)) {
                        Is is3 = this.sWS;
                        int i2 = is3.rJU;
                        feP fep = is3.vDE;
                        Is(i2, fep, fep.hD());
                        eV();
                        this.sWS.Ki.YWK();
                    }
                    this.sWS.Zgl.Is(false);
                    this.sWS.Tf.Zgl();
                    this.Xfp = true;
                    this.sWS.jT.Eq(false);
                    this.sWS.DaZ.eV(true);
                    this.sWS.sO = true;
                    if (SSI.ID(this.vZ)) {
                        this.YWK.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
                        this.sWS.jT.EM(false);
                        zN zNVar = this.sWS.qE;
                        if (zNVar != null) {
                            zNVar.removeMessages(1);
                            this.sWS.qE.sendEmptyMessageDelayed(600, 1000);
                        }
                    }
                    Da da3 = this.HO;
                    if (da3 != null) {
                        da3.Eq(true);
                    }
                }
            }
        }
    }

    public void vDE() {
        if (this.Da && !this.Is.getAndSet(true)) {
            this.uQ.jT();
            if (SSI.Da(this.vZ)) {
                this.uQ.bTR();
            }
        }
    }

    public static Message Is(int i, int i2) {
        Message obtain = Message.obtain();
        obtain.what = LogSeverity.EMERGENCY_VALUE;
        obtain.arg1 = i;
        if (i == 3) {
            obtain.arg2 = i2;
        }
        return obtain;
    }

    public void EM(int i) {
        this.eV = i - 1;
    }

    public void Is(int i) {
        if (this.Da) {
            if (i == 5) {
                this.VH = true;
                if (SSI.HO(this.vZ)) {
                    this.YWK.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
                    this.sWS.qE.sendEmptyMessage(600);
                }
            }
            this.YWK.sendMessage(Is(i, 0));
        }
    }

    public void eV(int i) {
        this.eV = i;
    }

    public void vDE(boolean z) {
        if (this.Da) {
            if (z) {
                try {
                    if (!TextUtils.isEmpty(this.uQ.DaZ()) && this.uQ.iEF() != 0) {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is(this.uQ.DaZ(), this.uQ.iEF(), this.uQ.Xfp());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z) {
                try {
                    if (!TextUtils.isEmpty(this.uQ.DaZ())) {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is().vDE(this.uQ.DaZ());
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void EM(boolean z) {
        Da da;
        if (this.Da && (da = this.HO) != null) {
            da.Eq(z);
        }
    }

    public void eV(boolean z) {
        Da da;
        if (this.Da && (da = this.HO) != null) {
            da.Is(z);
        }
    }

    public void Eq(boolean z) {
        if (this.Da) {
            this.PLq = z;
            if (!z) {
                this.YWK.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            }
        }
    }

    public void vDE(int i) {
        nO nOVar;
        if (this.Da && (nOVar = this.Dv) != null) {
            nOVar.setProgress(i);
        }
    }

    public int Eq(int i) {
        return this.bTR - (this.rJU - i);
    }

    public void Is() {
        if (this.Da && !this.iEF) {
            this.iEF = true;
            Is is = this.sWS;
            this.uQ = is.Tf;
            this.ID = is.SFV;
            feP();
            if (HO() && SSI.uQ(this.vZ) && SSI.sWS(this.vZ)) {
                Handler handler = this.YWK;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 2, SSI.Is(2)), SSI.Dv(this.vZ) * 1000);
            }
        }
    }

    public void Eq(String str) {
        Da da = this.HO;
        if (da != null && this.Da) {
            da.rJU(Is.Is().Is(this.vZ));
            this.HO.Da(str);
        }
    }

    public void vDE(String str) {
        Da da = this.HO;
        if (da != null) {
            if (this.Da) {
                da.rJU(Is.Is().Is(this.vZ));
                this.HO.VH(str);
            } else {
                return;
            }
        }
        if (sWS()) {
            this.sWS.Tf.eV(true);
            this.sWS.by.Is(true);
            this.sWS.sO = true;
        }
    }

    public void Is(final rJU rju, boolean z) {
        com.bytedance.sdk.component.Is.uQ vDE2;
        AnonymousClass4 r7;
        if (this.Da && SSI.bTR(this.vZ) && this.sWS.OD) {
            if (com.bytedance.sdk.openadsdk.core.VH.vDE().Dv()) {
                bTR.Is(nO);
            }
            AnonymousClass2 r1 = new com.bytedance.sdk.openadsdk.ySz.Is() {
                public void Is(int i, String str) {
                    super.Is(i, str);
                    if (VH.this.Dv != null && VH.this.Dv.isShown()) {
                        VH.this.YWK.sendMessage(VH.Is(3, SSI.Is(i)));
                    }
                }

                public void vDE() {
                    VH.this.sWS.Tf.eAq().Eq(true);
                    rJU rju = rju;
                    if (rju != null) {
                        rju.Is();
                    }
                }

                public EM Is() {
                    return VH.ySz();
                }

                public void Is(JSONObject jSONObject) {
                    Eq.vDE(VH.this.vZ, VH.this.Bm, "playable_track", jSONObject);
                }
            };
            AnonymousClass3 r72 = new com.bytedance.sdk.openadsdk.ySz.Eq() {
                public void Is(String str, JSONObject jSONObject) {
                    VH.this.sWS.Tf.eAq().Is(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.vZ.GVh());
                jSONObject.put("log_extra", this.vZ.TO());
                Da eV2 = Da.Is(uQ.Is(), this.sWS.Tf.nO().getWebView(), r72, r1).bTR(this.sWS.Tf.DaZ()).eV(vDE.Is(uQ.Is())).Is(vDE.Is()).Eq(jSONObject).Is("sdkEdition", vDE.Eq()).vDE(vDE.eV()).EM(vDE.EM()).EM(false).Is(z).Is(SSI.Dv(this.vZ)).vDE(SSI.Dv(this.vZ)).eV(SSI.uQ(this.vZ));
                this.HO = eV2;
                if (eV2 == null) {
                    r7 = new com.bytedance.sdk.openadsdk.sWS.vDE() {
                        public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("PlayablePlugin_init").vDE(jSONObject.toString());
                        }
                    };
                    com.bytedance.sdk.openadsdk.sWS.Eq.Is("PlayablePlugin_init", false, (com.bytedance.sdk.openadsdk.sWS.vDE) r7);
                }
            } catch (Exception unused) {
                if (this.HO == null) {
                    r7 = new com.bytedance.sdk.openadsdk.sWS.vDE() {
                        public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("PlayablePlugin_init").vDE(jSONObject.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.HO == null) {
                    com.bytedance.sdk.openadsdk.sWS.Eq.Is("PlayablePlugin_init", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                        public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("PlayablePlugin_init").vDE(jSONObject.toString());
                        }
                    });
                }
                throw th;
            }
            if (this.HO != null && !TextUtils.isEmpty(SSI.PLq(this.vZ))) {
                this.HO.Eq(SSI.PLq(this.vZ));
            }
            Da da = this.HO;
            if (da != null) {
                Set<String> PLq2 = da.PLq();
                final WeakReference weakReference = new WeakReference(this.HO);
                for (String next : PLq2) {
                    if (!"subscribe_app_ad".equals(next) && !"adInfo".equals(next) && !"webview_time_track".equals(next) && !"download_app_ad".equals(next) && (vDE2 = this.sWS.Tf.eAq().vDE()) != null) {
                        vDE2.Is(next, (com.bytedance.sdk.component.Is.eV<?, ?>) new com.bytedance.sdk.component.Is.eV<JSONObject, JSONObject>() {
                            public JSONObject Is(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.Is.rJU rju) {
                                try {
                                    Da da = (Da) weakReference.get();
                                    if (da == null) {
                                        return null;
                                    }
                                    return da.EM(Is(), jSONObject);
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void rJU(boolean z) {
        if (this.Da && z && !this.sWS.DaZ.bTR()) {
            Da da = this.HO;
            if (da != null) {
                da.Is(1);
            }
            boolean uQ2 = SSI.uQ(this.vZ);
            if ((uQ2 || SSI.HO(this.vZ)) && this.vZ.EHB() && !SSI.sWS(this.vZ)) {
                Handler handler = this.YWK;
                handler.sendMessageDelayed(handler.obtainMessage(LogSeverity.EMERGENCY_VALUE, 0, 0), 1000);
            }
            if (uQ2) {
                this.sWS.DaZ.Da();
                this.sWS.Tf.vDE(true);
                this.sWS.Tf.Eq(true);
                Eq.Is(System.currentTimeMillis(), this.sWS.vDE, this.Bm, "py_loading_success");
            }
        }
    }

    public void Is(DownloadListener downloadListener) {
        com.bytedance.sdk.component.VH.rJU PLq2;
        if (this.Da && (PLq2 = this.uQ.PLq()) != null) {
            String iEF2 = iEF();
            if (!TextUtils.isEmpty(iEF2)) {
                PLq2.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.Is.eV(this.eAq, this.uQ.vZ(), this.vZ.GVh(), (PLq) null, false) {
                    public void onPageFinished(WebView webView, String str) {
                        if (VH.this.ySz) {
                            Eq.Is(System.currentTimeMillis(), VH.this.vZ, VH.this.Bm, "loading_h5_success");
                        }
                        super.onPageFinished(webView, str);
                    }

                    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView, webResourceRequest, webResourceError);
                        boolean unused = VH.this.ySz = false;
                    }

                    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                        boolean unused = VH.this.ySz = false;
                    }

                    public void onReceivedError(WebView webView, int i, String str, String str2) {
                        super.onReceivedError(webView, i, str, str2);
                        boolean unused = VH.this.ySz = false;
                    }
                });
                PLq2.a_(iEF2);
                PLq2.setDisplayZoomControls(false);
                PLq2.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.uQ.vZ(), this.uQ.Bm()));
                PLq2.setDownloadListener(downloadListener);
            }
        }
    }

    public void Is(boolean z) {
        if (this.Da && z) {
            this.uQ.nO().setDomStorageEnabled(true);
        }
    }

    private void Is(Context context) {
        if (this.Da) {
            try {
                this.feP.Is((HomeWatcherReceiver.Is) null);
                context.getApplicationContext().unregisterReceiver(this.feP);
            } catch (Throwable unused) {
            }
        }
    }

    public void Is(String str) {
        if (this.Da && this.Eq) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.EM);
            } catch (JSONException e) {
                ySz.Is("TTAD.RFPM", "sendPlayableEvent error", e);
            }
            Eq.vDE(this.vZ, this.Bm, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.Eq = false;
            }
        }
    }

    public void Is(JSONObject jSONObject) {
        if (this.Da && jSONObject != null) {
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - this.EM);
            } catch (JSONException e) {
                ySz.Is("TTAD.RFPM", "endShow json error", e);
            }
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.eV eVVar) {
        nO nOVar;
        if (this.Da && (nOVar = this.Dv) != null && nOVar.getDownloadButton() != null) {
            if (SSI.uQ(this.vZ) || SSI.HO(this.vZ)) {
                this.Dv.getDownloadButton().setOnClickListener(eVVar);
                this.Dv.getDownloadButton().setOnTouchListener(eVVar);
            }
        }
    }

    public void Is(int i, feP fep, boolean z) {
        if (this.Da && fep != null) {
            this.rJU = fep.YC();
            this.bTR = uQ.EM().Is(String.valueOf(i), z);
        }
    }

    public void Is(int i, String str, String str2) {
        if (this.Da) {
            try {
                Da da = this.HO;
                if (da != null) {
                    da.rJU(Is.Is().Is(this.vZ));
                    this.HO.Is(i, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void Is(boolean z, String str, int i) {
        if (this.Da) {
            try {
                Da da = this.HO;
                if (da != null) {
                    da.rJU(Is.Is().Is(this.vZ));
                    this.HO.Is(z, str, i);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void Is(long j) {
        if (this.Da) {
            Message obtain = Message.obtain();
            obtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            obtain.arg1 = nO();
            this.YWK.sendMessageDelayed(obtain, j);
        }
    }
}
