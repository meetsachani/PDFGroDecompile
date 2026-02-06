package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.hi;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOoO.C3797HISPj7KHQ7;
import org.json.JSONObject;

@Deprecated
public class aW implements hi {
    private static final Map<Integer, String> eV = new HashMap<Integer, String>(12) {
        {
            put(1, "abtest");
            put(2, "user_data");
            put(3, ne.T0);
            put(4, "apk-sign");
            put(5, "app_set_id_scope");
            put(6, "app_set_id");
            put(7, "installed_source");
            put(8, "app_running_time");
            put(9, "vendor");
            put(10, "model");
            put(11, "user_agent_device");
            put(12, "user_agent_webview");
            put(13, "sys_compiling_time");
            put(14, "sec_did");
            put(15, "url");
            put(16, "X-Argus");
            put(17, "X-Ladon");
            put(18, "X-Khronos");
            put(19, "X-Gorgon");
            put(20, "pangle_m");
            put(21, "screen_height");
            put(22, "screen_width");
            put(23, "rom_version");
            put(24, "carrier_name");
            put(25, "os_version");
            put(26, "conn_type");
            put(27, "boot");
            put(28, "feature_data");
            put(29, "t_ver");
            put(30, CampaignEx.JSON_KEY_AAB);
            put(31, "w_ver");
            put(32, "is_fold");
            put(33, "abi");
            put(34, "is_multi");
        }
    };
    String EM = "8025677";
    String Eq = "com.union_test.internationad";
    boolean Is = false;
    private int rJU = 0;
    boolean vDE = false;

    public static void Da() {
        try {
            Eq.Eq(new EM() {
                public Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk("bidding_token");
                }
            });
        } catch (Throwable th) {
            ySz.Eq("TTAdManagerImpl", th.getMessage());
        }
    }

    private boolean VH() {
        return "TX".equals(vZ.eC().Zgl()) || TextUtils.isEmpty(vZ.eC().Zgl());
    }

    public static void bTR() {
        try {
            Eq.vDE(new EM() {
                public Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk("bidding_token");
                }
            });
        } catch (Throwable th) {
            ySz.Eq("TTAdManagerImpl", th.getMessage());
        }
    }

    public static void rJU() {
        try {
            Eq.Is((EM) new EM() {
                public Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk("bidding_token");
                }
            });
        } catch (Throwable th) {
            ySz.Eq("TTAdManagerImpl", th.getMessage());
        }
    }

    /* renamed from: EM */
    public aW Is(String str) {
        VH.vDE().Is(str);
        return this;
    }

    public String Eq() {
        return BuildConfig.VERSION_NAME;
    }

    /* renamed from: eV */
    public aW vDE(String str) {
        VH.vDE().Eq(str);
        return this;
    }

    public int EM() {
        return this.rJU;
    }

    public hi Eq(int i) {
        this.rJU = i;
        return this;
    }

    public hi Is(int i) {
        VH.vDE().rJU(i);
        return this;
    }

    public hi eV(int i) {
        VH.vDE().eV(i);
        return this;
    }

    public hi vDE(int i) {
        VH.vDE().EM(i);
        return this;
    }

    public hi EM(int i) {
        VH.vDE().Eq(i);
        return this;
    }

    public hi Eq(String str) {
        VH.vDE().Da(str);
        return this;
    }

    public hi Is() {
        sWS.Is("PangleSDK-7304");
        C3797HISPj7KHQ7.HISPj7KHQ7();
        ySz.Is("PangleSDK-7304");
        sWS.vDE();
        com.bytedance.sdk.component.bTR.Is.Is();
        C3797HISPj7KHQ7.Wja3o2vx62();
        ySz.Is();
        return this;
    }

    public int eV() {
        return VH.vDE().PLq();
    }

    public int vDE() {
        return VH.vDE().nO();
    }

    private JSONObject vDE(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", bannerSize.getWidth());
                if (bannerSize.getType() == 3) {
                    jSONObject.put("height", bannerSize.getMaxHeight());
                } else {
                    jSONObject.put("height", bannerSize.getHeight());
                }
                jSONObject.put("type", bannerSize.getType());
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004a, code lost:
        if (com.bytedance.sdk.openadsdk.core.uQ.EM().aW(r5) == false) goto L_0x004c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a A[Catch:{ all -> 0x02b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e A[Catch:{ all -> 0x02b3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String Is(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "boot"
            java.lang.String r2 = "target_region"
            java.lang.String r3 = "ttopenadsdk"
            java.lang.String r4 = ""
            java.lang.String r5 = "getBiddingToken"
            com.bytedance.sdk.openadsdk.utils.sp.nO((java.lang.String) r5)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.core.VH.Eq.Is()     // Catch:{ all -> 0x02b3 }
            rJU()     // Catch:{ all -> 0x02b3 }
            if (r19 == 0) goto L_0x0022
            java.lang.String r5 = r19.getAdxId()     // Catch:{ all -> 0x02b3 }
            if (r5 == 0) goto L_0x0022
            java.lang.String r5 = r19.getAdxId()     // Catch:{ all -> 0x02b3 }
            goto L_0x0023
        L_0x0022:
            r5 = r4
        L_0x0023:
            com.bytedance.sdk.openadsdk.core.VH r6 = com.bytedance.sdk.openadsdk.core.VH.vDE()     // Catch:{ all -> 0x02b3 }
            java.lang.String r6 = r6.SSI()     // Catch:{ all -> 0x02b3 }
            boolean r6 = android.text.TextUtils.equals(r5, r6)     // Catch:{ all -> 0x02b3 }
            if (r6 == 0) goto L_0x003c
            com.bytedance.sdk.openadsdk.core.settings.rJU r6 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            boolean r6 = r6.rQ()     // Catch:{ all -> 0x02b3 }
            if (r6 != 0) goto L_0x0050
            goto L_0x004c
        L_0x003c:
            boolean r6 = r18.VH()     // Catch:{ all -> 0x02b3 }
            if (r6 == 0) goto L_0x0050
            com.bytedance.sdk.openadsdk.core.settings.rJU r6 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            boolean r6 = r6.aW(r5)     // Catch:{ all -> 0x02b3 }
            if (r6 != 0) goto L_0x0050
        L_0x004c:
            Da()     // Catch:{ all -> 0x02b3 }
            return r4
        L_0x0050:
            com.bytedance.sdk.openadsdk.core.VH r6 = com.bytedance.sdk.openadsdk.core.VH.vDE()     // Catch:{ all -> 0x02b3 }
            boolean r6 = r6.eAq()     // Catch:{ all -> 0x02b3 }
            if (r6 == 0) goto L_0x005e
            Da()     // Catch:{ all -> 0x02b3 }
            return r4
        L_0x005e:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ all -> 0x02b3 }
            r6.<init>()     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "is_init"
            boolean r8 = com.bytedance.sdk.openadsdk.core.Bm.eV()     // Catch:{ all -> 0x02b3 }
            r9 = 0
            r10 = 1
            r6.put(r7, r8)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r7 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = r7.VH()     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r8 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            java.lang.String r8 = r8.Dv()     // Catch:{ all -> 0x02b3 }
            if (r7 == 0) goto L_0x0096
            if (r8 == 0) goto L_0x0096
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ all -> 0x02b3 }
            r11.<init>()     // Catch:{ all -> 0x02b3 }
            java.lang.String r12 = "version"
            r11.put(r12, r7)     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "param"
            r11.put(r7, r8)     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "abtest"
            r6.put(r7, r11)     // Catch:{ all -> 0x02b3 }
        L_0x0096:
            java.lang.String r7 = "language"
            java.lang.String r8 = com.bytedance.sdk.openadsdk.core.eAq.vDE()     // Catch:{ all -> 0x02b3 }
            r6.put(r7, r8)     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "ad_sdk_version"
            java.lang.String r8 = "7.3.0.4"
            r6.put(r7, r8)     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "package_name"
            java.lang.String r8 = com.bytedance.sdk.openadsdk.utils.sp.rJU()     // Catch:{ all -> 0x02b3 }
            r6.put(r7, r8)     // Catch:{ all -> 0x02b3 }
            if (r19 == 0) goto L_0x00d7
            java.lang.String r7 = "user_data"
            java.lang.String r8 = r19.getSlotId()     // Catch:{ all -> 0x02b3 }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x02b3 }
            if (r8 == 0) goto L_0x00bf
            r8 = 0
            goto L_0x00d0
        L_0x00bf:
            com.bytedance.sdk.openadsdk.AdSlot$Builder r8 = new com.bytedance.sdk.openadsdk.AdSlot$Builder     // Catch:{ all -> 0x02b3 }
            r8.<init>()     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = r19.getSlotId()     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.AdSlot$Builder r8 = r8.setCodeId(r11)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.AdSlot r8 = r8.build()     // Catch:{ all -> 0x02b3 }
        L_0x00d0:
            org.json.JSONObject r8 = com.bytedance.sdk.openadsdk.core.feP.Is((com.bytedance.sdk.openadsdk.AdSlot) r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r7, r8)     // Catch:{ all -> 0x02b3 }
        L_0x00d7:
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02b3 }
            r11 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r11
            java.lang.String r13 = "ts"
            r6.put(r13, r7)     // Catch:{ all -> 0x02b3 }
            java.lang.String r7 = "key_ipv6"
            java.lang.String r7 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE(r3, r7, r4)     // Catch:{ all -> 0x02b3 }
            boolean r8 = r7.isEmpty()     // Catch:{ all -> 0x02b3 }
            if (r8 != 0) goto L_0x00f5
            java.lang.String r3 = "ipv6"
            r6.put(r3, r7)     // Catch:{ all -> 0x02b3 }
            goto L_0x0106
        L_0x00f5:
            java.lang.String r7 = "key_ipv4"
            java.lang.String r3 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE(r3, r7, r4)     // Catch:{ all -> 0x02b3 }
            boolean r7 = r3.isEmpty()     // Catch:{ all -> 0x02b3 }
            if (r7 != 0) goto L_0x0106
            java.lang.String r7 = "ipv4"
            r6.put(r7, r3)     // Catch:{ all -> 0x02b3 }
        L_0x0106:
            java.lang.String r3 = "adx_id"
            r6.put(r3, r5)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r3 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            java.lang.String r3 = r3.Zs()     // Catch:{ all -> 0x02b3 }
            r6.put(r2, r3)     // Catch:{ all -> 0x02b3 }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x02b3 }
            byte[] r5 = r5.getBytes()     // Catch:{ all -> 0x02b3 }
            int r5 = r5.length     // Catch:{ all -> 0x02b3 }
            r7 = 2680(0xa78, float:3.755E-42)
            if (r5 > r7) goto L_0x022a
            com.bytedance.sdk.openadsdk.core.settings.rJU r5 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is r8 = com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is()     // Catch:{ all -> 0x02b3 }
            r8.Is((org.json.JSONObject) r6)     // Catch:{ all -> 0x02b3 }
            if (r19 == 0) goto L_0x0139
            org.json.JSONObject r8 = r18.vDE((com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest) r19)     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "banner"
            r6.put(r13, r8)     // Catch:{ all -> 0x02b3 }
        L_0x0139:
            java.lang.String r8 = "app_reg"
            boolean r13 = r5.qd()     // Catch:{ all -> 0x02b3 }
            r6.put(r8, r13)     // Catch:{ all -> 0x02b3 }
            android.content.Context r8 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "apk-sign"
            java.lang.String r14 = com.bytedance.sdk.openadsdk.common.vDE.bTR()     // Catch:{ all -> 0x02b3 }
            r6.put(r13, r14)     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "app_set_id_scope"
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.settings.EM.vDE()     // Catch:{ all -> 0x02b3 }
            r6.put(r13, r14)     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "app_set_id"
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.settings.EM.Eq()     // Catch:{ all -> 0x02b3 }
            r6.put(r13, r14)     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "installed_source"
            java.lang.String r14 = com.bytedance.sdk.openadsdk.core.settings.EM.EM()     // Catch:{ all -> 0x02b3 }
            r6.put(r13, r14)     // Catch:{ all -> 0x02b3 }
            java.lang.String r13 = "app_running_time"
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02b3 }
            long r16 = com.bytedance.sdk.openadsdk.core.Bm.Is()     // Catch:{ all -> 0x02b3 }
            long r14 = r14 - r16
            long r14 = r14 / r11
            r6.put(r13, r14)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "js_render_ver"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.core.Da.eAq.vDE()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "js_render_v3_ver"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.core.Da.eAq.Eq()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "gp_v_name"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.DeviceUtils.eV(r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "gp_v_code"
            int r12 = com.bytedance.sdk.openadsdk.utils.DeviceUtils.rJU(r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "vendor"
            java.lang.String r12 = android.os.Build.MANUFACTURER     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "model"
            java.lang.String r12 = android.os.Build.MODEL     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "user_agent_device"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.sp.vDE()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "user_agent_webview"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.sp.EM()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "sys_compiling_time"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.core.eAq.vDE(r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "screen_height"
            int r12 = com.bytedance.sdk.openadsdk.utils.Ayh.eV((android.content.Context) r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "screen_width"
            int r12 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq((android.content.Context) r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "rom_version"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.SSI.Is()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "carrier_name"
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.zN.Is()     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "os_version"
            java.lang.String r12 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            java.lang.String r11 = "conn_type"
            int r12 = com.bytedance.sdk.openadsdk.utils.sp.eAq((android.content.Context) r8)     // Catch:{ all -> 0x02b3 }
            r6.put(r11, r12)     // Catch:{ all -> 0x02b3 }
            boolean r5 = r5.hi(r1)     // Catch:{ all -> 0x02b3 }
            if (r5 == 0) goto L_0x0211
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x02b3 }
            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x02b3 }
            long r11 = r11 - r13
            java.lang.String r5 = java.lang.String.valueOf(r11)     // Catch:{ all -> 0x02b3 }
            r6.put(r1, r5)     // Catch:{ all -> 0x02b3 }
        L_0x0211:
            com.bytedance.sdk.openadsdk.utils.sp.Is((org.json.JSONObject) r6)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.core.VH.Eq.Is((org.json.JSONObject) r6)     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.openadsdk.utils.Da.Is(r6, r8)     // Catch:{ all -> 0x02b3 }
            java.lang.String r1 = "is_multi"
            boolean r5 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x02b3 }
            r6.put(r1, r5)     // Catch:{ all -> 0x02b3 }
            java.util.Map<java.lang.Integer, java.lang.String> r1 = eV     // Catch:{ all -> 0x02b3 }
            int r1 = r1.size()     // Catch:{ all -> 0x02b3 }
            goto L_0x022b
        L_0x022a:
            r1 = 2
        L_0x022b:
            if (r1 <= 0) goto L_0x024a
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x02b3 }
            byte[] r5 = r5.getBytes()     // Catch:{ all -> 0x02b3 }
            int r5 = r5.length     // Catch:{ all -> 0x02b3 }
            if (r5 <= r7) goto L_0x024a
            java.util.Map<java.lang.Integer, java.lang.String> r5 = eV     // Catch:{ all -> 0x02b3 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x02b3 }
            java.lang.Object r5 = r5.get(r8)     // Catch:{ all -> 0x02b3 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x02b3 }
            r6.remove(r5)     // Catch:{ all -> 0x02b3 }
            int r1 = r1 + -1
            goto L_0x022b
        L_0x024a:
            com.bytedance.sdk.openadsdk.rJU.vDE r5 = com.bytedance.sdk.openadsdk.rJU.vDE.Is()     // Catch:{ all -> 0x02b3 }
            r5.Is((org.json.JSONObject) r6)     // Catch:{ all -> 0x02b3 }
            boolean r5 = com.bytedance.sdk.openadsdk.core.settings.vZ.rmy()     // Catch:{ all -> 0x02b3 }
            if (r5 == 0) goto L_0x0264
            com.bytedance.sdk.openadsdk.core.settings.rJU r5 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ all -> 0x02b3 }
            com.bytedance.sdk.component.embedapplog.PangleEncryptConstant$CryptDataScene r7 = com.bytedance.sdk.component.embedapplog.PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN     // Catch:{ all -> 0x02b3 }
            boolean r5 = r5.Is((com.bytedance.sdk.component.embedapplog.PangleEncryptConstant.CryptDataScene) r7)     // Catch:{ all -> 0x02b3 }
            if (r5 == 0) goto L_0x0264
            r9 = r10
        L_0x0264:
            org.json.JSONObject r5 = r0.Is(r6, r9)     // Catch:{ all -> 0x02b3 }
        L_0x0268:
            if (r1 <= 0) goto L_0x028d
            java.lang.String r7 = r5.toString()     // Catch:{ all -> 0x02b3 }
            byte[] r7 = r7.getBytes()     // Catch:{ all -> 0x02b3 }
            int r7 = r7.length     // Catch:{ all -> 0x02b3 }
            r8 = 4096(0x1000, float:5.74E-42)
            if (r7 <= r8) goto L_0x028d
            java.util.Map<java.lang.Integer, java.lang.String> r5 = eV     // Catch:{ all -> 0x02b3 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x02b3 }
            java.lang.Object r5 = r5.get(r7)     // Catch:{ all -> 0x02b3 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x02b3 }
            r6.remove(r5)     // Catch:{ all -> 0x02b3 }
            org.json.JSONObject r5 = r0.Is(r6, r9)     // Catch:{ all -> 0x02b3 }
            int r1 = r1 + -1
            goto L_0x0268
        L_0x028d:
            int r1 = r5.length()     // Catch:{ all -> 0x02b3 }
            if (r1 <= 0) goto L_0x0296
            r5.put(r2, r3)     // Catch:{ all -> 0x02b3 }
        L_0x0296:
            boolean r1 = com.bytedance.sdk.component.utils.sWS.EM()     // Catch:{ all -> 0x02b3 }
            if (r1 == 0) goto L_0x02a8
            r5.toString()     // Catch:{ all -> 0x02b3 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x02b3 }
            byte[] r1 = r1.getBytes()     // Catch:{ all -> 0x02b3 }
            int r1 = r1.length     // Catch:{ all -> 0x02b3 }
        L_0x02a8:
            r5.toString()     // Catch:{ all -> 0x02b3 }
            bTR()     // Catch:{ all -> 0x02b3 }
            java.lang.String r1 = r5.toString()     // Catch:{ all -> 0x02b3 }
            return r1
        L_0x02b3:
            Da()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.aW.Is(com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest):java.lang.String");
    }

    private JSONObject Is(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        if (z) {
            jSONObject2 = PangleEncryptManager.encryptType4(jSONObject, new HO(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
            iEF.Is(jSONObject2);
        } else {
            jSONObject2 = com.bytedance.sdk.component.utils.Is.Is(jSONObject);
        }
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        return new JSONObject();
    }

    public boolean Is(String str, int i, String str2, String str3, String str4) {
        Class<String> cls = String.class;
        if (!this.Eq.equals(uQ.Is().getPackageName()) || !this.EM.equals(VH.vDE().EM()) || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Method Is2 = hi.Is("com.bytedance.sdk.openadsdk.TTC3Proxy", "verityPlayable", cls, Integer.TYPE, cls, cls, cls);
            if (Is2 == null) {
                return true;
            }
            Is2.invoke((Object) null, new Object[]{str, Integer.valueOf(i), str2, str3, str4});
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
