package com.bytedance.sdk.openadsdk.EM.eV.Is;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.Bm;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.Da;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.EM;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.VH;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.eV;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.nO;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.rJU;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.vDE;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.vZ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.firebase.messaging.Constants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private static final Map<C3816HISPj7KHQ7, sWS> Is = Collections.synchronizedMap(new WeakHashMap());

    public static void EM(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is) {
        sWS sws;
        if (hISPj7KHQ7 != null && is != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                long vDE = is.vDE();
                long EM2 = is.EM();
                vDE vde = new vDE();
                vde.Is(is.Eq());
                vde.vDE(EM2);
                vde.Is(is.eV());
                vde.vDE(is.rJU());
                com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is(eV, sws.vDE(), sws.Eq(), EM), vde);
                is2.Is(is.PLq());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                    jSONObject.put("percent", is.bTR());
                    Is(is2, "endcard_skip", jSONObject);
                } catch (JSONException e) {
                    ySz.Is("TTAD.VideoEventManager", "", e);
                }
            }
        }
    }

    public static void Eq(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is) {
        sWS sws;
        if (hISPj7KHQ7 != null && is != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                long vDE = is.vDE();
                long EM2 = is.EM();
                Bm bm = new Bm(is.vZ());
                bm.Is(is.Eq());
                bm.vDE(EM2);
                JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                int i = EM.eV;
                if (i > 0) {
                    try {
                        Is2.put("play_time", i);
                    } catch (JSONException e) {
                        ySz.Is("TTAD.VideoEventManager", "", e);
                    }
                }
                com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, bm);
                is2.Is(is.PLq());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                    jSONObject.put("percent", is.bTR());
                    Is(is2, "play_error", jSONObject);
                } catch (JSONException e2) {
                    ySz.Is("TTAD.VideoEventManager", "", e2);
                }
                Is.remove(hISPj7KHQ7);
            }
        }
    }

    public static void eV(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is) {
        sWS sws;
        if (hISPj7KHQ7 != null && is != null && is.nO() > 0 && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                long EM2 = is.EM();
                vZ vZVar = new vZ();
                vZVar.Is(is.Eq());
                vZVar.vDE(EM2);
                vZVar.Is(is.nO());
                JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                int i = EM.eV;
                if (i > 0) {
                    try {
                        Is2.put("play_time", i);
                    } catch (JSONException e) {
                        ySz.Is("TTAD.VideoEventManager", "", e);
                    }
                }
                com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, vZVar);
                is2.Is(is.PLq());
                Is(is2, "play_buffer");
            }
        }
    }

    public static JSONObject Is(feP fep, String str, int i, Eq eq) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (fep != null) {
                Wja3o2vx62 Zs = fep.Zs();
                if (Zs != null) {
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, Zs.OooOO0());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(Zs.OooOOO()));
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, Zs.OooO());
                    jSONObject.put("player_type", eq.ID());
                    jSONObject.put("video_encode_type", eq.Bm() ? 1 : 0);
                }
                if (eq.Is()) {
                    jSONObject.put("pag_json_data", new JSONObject(eq.Eq().toString()).toString());
                }
                jSONObject.put("dp_creative_type", fep.lv());
            }
        } catch (JSONException e) {
            ySz.Is("TTAD.VideoEventManager", "", e);
        }
        return jSONObject;
    }

    public static void vDE(com.bytedance.sdk.openadsdk.EM.eV.vDE.Is<VH> is) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_video_cancel", (com.bytedance.sdk.openadsdk.EM.eV.vDE.Is) is);
    }

    public static void vDE(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is) {
        sWS sws;
        if (hISPj7KHQ7 != null && is != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                long vDE = is.vDE();
                long EM2 = is.EM();
                if (EM2 > 0 && vDE > 0) {
                    eV eVVar = new eV();
                    eVVar.Is(is.Eq());
                    eVVar.vDE(EM2);
                    JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                    int i = EM.eV;
                    if (i > 0) {
                        try {
                            Is2.put("play_time", i);
                        } catch (JSONException e) {
                            ySz.Is("TTAD.VideoEventManager", "", e);
                        }
                    }
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, eVVar);
                    is2.Is(is.PLq());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                        jSONObject.put("percent", is.bTR());
                        Is(is2, "feed_continue", jSONObject);
                    } catch (JSONException e2) {
                        ySz.Is("TTAD.VideoEventManager", "", e2);
                    }
                }
            }
        }
    }

    public static void Is(com.bytedance.sdk.openadsdk.EM.eV.vDE.Is<nO> is) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_video_error", (com.bytedance.sdk.openadsdk.EM.eV.vDE.Is) is);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071 A[Catch:{ JSONException -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(com.bytedance.sdk.openadsdk.core.model.feP r12, oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7 r13, com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r14) {
        /*
            if (r12 == 0) goto L_0x00a1
            if (r13 == 0) goto L_0x00a1
            if (r14 != 0) goto L_0x0008
            goto L_0x00a1
        L_0x0008:
            java.lang.String r7 = com.bytedance.sdk.openadsdk.utils.Xfp.Is()
            boolean r0 = r14.DaZ()
            r8 = 1
            r9 = 0
            if (r0 == 0) goto L_0x0017
            r0 = 3
        L_0x0015:
            r10 = r0
            goto L_0x0052
        L_0x0017:
            int r0 = r12.sEn()
            oOOO0O0O.o0O0OOo.Wja3o2vx62 r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            oOOO0O0O.o0O0OoO0.Wja3o2vx62 r0 = (oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62) r0
            r0.getClass()
            java.lang.String r0 = r14.eV()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x004b
            java.lang.String r0 = r14.uQ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0039
            goto L_0x004b
        L_0x0039:
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r14.eV()
            java.lang.String r2 = r14.uQ()
            r0.<init>(r1, r2)
            boolean r0 = r0.exists()
            goto L_0x004c
        L_0x004b:
            r0 = r9
        L_0x004c:
            if (r0 == 0) goto L_0x0050
            r10 = r8
            goto L_0x0052
        L_0x0050:
            r0 = 2
            goto L_0x0015
        L_0x0052:
            com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS r11 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0 = r11
            r3 = r7
            r4 = r10
            r5 = r14
            r6 = r12
            r0.<init>(r1, r3, r4, r5, r6)
            java.util.Map<oOOO0O0O.o0O0Oo0.HISPj7KHQ7, com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS> r0 = Is
            r0.put(r13, r11)
            org.json.JSONObject r13 = Is((com.bytedance.sdk.openadsdk.core.model.feP) r12, (java.lang.String) r7, (int) r10, (com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) r14)
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.sp.Is((com.bytedance.sdk.openadsdk.core.model.feP) r12)
            int r1 = r14.eV     // Catch:{ JSONException -> 0x0077 }
            if (r1 <= 0) goto L_0x0079
            java.lang.String r2 = "play_time"
            r13.put(r2, r1)     // Catch:{ JSONException -> 0x0077 }
            goto L_0x0079
        L_0x0077:
            r1 = move-exception
            goto L_0x0083
        L_0x0079:
            java.lang.String r1 = "is_mute"
            boolean r2 = r14.PLq()     // Catch:{ JSONException -> 0x0077 }
            r13.put(r1, r2)     // Catch:{ JSONException -> 0x0077 }
            goto L_0x008a
        L_0x0083:
            java.lang.String r2 = "TTAD.VideoEventManager"
            java.lang.String r3 = ""
            com.bytedance.sdk.component.utils.ySz.Is(r2, r3, r1)
        L_0x008a:
            com.bytedance.sdk.openadsdk.EM.eV.vDE.Is r1 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is
            r2 = 0
            r1.<init>(r12, r0, r13, r2)
            int r12 = r14.ID()
            r13 = -1
            if (r12 != r13) goto L_0x0098
            goto L_0x0099
        L_0x0098:
            r8 = r9
        L_0x0099:
            r1.Is(r8)
            java.lang.String r12 = "play_start"
            Is((com.bytedance.sdk.openadsdk.EM.eV.vDE.Is) r1, (java.lang.String) r12)
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(com.bytedance.sdk.openadsdk.core.model.feP, oOOO0O0O.o0O0Oo0.HISPj7KHQ7, com.bykv.vk.openvk.Is.Is.Is.Eq.Eq):void");
    }

    /* access modifiers changed from: private */
    public static String EM(Eq eq) {
        return new File(eq.eV(), eq.uQ()).getAbsolutePath();
    }

    /* access modifiers changed from: private */
    public static long Eq(Eq eq) {
        if (eq == null) {
            return 0;
        }
        Wja3o2vx62 Xfp = eq.Bm() ? eq.Xfp() : eq.iEF();
        if (Xfp != null) {
            return Double.valueOf(Xfp.OooOo00() * 1000.0d).longValue();
        }
        return 0;
    }

    public static void vDE(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is, bTR btr) {
        if (hISPj7KHQ7 != null && is != null) {
            eV(hISPj7KHQ7, is);
            sWS sws = Is.get(hISPj7KHQ7);
            if (sws != null) {
                Eq EM = sws.EM();
                feP eV = sws.eV();
                if (EM != null && eV != null) {
                    long vDE = is.vDE();
                    long EM2 = is.EM();
                    rJU rju = new rJU();
                    rju.vDE(is.Eq());
                    rju.Is(EM2);
                    rju.Is(is.VH());
                    JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                    int i = EM.eV;
                    if (i > 0) {
                        try {
                            Is2.put("play_time", i);
                        } catch (JSONException e) {
                            ySz.Is("TTAD.VideoEventManager", "", e);
                        }
                    }
                    Is(is, eV, Is2);
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, rju);
                    is2.Is(is.PLq());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                        jSONObject.put("percent", is.bTR());
                        Is(is2, "feed_over", jSONObject, btr);
                    } catch (JSONException e2) {
                        ySz.Is("TTAD.VideoEventManager", "", e2);
                    }
                    Is.remove(hISPj7KHQ7);
                }
            }
        }
    }

    public static void Is(Context context, C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is, bTR btr) {
        sWS sws;
        if (context != null && hISPj7KHQ7 != null && is != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                if (!is.PLq()) {
                    Is(eV, EM, is);
                }
                Da da = new Da();
                da.Is(is.eAq() ? 1 : 0);
                ((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(eV.sEn())).getClass();
                long j = 0;
                if (!TextUtils.isEmpty(EM.eV()) && !TextUtils.isEmpty(EM.uQ())) {
                    String eV2 = EM.eV();
                    String uQ = EM.uQ();
                    File Wja3o2vx62 = C9591OooOO0o.Wja3o2vx62(eV2, uQ);
                    if (Wja3o2vx62.exists()) {
                        j = Wja3o2vx62.length();
                    } else {
                        File OoooO0 = C9591OooOO0o.OoooO0(eV2, uQ);
                        if (OoooO0.exists()) {
                            j = OoooO0.length();
                        }
                    }
                }
                da.vDE(j);
                da.Is(SystemClock.elapsedRealtime() - sws.Is());
                JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                int i = EM.eV;
                if (i > 0) {
                    try {
                        Is2.put("play_time", i);
                    } catch (JSONException e) {
                        ySz.Is("TTAD.VideoEventManager", "", e);
                    }
                }
                com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, da);
                is2.Is(is.PLq());
                Is(is2, "feed_play", btr);
            }
        }
    }

    public static void Is(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is) {
        sWS sws;
        if (hISPj7KHQ7 != null && is != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                long vDE = is.vDE();
                long EM2 = is.EM();
                if (EM2 > 0 && vDE > 0) {
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.bTR btr = new com.bytedance.sdk.openadsdk.EM.eV.vDE.bTR();
                    btr.Is(is.Eq());
                    btr.vDE(EM2);
                    JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                    int i = EM.eV;
                    if (i > 0) {
                        try {
                            Is2.put("play_time", i);
                        } catch (Throwable th) {
                            ySz.Is("TTAD.VideoEventManager", "", th);
                        }
                    }
                    Is(is, eV, Is2);
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, btr);
                    is2.Is(is.PLq());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                        jSONObject.put("percent", is.bTR());
                        Is(is2, "feed_pause", jSONObject);
                    } catch (JSONException e) {
                        ySz.Is("TTAD.VideoEventManager", "", e);
                    }
                }
            }
        }
    }

    private static void Is(sWS.Is is, feP fep, JSONObject jSONObject) {
        if (fep != null) {
            try {
                if (fep.CJq() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", fep.CJq().vDE());
                    jSONObject2.put("speed", (double) fep.CJq().Is());
                    jSONObject2.put("speed_duration", is.Is());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                ySz.Is("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void Is(C3816HISPj7KHQ7 hISPj7KHQ7, sWS.Is is, bTR btr) {
        if (hISPj7KHQ7 != null && is != null) {
            eV(hISPj7KHQ7, is);
            sWS sws = Is.get(hISPj7KHQ7);
            if (sws != null) {
                Eq EM = sws.EM();
                feP eV = sws.eV();
                if (EM != null && eV != null) {
                    long vDE = is.vDE();
                    long EM2 = is.EM();
                    EM em = new EM();
                    em.vDE(is.Eq());
                    em.Is(EM2);
                    em.Is(is.Da());
                    em.vDE(is.VH());
                    JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                    int i = EM.eV;
                    if (i > 0) {
                        try {
                            Is2.put("play_time", i);
                        } catch (JSONException e) {
                            ySz.Is("TTAD.VideoEventManager", "", e);
                        }
                    }
                    Is(is, eV, Is2);
                    com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is2 = new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, em);
                    is2.Is(is.PLq());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, vDE);
                        jSONObject.put("percent", is.bTR());
                        Is(is2, "feed_break", jSONObject, btr);
                    } catch (JSONException e2) {
                        ySz.Is("TTAD.VideoEventManager", "", e2);
                    }
                }
            }
        }
    }

    public static void Is(C3816HISPj7KHQ7 hISPj7KHQ7, boolean z, String str) {
        sWS sws;
        if (hISPj7KHQ7 != null && (sws = Is.get(hISPj7KHQ7)) != null) {
            Eq EM = sws.EM();
            feP eV = sws.eV();
            if (EM != null && eV != null) {
                JSONObject Is2 = Is(eV, sws.vDE(), sws.Eq(), EM);
                try {
                    int i = EM.eV;
                    if (i > 0) {
                        Is2.put("play_time", i);
                    }
                    Is2.put("is_mute", z ? 1 : 0);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.MessagePayloadKeys.FROM, str);
                    Is2.put("pag_json_data", jSONObject);
                } catch (JSONException e) {
                    ySz.Is("TTAD.VideoEventManager", "", e);
                }
                Is(new com.bytedance.sdk.openadsdk.EM.eV.vDE.Is(eV, sp.Is(eV), Is2, null), "mute_state_change");
            }
        }
    }

    private static void Is(com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is, String str) {
        Is(is, str, (JSONObject) null, (bTR) null);
    }

    private static void Is(com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is, String str, JSONObject jSONObject) {
        Is(is, str, jSONObject, (bTR) null);
    }

    private static void Is(com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is, String str, bTR btr) {
        Is(is, str, (JSONObject) null, btr);
    }

    private static void Is(final com.bytedance.sdk.openadsdk.EM.eV.vDE.Is is, String str, final JSONObject jSONObject, final bTR btr) {
        if (is != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (is.eV() && !TextUtils.isEmpty(is.vDE())) {
                String vDE = is.vDE();
                vDE.getClass();
                if (vDE.equals("stream") || vDE.equals("embeded_ad")) {
                    str = "customer_".concat(String.valueOf(str));
                }
            }
            final String str2 = str;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), is.Is(), is.vDE(), str2, (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    bTR btr;
                    try {
                        JSONObject Eq2 = is.Eq();
                        if (is.EM() != null) {
                            is.EM().Is(Eq2);
                        }
                        if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (btr = btr) != null) {
                            btr.Is(Eq2);
                        }
                        jSONObject.put("ad_extra_data", Eq2.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    private static void Is(final feP fep, final Eq eq, final sWS.Is is) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is();
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("pangle_video_play_state", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", Is.Eq(eq));
                jSONObject.put("player_duration", is.EM());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", eq.YWK());
                jSONObject.put("path", Is.EM(eq));
                jSONObject.put("player_type", eq.ID());
                com.bytedance.sdk.openadsdk.sWS.Is.EM Is2 = com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("pangle_video_play_state");
                feP fep = fep;
                return Is2.Is(fep != null ? fep.WE() : 0).vDE(jSONObject.toString());
            }
        });
    }
}
