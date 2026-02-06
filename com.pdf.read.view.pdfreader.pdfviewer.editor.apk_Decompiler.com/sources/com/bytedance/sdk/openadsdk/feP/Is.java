package com.bytedance.sdk.openadsdk.feP;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.HO.EM;
import com.bytedance.sdk.openadsdk.HO.Eq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.HO;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.VH.vDE;
import com.bytedance.sdk.openadsdk.core.settings.PLq;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.metadata.a;
import com.mbridge.msdk.foundation.download.Command;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private static volatile Eq Eq;
    public static final ConcurrentHashMap<String, Object> Is = new ConcurrentHashMap<>();
    public static String vDE;

    public static boolean EM() {
        return vDE() && Is("ad_load_and_render_opt", "sync_barrier_switch_opt", 0) == 1;
    }

    public static boolean Eq() {
        return vDE() && Is("ad_load_and_render_opt", "thread_switch_opt", 0) == 1;
    }

    public static Eq Is(final Context context, final String str) {
        if (Eq == null) {
            synchronized (Is.class) {
                try {
                    if (Eq == null) {
                        Eq eq = new Eq(new EM() {
                            public Handler EM() {
                                return Bm.vDE();
                            }

                            public String Eq() {
                                return "pag_adn_strategy_center";
                            }

                            public ExecutorService Is() {
                                return jT.eV();
                            }

                            public Map<String, String> bTR() {
                                HashMap hashMap = new HashMap();
                                hashMap.put(Command.HTTP_HEADER_USER_AGENT, sp.EM());
                                String vDE2 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
                                if (!vDE2.isEmpty()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("ipv6", vDE2);
                                    } catch (JSONException unused) {
                                    }
                                    JSONObject encryptType4 = PangleEncryptManager.encryptType4(jSONObject, new HO(PangleEncryptConstant.CryptDataScene.UNKNOWN));
                                    if (encryptType4 != null) {
                                        hashMap.put("transfer-param", encryptType4.optString("message"));
                                        if (encryptType4.optInt("cypher") == 4) {
                                            hashMap.put("cypher", "4");
                                        } else {
                                            hashMap.put("cypher", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
                                        }
                                    }
                                }
                                try {
                                    hashMap.put("x-pangle-target-idc", vZ.eC().Zs());
                                } catch (Throwable unused2) {
                                }
                                return hashMap;
                            }

                            public String eV() {
                                String Is2 = sp.Is("/api/ad/union/sdk/strategies/adn", false, true);
                                Is.vDE = Is2;
                                return Is2;
                            }

                            public JSONObject rJU() {
                                try {
                                    JSONObject Is2 = PLq.Is(SSI.Is(uQ.Is(), 0));
                                    if (!Is2.has("app_id")) {
                                        if (!TextUtils.isEmpty(str)) {
                                            Is2.put("app_id", str);
                                        } else if (TextUtils.isEmpty(VH.vDE().EM())) {
                                            return null;
                                        } else {
                                            Is2.put("app_id", VH.vDE().EM());
                                        }
                                    }
                                    return com.bytedance.sdk.component.utils.Is.Is(Is2);
                                } catch (Throwable th) {
                                    ySz.Eq("StrategyUtils", th.getMessage());
                                    return null;
                                }
                            }

                            public Context vDE() {
                                Context context = context;
                                return context != null ? context : uQ.Is();
                            }

                            public JSONObject Is(JSONObject jSONObject) {
                                int optInt = jSONObject.optInt("cypher", -1);
                                if (optInt == -1 || optInt != 3) {
                                    return jSONObject;
                                }
                                String Eq = com.bytedance.sdk.component.utils.Is.Eq(jSONObject.optString("message"));
                                if (TextUtils.isEmpty(Eq)) {
                                    return jSONObject;
                                }
                                try {
                                    return new JSONObject(Eq);
                                } catch (Throwable unused) {
                                    return jSONObject;
                                }
                            }

                            public HandlerThread Is(String str, int i) {
                                return Da.Is(str, i);
                            }
                        });
                        Eq = eq;
                        eq.Is((com.bytedance.sdk.openadsdk.HO.Is) new com.bytedance.sdk.openadsdk.HO.Is() {
                            public void Is() {
                                com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
                                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                        return C3038OoooO.cWbN6pumKk("strategy_fetch");
                                    }
                                });
                            }

                            public void vDE() {
                                com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new com.bytedance.sdk.openadsdk.uQ.EM() {
                                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                        return C3038OoooO.cWbN6pumKk("strategy_fetch");
                                    }
                                });
                                com.bytedance.sdk.openadsdk.rJU.Is.Is().vDE();
                                com.bytedance.sdk.openadsdk.ySz.Is.Eq.Is().vDE();
                                feP.vDE();
                                HashMap hashMap = new HashMap();
                                String Is = Is.Is(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, "");
                                if (!TextUtils.isEmpty(Is)) {
                                    hashMap.put(PglSSConfig.CUSTOMINFO_KEY_SEC_CONFIG_STR, Is);
                                }
                                vDE.vDE().Is((Map<String, Object>) hashMap);
                            }

                            public void Is(int i, String str) {
                                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                        return C3038OoooO.cWbN6pumKk("strategy_fetch");
                                    }
                                });
                                feP.Is(Is.vDE);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Eq;
    }

    private static Eq bTR() {
        return Is(uQ.Is(), VH.vDE().EM());
    }

    public static int eV() {
        if (vDE()) {
            return Is("ad_load_and_render_opt", "webview_preload_cache", 0);
        }
        return 0;
    }

    public static int rJU() {
        if (vDE()) {
            return Is("ad_load_and_render_opt", "webview_preload_cache_v3", 0);
        }
        return 0;
    }

    public static boolean vDE() {
        return Is("ad_load_and_render_opt", a.j, 0) == 1;
    }

    public static int Is(String str, int i) {
        Eq bTR = bTR();
        return bTR != null ? bTR.Is(str, i) : i;
    }

    public static boolean Is(String str, boolean z) {
        Eq bTR = bTR();
        return bTR != null ? bTR.Is(str, z) : z;
    }

    public static String Is(String str, String str2) {
        Eq bTR = bTR();
        return bTR != null ? bTR.Is(str, str2) : str2;
    }

    public static int Is(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String OooO0oo = C0810OooO0o.OooO0oo(str, "_", str2);
            ConcurrentHashMap<String, Object> concurrentHashMap = Is;
            Object obj = concurrentHashMap.get(OooO0oo);
            if (obj != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
            try {
                String Is2 = bTR().Is(str, "");
                if (TextUtils.isEmpty(Is2)) {
                    return i;
                }
                int optInt = new JSONObject(Is2).optInt(str2, i);
                concurrentHashMap.put(OooO0oo, Integer.valueOf(optInt));
                return optInt;
            } catch (Throwable th) {
                ySz.Eq("StrategyUtils", th.getMessage());
            }
        }
        return i;
    }

    public static String Is(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String OooO0oo = C0810OooO0o.OooO0oo(str, "_", str2);
            ConcurrentHashMap<String, Object> concurrentHashMap = Is;
            Object obj = concurrentHashMap.get(OooO0oo);
            if (obj != null && (obj instanceof String)) {
                return (String) obj;
            }
            try {
                String Is2 = bTR().Is(str, "");
                if (TextUtils.isEmpty(Is2)) {
                    return str3;
                }
                String optString = new JSONObject(Is2).optString(str2, str3);
                concurrentHashMap.put(OooO0oo, optString);
                return optString;
            } catch (Throwable th) {
                ySz.Eq("StrategyUtils", th.getMessage());
            }
        }
        return str3;
    }

    public static void Is() {
        Eq bTR = bTR();
        if (bTR != null) {
            bTR.Is();
        }
    }
}
