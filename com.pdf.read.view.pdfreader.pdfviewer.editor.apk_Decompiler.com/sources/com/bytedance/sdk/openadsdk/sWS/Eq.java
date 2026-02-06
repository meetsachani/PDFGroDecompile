package com.bytedance.sdk.openadsdk.sWS;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.Is;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ne;
import java.io.File;
import org.json.JSONObject;

public class Eq {
    private static volatile Eq Is;

    private Eq() {
    }

    public static void EM() {
        Is("disk_log", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long Is = Eq.Is(file2);
                        j += Is;
                        jSONObject.put(file2.getName(), Is);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return EM.vDE().Is("disk_log").vDE(jSONObject.toString());
            }
        });
    }

    private boolean Eq(EM em) {
        return em == null;
    }

    public static Eq Is() {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public static void vDE(final feP fep) {
        if (sp.Is(fep) != null && !TextUtils.isEmpty(fep.kGI())) {
            Is("download_gecko_start", false, (vDE) new vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", fep.iM());
                    jSONObject.put("channel_name", fep.kGI());
                    return EM.vDE().Is("download_gecko_start").Is(fep.sYD()).vDE(jSONObject.toString());
                }
            });
        }
    }

    public void Eq() {
        Is("blind_mode_status", true, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                return EM.vDE().Is("blind_mode_status");
            }
        });
    }

    public void vDE(final EM em) {
        if (!Eq(em)) {
            em.Is("show_backup_endcard");
            uQ.eV().Is(new vDE() {
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    return em;
                }
            });
        }
    }

    public static void Is(final feP fep) {
        if (fep != null) {
            final long currentTimeMillis = System.currentTimeMillis();
            Is("bidding_receive", false, (vDE) new vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("reveice_ts", currentTimeMillis);
                    if (fep.sYD() == 3) {
                        jSONObject.put("is_icon_only", fep.Xfp() ? 1 : 0);
                    }
                    return EM.vDE().Is("bidding_receive").vDE(jSONObject.toString());
                }
            });
        }
    }

    public void vDE(final String str) {
        Is("close_playable_test_tool", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return EM.vDE().Is("close_playable_test_tool").vDE(jSONObject.toString());
            }
        });
    }

    public static void vDE() {
        jT.Eq(new Da("showFailLog") {
            public void run() {
                try {
                    Eq.Is().Is("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    ySz.Eq("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void Is(feP fep, final long j) {
        if (fep != null) {
            Is("bidding_load", false, (vDE) new vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    return EM.vDE().Is("bidding_load").vDE(jSONObject.toString());
                }
            });
        }
    }

    public static void vDE(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                final EM vDE = EM.vDE().Is(str).vDE(str2);
                uQ.eV().Is(new vDE() {
                    public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                        return vDE;
                    }
                }, false);
            }
        } catch (Throwable th) {
            ySz.Eq("StatsLogManager", th.getMessage());
        }
    }

    public static void Is(final String str, final Is is) {
        if (is != null) {
            Is(str, false, (vDE) new vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject Eq = is.Eq();
                    if (Eq == null) {
                        Eq = new JSONObject();
                    }
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.Eq EM = is.EM();
                    if (EM != null) {
                        EM.Is(Eq);
                    }
                    return EM.vDE().Is(str).Is(is.Is().sYD()).vDE(Eq.toString());
                }
            });
        }
    }

    public static void Is(final feP fep, final JSONObject jSONObject) {
        if (sp.Is(fep) != null && !TextUtils.isEmpty(fep.kGI())) {
            Is("download_gecko_end", false, (vDE) new vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", fep.iM());
                    jSONObject.put("channel_name", fep.kGI());
                    jSONObject.put("data", jSONObject);
                    return EM.vDE().Is("download_gecko_end").Is(fep.sYD()).vDE(jSONObject.toString());
                }
            });
        }
    }

    public void Is(final EM em) {
        if (!Eq(em)) {
            em.Is("express_ad_render");
            uQ.eV().Is(new vDE() {
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    return em;
                }
            });
        }
    }

    public void Is(final String str) {
        Is("click_playable_test_tool", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return EM.vDE().Is("click_playable_test_tool").vDE(jSONObject.toString());
            }
        });
    }

    public void Is(final String str, final int i, final String str2) {
        Is("use_playable_test_tool_error", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put("error_code", i);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return EM.vDE().Is("use_playable_test_tool_error").vDE(jSONObject.toString());
            }
        });
    }

    public void Is(long j, long j2) {
        final long j3 = j2 - j;
        final long j4 = j;
        final long j5 = j2;
        Is("general_label", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                boolean z = !Bm.vDE.get();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j4);
                    jSONObject.put("endtime", j5);
                    jSONObject.put("start_type", z ? 1 : 0);
                } catch (Throwable unused) {
                }
                return EM.vDE().Is("general_label").Da(String.valueOf(j3)).vDE(jSONObject.toString());
            }
        });
    }

    public void Is(final String str, final JSONObject jSONObject) {
        if (str != null && jSONObject != null) {
            Is(str, false, (vDE) new vDE() {
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    return EM.vDE().Is(str).vDE(jSONObject.toString());
                }
            });
        }
    }

    public void Is(final String str, final String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Is(str, false, (vDE) new vDE() {
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    return EM.vDE().Is(str).vDE(str2);
                }
            });
        }
    }

    public void Is(final JSONObject jSONObject) {
        if (jSONObject == null) {
            ySz.Is("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object opt = jSONObject.opt("device_ad_mediation_platform");
        if (!(opt instanceof String) || TextUtils.isEmpty((String) opt)) {
            ySz.Is("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
            return;
        }
        ySz.Is("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
        Is("ad_revenue", true, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                String str;
                try {
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, 272);
                    jSONObject.put("uuid", eAq.Eq(uQ.Is()));
                    str = "";
                    if (eAq.Is(uQ.Is()) != null) {
                        str = eAq.Is(uQ.Is());
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                jSONObject.put("device_id", str);
                jSONObject.put(ne.G, "android");
                jSONObject.put("partner", "PangleSDK");
                return EM.vDE().Is("ad_revenue").vDE(jSONObject.toString());
            }
        });
    }

    public static long Is(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long j = 0;
        for (File Is2 : file.listFiles()) {
            j += Is(Is2);
        }
        return j;
    }

    public static void Is(String str, boolean z, vDE vde) {
        Is(str, z, 100, vde);
    }

    public static void Is(String str, boolean z, int i, vDE vde) {
        int Is2 = vZ.eC().Is(str, i);
        if (!TextUtils.isEmpty(str) && Is2 != 0 && vde != null) {
            boolean z2 = false;
            boolean z3 = Is2 == 100;
            if (!z3) {
                if (((int) ((Math.random() * 100.0d) + 1.0d)) <= Is2) {
                    z2 = true;
                }
                z3 = z2;
            }
            if (z3) {
                uQ.eV().Is(vde, z);
            }
        }
    }

    public static void Is(long j, long j2, String str, int i) {
        if (j != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            final long j3 = elapsedRealtime - j;
            final long j4 = elapsedRealtime - j2;
            final long j5 = j2 - j;
            final String str2 = str;
            final int i2 = i;
            Is("ad_show_cost_time", false, (vDE) new vDE() {
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                    jSONObject.put("renderDuration", j4);
                    jSONObject.put("showToRenderDuration", j5);
                    jSONObject.put("tag", str2);
                    jSONObject.put("renderType", i2);
                    return EM.vDE().Is("ad_show_cost_time").vDE(jSONObject.toString());
                }
            });
        }
    }

    public static void Is(int i, String str) {
        Is(i, str, 0, (String) null);
    }

    public static void Is(final int i, final String str, final int i2, final String str2) {
        Is("ipv6_req", false, (vDE) new vDE<com.bytedance.sdk.openadsdk.sWS.Is.Eq>() {
            @Nullable
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                String str;
                JSONObject jSONObject = new JSONObject();
                int i = i;
                if (i == 1) {
                    str = "success";
                } else if (i == -1) {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_msg", str2);
                    str = d9.f.e;
                } else {
                    str = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str);
                return EM.vDE().Is("ipv6_req").vDE(jSONObject.toString());
            }
        });
    }

    public static void Is(final String str, final boolean z) {
        Is("img_error_param", false, (vDE) new vDE() {
            @Nullable
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new", z ? 1 : 0);
                    jSONObject.put("msg", str);
                } catch (Throwable unused) {
                }
                return EM.vDE().Is("img_error_param").vDE(jSONObject.toString());
            }
        });
    }
}
