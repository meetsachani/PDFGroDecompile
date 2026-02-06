package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.bTR.vDE.EM;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.vDE.Is.nO;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.Is.rJU;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.Eq;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.vW;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.sWS.Is.eV;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.internal.ServerProtocol;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.dc;
import com.ironsource.fl;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.ne;
import com.ironsource.s;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOoO.C3798Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class feP implements ySz<com.bytedance.sdk.openadsdk.EM.Is> {
    private final Context Is;

    public static class Is {
        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.Is Da;
        final int EM;
        final long Eq;
        final int Is;
        final String VH;
        final String bTR;
        final String eV;
        final ArrayList<Integer> nO;
        final int rJU;
        final long vDE;

        private Is(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.Is is, long j, long j2, ArrayList<Integer> arrayList) {
            this.Is = i;
            this.EM = i2;
            this.eV = str2;
            this.bTR = str3;
            this.Da = is;
            this.VH = str;
            this.rJU = i3;
            this.vDE = j;
            this.Eq = j2;
            this.nO = arrayList;
        }

        public static Is Is(JSONObject jSONObject, AdSlot adSlot, Xfp xfp, Eq eq) {
            Object obj;
            JSONObject jSONObject2 = jSONObject;
            String optString = jSONObject2.optString("did");
            int optInt = jSONObject2.optInt("processing_time_ms");
            long optLong = jSONObject2.optLong("s_receive_ts");
            long optLong2 = jSONObject2.optLong("s_send_ts");
            int optInt2 = jSONObject2.optInt("status_code");
            String optString2 = jSONObject2.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject2.optString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
            int optInt3 = jSONObject2.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.Is, ArrayList<Integer>> Is2 = vDE.Is(jSONObject, adSlot, xfp, eq);
            if (!(Is2 == null || (obj = Is2.first) == null)) {
                ((com.bytedance.sdk.openadsdk.core.model.Is) obj).Is(jSONObject2.optLong("request_after"));
            }
            return Is2 == null ? new Is(optString, optInt, optInt2, optString2, optInt3, optString3, (com.bytedance.sdk.openadsdk.core.model.Is) null, optLong, optLong2, (ArrayList<Integer>) null) : new Is(optString, optInt, optInt2, optString2, optInt3, optString3, (com.bytedance.sdk.openadsdk.core.model.Is) Is2.first, optLong, optLong2, (ArrayList) Is2.second);
        }
    }

    public static class vDE {
        public final vW Eq;
        public final int Is;
        public final boolean vDE;

        private vDE(int i, boolean z, vW vWVar) {
            this.Is = i;
            this.vDE = z;
            this.Eq = vWVar;
        }

        public static vDE Is(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            vW vWVar = new vW();
            if (optJSONObject != null) {
                try {
                    vWVar.Is(optJSONObject.optInt("reason"));
                    vWVar.vDE(optJSONObject.optInt("corp_type"));
                    vWVar.Eq(optJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    vWVar.Is(optJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    ySz.Eq("NetApiImpl", th.getMessage());
                }
            }
            return new vDE(optInt, optBoolean, vWVar);
        }
    }

    public feP(Context context) {
        this.Is = context;
    }

    private boolean EM(String str) {
        if (com.bytedance.sdk.openadsdk.core.bTR.vDE.Is()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.bTR.vDE.Is(str)) {
            return false;
        }
        String vDE2 = com.bytedance.sdk.openadsdk.core.bTR.vDE.vDE();
        if (!TextUtils.isEmpty(vDE2)) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(vDE2, System.currentTimeMillis());
        }
        return true;
    }

    private boolean Eq(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private boolean eV(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    @DungeonFlag
    private void rJU(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", sp.rJU());
            jSONObject.put("version_code", sp.bTR());
            jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, sp.Da());
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public void vDE(AdSlot adSlot, Xfp xfp, int i, ySz.Is is) {
        boolean z;
        Map<String, Object> map;
        final AdSlot adSlot2 = adSlot;
        Xfp xfp2 = xfp;
        ySz.Is is2 = is;
        if (!uQ.EM().qd()) {
            is2.Is(40060, Da.Is(40060));
            return;
        }
        boolean Eq = com.bytedance.sdk.openadsdk.feP.Is.Eq();
        if (!Eq) {
            Bm.rJU();
        }
        Eq eq = new Eq();
        eq.Is(adSlot2);
        if (!VH.Is()) {
            if (is2 != null) {
                is2.Is(1000, "Ad request is temporarily paused, Please contact your AM");
                eq.Is(1000);
                Eq.Is(eq);
            }
        } else if (!uQ.EM().Vf()) {
            if (is2 != null) {
                is2.Is(-16, Da.Is(-16));
                eq.Is(1001);
                Eq.Is(eq);
            }
        } else if (is2 != null) {
            if (EM(adSlot.getCodeId())) {
                is2.Is(-8, Da.Is(-8));
            } else if (TextUtils.isEmpty(adSlot.getBidAdm()) || xfp2.rJU) {
                JSONObject Is2 = Is(adSlot, xfp, i);
                if (Is2 == null) {
                    is2.Is(-9, Da.Is(-9));
                    eq.Is(-9);
                    Eq.Is(eq);
                    return;
                }
                if (uQ.EM().UYW() && zN.Is().EM() == 1) {
                    sp.Is("Pangle_Debug_Mode", Is2.toString(), this.Is);
                }
                String Is3 = sp.Is("/api/ad/union/sdk/get_ads/", true, false);
                EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
                try {
                    vDE2.vDE(com.bytedance.sdk.openadsdk.Da.EM.Is(vDE2, Is3));
                } catch (Exception unused) {
                }
                vDE2.Is(Is2.toString(), uQ.EM().YWK());
                Map<String, String> Is4 = com.bytedance.sdk.openadsdk.core.VH.Eq.Is(Is3, Is2.toString());
                if (Is4 != null && Is4.size() > 0) {
                    for (String next : Is4.keySet()) {
                        try {
                            vDE2.vDE(next, Is4.get(next));
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", e.getMessage());
                        }
                    }
                }
                try {
                    vDE2.vDE(Command.HTTP_HEADER_USER_AGENT, sp.EM());
                    Is(vDE2, Is2);
                } catch (Exception unused2) {
                }
                Zgl vDE3 = Zgl.vDE();
                Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
                boolean z2 = VH.vDE().Dv() && requestExtraMap != null;
                if (z2) {
                    requestExtraMap.put("pgad_start", vDE3);
                }
                vDE2.Is(10);
                vDE2.Is("get_ad");
                com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        com.bytedance.sdk.openadsdk.uQ.vDE.Is cWbN6pumKk = C3038OoooO.cWbN6pumKk("get_ad");
                        cWbN6pumKk.Eq(adSlot2.getCodeId());
                        cWbN6pumKk.EM(sp.Eq(adSlot2.getDurationSlotType()));
                        return cWbN6pumKk;
                    }
                });
                if (sWS.EM()) {
                    Thread.currentThread().getName();
                }
                if (!Eq) {
                    final boolean z3 = z2;
                    final Map<String, Object> map2 = requestExtraMap;
                    final Zgl zgl = vDE3;
                    final AdSlot adSlot3 = adSlot;
                    final Eq eq2 = eq;
                    final ySz.Is is3 = is;
                    EM em = vDE2;
                    final Xfp xfp3 = xfp;
                    final int i2 = i;
                    final EM em2 = em;
                    em.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.vDE() {
                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                            feP.this.Is(eq, vde, z3, map2, zgl, adSlot3, eq2, is3, xfp3, i2);
                        }

                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException, com.bytedance.sdk.component.bTR.vDE vde) {
                            feP.this.Is(em2, iOException, vde, adSlot3, z3, map2, is3, eq2);
                            if (eq != null) {
                                com.bytedance.sdk.openadsdk.utils.feP.Is(eq.EM());
                            }
                        }
                    });
                    z = false;
                } else {
                    EM em3 = vDE2;
                    try {
                        com.bytedance.sdk.component.bTR.vDE Is5 = em3.Is();
                        if (Is5 == null) {
                            Is5 = new com.bytedance.sdk.component.bTR.vDE(false, 5001, "response is null, content type is not support!!", (Map<String, String>) null, "REQUEST_BODY_NULL", 1, 1);
                        }
                        com.bytedance.sdk.component.bTR.vDE vde = Is5;
                        if (vde.rJU()) {
                            map = requestExtraMap;
                            z = false;
                            try {
                                Is(em3, vde, z2, requestExtraMap, vDE3, adSlot, eq, is, xfp, i);
                            } catch (Throwable th) {
                                th = th;
                                Is(em3, new IOException(th.getMessage()), new com.bytedance.sdk.component.bTR.vDE(false, 5002, "execute method throw exception", (Map<String, String>) null, "REQUEST_BODY_EXCEPTION", 1, 1), adSlot, z2, map, is, eq);
                                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(z);
                            }
                        } else {
                            z = false;
                            Is(em3, new IOException(vde.vDE()), vde, adSlot, z2, requestExtraMap, is, eq);
                            com.bytedance.sdk.openadsdk.utils.feP.Is(em3.EM());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        map = requestExtraMap;
                        z = false;
                        Is(em3, new IOException(th.getMessage()), new com.bytedance.sdk.component.bTR.vDE(false, 5002, "execute method throw exception", (Map<String, String>) null, "REQUEST_BODY_EXCEPTION", 1, 1), adSlot, z2, map, is, eq);
                        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(z);
                    }
                }
                com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(z);
            } else {
                eq.vDE(2);
                eq.Is(adSlot.getBidAdm());
                if (sWS.EM()) {
                    C3798Wja3o2vx62.HISPj7KHQ7(adSlot.getBidAdm());
                }
                if (uQ.EM().UYW() && zN.Is().EM() == 1) {
                    sp.Is("Pangle_Debug_Mode", adSlot.getBidAdm(), this.Is);
                }
                try {
                    JSONObject Is6 = Is(new JSONObject(adSlot.getBidAdm()));
                    if (Is6 == null) {
                        Is(is2, eq);
                        return;
                    }
                    Is Is7 = Is.Is(Is6, adSlot2, xfp2, eq);
                    eq.Is(Is7.nO);
                    eAq.Is(this.Is, Is7.VH);
                    int i3 = Is7.EM;
                    if (i3 != 20000) {
                        is2.Is(i3, Is7.eV);
                        eq.Is(Is7.EM);
                        Eq.Is(eq);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.model.Is is4 = Is7.Da;
                    if (is4 == null) {
                        Is(is2, eq);
                        return;
                    }
                    if (is4.eV() != null && Is7.Da.eV().size() > 0) {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is(Is7.Da.eV().get(0));
                    }
                    if (!Is(Is7.Da, is2)) {
                        is2.Is(Is7.Da, eq);
                        Map<String, com.bytedance.sdk.openadsdk.core.model.feP> Is8 = com.bytedance.sdk.openadsdk.core.model.Is.Is(Is7.Da);
                        if (Is8 != null) {
                            com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(Is8);
                        }
                        Is(Is7.Da);
                        com.bytedance.sdk.openadsdk.core.EM.Is.Is().Is(Is7.Da);
                    }
                } catch (Throwable th3) {
                    com.bytedance.sdk.component.utils.ySz.Is("NetApiImpl", "get ad error: ", th3);
                    Is(is2, eq);
                }
            }
        }
    }

    @DungeonFlag
    private JSONObject Eq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", VH.vDE().EM());
            jSONObject.put("name", VH.vDE().Da());
            rJU(jSONObject);
            Context Is2 = uQ.Is();
            String str = "";
            if (Is2 != null) {
                try {
                    str = Is2.getPackageResourcePath();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                }
            }
            jSONObject.put("package_install_path", str);
            jSONObject.put("is_paid_app", VH.vDE().vZ());
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.vDE.bTR());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - Bm.Is()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.PLq(this.Is));
            int i = 0;
            jSONObject.put("is_init", Bm.eV() ? 1 : 0);
            if (Is2 != null) {
                int rotation = ((WindowManager) Is2.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i = 1;
                } else if (rotation == 1) {
                    i = 3;
                } else if (rotation == 2) {
                    i = 2;
                } else if (rotation == 3) {
                    i = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0058 A[SYNTHETIC, Splitter:B:34:0x0058] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0070 A[SYNTHETIC, Splitter:B:44:0x0070] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private byte[] eV(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "NetApiImpl"
            r1 = 0
            if (r6 == 0) goto L_0x008e
            int r2 = r6.length()
            if (r2 != 0) goto L_0x000d
            goto L_0x008e
        L_0x000d:
            r2 = 0
            byte[] r2 = new byte[r2]
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            r3.<init>()     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            java.util.zip.GZIPOutputStream r4 = new java.util.zip.GZIPOutputStream     // Catch:{ IOException -> 0x0048 }
            r4.<init>(r3)     // Catch:{ IOException -> 0x0048 }
            java.lang.String r1 = "utf-8"
            byte[] r6 = r6.getBytes(r1)     // Catch:{ IOException -> 0x0043, all -> 0x0040 }
            r4.write(r6)     // Catch:{ IOException -> 0x0043, all -> 0x0040 }
            r4.close()     // Catch:{ IOException -> 0x0027 }
            goto L_0x002f
        L_0x0027:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r6)
        L_0x002f:
            byte[] r2 = r3.toByteArray()
            r3.close()     // Catch:{ IOException -> 0x0037 }
            goto L_0x006d
        L_0x0037:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r6)
            goto L_0x006d
        L_0x0040:
            r6 = move-exception
            r1 = r4
            goto L_0x006e
        L_0x0043:
            r6 = move-exception
            r1 = r4
            goto L_0x004f
        L_0x0046:
            r6 = move-exception
            goto L_0x006e
        L_0x0048:
            r6 = move-exception
            goto L_0x004f
        L_0x004a:
            r6 = move-exception
            r3 = r1
            goto L_0x006e
        L_0x004d:
            r6 = move-exception
            r3 = r1
        L_0x004f:
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0046 }
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r6)     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x0064
            r1.close()     // Catch:{ IOException -> 0x005c }
            goto L_0x0064
        L_0x005c:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r6)
        L_0x0064:
            if (r3 == 0) goto L_0x006d
            byte[] r2 = r3.toByteArray()
            r3.close()     // Catch:{ IOException -> 0x0037 }
        L_0x006d:
            return r2
        L_0x006e:
            if (r1 == 0) goto L_0x007c
            r1.close()     // Catch:{ IOException -> 0x0074 }
            goto L_0x007c
        L_0x0074:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r1)
        L_0x007c:
            if (r3 == 0) goto L_0x008d
            r3.toByteArray()
            r3.close()     // Catch:{ IOException -> 0x0085 }
            goto L_0x008d
        L_0x0085:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.String) r1)
        L_0x008d:
            throw r6
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.eV(java.lang.String):byte[]");
    }

    @NonNull
    private Map<String, String> EM(JSONObject jSONObject) {
        HashMap OooO0oo = C3038OoooO.OooO0oo(dc.K, "application/json; charset=utf-8");
        if (Eq(jSONObject)) {
            OooO0oo.put("Content-Encoding", "union_sdk_encode");
        }
        return OooO0oo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034 A[Catch:{ all -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x010d A[Catch:{ all -> 0x001e }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0136 A[Catch:{ all -> 0x001e }] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.json.JSONObject Is(com.bytedance.sdk.openadsdk.AdSlot r11, com.bytedance.sdk.openadsdk.core.model.Xfp r12, int r13) {
        /*
            r10 = this;
            java.lang.String r0 = "app"
            java.lang.String r1 = "7.3.0.4"
            java.lang.String r2 = "ad_sdk_version"
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x001e }
            r4.<init>()     // Catch:{ all -> 0x001e }
            if (r12 == 0) goto L_0x0021
            java.lang.String r5 = r12.Is     // Catch:{ all -> 0x001e }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x001e }
            if (r5 == 0) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            java.lang.String r5 = r12.Is     // Catch:{ all -> 0x001e }
            goto L_0x0025
        L_0x001e:
            r11 = move-exception
            goto L_0x013f
        L_0x0021:
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.sp.eV()     // Catch:{ all -> 0x001e }
        L_0x0025:
            r6 = 7
            java.lang.String r7 = "req_type"
            if (r13 != r6) goto L_0x0034
            if (r12 == 0) goto L_0x004e
            int r6 = r12.vDE     // Catch:{ all -> 0x001e }
            if (r6 <= 0) goto L_0x004e
            r4.put(r7, r6)     // Catch:{ all -> 0x001e }
            goto L_0x004e
        L_0x0034:
            r6 = 8
            if (r13 != r6) goto L_0x0042
            if (r12 == 0) goto L_0x004e
            int r6 = r12.Eq     // Catch:{ all -> 0x001e }
            if (r6 <= 0) goto L_0x004e
            r4.put(r7, r6)     // Catch:{ all -> 0x001e }
            goto L_0x004e
        L_0x0042:
            r6 = 3
            if (r13 != r6) goto L_0x004e
            if (r12 == 0) goto L_0x004e
            int r6 = r12.EM     // Catch:{ all -> 0x001e }
            if (r6 <= 0) goto L_0x004e
            r4.put(r7, r6)     // Catch:{ all -> 0x001e }
        L_0x004e:
            com.bytedance.sdk.openadsdk.core.settings.rJU r6 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x0076 }
            java.lang.String r6 = r6.VH()     // Catch:{ all -> 0x0076 }
            com.bytedance.sdk.openadsdk.core.settings.rJU r7 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x0076 }
            java.lang.String r7 = r7.Dv()     // Catch:{ all -> 0x0076 }
            if (r6 == 0) goto L_0x0076
            if (r7 == 0) goto L_0x0076
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ all -> 0x0076 }
            r8.<init>()     // Catch:{ all -> 0x0076 }
            java.lang.String r9 = "version"
            r8.put(r9, r6)     // Catch:{ all -> 0x0076 }
            java.lang.String r6 = "param"
            r8.put(r6, r7)     // Catch:{ all -> 0x0076 }
            java.lang.String r6 = "abtest"
            r4.put(r6, r8)     // Catch:{ all -> 0x0076 }
        L_0x0076:
            java.lang.String r6 = "request_id"
            r4.put(r6, r5)     // Catch:{ all -> 0x001e }
            com.bytedance.sdk.openadsdk.utils.sp.Is((org.json.JSONObject) r4)     // Catch:{ all -> 0x001e }
            r4.put(r2, r1)     // Catch:{ all -> 0x001e }
            java.lang.String r6 = "js_render_ver"
            java.lang.String r7 = com.bytedance.sdk.openadsdk.core.Da.eAq.vDE()     // Catch:{ all -> 0x001e }
            r4.put(r6, r7)     // Catch:{ all -> 0x001e }
            java.lang.String r6 = "js_render_v3_ver"
            java.lang.String r7 = com.bytedance.sdk.openadsdk.core.Da.eAq.Eq()     // Catch:{ all -> 0x001e }
            r4.put(r6, r7)     // Catch:{ all -> 0x001e }
            java.lang.String r6 = "source_type"
            r4.put(r6, r0)     // Catch:{ all -> 0x001e }
            org.json.JSONObject r6 = r10.Eq()     // Catch:{ all -> 0x001e }
            r4.put(r0, r6)     // Catch:{ all -> 0x001e }
            android.content.Context r0 = r10.Is     // Catch:{ all -> 0x001e }
            r6 = 1
            org.json.JSONObject r0 = com.bytedance.sdk.openadsdk.utils.DeviceUtils.Is((android.content.Context) r0, (boolean) r6)     // Catch:{ all -> 0x001e }
            java.lang.String r7 = "device"
            r4.put(r7, r0)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = "user"
            org.json.JSONObject r7 = Is((com.bytedance.sdk.openadsdk.AdSlot) r11)     // Catch:{ all -> 0x001e }
            r4.put(r0, r7)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = "ua"
            java.lang.String r7 = com.bytedance.sdk.openadsdk.utils.sp.EM()     // Catch:{ all -> 0x001e }
            r4.put(r0, r7)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = "channel"
            java.lang.String r7 = "main"
            r4.put(r0, r7)     // Catch:{ all -> 0x001e }
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch:{ all -> 0x001e }
            r0.<init>()     // Catch:{ all -> 0x001e }
            org.json.JSONObject r13 = r10.Is((com.bytedance.sdk.openadsdk.AdSlot) r11, (int) r13, (com.bytedance.sdk.openadsdk.core.model.Xfp) r12)     // Catch:{ all -> 0x001e }
            r0.put(r13)     // Catch:{ all -> 0x001e }
            java.lang.String r13 = "adslots"
            r4.put(r13, r0)     // Catch:{ all -> 0x001e }
            r10.Is((org.json.JSONObject) r4, (com.bytedance.sdk.openadsdk.core.model.Xfp) r12)     // Catch:{ all -> 0x001e }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x001e }
            r7 = 1000(0x3e8, double:4.94E-321)
            long r12 = r12 / r7
            java.lang.String r0 = "ts"
            r4.put(r0, r12)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = ""
            java.lang.String r7 = r11.getCodeId()     // Catch:{ all -> 0x001e }
            if (r7 == 0) goto L_0x00fe
            if (r5 == 0) goto L_0x00fe
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ all -> 0x001e }
            java.lang.String r11 = r11.getCodeId()     // Catch:{ all -> 0x001e }
            java.lang.String r11 = r12.concat(r11)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = r11.concat(r5)     // Catch:{ all -> 0x001e }
        L_0x00fe:
            java.lang.String r11 = "req_sign"
            java.lang.String r12 = com.bytedance.sdk.component.utils.eV.Is((java.lang.String) r0)     // Catch:{ all -> 0x001e }
            r4.put(r11, r12)     // Catch:{ all -> 0x001e }
            int r11 = com.bytedance.sdk.openadsdk.core.VH.Eq.eV()     // Catch:{ all -> 0x001e }
            if (r11 == 0) goto L_0x011a
            java.lang.String r11 = "pglx"
            int r12 = com.bytedance.sdk.openadsdk.core.VH.Eq.eV()     // Catch:{ all -> 0x001e }
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ all -> 0x001e }
            r4.put(r11, r12)     // Catch:{ all -> 0x001e }
        L_0x011a:
            java.lang.String r11 = "adx_id"
            com.bytedance.sdk.openadsdk.core.VH r12 = com.bytedance.sdk.openadsdk.core.VH.vDE()     // Catch:{ all -> 0x001e }
            java.lang.String r12 = r12.SSI()     // Catch:{ all -> 0x001e }
            r4.put(r11, r12)     // Catch:{ all -> 0x001e }
            com.bytedance.sdk.openadsdk.rJU.vDE r11 = com.bytedance.sdk.openadsdk.rJU.vDE.Is()     // Catch:{ all -> 0x001e }
            r11.Is((org.json.JSONObject) r4)     // Catch:{ all -> 0x001e }
            com.bytedance.sdk.component.embedapplog.PangleEncryptConstant$CryptDataScene r11 = com.bytedance.sdk.component.embedapplog.PangleEncryptConstant.CryptDataScene.GET_ADS     // Catch:{ all -> 0x001e }
            org.json.JSONObject r3 = Is((com.bytedance.sdk.component.embedapplog.PangleEncryptConstant.CryptDataScene) r11, (org.json.JSONObject) r4)     // Catch:{ all -> 0x001e }
            if (r3 == 0) goto L_0x0148
            r3.put(r2, r1)     // Catch:{ all -> 0x001e }
            java.lang.String r11 = "oversea_version_type"
            r3.put(r11, r6)     // Catch:{ all -> 0x001e }
            goto L_0x0148
        L_0x013f:
            java.lang.String r12 = "body data exception"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r12, (java.lang.Object[]) r11)
        L_0x0148:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.Is(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Xfp, int):org.json.JSONObject");
    }

    public static JSONArray Eq(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.nO.Is.Is> Is2 = com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(str);
            if (Is2 != null) {
                if (Is2.size() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.sdk.openadsdk.core.nO.Is.Is next : Is2) {
                        if (next != null && !TextUtils.isEmpty(next.eV())) {
                            JSONObject jSONObject = new JSONObject();
                            String[] split = next.Is().split("_");
                            if (split.length == 2) {
                                jSONObject.put("id", split[1]);
                                jSONObject.put("md5", next.vDE());
                                jSONArray.put(jSONObject);
                            }
                        }
                    }
                    return jSONArray;
                }
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ySz.Is("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    private void Is(JSONObject jSONObject, Xfp xfp) {
        JSONArray jSONArray;
        if (xfp != null && (jSONArray = xfp.eV) != null) {
            try {
                jSONObject.put("source_temai_product_ids", jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    public void Is(AdSlot adSlot, Xfp xfp, int i, ySz.Is is) {
        boolean z = true;
        if (xfp != null && (xfp.vDE == 2 || xfp.Eq == 2 || xfp.EM == 2)) {
            adSlot.setPreload(true);
        }
        if (adSlot.isPreload() || xfp == null || xfp.rJU) {
            z = false;
        }
        final com.bytedance.sdk.openadsdk.core.Is.Is is2 = new com.bytedance.sdk.openadsdk.core.Is.Is(is, adSlot, z);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            final AdSlot adSlot2 = adSlot;
            final Xfp xfp2 = xfp;
            final int i2 = i;
            Bm.vDE().post(new Da("getAd") {
                public void run() {
                    feP.this.vDE(adSlot2, xfp2, i2, is2);
                }
            });
        } else {
            vDE(adSlot, xfp, i, is2);
        }
        if (com.bytedance.sdk.openadsdk.feP.Is.Eq()) {
            Bm.bTR();
        }
    }

    /* access modifiers changed from: private */
    public void Is(EM em, IOException iOException, com.bytedance.sdk.component.bTR.vDE vde, final AdSlot adSlot, boolean z, Map<String, Object> map, ySz.Is is, Eq eq) {
        String str;
        int i;
        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                com.bytedance.sdk.openadsdk.uQ.vDE.Is cWbN6pumKk = C3038OoooO.cWbN6pumKk("get_ad");
                cWbN6pumKk.Eq(adSlot.getCodeId());
                cWbN6pumKk.EM(sp.Eq(adSlot.getDurationSlotType()));
                cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                return cWbN6pumKk;
            }
        });
        if (vde != null) {
            str = vde.vDE();
        } else if (iOException != null) {
            str = iOException.getMessage();
        } else {
            str = "";
        }
        Zgl vDE2 = Zgl.vDE();
        if (z) {
            map.put("pgad_end", Long.valueOf(vDE2.Is));
        }
        if (uQ.EM().UYW() && zN.Is().EM() == 1) {
            sp.Is("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.Is);
        }
        if (vde != null) {
            i = vde.Is();
        } else {
            i = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION : IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
        }
        if (is != null) {
            is.Is(i, str);
        }
        eq.Is(i);
        Eq.Is(eq);
        rJU.Eq.incrementAndGet();
        rJU.Is.incrementAndGet();
        rJU.bTR.incrementAndGet();
        rJU.eV();
        rJU.Is(i, str);
        rJU.Eq();
        eV.Is("get_ad", em.EM(), i, str);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(20:36|(1:40)|41|(2:43|(10:45|(13:53|54|(6:56|57|58|59|60|(1:62))(1:64)|63|(3:66|(1:68)(1:69)|70)|71|74|75|(1:77)|78|(1:91)(2:(4:83|84|85|86)(1:89)|90)|92|93)|72|74|75|(0)|78|(0)(0)|92|93))(1:46)|47|49|51|53|54|(0)(0)|63|(0)|71|74|75|(0)|78|(0)(0)|92|93) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:74:0x01b0 */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0137 A[SYNTHETIC, Splitter:B:56:0x0137] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0148 A[Catch:{ Exception -> 0x01b0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014d A[Catch:{ Exception -> 0x01b0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01cb A[Catch:{ all -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01e6 A[Catch:{ all -> 0x005f }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0225 A[Catch:{ all -> 0x021a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.sdk.component.bTR.vDE.Eq r25, com.bytedance.sdk.component.bTR.vDE r26, boolean r27, java.util.Map<java.lang.String, java.lang.Object> r28, com.bytedance.sdk.openadsdk.utils.Zgl r29, com.bytedance.sdk.openadsdk.AdSlot r30, com.bytedance.sdk.openadsdk.core.model.Eq r31, com.bytedance.sdk.openadsdk.core.ySz.Is r32, com.bytedance.sdk.openadsdk.core.model.Xfp r33, int r34) {
        /*
            r24 = this;
            r11 = r24
            r0 = r29
            r1 = r30
            r10 = r31
            r9 = r32
            r3 = r33
            if (r27 == 0) goto L_0x0015
            java.lang.String r2 = "pgad_end"
            r4 = r28
            r4.put(r2, r0)
        L_0x0015:
            if (r26 == 0) goto L_0x028e
            boolean r2 = r26.rJU()
            java.lang.String r8 = "get_ad"
            if (r2 == 0) goto L_0x0253
            com.bytedance.sdk.openadsdk.core.feP$11 r2 = new com.bytedance.sdk.openadsdk.core.feP$11
            r2.<init>(r1)
            com.bytedance.sdk.openadsdk.uQ.Eq.vDE(r2)
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.EM.Is.rJU.vDE
            r2.incrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.EM.Is.rJU.Is
            r2.incrementAndGet()
            com.bytedance.sdk.openadsdk.utils.Zgl r5 = com.bytedance.sdk.openadsdk.utils.Zgl.vDE()     // Catch:{ all -> 0x005f }
            java.lang.String r2 = r26.EM()     // Catch:{ all -> 0x005f }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ all -> 0x005f }
            r4.<init>(r2)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.settings.rJU r6 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x005f }
            boolean r6 = r6.UYW()     // Catch:{ all -> 0x005f }
            r7 = 1
            if (r6 == 0) goto L_0x0065
            com.bytedance.sdk.openadsdk.core.hi r6 = com.bytedance.sdk.openadsdk.core.zN.Is()     // Catch:{ all -> 0x005f }
            int r6 = r6.EM()     // Catch:{ all -> 0x005f }
            if (r6 != r7) goto L_0x0065
            java.lang.String r6 = r4.toString()     // Catch:{ all -> 0x005f }
            java.lang.String r12 = "Pangle_Debug_Mode"
            android.content.Context r13 = r11.Is     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.utils.sp.Is((java.lang.String) r12, (java.lang.String) r6, (android.content.Context) r13)     // Catch:{ all -> 0x005f }
            goto L_0x0065
        L_0x005f:
            r0 = move-exception
            r14 = r8
            r15 = r9
            r12 = r10
            goto L_0x022c
        L_0x0065:
            r10.Is((java.lang.String) r2)     // Catch:{ all -> 0x005f }
            org.json.JSONObject r4 = r11.Is((org.json.JSONObject) r4)     // Catch:{ all -> 0x005f }
            if (r4 != 0) goto L_0x007a
            r11.Is((com.bytedance.sdk.openadsdk.core.ySz.Is) r9, (com.bytedance.sdk.openadsdk.core.model.Eq) r10)     // Catch:{ all -> 0x005f }
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.sdk.openadsdk.EM.Is.rJU.rJU     // Catch:{ all -> 0x005f }
            r0.incrementAndGet()     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()     // Catch:{ all -> 0x005f }
            return
        L_0x007a:
            com.bytedance.sdk.openadsdk.core.feP$Is r1 = com.bytedance.sdk.openadsdk.core.feP.Is.Is(r4, r1, r3, r10)     // Catch:{ all -> 0x005f }
            java.util.ArrayList<java.lang.Integer> r4 = r1.nO     // Catch:{ all -> 0x005f }
            r10.Is((java.util.ArrayList<java.lang.Integer>) r4)     // Catch:{ all -> 0x005f }
            android.content.Context r4 = r11.Is     // Catch:{ all -> 0x005f }
            java.lang.String r6 = r1.VH     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.eAq.Is(r4, r6)     // Catch:{ all -> 0x005f }
            int r4 = r1.EM     // Catch:{ all -> 0x005f }
            r6 = 20000(0x4e20, float:2.8026E-41)
            if (r4 == r6) goto L_0x00c1
            r10.Is((int) r4)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x005f }
            boolean r0 = r0.zN()     // Catch:{ all -> 0x005f }
            if (r0 != 0) goto L_0x00ae
            int r0 = r1.EM     // Catch:{ all -> 0x005f }
            r2 = 40029(0x9c5d, float:5.6093E-41)
            if (r0 != r2) goto L_0x00ae
            r0 = -100
            java.lang.String r1 = com.bytedance.sdk.openadsdk.core.Da.Is(r0)     // Catch:{ all -> 0x005f }
            r9.Is((int) r0, (java.lang.String) r1)     // Catch:{ all -> 0x005f }
            goto L_0x00b5
        L_0x00ae:
            int r0 = r1.EM     // Catch:{ all -> 0x005f }
            java.lang.String r1 = r1.eV     // Catch:{ all -> 0x005f }
            r9.Is((int) r0, (java.lang.String) r1)     // Catch:{ all -> 0x005f }
        L_0x00b5:
            com.bytedance.sdk.openadsdk.core.model.Eq.Is((com.bytedance.sdk.openadsdk.core.model.Eq) r31)     // Catch:{ all -> 0x005f }
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.sdk.openadsdk.EM.Is.rJU.rJU     // Catch:{ all -> 0x005f }
            r0.incrementAndGet()     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()     // Catch:{ all -> 0x005f }
            return
        L_0x00c1:
            com.bytedance.sdk.openadsdk.core.model.Is r4 = r1.Da     // Catch:{ all -> 0x005f }
            if (r4 != 0) goto L_0x00d1
            r11.Is((com.bytedance.sdk.openadsdk.core.ySz.Is) r9, (com.bytedance.sdk.openadsdk.core.model.Eq) r10)     // Catch:{ all -> 0x005f }
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.sdk.openadsdk.EM.Is.rJU.eV     // Catch:{ all -> 0x005f }
            r0.incrementAndGet()     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()     // Catch:{ all -> 0x005f }
            return
        L_0x00d1:
            boolean r4 = r11.Is((com.bytedance.sdk.openadsdk.core.model.Is) r4, (com.bytedance.sdk.openadsdk.core.ySz.Is) r9)     // Catch:{ all -> 0x005f }
            if (r4 == 0) goto L_0x00d8
            return
        L_0x00d8:
            com.bytedance.sdk.openadsdk.core.model.Is r4 = r1.Da     // Catch:{ all -> 0x005f }
            r4.Eq((java.lang.String) r2)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.utils.Zgl r6 = com.bytedance.sdk.openadsdk.utils.Zgl.vDE()     // Catch:{ all -> 0x005f }
            if (r3 == 0) goto L_0x00ec
            com.bytedance.sdk.openadsdk.core.model.zN r2 = r3.PLq     // Catch:{ all -> 0x005f }
            if (r2 == 0) goto L_0x00ec
            int r4 = r1.Is     // Catch:{ all -> 0x005f }
            r2.Is(r0, r5, r4, r6)     // Catch:{ all -> 0x005f }
        L_0x00ec:
            boolean r2 = com.bytedance.sdk.openadsdk.feP.Is.EM()     // Catch:{ all -> 0x005f }
            r4 = 0
            if (r2 == 0) goto L_0x00f8
            r2 = r34
            if (r2 != r7) goto L_0x00fa
            goto L_0x00fb
        L_0x00f8:
            r2 = r34
        L_0x00fa:
            r7 = r4
        L_0x00fb:
            if (r7 == 0) goto L_0x01ae
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r12 = r12.eV()     // Catch:{ all -> 0x005f }
            if (r12 == 0) goto L_0x01ae
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r12 = r12.eV()     // Catch:{ all -> 0x005f }
            boolean r12 = r12.isEmpty()     // Catch:{ all -> 0x005f }
            if (r12 != 0) goto L_0x01ae
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r12 = r12.eV()     // Catch:{ all -> 0x005f }
            java.lang.Object r12 = r12.get(r4)     // Catch:{ all -> 0x005f }
            r18 = r12
            com.bytedance.sdk.openadsdk.core.model.feP r18 = (com.bytedance.sdk.openadsdk.core.model.feP) r18     // Catch:{ all -> 0x005f }
            java.lang.String r15 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r34)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.Is r12 = r1.Da     // Catch:{ all -> 0x005f }
            boolean r20 = r12.VH()     // Catch:{ all -> 0x005f }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ all -> 0x005f }
            r14.<init>()     // Catch:{ all -> 0x005f }
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ all -> 0x005f }
            r13.<init>()     // Catch:{ all -> 0x005f }
            r16 = 0
            if (r3 == 0) goto L_0x0148
            com.bytedance.sdk.openadsdk.utils.Zgl r12 = r3.nO     // Catch:{ Exception -> 0x01ae }
            r27 = r5
            long r4 = r12.Is     // Catch:{ Exception -> 0x01b0 }
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 <= 0) goto L_0x0145
            long r16 = r6.Is(r12)     // Catch:{ Exception -> 0x01b0 }
        L_0x0145:
            r4 = r16
            goto L_0x014b
        L_0x0148:
            r27 = r5
            goto L_0x0145
        L_0x014b:
            if (r18 == 0) goto L_0x016e
            boolean r12 = r18.Gj()     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "is_new_engine"
            r13.put(r0, r12)     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "webview_cache_size"
            if (r12 == 0) goto L_0x0163
            com.bytedance.sdk.component.adexpress.eV.eV r12 = com.bytedance.sdk.component.adexpress.eV.eV.Is()     // Catch:{ Exception -> 0x01b0 }
            int r12 = r12.EM()     // Catch:{ Exception -> 0x01b0 }
            goto L_0x016b
        L_0x0163:
            com.bytedance.sdk.component.adexpress.eV.eV r12 = com.bytedance.sdk.component.adexpress.eV.eV.Is()     // Catch:{ Exception -> 0x01b0 }
            int r12 = r12.Eq()     // Catch:{ Exception -> 0x01b0 }
        L_0x016b:
            r13.put(r0, r12)     // Catch:{ Exception -> 0x01b0 }
        L_0x016e:
            com.bytedance.sdk.component.vDE.Is.nO r12 = r26.bTR()     // Catch:{ Exception -> 0x01b0 }
            int r0 = r1.Is     // Catch:{ Exception -> 0x01b0 }
            r22 = 1
            r30 = r13
            r13 = r33
            r2 = r14
            r14 = r29
            r23 = r15
            r15 = r27
            r16 = r0
            r17 = r6
            r19 = r23
            r21 = r30
            Is((com.bytedance.sdk.component.vDE.Is.nO) r12, (com.bytedance.sdk.openadsdk.core.model.Xfp) r13, (com.bytedance.sdk.openadsdk.utils.Zgl) r14, (com.bytedance.sdk.openadsdk.utils.Zgl) r15, (int) r16, (com.bytedance.sdk.openadsdk.utils.Zgl) r17, (com.bytedance.sdk.openadsdk.core.model.feP) r18, (java.lang.String) r19, (boolean) r20, (org.json.JSONObject) r21, (boolean) r22)     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "duration"
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "extra_data"
            r4 = r30
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "tag"
            r4 = r23
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01b0 }
            java.lang.String r0 = "callback_start"
            long r4 = r6.Is()     // Catch:{ Exception -> 0x01b0 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x01b0 }
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ Exception -> 0x01b0 }
            r0.Is((org.json.JSONObject) r2)     // Catch:{ Exception -> 0x01b0 }
            goto L_0x01b0
        L_0x01ae:
            r27 = r5
        L_0x01b0:
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            r9.Is((com.bytedance.sdk.openadsdk.core.model.Is) r0, (com.bytedance.sdk.openadsdk.core.model.Eq) r10)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            r11.Is((com.bytedance.sdk.openadsdk.core.model.Is) r0)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.EM.Is r0 = com.bytedance.sdk.openadsdk.core.EM.Is.Is()     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r1.Da     // Catch:{ all -> 0x005f }
            r0.Is((com.bytedance.sdk.openadsdk.core.model.Is) r2)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.Map r0 = com.bytedance.sdk.openadsdk.core.model.Is.Is((com.bytedance.sdk.openadsdk.core.model.Is) r0)     // Catch:{ all -> 0x005f }
            if (r0 == 0) goto L_0x01d2
            com.bytedance.sdk.openadsdk.bTR.vDE r2 = com.bytedance.sdk.openadsdk.bTR.vDE.Is()     // Catch:{ all -> 0x005f }
            r2.Is((java.util.Map<java.lang.String, com.bytedance.sdk.openadsdk.core.model.feP>) r0)     // Catch:{ all -> 0x005f }
        L_0x01d2:
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r0 = r0.eV()     // Catch:{ all -> 0x005f }
            if (r0 == 0) goto L_0x0225
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r0 = r0.eV()     // Catch:{ all -> 0x005f }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x005f }
            if (r0 != 0) goto L_0x0225
            if (r7 != 0) goto L_0x021c
            com.bytedance.sdk.openadsdk.core.model.Is r0 = r1.Da     // Catch:{ all -> 0x005f }
            java.util.List r0 = r0.eV()     // Catch:{ all -> 0x005f }
            r2 = 0
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.feP r0 = (com.bytedance.sdk.openadsdk.core.model.feP) r0     // Catch:{ all -> 0x005f }
            java.lang.String r12 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r34)     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r1.Da     // Catch:{ all -> 0x005f }
            boolean r13 = r2.VH()     // Catch:{ all -> 0x005f }
            com.bytedance.sdk.component.vDE.Is.nO r2 = r26.bTR()     // Catch:{ all -> 0x005f }
            int r7 = r1.Is     // Catch:{ all -> 0x005f }
            r1 = r24
            r3 = r33
            r4 = r29
            r5 = r27
            r14 = r6
            r6 = r7
            r7 = r14
            r14 = r8
            r8 = r0
            r15 = r9
            r9 = r12
            r12 = r10
            r10 = r13
            r1.Is((com.bytedance.sdk.component.vDE.Is.nO) r2, (com.bytedance.sdk.openadsdk.core.model.Xfp) r3, (com.bytedance.sdk.openadsdk.utils.Zgl) r4, (com.bytedance.sdk.openadsdk.utils.Zgl) r5, (int) r6, (com.bytedance.sdk.openadsdk.utils.Zgl) r7, (com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r9, (boolean) r10)     // Catch:{ all -> 0x021a }
            goto L_0x021f
        L_0x021a:
            r0 = move-exception
            goto L_0x022c
        L_0x021c:
            r14 = r8
            r15 = r9
            r12 = r10
        L_0x021f:
            java.util.concurrent.atomic.AtomicInteger r0 = com.bytedance.sdk.openadsdk.EM.Is.rJU.EM     // Catch:{ all -> 0x021a }
            r0.incrementAndGet()     // Catch:{ all -> 0x021a }
            goto L_0x0228
        L_0x0225:
            r14 = r8
            r15 = r9
            r12 = r10
        L_0x0228:
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()     // Catch:{ all -> 0x021a }
            return
        L_0x022c:
            java.lang.String r1 = "NetApiImpl"
            java.lang.String r2 = "get ad error: "
            com.bytedance.sdk.component.utils.ySz.Is(r1, r2, r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.ySz.Is) r15, (com.bytedance.sdk.openadsdk.core.model.Eq) r12)
            java.util.concurrent.atomic.AtomicInteger r1 = com.bytedance.sdk.openadsdk.EM.Is.rJU.eV
            r1.incrementAndGet()
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()
            java.lang.String r1 = r25.EM()
            r2 = -9
            java.lang.String r3 = r0.getMessage()
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r14, r1, r2, r3)
            java.lang.String r1 = ""
            java.lang.String r2 = "parse_error"
            com.bytedance.sdk.openadsdk.ApmHelper.reportCustomError(r1, r2, r0)
            return
        L_0x0253:
            r14 = r8
            r15 = r9
            r12 = r10
            com.bytedance.sdk.openadsdk.core.feP$12 r0 = new com.bytedance.sdk.openadsdk.core.feP$12
            r0.<init>(r1)
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r0)
            int r0 = r26.Is()
            java.lang.String r1 = r26.vDE()
            r15.Is((int) r0, (java.lang.String) r1)
            r12.Is((int) r0)
            com.bytedance.sdk.openadsdk.core.model.Eq.Is((com.bytedance.sdk.openadsdk.core.model.Eq) r31)
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.EM.Is.rJU.Da
            r2.incrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq
            r2.incrementAndGet()
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.EM.Is.rJU.Is
            r2.incrementAndGet()
            com.bytedance.sdk.openadsdk.EM.Is.rJU.eV()
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Is(r0, r1)
            com.bytedance.sdk.openadsdk.EM.Is.rJU.Eq()
            java.lang.String r2 = r25.EM()
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r14, r2, r0, r1)
        L_0x028e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.Is(com.bytedance.sdk.component.bTR.vDE.Eq, com.bytedance.sdk.component.bTR.vDE, boolean, java.util.Map, com.bytedance.sdk.openadsdk.utils.Zgl, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Eq, com.bytedance.sdk.openadsdk.core.ySz$Is, com.bytedance.sdk.openadsdk.core.model.Xfp, int):void");
    }

    @DungeonFlag
    private JSONObject vDE(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("timestamp", System.currentTimeMillis());
            jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            JSONObject jSONObject4 = new JSONObject(str);
            jSONObject4.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            jSONObject3.put("extra", jSONObject4.toString());
            jSONObject3.put("filter_words", Is(list));
            jSONObject3.put("dislike_source", str3);
            if (vZ.eC().OD() && jSONObject != null && !TextUtils.isEmpty(str2)) {
                jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.Is.Is(jSONObject).toString());
                jSONObject3.put("feedback_type", 1);
                jSONObject3.put("user_description", str2);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject2.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    @NonNull
    private Map<String, String> vDE() {
        return C3038OoooO.OooO0oo(dc.K, "application/octet-stream;tt-data=a");
    }

    private static String vDE(AdSlot adSlot) {
        String sWS = VH.vDE().sWS();
        if (adSlot == null) {
            return TextUtils.isEmpty(sWS) ? "" : sWS;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(sWS)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return sWS;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", (String) null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(sWS);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", (String) null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return sWS;
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public static String vDE(int i, String str) {
        Object obj;
        if (i == 3) {
            return com.bytedance.sdk.component.utils.Is.Eq(str);
        }
        if (i == 4) {
            Pair<Integer, String> decryptType4 = PangleEncryptManager.decryptType4(str);
            if (decryptType4 == null || (obj = decryptType4.second) == null) {
                int i2 = 0;
                iEF.Is(false);
                if (decryptType4 != null) {
                    i2 = ((Integer) decryptType4.first).intValue();
                }
                iEF.Is(2, PangleEncryptConstant.CryptDataScene.GET_ADS, i2);
            } else {
                String str2 = (String) obj;
                iEF.Is(true);
                return str2;
            }
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.EM.eV vDE(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        String str = "error unknown";
        long currentTimeMillis = System.currentTimeMillis();
        if (!VH.Is() || !uQ.EM().qd() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
        boolean z3 = false;
        try {
            JSONObject Is2 = Is(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            vDE2.Is(Is2.toString(), uQ.EM().YWK());
            vDE2.vDE(sp.EM("/api/ad/union/sdk/stats/batch/"));
            Is(vDE2, Is2);
            vDE2.vDE(Command.HTTP_HEADER_USER_AGENT, sp.EM());
            if (vZ.eC().zcA()) {
                vDE2.vDE("_disable_retry", "1");
            }
            com.bytedance.sdk.component.bTR.vDE Is3 = vDE2.Is();
            if (Is3 == null) {
                try {
                    return new com.bytedance.sdk.openadsdk.EM.eV(false, 0, str, false);
                } catch (Throwable unused) {
                    i2 = 0;
                    z = false;
                    z2 = z3;
                    i = i2;
                    com.bytedance.sdk.openadsdk.EM.Is.Is.Is(com.bytedance.sdk.openadsdk.EM.Is.Is.vDE, z2, i, System.currentTimeMillis() - currentTimeMillis);
                    return new com.bytedance.sdk.openadsdk.EM.eV(z2, i, str, z);
                }
            } else {
                if (!Is3.rJU() || TextUtils.isEmpty(Is3.EM())) {
                    z2 = false;
                    z = false;
                } else {
                    JSONObject jSONObject2 = new JSONObject(Is3.EM());
                    int optInt = jSONObject2.optInt("code", -1);
                    str = jSONObject2.optString("data", "");
                    z = true;
                    z2 = optInt == 20000;
                    if (optInt != 60005) {
                        z = false;
                    }
                }
                try {
                    i = Is3.Is();
                    if (!Is3.rJU()) {
                        str = Is3.vDE();
                        com.bytedance.sdk.openadsdk.utils.feP.Is(vDE2.EM());
                    }
                } catch (Throwable unused2) {
                    i2 = 0;
                    z3 = z2;
                    z2 = z3;
                    i = i2;
                    com.bytedance.sdk.openadsdk.EM.Is.Is.Is(com.bytedance.sdk.openadsdk.EM.Is.Is.vDE, z2, i, System.currentTimeMillis() - currentTimeMillis);
                    return new com.bytedance.sdk.openadsdk.EM.eV(z2, i, str, z);
                }
                com.bytedance.sdk.openadsdk.EM.Is.Is.Is(com.bytedance.sdk.openadsdk.EM.Is.Is.vDE, z2, i, System.currentTimeMillis() - currentTimeMillis);
                return new com.bytedance.sdk.openadsdk.EM.eV(z2, i, str, z);
            }
        } catch (Throwable unused3) {
            com.bytedance.sdk.openadsdk.EM.Is.Is.Is(com.bytedance.sdk.openadsdk.EM.Is.Is.vDE, false, 0, System.currentTimeMillis() - currentTimeMillis);
            return new com.bytedance.sdk.openadsdk.EM.eV(false, 0, str, false);
        }
    }

    public static JSONArray vDE(String str) {
        try {
            Set<String> vDE2 = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.vDE(str);
            if (vDE2 != null) {
                if (vDE2.size() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (String Is2 : vDE2) {
                        com.bytedance.sdk.component.adexpress.Is.Eq.vDE Is3 = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Is(Is2);
                        if (Is3 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("id", Is3.vDE());
                            jSONObject.put("md5", Is3.Eq());
                            jSONArray.put(jSONObject);
                        }
                    }
                    return jSONArray;
                }
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ySz.Is("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Is(com.bytedance.sdk.openadsdk.core.model.Is r10, com.bytedance.sdk.openadsdk.core.ySz.Is r11) {
        /*
            r9 = this;
            r0 = 1
            r1 = 40053(0x9c75, float:5.6126E-41)
            if (r10 != 0) goto L_0x000e
            java.lang.String r10 = com.bytedance.sdk.openadsdk.core.Da.Is(r1)
            r11.Is((int) r1, (java.lang.String) r10)
            return r0
        L_0x000e:
            java.util.List r10 = r10.eV()
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L_0x005f
            java.util.Iterator r10 = r10.iterator()
        L_0x001c:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x005f
            java.lang.Object r2 = r10.next()
            r5 = r2
            com.bytedance.sdk.openadsdk.core.model.feP r5 = (com.bytedance.sdk.openadsdk.core.model.feP) r5
            com.bytedance.sdk.openadsdk.core.model.vDE r2 = r5.ff()
            java.lang.String r2 = r2.vDE()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x0045
            com.bytedance.sdk.openadsdk.core.model.vDE r2 = r5.ff()
            java.lang.String r2 = r2.Eq()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x001c
        L_0x0045:
            java.lang.String r10 = com.bytedance.sdk.openadsdk.core.Da.Is(r1)
            r11.Is((int) r1, (java.lang.String) r10)
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r6 = com.bytedance.sdk.openadsdk.utils.sp.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            com.bytedance.sdk.openadsdk.core.feP$13 r8 = new com.bytedance.sdk.openadsdk.core.feP$13
            r8.<init>(r5)
            java.lang.String r7 = "material_error"
            com.bytedance.sdk.openadsdk.EM.Eq.Is((long) r3, (com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r6, (java.lang.String) r7, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) r8)
            return r0
        L_0x005f:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.Is(com.bytedance.sdk.openadsdk.core.model.Is, com.bytedance.sdk.openadsdk.core.ySz$Is):boolean");
    }

    private void Is(com.bytedance.sdk.openadsdk.core.model.Is is) {
        List<com.bytedance.sdk.openadsdk.core.model.feP> eV = is.eV();
        if (eV != null && eV.size() != 0) {
            for (int i = 0; i < eV.size(); i++) {
                com.bytedance.sdk.openadsdk.core.model.feP fep = eV.get(i);
                if (fep != null && fep.UYW() == null) {
                    com.bytedance.sdk.openadsdk.core.model.feP fep2 = fep;
                    Is("", 0, 0, fep.Kc(), fep2);
                    Is("", 0, 0, fep.mZS(), fep2);
                    List<YWK> ki = fep.ki();
                    if (ki != null && ki.size() > 0) {
                        for (int i2 = 0; i2 < ki.size(); i2++) {
                            Is(fep, ki.get(i2));
                        }
                    }
                    if (fep.Zs() != null) {
                        Is(fep.Zs().OooOOo(), fep.Zs().SJowARcXwM(), fep.Zs().OooOo(), (YWK) null, fep);
                    }
                }
            }
        }
    }

    private void Is(String str, int i, int i2, YWK ywk, com.bytedance.sdk.openadsdk.core.model.feP fep) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(str).Is(i).vDE(i2).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Eq(1).Is(new com.bytedance.sdk.openadsdk.VH.vDE(fep, str, (com.bytedance.sdk.component.eV.YWK) null), 4);
        } else if (ywk != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ywk).Eq(1).Is(new com.bytedance.sdk.openadsdk.VH.vDE(fep, ywk.Is(), (com.bytedance.sdk.component.eV.YWK) null), 4);
        }
    }

    private void Is(com.bytedance.sdk.openadsdk.core.model.feP fep, YWK ywk) {
        if (ywk != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ywk).Eq(1).Is(new com.bytedance.sdk.openadsdk.VH.vDE(fep, ywk.Is(), new com.bytedance.sdk.component.eV.YWK() {
                public void Is(int i, String str, @Nullable Throwable th) {
                }

                public void Is(PLq pLq) {
                }
            }), 4);
        }
    }

    private void Is(nO nOVar, Xfp xfp, Zgl zgl, Zgl zgl2, int i, Zgl zgl3, com.bytedance.sdk.openadsdk.core.model.feP fep, String str, boolean z) {
        Xfp xfp2 = xfp;
        if (uQ.EM().vNj()) {
            JSONObject jSONObject = new JSONObject();
            long j = 0;
            if (xfp2 != null) {
                try {
                    Zgl zgl4 = xfp2.nO;
                    if (zgl4.Is > 0) {
                        j = zgl3.Is(zgl4);
                        long j2 = j;
                        Is(nOVar, xfp, zgl, zgl2, i, zgl3, fep, str, z, jSONObject, false);
                        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, str, "load_ad_time", j2, jSONObject);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            Zgl zgl5 = zgl3;
            long j22 = j;
            Is(nOVar, xfp, zgl, zgl2, i, zgl3, fep, str, z, jSONObject, false);
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, str, "load_ad_time", j22, jSONObject);
        }
    }

    private static void Is(nO nOVar, Xfp xfp, Zgl zgl, Zgl zgl2, int i, Zgl zgl3, com.bytedance.sdk.openadsdk.core.model.feP fep, String str, boolean z, JSONObject jSONObject, boolean z2) throws JSONException {
        if (xfp != null) {
            Zgl zgl4 = xfp.nO;
            if (zgl4.Is > 0) {
                jSONObject.put("client_start_time", zgl.Is(zgl4));
            }
        }
        jSONObject.put("network_time", zgl2.Is(zgl));
        jSONObject.put("sever_time", i);
        jSONObject.put("client_end_time", zgl3.Is(zgl2));
        if (z) {
            jSONObject.put("is_choose_ad", true);
        }
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", fep.Xfp() ? 1 : 0);
        }
        if (fep != null) {
            jSONObject.put("render_control_type", fep.Lv());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.eV.eV.Is().Eq());
        jSONObject.put("sync_barrier_open", z2 ? 1 : 0);
        long j = nOVar.vDE;
        if (j > 0) {
            jSONObject.put("enqueue_2_run_ts", nOVar.Eq - j);
            jSONObject.put("run_2_connect_end_ts", nOVar.eV - nOVar.vDE);
            jSONObject.put("connect_end_2_response_end_ts", nOVar.rJU - nOVar.eV);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - nOVar.rJU);
        }
    }

    @DungeonFlag
    public com.bytedance.sdk.openadsdk.EM.eV Is(JSONObject jSONObject, String str, boolean z) {
        Object obj;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            byte[] bArr = null;
            if (!VH.Is()) {
                return null;
            }
            EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
            vDE2.vDE(str);
            if (vZ.eC().fbV()) {
                vDE2.vDE("_disable_retry", "1");
            }
            boolean z2 = true;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.rJU eC = vZ.eC();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean Is2 = eC.Is(cryptDataScene);
                byte[] eV = eV(jSONObject.toString());
                if (Is2) {
                    Pair<Integer, byte[]> encryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(eV);
                    if (encryptType4WithoutBase64 == null || (obj = encryptType4WithoutBase64.second) == null || ((byte[]) obj).length <= 0) {
                        int intValue = encryptType4WithoutBase64 != null ? ((Integer) encryptType4WithoutBase64.first).intValue() : 0;
                        iEF.vDE(false);
                        iEF.Is(1, cryptDataScene, intValue);
                    } else {
                        bArr = (byte[]) obj;
                        iEF.vDE(true);
                    }
                }
                if (bArr != null) {
                    vDE2.vDE("Content-Encoding", "union_sdk_encode");
                    vDE2.vDE("x-pgli18n", "4");
                    vDE2.Is("application/octet-stream;tt-data=a", bArr);
                } else {
                    bArr = PangleEncryptManager.encryptV3(eV);
                    if (bArr != null) {
                        Is(vDE(), vDE2);
                        vDE2.Is("application/octet-stream;tt-data=a", bArr);
                    }
                }
            }
            if (bArr == null) {
                JSONObject Is3 = com.bytedance.sdk.component.utils.Is.Is(jSONObject);
                if (!Eq(Is3)) {
                    Is3 = jSONObject;
                }
                Is(EM(Is3), vDE2);
                vDE2.Is(Is3.toString(), uQ.EM().YWK());
            }
            com.bytedance.sdk.component.bTR.vDE Is4 = vDE2.Is();
            boolean eV2 = (Is4 == null || !Is4.rJU() || TextUtils.isEmpty(Is4.EM())) ? false : eV(new JSONObject(Is4.EM()));
            String str2 = "error unknown";
            int Is5 = Is4 != null ? Is4.Is() : 0;
            if (eV2 || Is5 != 200) {
                if (!(Is4 == null || Is4.vDE() == null)) {
                    str2 = Is4.vDE();
                }
                z2 = false;
            } else {
                str2 = "server say not success";
            }
            if (Is4 == null) {
                eV.Is("applog", str, -1, "response is null");
            } else if (!Is4.rJU()) {
                eV.Is("applog", str, Is5, Is4.vDE());
            }
            Is(jSONObject, z);
            com.bytedance.sdk.openadsdk.EM.Is.Is.Is(com.bytedance.sdk.openadsdk.EM.Is.Is.Is, eV2, Is5, System.currentTimeMillis() - currentTimeMillis);
            return new com.bytedance.sdk.openadsdk.EM.eV(eV2, Is5, str2, z2);
        } catch (OutOfMemoryError e) {
            com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", e.toString());
            return new com.bytedance.sdk.openadsdk.EM.eV(false, -2, "encrypt_error", false);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ySz.Is("NetApiImpl", "uploadEvent error", th);
            return new com.bytedance.sdk.openadsdk.EM.eV(false, IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "service_busy", false);
        }
    }

    private void Is(Map<String, String> map, EM em) {
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                try {
                    em.vDE((String) next.getKey(), (String) next.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", "ADD header exceptopn", e.getMessage());
                }
            }
        }
        try {
            em.vDE(Command.HTTP_HEADER_USER_AGENT, sp.EM());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", "ADD header exceptopn", e2.getMessage());
        }
    }

    private void Is(JSONObject jSONObject, boolean z) {
        Object obj;
        if (VH.vDE().ySz()) {
            try {
                jSONObject.getJSONObject("header").put(fl.f4760b, "4562");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", "reportETEvent error", e.getMessage());
            }
            EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
            vDE2.vDE(sp.uQ());
            byte[] bArr = null;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.rJU eC = vZ.eC();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean Is2 = eC.Is(cryptDataScene);
                byte[] eV = eV(jSONObject.toString());
                if (Is2) {
                    Pair<Integer, byte[]> encryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(eV);
                    if (encryptType4WithoutBase64 == null || (obj = encryptType4WithoutBase64.second) == null || ((byte[]) obj).length <= 0) {
                        int intValue = encryptType4WithoutBase64 != null ? ((Integer) encryptType4WithoutBase64.first).intValue() : 0;
                        iEF.vDE(false);
                        iEF.Is(1, cryptDataScene, intValue);
                    } else {
                        bArr = (byte[]) obj;
                        iEF.vDE(true);
                    }
                }
                if (bArr != null) {
                    vDE2.vDE("Content-Encoding", "union_sdk_encode");
                    vDE2.vDE("x-pgli18n", "4");
                    vDE2.Is("application/octet-stream;tt-data=a", bArr);
                } else {
                    bArr = PangleEncryptManager.encryptV3(eV);
                    if (bArr != null) {
                        Is(vDE(), vDE2);
                        vDE2.Is("application/octet-stream;tt-data=a", bArr);
                    }
                }
            }
            if (bArr == null) {
                JSONObject Is3 = com.bytedance.sdk.component.utils.Is.Is(jSONObject);
                if (Eq(Is3)) {
                    jSONObject = Is3;
                }
                Is(EM(jSONObject), vDE2);
                vDE2.Is(jSONObject.toString(), uQ.EM().YWK());
            }
            vDE2.Is(7);
            vDE2.Is("et_applog");
            vDE2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                    if (vde != null && vde.rJU()) {
                        vde.EM();
                    }
                }

                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    public void Is(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        JSONObject vDE2;
        if (VH.Is() && (vDE2 = vDE(str, list, jSONObject, str2, str3)) != null) {
            EM vDE3 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
            final String EM = sp.EM("/api/ad/union/dislike_event/");
            JSONObject Is2 = Is(PangleEncryptConstant.CryptDataScene.DISLIKE, vDE2);
            String jSONObject2 = Is2 != null ? Is2.toString() : null;
            Is(vDE3, Is2);
            vDE3.vDE(EM);
            vDE3.EM(jSONObject2);
            vDE3.Is(7);
            vDE3.Is("dislike");
            com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk("dislike");
                }
            });
            vDE3.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                    if (vde == null) {
                        eV.Is("dislike", EM, -1, "response is null");
                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                return C3038OoooO.cWbN6pumKk("dislike");
                            }
                        });
                    } else if (vde.rJU()) {
                        com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new com.bytedance.sdk.openadsdk.uQ.EM() {
                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                return C3038OoooO.cWbN6pumKk("dislike");
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                return C3038OoooO.cWbN6pumKk("dislike");
                            }
                        });
                        eV.Is("dislike", EM, vde.Is(), vde.vDE());
                    }
                }

                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                    eV.Is("dislike", EM, -1, iOException != null ? iOException.getMessage() : "null");
                    if (eq != null) {
                        com.bytedance.sdk.openadsdk.utils.feP.Is(eq.EM());
                    }
                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk("dislike");
                        }
                    });
                }
            });
            try {
                String optString = new JSONObject(str).optString(BidResponsedEx.KEY_CID, "");
                if (!TextUtils.isEmpty(optString)) {
                    com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is("dislike", optString, (String) null, (String) null);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ySz.Eq(e.getMessage(), new Object[0]);
            }
        }
    }

    private static JSONObject Is(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (!vZ.eC().Is(cryptDataScene)) {
            return com.bytedance.sdk.component.utils.Is.Is(jSONObject);
        }
        JSONObject encryptType4 = PangleEncryptManager.encryptType4(jSONObject, new HO(cryptDataScene));
        iEF.Is(encryptType4);
        return encryptType4;
    }

    private JSONArray Is(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (FilterWord id : list) {
            jSONArray.put(id.getId());
        }
        return jSONArray;
    }

    private void Is(ySz.Is is, Eq eq) {
        is.Is(-1, Da.Is(-1));
        eq.Is(-1);
        Eq.Is(eq);
    }

    /* access modifiers changed from: private */
    public void Is(ySz.vDE vde) {
        vde.Is(-1, Da.Is(-1));
    }

    public static JSONObject Is(AdSlot adSlot) {
        Xfp xfp;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", uQ.EM().Ki());
            jSONObject.put("lmt", DeviceUtils.Eq());
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, VH.vDE().nO());
            jSONObject.put("pa_consent", VH.vDE().PLq());
            jSONObject.put("is_gdpr_user", uQ.EM().sp());
            if (!(adSlot == null || !Xfp.Is.containsKey(Integer.valueOf(adSlot.getCodeId())) || (xfp = Xfp.Is.get(Integer.valueOf(adSlot.getCodeId()))) == null)) {
                jSONObject.put("lastadomain", xfp.vDE());
                jSONObject.put("lastbundle", xfp.Eq());
                jSONObject.put("lastclick", xfp.EM());
                jSONObject.put("lastskip", xfp.eV());
            }
            Is(jSONObject, "keywords", VH.vDE().Bm());
            Is(jSONObject, "data", vDE(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void Is(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put(str, str2);
        }
    }

    private JSONObject Is(AdSlot adSlot, int i, Xfp xfp) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("id", adSlot.getCodeId());
            jSONObject3.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject4 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject4.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject4.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject4.put("ext", adSlot.getExt());
                }
                jSONObject3.put("preview_ads", jSONObject4);
            }
            if (xfp != null) {
                jSONObject3.put("render_method", xfp.VH);
                int i2 = xfp.VH;
                if (i2 == 1) {
                    Is(jSONObject3, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i2 == 2) {
                    Is(jSONObject3, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject3.put("render_method", 1);
                Is(jSONObject3, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject3.put("ptpl_ids", vDE(adSlot.getCodeId()));
            jSONObject3.put("ugen_ptpl_ids", Eq(adSlot.getCodeId()));
            jSONObject3.put("ptpl_ids_v3", Eq(adSlot.getCodeId() + "_v3"));
            jSONObject3.put("pos", AdSlot.getPosition(i));
            jSONObject3.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i == 5) {
                jSONObject3.put("is_origin_ad", true);
            }
            if (!(xfp == null || (jSONObject2 = xfp.bTR) == null)) {
                jSONObject3.put("session_params", jSONObject2);
            }
            if (!(xfp == null || (jSONObject = xfp.Da) == null)) {
                jSONObject3.put("common_params", jSONObject);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i == 7 || i == 8) {
                adCount = 1;
            }
            if (!(xfp == null || xfp.eV == null)) {
                adCount = adSlot.getAdCount();
            }
            jSONObject3.put("ad_count", adCount);
            if (i == 1) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject5.put("rotate_time", adSlot.getRotateTime());
                jSONObject5.put("rotate_order", adSlot.getRotateOrder());
                jSONObject5.put("type", adSlot.getBannerType());
                jSONObject3.put("banner", jSONObject5);
            }
        } catch (Exception unused) {
        }
        return jSONObject3;
    }

    private void Is(JSONObject jSONObject, String str, int i, int i2) {
        if (i > 0 && i2 > 0) {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject2.put("width", i);
                jSONObject2.put("height", i2);
                jSONArray.put(jSONObject2);
                jSONObject.put(str, jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    private void Is(JSONObject jSONObject, String str, float f, float f2) {
        if (f >= 0.0f && f2 >= 0.0f) {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject2.put("width", (int) f);
                jSONObject2.put("height", (int) f2);
                jSONArray.put(jSONObject2);
                jSONObject.put(str, jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    public void Is(JSONObject jSONObject, final ySz.vDE vde) {
        if (!VH.Is()) {
            if (vde != null) {
                vde.Is(1000, "Ad request is temporarily paused, Please contact your AM");
            }
        } else if (jSONObject != null && vde != null) {
            JSONObject Is2 = Is(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
            try {
                vDE2.vDE(com.bytedance.sdk.openadsdk.Da.EM.Is(vDE2, sp.EM("/api/ad/union/sdk/reward_video/reward/")));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Eq("NetApiImpl", e.getMessage());
            }
            Is(vDE2, Is2);
            vDE2.EM(Is2 != null ? Is2.toString() : "");
            vDE2.Is(10);
            vDE2.Is(s.j);
            com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk(s.j);
                }
            });
            vDE2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                /* JADX WARNING: Can't wrap try/catch for region: R(6:6|7|(3:9|10|11)|12|13|(2:15|16)(2:19|(2:21|22)(3:23|25|26))) */
                /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x003a */
                /* JADX WARNING: Removed duplicated region for block: B:15:0x0044 A[Catch:{ JSONException -> 0x004e }] */
                /* JADX WARNING: Removed duplicated region for block: B:19:0x0050 A[Catch:{ JSONException -> 0x004e }] */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq r5, com.bytedance.sdk.component.bTR.vDE r6) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "reward"
                        r1 = -1
                        if (r6 == 0) goto L_0x00b3
                        boolean r2 = r6.rJU()
                        if (r2 == 0) goto L_0x007b
                        java.lang.String r2 = r6.EM()
                        boolean r2 = android.text.TextUtils.isEmpty(r2)
                        if (r2 != 0) goto L_0x007b
                        org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x004e }
                        java.lang.String r6 = r6.EM()     // Catch:{ JSONException -> 0x004e }
                        r5.<init>(r6)     // Catch:{ JSONException -> 0x004e }
                        java.lang.String r6 = "cypher"
                        int r6 = r5.optInt(r6, r1)     // Catch:{ JSONException -> 0x004e }
                        java.lang.String r0 = "message"
                        java.lang.String r0 = r5.optString(r0)     // Catch:{ JSONException -> 0x004e }
                        java.lang.String r6 = com.bytedance.sdk.openadsdk.core.feP.vDE(r6, r0)     // Catch:{ JSONException -> 0x004e }
                        boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ JSONException -> 0x004e }
                        if (r0 != 0) goto L_0x003a
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x003a }
                        r0.<init>(r6)     // Catch:{ all -> 0x003a }
                        r5 = r0
                    L_0x003a:
                        com.bytedance.sdk.openadsdk.core.feP$vDE r5 = com.bytedance.sdk.openadsdk.core.feP.vDE.Is(r5)     // Catch:{ JSONException -> 0x004e }
                        int r6 = r5.Is     // Catch:{ JSONException -> 0x004e }
                        r0 = 20000(0x4e20, float:2.8026E-41)
                        if (r6 == r0) goto L_0x0050
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r5 = r5     // Catch:{ JSONException -> 0x004e }
                        java.lang.String r0 = com.bytedance.sdk.openadsdk.core.Da.Is(r6)     // Catch:{ JSONException -> 0x004e }
                        r5.Is(r6, r0)     // Catch:{ JSONException -> 0x004e }
                        return
                    L_0x004e:
                        r5 = move-exception
                        goto L_0x0062
                    L_0x0050:
                        com.bytedance.sdk.openadsdk.core.model.vW r6 = r5.Eq     // Catch:{ JSONException -> 0x004e }
                        if (r6 != 0) goto L_0x005c
                        com.bytedance.sdk.openadsdk.core.feP r5 = com.bytedance.sdk.openadsdk.core.feP.this     // Catch:{ JSONException -> 0x004e }
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r6 = r5     // Catch:{ JSONException -> 0x004e }
                        r5.Is((com.bytedance.sdk.openadsdk.core.ySz.vDE) r6)     // Catch:{ JSONException -> 0x004e }
                        return
                    L_0x005c:
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r6 = r5     // Catch:{ JSONException -> 0x004e }
                        r6.Is(r5)     // Catch:{ JSONException -> 0x004e }
                        goto L_0x0072
                    L_0x0062:
                        java.lang.String r6 = "NetApiImpl"
                        java.lang.String r5 = r5.getMessage()
                        com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r6, (java.lang.String) r5)
                        com.bytedance.sdk.openadsdk.core.feP r5 = com.bytedance.sdk.openadsdk.core.feP.this
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r6 = r5
                        r5.Is((com.bytedance.sdk.openadsdk.core.ySz.vDE) r6)
                    L_0x0072:
                        com.bytedance.sdk.openadsdk.core.feP$5$1 r5 = new com.bytedance.sdk.openadsdk.core.feP$5$1
                        r5.<init>()
                        com.bytedance.sdk.openadsdk.uQ.Eq.vDE(r5)
                        return
                    L_0x007b:
                        r1 = -2
                        java.lang.String r1 = com.bytedance.sdk.openadsdk.core.Da.Is(r1)
                        int r2 = r6.Is()
                        boolean r3 = r6.rJU()
                        if (r3 != 0) goto L_0x0098
                        java.lang.String r3 = r6.vDE()
                        boolean r3 = android.text.TextUtils.isEmpty(r3)
                        if (r3 != 0) goto L_0x0098
                        java.lang.String r1 = r6.vDE()
                    L_0x0098:
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r3 = r5
                        r3.Is(r2, r1)
                        com.bytedance.sdk.openadsdk.core.feP$5$2 r3 = new com.bytedance.sdk.openadsdk.core.feP$5$2
                        r3.<init>()
                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r3)
                        boolean r6 = r6.rJU()
                        if (r6 != 0) goto L_0x00b2
                        java.lang.String r5 = r5.EM()
                        com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r0, r5, r2, r1)
                    L_0x00b2:
                        return
                    L_0x00b3:
                        com.bytedance.sdk.openadsdk.core.feP$5$3 r6 = new com.bytedance.sdk.openadsdk.core.feP$5$3
                        r6.<init>()
                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r6)
                        java.lang.String r5 = r5.EM()
                        java.lang.String r6 = "response is null"
                        com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r0, r5, r1, r6)
                        com.bytedance.sdk.openadsdk.core.feP r5 = com.bytedance.sdk.openadsdk.core.feP.this
                        com.bytedance.sdk.openadsdk.core.ySz$vDE r6 = r5
                        r5.Is((com.bytedance.sdk.openadsdk.core.ySz.vDE) r6)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.AnonymousClass5.Is(com.bytedance.sdk.component.bTR.vDE.Eq, com.bytedance.sdk.component.bTR.vDE):void");
                }

                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                    String str;
                    if (iOException != null) {
                        str = iOException.getMessage();
                    } else {
                        str = "";
                    }
                    vde.Is(-2, str);
                    if (eq != null) {
                        String EM = eq.EM();
                        com.bytedance.sdk.openadsdk.utils.feP.Is(EM);
                        eV.Is(s.j, EM, -1, str);
                    }
                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk(s.j);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject Is(org.json.JSONObject r5) {
        /*
            r4 = this;
            java.lang.String r0 = "auction_price"
            if (r5 != 0) goto L_0x0005
            return r5
        L_0x0005:
            java.lang.String r1 = "cypher"
            r2 = -1
            int r1 = r5.optInt(r1, r2)     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = "message"
            java.lang.String r2 = r5.optString(r2)     // Catch:{ Exception -> 0x002b }
            java.lang.String r3 = ""
            java.lang.String r3 = r5.optString(r0, r3)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = vDE(r1, r2)     // Catch:{ Exception -> 0x002b }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x002b }
            if (r2 != 0) goto L_0x002b
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{  }
            r2.<init>(r1)     // Catch:{  }
            r2.put(r0, r3)     // Catch:{ all -> 0x002a }
        L_0x002a:
            r5 = r2
        L_0x002b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.Is(org.json.JSONObject):org.json.JSONObject");
    }

    private void Is(EM em, JSONObject jSONObject) {
        try {
            if (Eq(jSONObject) && jSONObject.optInt("cypher") == 4) {
                em.vDE("x-pgli18n", "4");
                em.vDE(dc.K, "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0052 */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071 A[Catch:{ all -> 0x009a }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.adexpress.Is.Eq.Is Is() {
        /*
            r15 = this;
            boolean r0 = com.bytedance.sdk.openadsdk.core.settings.VH.Is()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            long r2 = java.lang.System.currentTimeMillis()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            java.lang.String r0 = "tpl_fetch_model"
            java.lang.String r6 = "date"
            r7 = 0
            long r9 = com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r0, (java.lang.String) r6, (long) r7)
            long r2 = r2 - r9
            com.bytedance.sdk.openadsdk.core.settings.rJU r9 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            java.lang.String r9 = r9.jT()
            java.lang.String r10 = "last_url"
            java.lang.String r11 = ""
            java.lang.String r12 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE(r0, r10, r11)
            com.bytedance.sdk.openadsdk.core.settings.rJU r13 = com.bytedance.sdk.openadsdk.core.uQ.EM()
            int r13 = r13.SSI()
            long r13 = (long) r13
            int r13 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            java.lang.String r14 = "model"
            if (r13 > 0) goto L_0x0052
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0052
            boolean r2 = android.text.TextUtils.equals(r9, r12)
            if (r2 == 0) goto L_0x0052
            java.lang.String r2 = com.bytedance.sdk.openadsdk.multipro.EM.EM.vDE(r0, r14, r11)
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0052 }
            if (r3 != 0) goto L_0x0052
            com.bytedance.sdk.component.adexpress.Is.Eq.Is r0 = com.bytedance.sdk.component.adexpress.Is.Eq.Is.eV(r2)     // Catch:{ Exception -> 0x0052 }
            return r0
        L_0x0052:
            com.bytedance.sdk.openadsdk.ID.vDE r2 = com.bytedance.sdk.openadsdk.ID.vDE.Is()     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.component.bTR.Is r2 = r2.vDE()     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.component.bTR.vDE.vDE r2 = r2.Eq()     // Catch:{ all -> 0x009a }
            java.lang.String r3 = com.bytedance.sdk.openadsdk.Da.EM.Is(r2, r9)     // Catch:{ all -> 0x009a }
            r2.vDE(r3)     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.component.bTR.vDE r2 = r2.Is()     // Catch:{ all -> 0x009a }
            if (r2 == 0) goto L_0x00a4
            boolean r7 = r2.rJU()     // Catch:{ all -> 0x009a }
            if (r7 == 0) goto L_0x00a4
            java.lang.String r2 = r2.EM()     // Catch:{ all -> 0x009a }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x009a }
            r7.<init>(r2)     // Catch:{ all -> 0x009a }
            java.lang.String r2 = "template_fetch_url"
            r7.put(r2, r3)     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.component.adexpress.Is.Eq.Is r1 = com.bytedance.sdk.component.adexpress.Is.Eq.Is.Is((org.json.JSONObject) r7)     // Catch:{ all -> 0x009a }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x009a }
            long r2 = r2 / r4
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r0, (java.lang.String) r6, (java.lang.Long) r2)     // Catch:{ all -> 0x009a }
            java.lang.String r2 = r7.toString()     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r0, (java.lang.String) r14, (java.lang.String) r2)     // Catch:{ all -> 0x009a }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r0, (java.lang.String) r10, (java.lang.String) r9)     // Catch:{ all -> 0x009a }
            goto L_0x00a4
        L_0x009a:
            r0 = move-exception
            java.lang.String r2 = "NetApiImpl"
            java.lang.String r0 = r0.getMessage()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r2, (java.lang.String) r0)
        L_0x00a4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.feP.Is():com.bytedance.sdk.component.adexpress.Is.Eq.Is");
    }

    public void Is(String str) {
        com.bytedance.sdk.component.bTR.vDE.vDE Eq = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
        Eq.vDE(str);
        Eq.Is("upload_bidding");
        Eq.Is(7);
        Eq.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
            }

            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                vde.EM();
            }
        });
    }

    public void Is(JSONObject jSONObject, String str) {
        EM vDE2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().vDE();
        vDE2.vDE(str);
        Pair<String, String> generateRequestHeader = ApmHelper.generateRequestHeader();
        vDE2.vDE("cypher", (String) generateRequestHeader.first);
        vDE2.vDE("transfer-param", (String) generateRequestHeader.second);
        vDE2.vDE("x-pangle-target-idc", uQ.EM().Zs());
        vDE2.Is(jSONObject);
        vDE2.Is(5);
        vDE2.Is("apm_pv");
        vDE2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
            }

            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                vde.EM();
            }
        });
    }
}
