package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.Is.vDE.eV;
import com.bytedance.sdk.component.adexpress.Is.vDE.vDE;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.Is.Bm;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.settings.PLq;
import com.bytedance.sdk.openadsdk.core.settings.TTSdkSettings;
import com.bytedance.sdk.openadsdk.core.settings.eAq;
import com.bytedance.sdk.openadsdk.core.settings.eV;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.logging.type.LogSeverity;
import com.ironsource.e4;
import com.ironsource.m5;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class vZ implements PLq.Is, rJU {
    public static String EM = "";
    public static final String Eq = String.join("_", new CharSequence[]{"bus_con", sp.DaZ(), sp.Xfp(), "alpha"});
    public static final String Is = String.join("_", new CharSequence[]{"bus_con_collect", sp.DaZ()});
    private static final Da PLq = new Da("TemplateReInitTask") {
        public void run() {
            eV.vDE().VH();
            eV.vDE().vDE(false);
            vDE.vDE();
            eV.vDE().Eq();
        }
    };
    /* access modifiers changed from: private */
    public static final String VH = sp.ID();
    /* access modifiers changed from: private */
    public static boolean eAq = false;
    public static String eV = "IABTCF_TCString";
    private static final Da feP = new Da();
    static final ConcurrentHashMap<String, Integer> rJU = new ConcurrentHashMap<>();
    public static final String vDE = String.join("_", new CharSequence[]{"bus_con", sp.DaZ(), sp.Xfp(), e4.f});
    /* access modifiers changed from: private */
    public static final ConcurrentLinkedQueue<eAq.Is> ySz = new ConcurrentLinkedQueue<>();
    /* access modifiers changed from: private */
    public final nO Bm;
    eV.vDE<Bm> Da;
    private final Set<String> DaZ;
    private boolean Dv;
    private final BroadcastReceiver HO;
    /* access modifiers changed from: private */
    public int ID;
    private final eV.vDE<Set<String>> SSI;
    private final eV.vDE<Map<String, Integer>> Xfp;
    private volatile boolean YWK;
    final eV.vDE<ConcurrentHashMap<String, Integer>> bTR;
    private eV.vDE<JSONObject> hi;
    private final Runnable iEF;
    private Set<String> nO;
    private final AtomicBoolean sWS;
    /* access modifiers changed from: private */
    public int uQ;
    private final Is vZ;

    public static final class Is {
        static final vZ Is = new vZ();
    }

    @Nullable
    private static SharedPreferences EM(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    private static int Eq(boolean z) {
        return z ? 20 : 5;
    }

    private String Kc() {
        return this.Bm.Is("force_language", "");
    }

    public static rJU eC() {
        if (uQ.Is() != null) {
            return Is.Is;
        }
        IllegalStateException illegalStateException = new IllegalStateException("context is null");
        Log.e("TTAD.SdkSettings", "context is null", illegalStateException);
        ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
        return feP;
    }

    private Set<String> mZS() {
        return (Set) this.Bm.Is("perf_con_applog_send", this.DaZ, this.SSI);
    }

    public static void ob() {
        Context Is2;
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq() && (Is2 = uQ.Is()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(Is2.getPackageName());
                intent.setAction("_dataChanged");
                Is2.sendBroadcast(intent);
            } catch (Throwable th) {
                ySz.Is("TTAD.SdkSettings", "", th);
            }
        }
    }

    public static boolean rmy() {
        return eAq;
    }

    public String AE() {
        return this.Bm.Is("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    public int Ayh() {
        return this.Bm.Is("vbtt", 5);
    }

    public int Bm() {
        mZS();
        return this.uQ;
    }

    public boolean CM() {
        return this.Bm.Is("perf_con_is_new_net_thread", 0) == 1;
    }

    public boolean Da() {
        return this.Bm.Is("if_both_open", 0) == 1;
    }

    public int DaZ() {
        int Is2 = this.Bm.Is("fetch_tpl_timeout_ctrl", (int) IronSourceError.ERROR_CAPPING_VALIDATION_FAILED);
        return Is2 <= 0 ? IronSourceError.ERROR_CAPPING_VALIDATION_FAILED : Is2;
    }

    public int Dr() {
        int Is2 = this.Bm.Is("perf_con_webview_cache_count", 0);
        if (Is2 < 0) {
            return 0;
        }
        return Is2;
    }

    public String Dv() {
        return this.Bm.Is("ab_test_param", "");
    }

    public Set<String> Gj() {
        return (Set) this.Bm.Is("perf_con_drop2rt_skip_label_list", Collections.emptySet(), eV.vDE);
    }

    public int HO() {
        return this.Bm.Is(AppLovinMediationProvider.MAX, 50);
    }

    public int Hnc() {
        return this.Bm.Is("perf_con_thread_stack_size", 0);
    }

    public int ID() {
        return this.Bm.Is("loadedCallbackOpportunity", 0);
    }

    public int JB() {
        return this.Bm.Is("ivrv_downward", 0);
    }

    public String Jx() {
        return this.Bm.Is("dual_event_url", (String) null);
    }

    public int Ki() {
        int Is2 = this.Bm.Is("privacy_personalized_ad", Integer.MAX_VALUE);
        if (Is2 != Integer.MAX_VALUE) {
            return Is2;
        }
        int ySz2 = sp.ySz();
        if (ySz2 == 1 || ySz2 == 2) {
            return 2;
        }
        return ySz2 != 3 ? 0 : 1;
    }

    public int LD() {
        return this.Bm.Is("bus_con_behavior_count", (int) LogSeverity.NOTICE_VALUE);
    }

    public boolean Lv() {
        return this.Bm.Is("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    public JSONObject NGr() {
        return (JSONObject) this.Bm.Is("perf_con_thread_pool_config", new JSONObject(), this.hi);
    }

    public boolean OD() {
        return this.Bm.Is("bus_con_dislike_report_raw", false);
    }

    public int PLq() {
        return this.Bm.Is("splash_video_load_strategy", 0);
    }

    public int Pal() {
        int Is2 = this.Bm.Is("bus_con_auto_click_delay", (int) IronSourceError.ERROR_CAPPING_VALIDATION_FAILED);
        return Is2 <= 0 ? IronSourceError.ERROR_CAPPING_VALIDATION_FAILED : Is2;
    }

    public boolean RP() {
        return this.Bm.Is("bus_con_video_keep_screen_on", 1) == 1;
    }

    public int SFV() {
        int Is2 = this.Bm.Is("perf_con_webview_cache_count_v3", 0);
        if (Is2 < 0) {
            return 0;
        }
        return Is2;
    }

    public int SSI() {
        int Is2 = this.Bm.Is("fetch_tpl_second", 0);
        if (Is2 <= 0) {
            return 0;
        }
        return Is2;
    }

    public String Tf() {
        return this.Bm.Is("policy_url", "");
    }

    public JSONObject UJ() {
        return (JSONObject) this.Bm.Is("video_cache_config", null, eV.Is);
    }

    public boolean UYW() {
        return this.Bm.Is("privacy_debug_unlock", 1) != 0;
    }

    public String VH() {
        return this.Bm.Is("ab_test_version", "");
    }

    public boolean Vf() {
        int Is2 = this.Bm.Is("privacy_ad_enable", Integer.MAX_VALUE);
        if (Is2 == 1) {
            return true;
        }
        if (Is2 == 0) {
            return false;
        }
        int ySz2 = sp.ySz();
        return ySz2 == 1 || ySz2 == 2 || ySz2 == 3;
    }

    public String Xfp() {
        return this.Bm.Is("playableLoadH5Url", "");
    }

    public boolean Xr() {
        return this.Bm.Is("bus_con_url_check", 1) != 0;
    }

    public Set<String> YOp() {
        return (Set) this.Bm.Is("privacy_fields_allowed", Collections.emptySet(), eV.vDE);
    }

    public boolean YWK() {
        return this.Bm.Is("support_gzip", false);
    }

    public boolean ZFE() {
        return this.Bm.Is("perf_con_use_new_thread_pool", 0) == 1;
    }

    public String[] Zc() {
        try {
            Set<String> set = this.nO;
            if (set == null || set.size() == 0) {
                JSONArray jSONArray = new JSONArray(this.Bm.Is("gecko_hosts", (String) null));
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.nO.add(jSONArray.getString(i));
                    }
                }
                Set<String> Is2 = nO.Is(this.nO);
                this.nO = Is2;
                if (Is2 != null) {
                    if (Is2.size() == 0) {
                    }
                }
                return null;
            }
            return (String[]) this.nO.toArray(new String[0]);
        } catch (Throwable unused) {
        }
    }

    public String Zgl() {
        return this.Bm.Is(DublinCoreSchema.DEFAULT_XPATH_ID, "TX");
    }

    public String Zs() {
        return this.Bm.Is("target_region", "");
    }

    public String Zz() {
        return this.Bm.Is("bus_con_check_clz", "");
    }

    public String aW() {
        return this.Bm.Is("ads_url", "");
    }

    public void bTR() {
        this.Bm.Is().Is("tt_sdk_settings").Is("ab_test_param").Is();
    }

    public String by() {
        return this.Bm.Is("app_log_url", "");
    }

    public long cW() {
        return this.Bm.Is("perf_con_adlog_expire_time", 0);
    }

    public float cXu() {
        return this.Bm.Is(Eq, 1.0f);
    }

    public int cq() {
        return this.Bm.Is(vDE, 10000);
    }

    public Set<String> eAq() {
        return mZS();
    }

    @Nullable
    public JSONObject eV() {
        return (JSONObject) this.Bm.Is("digest", null, eV.Is);
    }

    public boolean fbV() {
        return this.Bm.Is("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    public long feP() {
        return this.Bm.Is(IronSourceConstants.EVENTS_DURATION, 10000);
    }

    public void hi() {
        String Kc = Kc();
        if (!TextUtils.isEmpty(Kc)) {
            if (Kc.equals("zh-Hant")) {
                com.bytedance.sdk.component.utils.eAq.Is(uQ.Is(), "zh", "tw");
            } else {
                com.bytedance.sdk.component.utils.eAq.Is(uQ.Is(), Kc, (String) null);
            }
            try {
                TTAdDislikeToast.onResourceUpdated();
            } catch (Throwable th) {
                ySz.Eq("TTAD.SdkSettings", th.getMessage());
            }
        }
    }

    public bTR iEF() {
        return (bTR) this.Bm.Is("insert_js_config", bTR.Is, new eV.vDE<bTR>() {
            /* renamed from: Is */
            public bTR vDE(String str) {
                return new bTR(str);
            }
        });
    }

    public String jT() {
        return this.Bm.Is("dyn_draw_engine_url", VH);
    }

    public int lc() {
        return this.Bm.Is("bus_con_send_log_type", 1);
    }

    public int mKm() {
        int Is2 = this.Bm.Is("bus_con_token_thread_count", 4);
        if (Is2 <= 0 || Is2 > 30) {
            return 4;
        }
        return Is2;
    }

    public int nO() {
        return this.Bm.Is("load_callback_strategy", 0);
    }

    public long nr() {
        return this.Bm.Is("last_req_time", 0);
    }

    public boolean oGK() {
        int Is2 = this.vZ.Is("perf_con_apm", 100);
        if (Is2 == 0) {
            return false;
        }
        return Is2 < 0 || Is2 >= 100 || Is2 > ((int) (Math.random() * 100.0d));
    }

    public void oS() {
        eV.Is Is2 = this.Bm.Is();
        Is2.Is("settings_url", "");
        Is2.Is();
    }

    public boolean pM() {
        if (!com.bytedance.sdk.component.adexpress.EM.vDE.Is(uQ.Is())) {
            return false;
        }
        return this.Bm.Is("support_rtl", false);
    }

    public boolean qE() {
        return this.Bm.Is("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    public boolean qd() {
        return this.Bm.Is("privacy_app_reg", true);
    }

    public boolean qeX() {
        return this.Bm.Is("read_video_from_cache", 1) == 1;
    }

    public long rJU() {
        return this.Bm.Is("data_time", 0);
    }

    public boolean rQ() {
        return this.Bm.Is("token_enable", 0) == 1;
    }

    public int sIi() {
        return this.Bm.Is("blank_detect_rate", 30);
    }

    public boolean sJ() {
        return this.Bm.Is(Is, false);
    }

    public boolean sO() {
        return this.YWK;
    }

    public boolean sWS() {
        return this.Bm.Is("allow_blind_mode_request_ad", false);
    }

    public Bm sY() {
        return (Bm) this.Bm.Is("perf_con_track_url_strategy", Bm.Is, this.Da);
    }

    public int sp() {
        return this.Bm.Is("isGdprUser", -1);
    }

    public long tm() {
        long Is2 = this.Bm.Is("req_inter_min", 600000);
        if (Is2 < 0 || Is2 > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            return 600000;
        }
        return Is2;
    }

    public boolean uQ() {
        return this.Bm.Is("ad_revenue_enable", true);
    }

    public int uiI() {
        return this.Bm.Is("perf_con_close_button_delay_check_time", -1);
    }

    public boolean vH() {
        return this.Bm.Is("bus_con_adshow_check_enable", true);
    }

    public boolean vNj() {
        return this.Bm.Is("global_rate", 1.0f) == 1.0f;
    }

    public String vW() {
        return this.Bm.Is("settings_url", "");
    }

    public int vZ() {
        mZS();
        return this.ID;
    }

    public void wt() {
        if (PLq.Is()) {
            com.bytedance.sdk.openadsdk.core.Bm.vDE().removeCallbacks(this.iEF);
            com.bytedance.sdk.openadsdk.core.Bm.vDE().postDelayed(this.iEF, tm());
        }
    }

    public boolean ySz() {
        return this.Bm.Is("landingpage_new_style", -1) == 1;
    }

    public int yy() {
        return this.Bm.Is("perf_con_drawable_code", 0);
    }

    public int zN(String str) {
        Integer num;
        Map map = (Map) this.Bm.Is("perf_con_applog_rate", null, this.Xfp);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    public boolean zcA() {
        return this.Bm.Is("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    private vZ() {
        this.nO = Collections.synchronizedSet(new HashSet());
        this.vZ = new Is();
        this.Bm = new nO(new eAq.Is() {
            public void Is() {
                eAq.Is[] isArr;
                boolean unused = vZ.eAq = true;
                if (vZ.ySz != null && vZ.ySz.size() != 0 && (isArr = (eAq.Is[]) vZ.ySz.toArray()) != null) {
                    for (eAq.Is Is2 : isArr) {
                        Is2.Is();
                    }
                }
            }

            public void vDE() {
                if (vZ.ySz != null && !vZ.ySz.isEmpty()) {
                    Iterator it2 = vZ.ySz.iterator();
                    while (it2.hasNext()) {
                        ((eAq.Is) it2.next()).vDE();
                    }
                }
            }
        });
        this.sWS = new AtomicBoolean(false);
        this.YWK = false;
        this.uQ = 5000;
        this.ID = 10;
        AnonymousClass9 r0 = new BroadcastReceiver() {
            /* access modifiers changed from: private */
            public final Runnable vDE = new Runnable() {
                public void run() {
                    jT.vDE((Da) new Da("LoadLocalData") {
                        public void run() {
                            try {
                                vZ.this.vDE();
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            };

            public void onReceive(Context context, final Intent intent) {
                if (intent != null) {
                    jT.vDE((Da) new Da("setting_receiver") {
                        public void run() {
                            String action = intent.getAction();
                            if ("_tryFetRemoDat".equals(action)) {
                                vZ.this.Is(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                            } else if ("_dataChanged".equals(action)) {
                                VH.Is().removeCallbacks(AnonymousClass9.this.vDE);
                                VH.Is().postDelayed(AnonymousClass9.this.vDE, 10000);
                            }
                        }
                    });
                }
            }
        };
        this.HO = r0;
        this.iEF = new Runnable() {
            public void run() {
                vZ.this.EM(2);
                vZ.this.wt();
            }
        };
        this.bTR = new eV.vDE<ConcurrentHashMap<String, Integer>>() {
            /* renamed from: Is */
            public ConcurrentHashMap<String, Integer> vDE(String str) {
                if (TextUtils.isEmpty(str)) {
                    return vZ.rJU;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        int optInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && optInt >= 0 && optInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(optInt));
                        }
                    }
                } catch (JSONException e) {
                    Log.i("TTAD.SdkSettings", e.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.Xfp = new eV.vDE<Map<String, Integer>>() {
            /* renamed from: Is */
            public Map<String, Integer> vDE(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap hashMap = new HashMap(jSONObject.length());
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int optInt = jSONObject.optInt(next, 100);
                            if (optInt < 0 || optInt > 100) {
                                hashMap.put(next, 100);
                            } else {
                                hashMap.put(next, Integer.valueOf(optInt));
                            }
                        }
                    }
                    return hashMap;
                } catch (Exception e) {
                    ySz.Eq(C3038OoooO.OooO0Oo(e, new StringBuilder("get applog rate from sp failed:")), new Object[0]);
                    return null;
                }
            }
        };
        this.DaZ = new HashSet();
        this.SSI = new eV.vDE<Set<String>>() {
            /* renamed from: Is */
            public Set<String> vDE(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int optInt = jSONObject.optInt("applog_count");
                        if (optInt >= 2 && optInt <= 100) {
                            int unused = vZ.this.ID = optInt;
                        }
                        int optInt2 = jSONObject.optInt("applog_interval");
                        if (optInt2 >= 100 && optInt2 <= 30000) {
                            int unused2 = vZ.this.uQ = optInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        Log.i("TTAD.SdkSettings", e.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList(new String[]{"click", m5.v, "insight_log", "mrc_show"})) : hashSet;
            }
        };
        this.hi = new eV.vDE<JSONObject>() {
            /* renamed from: Is */
            public JSONObject vDE(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    ySz.Eq("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.Da = new eV.vDE<Bm>() {
            /* renamed from: Is */
            public Bm vDE(String str) {
                Bm bm = new Bm();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    boolean z = false;
                    if (jSONObject.optInt("enable_strategy", 0) == 1) {
                        z = true;
                    }
                    bm.Is(z);
                    bm.Is(Is(jSONObject.optJSONObject("default")));
                    JSONObject optJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            bm.Is(next, Is(optJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return bm;
            }

            private Bm.Is Is(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new Bm.Is(jSONObject.optInt("retry_times", -1), jSONObject.optInt(SDKConstants.PARAM_A2U_TIME_INTERVAL, -1));
                }
                return null;
            }
        };
        try {
            Context Is2 = uQ.Is();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                Is2.registerReceiver(r0, intentFilter, 4);
            } else {
                Is2.registerReceiver(r0, intentFilter);
            }
        } catch (Exception e) {
            ySz.Is("TTAD.SdkSettings", "", e);
        }
    }

    public static String Eq(Context context) {
        SharedPreferences EM2;
        if (context == null || (EM2 = EM(context)) == null) {
            return "";
        }
        return EM2.getString(eV, "");
    }

    public int Da(String str) {
        if (str == null) {
            return 1500;
        }
        return SSI(str).YWK;
    }

    public boolean DaZ(String str) {
        return uQ.EM().SSI(str).sWS == 1;
    }

    public boolean Dv(String str) {
        return SSI(str).feP;
    }

    public int EM() {
        return this.Bm.Is("max_tpl_cnts", 100);
    }

    public int HO(String str) {
        return SSI(str).zN;
    }

    public int ID(String str) {
        return SSI(str).ySz;
    }

    public boolean PLq(String str) {
        try {
            return SSI(str).iEF != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @NonNull
    public vDE SSI(String str) {
        return Eq.Is(str);
    }

    public int VH(String str) {
        return SSI(str).PLq;
    }

    public int Xfp(String str) {
        return SSI(str).Tf;
    }

    public boolean YWK(String str) {
        if (str == null || DeviceUtils.nO(uQ.Is()) == 0 || SSI(str).vZ == 1) {
            return true;
        }
        return false;
    }

    public boolean aW(String str) {
        Set set;
        if (TextUtils.isEmpty(str) || (set = (Set) this.Bm.Is("token_adx_ids", Collections.emptySet(), eV.vDE)) == null || set.size() == 0) {
            return false;
        }
        return set.contains(str);
    }

    public boolean bTR(String str) {
        if (str == null || SSI(str).Bm == 1) {
            return true;
        }
        return false;
    }

    public int eAq(String str) {
        return SSI(String.valueOf(str)).Da;
    }

    public boolean eV(String str) {
        return SSI(str).bTR == 1;
    }

    public int feP(String str) {
        return SSI(str).hi;
    }

    public boolean iEF(String str) {
        return SSI(str).by;
    }

    public int nO(String str) {
        return SSI(str).eAq;
    }

    public int rJU(String str) {
        return SSI(str).ID;
    }

    public boolean sWS(String str) {
        return SSI(str).HO == 0;
    }

    public JSONObject uQ(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.Bm.Is("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", SSI(str).jT);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
            }
        } catch (JSONException e2) {
            e = e2;
            ySz.Eq("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
            return jSONObject;
        }
    }

    public int ySz(String str) {
        return SSI(str).SSI;
    }

    private static void vDE(int i, boolean z) {
        Context Is2 = uQ.Is();
        if (Is2 != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(Is2.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i);
                Is2.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public int Bm(String str) {
        return SSI(str).nO;
    }

    public boolean EM(String str) {
        int i = SSI(str).eV;
        if (i != 1) {
            return i == 2 && ID.Eq(uQ.Is()) != 0;
        }
        return ID.EM(uQ.Is());
    }

    public void Is() {
        try {
            Eq.Is();
            this.Bm.Eq();
            this.vZ.Eq();
            Context Is2 = uQ.Is();
            File file = new File(new File(Is2.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                Is2.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable unused) {
        }
    }

    public boolean vZ(String str) {
        return eAq(str) != 1;
    }

    public String Eq() {
        return this.Bm.Is("aes_key", "");
    }

    public boolean zN() {
        return this.Bm.vDE();
    }

    public boolean Eq(String str) {
        return SSI(str).aW;
    }

    public void EM(@TTSdkSettings.FETCH_REQUEST_SOURCE int i) {
        Is(i, false);
    }

    public int Eq(int i) {
        return SSI(String.valueOf(i)).VH;
    }

    public boolean hi(@NonNull String str) {
        Set set = (Set) this.Bm.Is("privacy_fields_allowed", Collections.emptySet(), eV.vDE);
        if (!set.isEmpty()) {
            return set.contains(str);
        }
        int ySz2 = sp.ySz();
        if (ySz2 != 1) {
            if (ySz2 == 2 || ySz2 == 3) {
                return "mcc".equals(str) || "mnc".equals(str);
            }
            return false;
        }
    }

    public static int vDE(Context context) {
        SharedPreferences EM2;
        if (context == null || (EM2 = EM(context)) == null) {
            return -2;
        }
        int i = EM2.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i2 = EM2.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
            return -2;
        }
        return EM2.getInt("IABTCF_gdprApplies", -1);
    }

    public void Is(JSONObject jSONObject, eV.Is is) {
        if (jSONObject != null && jSONObject.has("dyn_draw_engine_url")) {
            nO nOVar = this.Bm;
            String str = VH;
            String Is2 = nOVar.Is("dyn_draw_engine_url", str);
            final String optString = jSONObject.optString("dyn_draw_engine_url", str);
            if (!TextUtils.isEmpty(Is2) && !TextUtils.isEmpty(optString) && !optString.equals(Is2)) {
                com.bytedance.sdk.openadsdk.core.Bm.vDE().postDelayed(new Runnable() {
                    public void run() {
                        if (TextUtils.equals(vZ.this.Bm.Is("dyn_draw_engine_url", vZ.VH), optString)) {
                            com.bytedance.sdk.component.adexpress.Is.vDE.eV.vDE().Eq();
                        }
                    }
                }, 5000);
            }
            is.Is("dyn_draw_engine_url", optString);
        }
    }

    public synchronized void vDE() {
        SystemClock.elapsedRealtime();
        boolean z = !this.YWK;
        this.vZ.Is(this.YWK);
        this.Bm.Is(this.YWK);
        Eq.Is(z);
        this.YWK = true;
        SystemClock.elapsedRealtime();
        if (z) {
            com.bytedance.sdk.openadsdk.core.Bm.vDE().postDelayed(new Runnable() {
                public void run() {
                    if (PLq.Is()) {
                        vZ.this.EM(1);
                        vZ.this.wt();
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().vDE();
                }
            }, 1000);
        }
    }

    public int Is(String str) {
        if (str == null) {
            return 0;
        }
        return uQ.EM().SSI(str).Dv;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r5 = (java.lang.Integer) r0.get(r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int Is(java.lang.String r5, int r6) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.settings.nO r0 = r4.Bm
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r1 = rJU
            com.bytedance.sdk.openadsdk.core.settings.eV$vDE<java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer>> r2 = r4.bTR
            java.lang.String r3 = "perf_con_stats_rate"
            java.lang.Object r0 = r0.Is(r3, r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x002b
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x002b
            int r0 = r5.intValue()
            if (r0 < 0) goto L_0x002b
            int r0 = r5.intValue()
            r1 = 100
            if (r0 > r1) goto L_0x002b
            int r5 = r5.intValue()
            return r5
        L_0x002b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.vZ.Is(java.lang.String, int):int");
    }

    public void vDE(JSONObject jSONObject, eV.Is is) {
        if (jSONObject.has("is_gdpr_user")) {
            int i = -1;
            int optInt = jSONObject.optInt("is_gdpr_user", -1);
            if (optInt == -1 || optInt == 1 || optInt == 0) {
                i = optInt;
            }
            is.Is("isGdprUser", i);
        }
    }

    public int Is(String str, boolean z) {
        if (str == null) {
            return Eq(z);
        }
        int i = SSI(str).DaZ;
        return i != -1 ? i : Eq(z);
    }

    public boolean vDE(String str) {
        return SSI(str).Eq == 1;
    }

    public int Is(int i) {
        return SSI(String.valueOf(i)).JB;
    }

    public int vDE(int i) {
        return SSI(String.valueOf(i)).vDE;
    }

    public void Is(long j) {
        this.Bm.Is().Is("last_req_time", j).Is();
    }

    public void Is(@TTSdkSettings.FETCH_REQUEST_SOURCE int i, boolean z) {
        if (com.bytedance.sdk.openadsdk.core.Bm.eV() || i == 1 || i == 2) {
            try {
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.VH.vDE().EM())) {
                    if (this.Dv) {
                        this.Dv = false;
                        if (!z) {
                            z = true;
                        }
                    }
                    long nr = nr();
                    long currentTimeMillis = System.currentTimeMillis();
                    long tm = tm();
                    long j = currentTimeMillis - nr;
                    if (!z && j < tm) {
                        return;
                    }
                    if (!PLq.Is()) {
                        vDE(i, z);
                    } else if (this.sWS.compareAndSet(false, true)) {
                        jT.vDE((Da) new PLq(this, this.Bm, this.vZ));
                        com.bytedance.sdk.openadsdk.core.Bm.vDE().removeCallbacks(this.iEF);
                    }
                }
            } catch (Throwable th) {
                ApmHelper.reportCustomError("settings request error", "settings", th);
            }
        } else if (z) {
            this.Dv = true;
        }
    }

    public void Is(boolean z) {
        this.sWS.set(false);
        wt();
        if (z) {
            HashMap hashMap = new HashMap();
            Set<String> YOp = YOp();
            if (YOp != null && !YOp.isEmpty()) {
                hashMap.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, YOp);
            }
            String Bm2 = sp.Bm();
            if (!TextUtils.isEmpty(Bm2)) {
                hashMap.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, Bm2);
            }
            hashMap.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, Zs());
            com.bytedance.sdk.openadsdk.core.VH.vDE.vDE().Is((Map<String, Object>) hashMap);
            ob();
        }
    }

    public void Is(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.HO, intentFilter, 4);
            } else {
                context.registerReceiver(this.HO, intentFilter);
            }
        } catch (Exception e) {
            ySz.Is("TTAD.SdkSettings", "", e);
        }
        if (sO()) {
            EM(1);
            wt();
        }
    }

    public boolean Is(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene == PangleEncryptConstant.CryptDataScene.GET_ADS || cryptDataScene == PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            return this.Bm.Is("perf_con_crypt_V4_get_ad", false);
        }
        if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
            return this.Bm.Is("perf_con_crypt_V4_applog", false);
        }
        return this.Bm.Is("perf_con_crypt_V4", false);
    }

    public static void Is(eAq.Is is) {
        ConcurrentLinkedQueue<eAq.Is> concurrentLinkedQueue = ySz;
        if (!concurrentLinkedQueue.contains(is)) {
            concurrentLinkedQueue.add(is);
        }
    }
}
