package com.bytedance.sdk.openadsdk.bTR;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

public class vDE {
    private static final String[] Is = {"gecko16-normal-useast5.tiktokv.us"};

    public interface Is {
        void Is();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bTR.vDE$vDE  reason: collision with other inner class name */
    public static class C0070vDE {
        /* access modifiers changed from: private */
        public static final vDE Is = new vDE();
    }

    private static String EM() {
        String[] Zc = uQ.EM().Zc();
        if (Zc == null) {
            Zc = Is;
        }
        String str = Zc[new SecureRandom().nextInt(Zc.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = Is;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    public static void Eq() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() {
                public ExecutorService getThreadPool() {
                    return jT.eV();
                }
            });
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    public ILoader vDE() {
        try {
            return GeckoHubImp.inst(uQ.Is()).getGeckoResLoader();
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private vDE() {
        try {
            GeckoHubImp.inst(uQ.Is());
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static vDE Is() {
        return C0070vDE.Is;
    }

    /* access modifiers changed from: private */
    public static void vDE(Map<String, feP> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put("msg", str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            for (feP Is2 : map.values()) {
                Eq.Is(Is2, jSONObject);
            }
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void Is(Map<String, feP> map) {
        Is(map, (Is) null, false);
    }

    public void Is(final Map<String, feP> map, final Is is, boolean z) {
        try {
            String Is2 = eAq.Is(uQ.Is());
            if (!TextUtils.isEmpty(Is2)) {
                for (feP next : map.values()) {
                    if (next != null) {
                        if (z || !next.SET()) {
                            Eq.vDE(next);
                        } else {
                            map.remove(next.kGI());
                        }
                    }
                }
                if (!map.isEmpty()) {
                    GeckoHubImp.setRandomHost(EM());
                    GeckoHubImp.inst(uQ.Is()).preload(Is2, new IStatisticMonitor() {
                        public void upload(String str, JSONObject jSONObject) {
                            if ("geckosdk_update_stats".equals(str)) {
                                feP fep = (feP) map.get(jSONObject.optString("channel"));
                                if (fep != null) {
                                    Eq.Is.Is(str, jSONObject, fep);
                                }
                            } else if ("download_gecko_end".equals(str)) {
                                Is is = is;
                                if (is != null) {
                                    is.Is();
                                }
                                vDE.vDE(map, jSONObject, "");
                            }
                        }
                    }, map.keySet(), new Is());
                }
            }
        } catch (Throwable th) {
            vDE(map, (JSONObject) null, th.toString());
            ySz.Is("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void Is(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(uQ.Is()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                ySz.Is("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel Is(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(uQ.Is()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int Is(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(uQ.Is()).getResCount(iLoader, str);
        } catch (Throwable th) {
            ySz.Is("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
