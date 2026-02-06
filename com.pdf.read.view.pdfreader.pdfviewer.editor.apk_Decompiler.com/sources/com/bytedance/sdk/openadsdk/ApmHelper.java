package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.CustomRequestHeader;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.HO;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.rJU;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.d9;
import com.ironsource.fl;
import com.ironsource.ne;
import com.ironsource.x4;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ApmHelper {
    /* access modifiers changed from: private */
    public static boolean EM = false;
    /* access modifiers changed from: private */
    public static String Eq = null;
    /* access modifiers changed from: private */
    public static volatile boolean Is = false;
    /* access modifiers changed from: private */
    public static Is bTR;
    /* access modifiers changed from: private */
    public static boolean eV = false;
    /* access modifiers changed from: private */
    public static vDE rJU;
    /* access modifiers changed from: private */
    public static final AtomicBoolean vDE = new AtomicBoolean(false);

    public static class Is {
        public final Throwable Eq;
        public final String Is;
        public final String vDE;

        public Is(String str, String str2, Throwable th) {
            this.Is = str;
            this.vDE = str2;
            this.Eq = th;
        }
    }

    public interface vDE {
        void Is(String str, String str2, Throwable th);
    }

    /* access modifiers changed from: private */
    public static Map<String, String> VH() {
        HashMap hashMap = new HashMap();
        feP Is2 = com.bytedance.sdk.openadsdk.utils.vDE.Is();
        if (Is2 != null) {
            hashMap.put("adType", String.valueOf(Is2.sYD()));
            hashMap.put(fl.f4760b, String.valueOf(Is2.RY()));
            hashMap.put(BidResponsedEx.KEY_CID, Is2.GVh());
            hashMap.put("reqId", Is2.EX());
            hashMap.put("rit", Is2.vW(x4.f));
            int mKm = Is2.mKm();
            if (Is2.Lv() != 2) {
                mKm = -1;
            }
            hashMap.put("render_type", String.valueOf(mKm));
        }
        return hashMap;
    }

    @NonNull
    public static Pair<String, String> generateRequestHeader() {
        String str = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            jSONObject.put("ipv6", EM.vDE("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, str));
            jSONObject.put(TtmlNode.TAG_REGION, uQ.EM().Zgl());
        } catch (JSONException unused) {
        }
        JSONObject encryptType4WithNoWrapBase64 = PangleEncryptManager.encryptType4WithNoWrapBase64(jSONObject, new HO(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        String str2 = "0";
        if (encryptType4WithNoWrapBase64 != null) {
            int optInt = encryptType4WithNoWrapBase64.optInt("cypher");
            if (optInt == 4) {
                str = encryptType4WithNoWrapBase64.optString("message");
                str2 = "4";
            } else if (optInt == 3) {
                str = encryptType4WithNoWrapBase64.optString("message");
                str2 = C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER;
            } else {
                str = jSONObject.toString();
            }
        }
        return new Pair<>(str2, str);
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (vDE.compareAndSet(false, true) && !Is) {
            jT.Is((Da) new Da("init-apm") {
                public void run() {
                    if (!ApmHelper.Is) {
                        rJU EM = uQ.EM();
                        boolean unused = ApmHelper.EM = EM.oGK();
                        String Bm = sp.Bm();
                        if (ApmHelper.EM && !TextUtils.isEmpty(Bm)) {
                            String unused2 = ApmHelper.Eq = initConfig.getAppId();
                            String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                            String Is2 = eAq.Is(context);
                            try {
                                Npth.setCrashWaitTime((long) com.bytedance.sdk.openadsdk.feP.Is.Is("apm_crash_wait_time", 10000));
                                Npth.enableLoopMonitor(false);
                                Npth.enableAnrInfo(false);
                                Npth.enableNativeDump(false);
                                Npth.enableActivityDump(false);
                                Npth.enableMessageDump(false);
                                MonitorCrash.setCustomRequestHeaderCallback(new CustomRequestHeader() {
                                    public void addRequestHeader(HttpURLConnection httpURLConnection) {
                                        Pair<String, String> generateRequestHeader = ApmHelper.generateRequestHeader();
                                        httpURLConnection.setRequestProperty("cypher", (String) generateRequestHeader.first);
                                        httpURLConnection.setRequestProperty("transfer-param", (String) generateRequestHeader.second);
                                        httpURLConnection.setRequestProperty("x-pangle-target-idc", uQ.EM().Zs());
                                    }
                                });
                                final MonitorCrash initSDK = MonitorCrash.initSDK(context, "10000001", 7304, BuildConfig.VERSION_NAME, strArr);
                                initSDK.setCustomDataCallback(new AttachUserData() {
                                    @Nullable
                                    public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                        Map<? extends String, ? extends String> Eq = ApmHelper.VH();
                                        if (Eq.containsKey("render_type")) {
                                            initSDK.addTags("render_type", (String) Eq.get("render_type"));
                                        } else {
                                            initSDK.addTags("render_type", "-2");
                                        }
                                        return Eq;
                                    }
                                });
                                if (EM.Lv()) {
                                    initSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "tt_ugen_layout.so"});
                                }
                                initSDK.config().setDeviceId(Is2);
                                initSDK.setReportUrl(Bm);
                                initSDK.addTags("host_appid", ApmHelper.Eq);
                                initSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                                vDE unused3 = ApmHelper.rJU = new vDE() {
                                    public void Is(String str, String str2, Throwable th) {
                                        initSDK.reportCustomErr(str, str2, th);
                                    }
                                };
                                boolean unused4 = ApmHelper.Is = true;
                                ApmHelper.Eq(Is2, Bm);
                                initSDK.registerCrashCallback(new ICrashCallback() {
                                    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
                                        if (!ApmHelper.eV) {
                                            ApmHelper.EM(crashType.getName());
                                        }
                                        boolean unused = ApmHelper.eV = true;
                                    }
                                }, CrashType.ALL);
                                Is rJU = ApmHelper.bTR;
                                Is unused5 = ApmHelper.bTR = null;
                                if (rJU != null) {
                                    ApmHelper.rJU.Is(rJU.Is, rJU.vDE, rJU.Eq);
                                }
                            } catch (Throwable unused6) {
                                boolean unused7 = ApmHelper.Is = false;
                            }
                        }
                    }
                    ApmHelper.vDE.set(false);
                }
            });
        }
    }

    public static boolean isIsInit() {
        return Is;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        vDE vde = rJU;
        if (vde != null) {
            vde.Is(str, str2, th);
        } else {
            bTR = new Is(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() {
        if (EM) {
            vDE(eAq.Is(uQ.Is()), sp.Bm());
        }
    }

    /* access modifiers changed from: private */
    public static void EM(final String str) {
        final feP Is2 = com.bytedance.sdk.openadsdk.utils.vDE.Is();
        if (Is2 != null) {
            String Is3 = sp.Is(Is2);
            if (!TextUtils.isEmpty(Is3)) {
                Eq.Is(System.currentTimeMillis(), Is2, Is3, "sdk_crash_info", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                    public JSONObject Is() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("type", str);
                            jSONObject2.put("material", com.bytedance.sdk.component.utils.Is.Is(Is2.FWH()).toString());
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    public static void Eq(String str, String str2) {
        vDE(str, str2);
    }

    private static JSONObject Eq(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", Eq);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put(ne.E, d9.d);
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put(fl.f4760b, "10000001");
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("apm_id", "20000001");
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e) {
            ySz.Eq("ApmHelper", e.getMessage());
        }
        return jSONObject;
    }

    private static void vDE(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            String OooO00o = OooOOO0.OooO00o("https://", str2, "/monitor/collect/c/session?version_code=7304&device_platform=android&aid=10000001");
            uQ.Eq().Is(Eq(str), OooO00o);
        }
    }
}
