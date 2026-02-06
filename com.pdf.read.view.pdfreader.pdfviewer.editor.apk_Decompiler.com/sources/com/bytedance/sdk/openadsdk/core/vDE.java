package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.PLq.Is.vDE;
import com.bytedance.sdk.openadsdk.core.model.Dv;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.PLq;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.eAq;
import com.bytedance.sdk.openadsdk.core.model.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.rJU;
import com.bytedance.sdk.openadsdk.core.model.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE {

    public static class Is {
        public String Is;
        public int vDE;

        public Is(String str, int i) {
            this.Is = str;
            this.vDE = i;
        }
    }

    private static uQ Da(JSONObject jSONObject) {
        uQ uQVar = new uQ();
        if (jSONObject == null) {
            uQVar.EM(5);
            uQVar.eV(30);
            uQVar.rJU(70);
            uQVar.bTR(1);
            uQVar.Da(uQ.Is);
            uQVar.Eq(0);
            uQVar.vDE(0);
            uQVar.Is(3);
            return uQVar;
        }
        uQVar.EM(jSONObject.optInt("ceiling_time", 5));
        uQVar.eV(jSONObject.optInt("ceiling_ratio", 30));
        uQVar.rJU(jSONObject.optInt("expand_ratio", 70));
        uQVar.bTR(jSONObject.optInt("back_type", 1));
        uQVar.Da(jSONObject.optInt("boc_return_type", uQ.Is));
        uQVar.Eq(jSONObject.optInt("pre_render_status", 0));
        uQVar.vDE(jSONObject.optInt("pre_render_use_gecko", 0));
        uQVar.Is(jSONObject.optInt("pre_render_add_type", 3));
        return uQVar;
    }

    private static eV EM(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("splash_clickarea", 2);
        int optInt2 = jSONObject.optInt("splash_layout_id", 1);
        long j = 0;
        long optLong = jSONObject.optLong("load_wait_time", 0);
        if (optLong >= 0) {
            j = optLong;
        }
        int optInt3 = jSONObject.optInt("skip_time", -1);
        eV eVVar = new eV();
        eVVar.vDE(optInt);
        eVVar.Eq(optInt2);
        eVVar.Is(j);
        eVVar.Is(optInt3);
        return eVVar;
    }

    private static com.bytedance.sdk.openadsdk.core.nO.Da.Is Eq(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.nO.Da.Is is = new com.bytedance.sdk.openadsdk.core.nO.Da.Is();
        is.Is(jSONObject.optString("id"));
        is.vDE(jSONObject.optString("md5"));
        is.Eq(jSONObject.optString("url"));
        return is;
    }

    private static boolean Is(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    @Nullable
    private static PLq PLq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        PLq pLq = new PLq();
        pLq.Is(jSONObject.optString("deeplink_url"));
        pLq.vDE(jSONObject.optString("fallback_url"));
        pLq.Is(jSONObject.optInt("fallback_type"));
        return pLq;
    }

    private static rJU VH(JSONObject jSONObject) {
        rJU rju = new rJU();
        if (jSONObject == null) {
            rju.Eq(0);
            rju.EM(0);
            rju.vDE((List<Integer>) new ArrayList());
            rju.eV(0);
            rju.Is((List<String>) new ArrayList());
            rju.vDE(0);
            rju.Is(0);
            return rju;
        }
        rju.Eq(jSONObject.optInt("interceptor_x", 0));
        rju.EM(jSONObject.optInt("interceptor_y", 0));
        JSONArray optJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(optJSONArray.optInt(i)));
            }
        }
        rju.vDE((List<Integer>) arrayList);
        rju.eV(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray optJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                arrayList2.add(optJSONArray2.optString(i2));
            }
        }
        rju.Is((List<String>) arrayList2);
        rju.vDE(jSONObject.optInt("boc_index", 0));
        rju.Is(jSONObject.optInt("is_act", 0));
        return rju;
    }

    @Nullable
    private static Dv bTR(JSONObject jSONObject) {
        Dv dv = new Dv();
        if (jSONObject == null) {
            dv.Is(10);
            dv.vDE(20);
            dv.Eq(10);
            dv.EM(20);
            dv.Is("");
            return dv;
        }
        dv.Is(jSONObject.optLong("onlylp_loading_maxtime", 10));
        dv.vDE(jSONObject.optLong("straight_lp_showtime", 20));
        dv.Eq(jSONObject.optLong("onlyagg_loading_maxtime", 10));
        dv.EM(jSONObject.optLong("straight_agg_showtime", 20));
        dv.Is(jSONObject.optString("loading_text", ""));
        return dv;
    }

    private static Map<String, Object> eAq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    private static FilterWord eV(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray(SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    FilterWord eV = eV(optJSONArray.optJSONObject(i));
                    if (eV != null && eV.isValid()) {
                        filterWord.addOption(eV);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private static eAq nO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        eAq eaq = new eAq();
        eaq.Is(jSONObject.optInt("if_send_click", 0));
        return eaq;
    }

    @Nullable
    private static EM rJU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        EM em = new EM();
        em.vDE(jSONObject.optString(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING));
        em.Eq(jSONObject.optString("package_name"));
        em.Is(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        em.Is(jSONObject.optDouble("score", -1.0d));
        em.Is(jSONObject.optInt("comment_num", -1));
        em.vDE(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        em.EM(jSONObject.optString("app_category"));
        return em;
    }

    public static AdSlot vDE(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            return null;
        }
        String optString = jSONObject2.optString("mCodeId", "");
        int optInt = jSONObject2.optInt("mImgAcceptedWidth", 0);
        int optInt2 = jSONObject2.optInt("mImgAcceptedHeight", 0);
        int optInt3 = jSONObject2.optInt("mAdCount", 6);
        boolean optBoolean = jSONObject2.optBoolean("mSupportDeepLink", true);
        String optString2 = jSONObject2.optString("mRewardName", "");
        int optInt4 = jSONObject2.optInt("mRewardAmount", 0);
        String optString3 = jSONObject2.optString("mMediaExtra", "");
        String optString4 = jSONObject2.optString("mUserID", "");
        jSONObject2.optInt("mOrientation", 2);
        int optInt5 = jSONObject2.optInt("mNativeAdType", 0);
        boolean optBoolean2 = jSONObject2.optBoolean("mIsAutoPlay", false);
        boolean optBoolean3 = jSONObject2.optBoolean("mIsExpressAd", false);
        String optString5 = jSONObject2.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(optString).setImageAcceptedSize(optInt, optInt2).setExpressViewAcceptedSize((float) jSONObject2.optDouble("mExpressViewAcceptedWidth", 0.0d), (float) jSONObject2.optDouble("mExpressViewAcceptedHeight", 0.0d)).setAdCount(optInt3).setSupportDeepLink(optBoolean).setRewardName(optString2).setRewardAmount(optInt4).setMediaExtra(optString3).setUserID(optString4).setNativeAdType(optInt5).setIsAutoPlay(optBoolean2).isExpressAd(optBoolean3).withBid(optString5).setDurationSlotType(jSONObject2.optInt("mDurationSlotType", 0)).build();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: java.util.ArrayList} */
    /* JADX WARNING: type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARNING: type inference failed for: r11v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair<com.bytedance.sdk.openadsdk.core.model.Is, java.util.ArrayList<java.lang.Integer>> Is(org.json.JSONObject r17, com.bytedance.sdk.openadsdk.AdSlot r18, com.bytedance.sdk.openadsdk.core.model.Xfp r19, com.bytedance.sdk.openadsdk.core.model.Eq r20) {
        /*
            r0 = r17
            java.lang.String r1 = "creatives"
            java.lang.String r2 = "choose_ui_data"
            r3 = 0
            if (r0 != 0) goto L_0x000a
            return r3
        L_0x000a:
            com.bytedance.sdk.openadsdk.core.model.Is r4 = new com.bytedance.sdk.openadsdk.core.model.Is     // Catch:{ all -> 0x004c }
            r4.<init>()     // Catch:{ all -> 0x004c }
            java.lang.String r5 = "request_id"
            java.lang.String r5 = r0.optString(r5)     // Catch:{ all -> 0x004c }
            r4.Is((java.lang.String) r5)     // Catch:{ all -> 0x004c }
            java.lang.String r5 = "ret"
            int r5 = r0.optInt(r5)     // Catch:{ all -> 0x004c }
            r4.vDE((int) r5)     // Catch:{ all -> 0x004c }
            java.lang.String r5 = "multi_ad_style"
            r6 = 0
            int r5 = r0.optInt(r5, r6)     // Catch:{ all -> 0x004c }
            r4.Eq((int) r5)     // Catch:{ all -> 0x004c }
            java.lang.String r5 = "message"
            java.lang.String r5 = r0.optString(r5)     // Catch:{ all -> 0x004c }
            r4.vDE((java.lang.String) r5)     // Catch:{ all -> 0x004c }
            java.lang.String r5 = "gdid_encrypted"
            java.lang.String r5 = r0.optString(r5)     // Catch:{ all -> 0x004c }
            boolean r7 = r0.has(r2)     // Catch:{ all -> 0x004c }
            r8 = 1
            if (r7 == 0) goto L_0x004f
            org.json.JSONObject r2 = r0.optJSONObject(r2)     // Catch:{ all -> 0x004c }
            r4.vDE((org.json.JSONObject) r2)     // Catch:{ all -> 0x004c }
            r4.Is((boolean) r8)     // Catch:{ all -> 0x004c }
            goto L_0x004f
        L_0x004c:
            r0 = move-exception
            goto L_0x016d
        L_0x004f:
            java.lang.String r2 = "loop_config"
            org.json.JSONObject r2 = r0.optJSONObject(r2)     // Catch:{ all -> 0x004c }
            com.bytedance.sdk.openadsdk.core.model.ySz r2 = com.bytedance.sdk.openadsdk.core.model.ySz.Is(r2)     // Catch:{ all -> 0x004c }
            r4.Is((com.bytedance.sdk.openadsdk.core.model.ySz) r2)     // Catch:{ all -> 0x004c }
            java.lang.String r2 = "auction_price"
            java.lang.String r2 = r0.optString(r2)     // Catch:{ all -> 0x004c }
            int r7 = r4.EM()     // Catch:{ all -> 0x004c }
            if (r7 == 0) goto L_0x0069
            return r3
        L_0x0069:
            java.lang.String r7 = "multi_ad_config"
            java.lang.String r7 = r0.optString(r7)     // Catch:{ all -> 0x004c }
            com.bytedance.sdk.openadsdk.core.model.HO r7 = com.bytedance.sdk.openadsdk.core.model.HO.Is(r7)     // Catch:{ all -> 0x004c }
            r4.Is((com.bytedance.sdk.openadsdk.core.model.HO) r7)     // Catch:{ all -> 0x004c }
            org.json.JSONArray r7 = r0.optJSONArray(r1)     // Catch:{ all -> 0x004c }
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x004c }
            r9.<init>()     // Catch:{ all -> 0x004c }
            if (r7 == 0) goto L_0x0161
            int r10 = r7.length()     // Catch:{ all -> 0x004c }
            boolean r11 = r4.Bm()     // Catch:{ all -> 0x004c }
            if (r11 == 0) goto L_0x0091
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ all -> 0x004c }
            r11.<init>()     // Catch:{ all -> 0x004c }
            goto L_0x0092
        L_0x0091:
            r11 = r3
        L_0x0092:
            r12 = r6
        L_0x0093:
            int r13 = r7.length()     // Catch:{ all -> 0x004c }
            if (r12 >= r13) goto L_0x0111
            org.json.JSONObject r13 = r7.optJSONObject(r12)     // Catch:{ all -> 0x004c }
            r14 = r18
            r15 = r19
            com.bytedance.sdk.openadsdk.core.model.feP r13 = Is((org.json.JSONObject) r13, (com.bytedance.sdk.openadsdk.AdSlot) r14, (com.bytedance.sdk.openadsdk.core.model.Xfp) r15, (com.bytedance.sdk.openadsdk.core.model.Is) r4)     // Catch:{ all -> 0x004c }
            boolean r16 = r4.Bm()     // Catch:{ all -> 0x004c }
            if (r16 != 0) goto L_0x00ac
            r11 = r3
        L_0x00ac:
            int r8 = Is((com.bytedance.sdk.openadsdk.core.model.feP) r13)     // Catch:{ all -> 0x004c }
            r6 = 200(0xc8, float:2.8E-43)
            if (r8 == r6) goto L_0x00fc
            if (r13 == 0) goto L_0x00c2
            int r6 = r13.sYD()     // Catch:{ all -> 0x004c }
            java.lang.String r6 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r6)     // Catch:{ all -> 0x004c }
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r13, (java.lang.String) r6, (int) r8)     // Catch:{ all -> 0x004c }
            goto L_0x00c7
        L_0x00c2:
            java.lang.String r6 = ""
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r3, (java.lang.String) r6, (int) r8)     // Catch:{ all -> 0x004c }
        L_0x00c7:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x004c }
            r9.add(r6)     // Catch:{ all -> 0x004c }
            if (r11 == 0) goto L_0x00de
            if (r13 == 0) goto L_0x00de
            com.bytedance.sdk.openadsdk.core.vDE$Is r6 = new com.bytedance.sdk.openadsdk.core.vDE$Is     // Catch:{ all -> 0x004c }
            java.lang.String r3 = r13.Vf()     // Catch:{ all -> 0x004c }
            r6.<init>(r3, r8)     // Catch:{ all -> 0x004c }
            r11.add(r6)     // Catch:{ all -> 0x004c }
        L_0x00de:
            if (r13 == 0) goto L_0x00f4
            int r3 = r13.SFV()     // Catch:{ all -> 0x004c }
            r6 = 39
            if (r3 == r6) goto L_0x00f0
            int r3 = r13.SFV()     // Catch:{ all -> 0x004c }
            r6 = 41
            if (r3 != r6) goto L_0x00f4
        L_0x00f0:
            r3 = 0
            r4.Eq((int) r3)     // Catch:{ all -> 0x004c }
        L_0x00f4:
            int r3 = r12 + -1
            r7.remove(r12)     // Catch:{ all -> 0x004c }
            r12 = r3
        L_0x00fa:
            r3 = 1
            goto L_0x010c
        L_0x00fc:
            r13.Bm((java.lang.String) r2)     // Catch:{ all -> 0x004c }
            boolean r3 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x004c }
            if (r3 != 0) goto L_0x0108
            r13.VH((java.lang.String) r5)     // Catch:{ all -> 0x004c }
        L_0x0108:
            r4.Is((com.bytedance.sdk.openadsdk.core.model.feP) r13)     // Catch:{ all -> 0x004c }
            goto L_0x00fa
        L_0x010c:
            int r12 = r12 + r3
            r8 = r3
            r3 = 0
            r6 = 0
            goto L_0x0093
        L_0x0111:
            java.util.List r2 = r4.eV()     // Catch:{ all -> 0x004c }
            Is((java.util.List<com.bytedance.sdk.openadsdk.core.model.feP>) r2, (com.bytedance.sdk.openadsdk.core.model.Is) r4)     // Catch:{ all -> 0x004c }
            if (r2 == 0) goto L_0x0152
            boolean r3 = r4.Bm()     // Catch:{ all -> 0x004c }
            if (r3 == 0) goto L_0x0135
            int r3 = r2.size()     // Catch:{ all -> 0x004c }
            r5 = 1
            if (r3 != r5) goto L_0x0135
            r3 = 0
            r4.Eq((int) r3)     // Catch:{ all -> 0x004c }
            java.lang.Object r5 = r2.get(r3)     // Catch:{ all -> 0x004c }
            com.bytedance.sdk.openadsdk.core.model.feP r5 = (com.bytedance.sdk.openadsdk.core.model.feP) r5     // Catch:{ all -> 0x004c }
            r5.Da((boolean) r3)     // Catch:{ all -> 0x004c }
            goto L_0x0136
        L_0x0135:
            r3 = 0
        L_0x0136:
            int r5 = r2.size()     // Catch:{ all -> 0x004c }
            r0.put(r1, r7)     // Catch:{ all -> 0x004c }
            r6 = r3
        L_0x013e:
            if (r6 >= r5) goto L_0x0152
            java.lang.Object r1 = r2.get(r6)     // Catch:{ all -> 0x004c }
            com.bytedance.sdk.openadsdk.core.model.feP r1 = (com.bytedance.sdk.openadsdk.core.model.feP) r1     // Catch:{ all -> 0x004c }
            if (r1 == 0) goto L_0x014f
            java.lang.String r3 = r17.toString()     // Catch:{ all -> 0x004c }
            r1.Tf((java.lang.String) r3)     // Catch:{ all -> 0x004c }
        L_0x014f:
            int r6 = r6 + 1
            goto L_0x013e
        L_0x0152:
            if (r11 == 0) goto L_0x015d
            boolean r0 = r11.isEmpty()     // Catch:{ all -> 0x004c }
            if (r0 != 0) goto L_0x015d
            Is((java.util.ArrayList<com.bytedance.sdk.openadsdk.core.vDE.Is>) r11)     // Catch:{ all -> 0x004c }
        L_0x015d:
            r0 = r20
            r6 = r10
            goto L_0x0164
        L_0x0161:
            r3 = r6
            r0 = r20
        L_0x0164:
            Is((int) r6, (com.bytedance.sdk.openadsdk.core.model.Is) r4, (java.util.ArrayList<java.lang.Integer>) r9, (com.bytedance.sdk.openadsdk.core.model.Eq) r0)     // Catch:{ all -> 0x004c }
            android.util.Pair r0 = new android.util.Pair     // Catch:{ all -> 0x004c }
            r0.<init>(r4, r9)     // Catch:{ all -> 0x004c }
            return r0
        L_0x016d:
            java.lang.String r1 = "TTAD.AdInfoFactory"
            java.lang.String r0 = r0.getMessage()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r1, (java.lang.String) r0)
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.Is(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Xfp, com.bytedance.sdk.openadsdk.core.model.Eq):android.util.Pair");
    }

    private static int Eq(feP fep) {
        int i;
        String Eq = sp.Eq(fep.sYD());
        if (fep.lv() == 0) {
            i = Is(fep.iek());
            if (i != 200) {
                Eq.Eq(fep, Eq, i);
                return i;
            }
        } else {
            i = 200;
        }
        int tm = fep.tm();
        if (!(tm == 2 || tm == 3)) {
            if (tm == 4) {
                int Is2 = Is(fep.Ucx());
                if (Is2 == 200) {
                    return Is2;
                }
                Eq.Eq(fep, Eq, Is2);
                return Is2;
            } else if (tm != 8) {
                return i;
            }
        }
        if (!EM(fep) || !TextUtils.isEmpty(fep.iM())) {
            return i;
        }
        Eq.Eq(fep, Eq, 406);
        return 406;
    }

    private static boolean EM(feP fep) {
        return !fep.sZy() && !fep.jEv();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r3 != 8) goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int vDE(com.bytedance.sdk.openadsdk.core.model.feP r8) {
        /*
            int r0 = r8.sYD()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r0)
            int r1 = r8.lv()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L_0x001c
            com.bytedance.sdk.openadsdk.core.model.PLq r1 = r8.iek()
            int r1 = Is((com.bytedance.sdk.openadsdk.core.model.PLq) r1)
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r1)
            goto L_0x001d
        L_0x001c:
            r1 = r2
        L_0x001d:
            int r3 = r8.tm()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 417(0x1a1, float:5.84E-43)
            r7 = 407(0x197, float:5.7E-43)
            if (r3 == r4) goto L_0x0079
            r4 = 3
            if (r3 == r4) goto L_0x0079
            r4 = 4
            if (r3 == r4) goto L_0x0035
            r4 = 8
            if (r3 == r4) goto L_0x0079
            goto L_0x008d
        L_0x0035:
            com.bytedance.sdk.openadsdk.core.model.EM r3 = r8.Ucx()
            if (r3 != 0) goto L_0x0040
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r7)
            r1 = r7
            goto L_0x008d
        L_0x0040:
            java.lang.String r4 = r3.Eq()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x0059
            java.lang.String r4 = r3.Is()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x0059
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r6)
            r1 = r6
            goto L_0x008d
        L_0x0059:
            java.lang.String r4 = r3.Eq()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x0069
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r1)
            goto L_0x008d
        L_0x0069:
            java.lang.String r3 = r3.Is()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x008d
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r1)
            goto L_0x008d
        L_0x0079:
            boolean r3 = EM((com.bytedance.sdk.openadsdk.core.model.feP) r8)
            if (r3 == 0) goto L_0x008d
            java.lang.String r3 = r8.iM()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x008d
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r5)
            r1 = r5
        L_0x008d:
            if (r1 == r6) goto L_0x009a
            if (r1 == r7) goto L_0x009a
            if (r1 != r5) goto L_0x0094
            goto L_0x009a
        L_0x0094:
            if (r1 == r2) goto L_0x0099
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r8, (java.lang.String) r0, (int) r1)
        L_0x0099:
            return r2
        L_0x009a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.vDE(com.bytedance.sdk.openadsdk.core.model.feP):int");
    }

    private static void Is(List<feP> list, com.bytedance.sdk.openadsdk.core.model.Is is) {
        feP fep = list.get(0);
        if (is.Bm() && fep != null && fep.AXT() && sp.SSI() != 0) {
            is.Eq(0);
            fep.Da(false);
        }
    }

    private static void Is(int i, com.bytedance.sdk.openadsdk.core.model.Is is, ArrayList<Integer> arrayList, com.bytedance.sdk.openadsdk.core.model.Eq eq) {
        if (is != null && i >= 2 && is.VH()) {
            final int size = i - (is.eV() != null ? is.eV().size() : 0);
            final boolean z = is.nO() == null;
            if (size > 0 || z) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is();
                final com.bytedance.sdk.openadsdk.core.model.Is is2 = is;
                final ArrayList<Integer> arrayList2 = arrayList;
                final com.bytedance.sdk.openadsdk.core.model.Eq eq2 = eq;
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("choose_ad_parsing_error", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                    public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", is2.vDE());
                        jSONObject.put("material_error", size);
                        jSONObject.put("choose_ui_error", z ? 1 : 0);
                        ArrayList arrayList = arrayList2;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            jSONObject.put("mate_unavailable_code_list", new JSONArray(arrayList2).toString());
                        }
                        com.bytedance.sdk.openadsdk.core.model.Eq eq = eq2;
                        if (eq != null) {
                            jSONObject.put("server_res_str", eq.Is());
                        }
                        return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("choose_ad_parsing_error").vDE(jSONObject.toString());
                    }
                });
            }
        }
    }

    @Nullable
    public static feP Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return Is(jSONObject, (AdSlot) null, (Xfp) null, (com.bytedance.sdk.openadsdk.core.model.Is) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0680, code lost:
        if (r1.optBoolean("is_html", false) != false) goto L_0x0684;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.sdk.openadsdk.core.model.feP Is(org.json.JSONObject r16, com.bytedance.sdk.openadsdk.AdSlot r17, com.bytedance.sdk.openadsdk.core.model.Xfp r18, com.bytedance.sdk.openadsdk.core.model.Is r19) {
        /*
            r1 = r16
            r0 = r17
            r2 = r18
            r3 = r19
            r4 = 0
            if (r1 != 0) goto L_0x000c
            return r4
        L_0x000c:
            com.bytedance.sdk.openadsdk.core.model.feP r11 = new com.bytedance.sdk.openadsdk.core.model.feP
            r11.<init>()
            java.lang.String r5 = "interaction_method"
            r12 = 1
            r13 = 0
            if (r3 == 0) goto L_0x0047
            r11.Is((com.bytedance.sdk.openadsdk.core.model.Is) r3)
            boolean r6 = r19.Bm()
            if (r6 == 0) goto L_0x0047
            int r6 = r1.optInt(r5)
            r7 = 30
            if (r6 == r7) goto L_0x0044
            r7 = 39
            if (r6 == r7) goto L_0x0044
            r7 = 40
            if (r6 == r7) goto L_0x0044
            r7 = 41
            if (r6 == r7) goto L_0x0044
            r7 = 43
            if (r6 == r7) goto L_0x0044
            r7 = 44
            if (r6 != r7) goto L_0x003d
            goto L_0x0044
        L_0x003d:
            r3.Eq((int) r13)
            r11.Da((boolean) r13)
            goto L_0x0047
        L_0x0044:
            r11.Da((boolean) r12)
        L_0x0047:
            Is((org.json.JSONObject) r1, (com.bytedance.sdk.openadsdk.core.model.feP) r11)
            java.lang.String r3 = "multi_ad_scene"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            if (r3 == 0) goto L_0x0059
            com.bytedance.sdk.openadsdk.core.model.iEF r3 = com.bytedance.sdk.openadsdk.core.model.iEF.Is((org.json.JSONObject) r3)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.iEF) r3)
        L_0x0059:
            java.lang.String r3 = "raw_response_info"
            boolean r6 = r1.has(r3)
            if (r6 == 0) goto L_0x0068
            java.lang.String r3 = r1.optString(r3)
            r11.Tf((java.lang.String) r3)
        L_0x0068:
            java.lang.String r3 = "proportion_watching"
            r6 = -1
            int r3 = r1.optInt(r3, r6)
            r11.VH((int) r3)
            java.lang.String r3 = "mate_disable_cache"
            boolean r3 = r1.optBoolean(r3, r13)
            r11.vZ((boolean) r3)
            java.lang.String r3 = "interaction_type"
            int r3 = r1.optInt(r3)
            r11.DaZ((int) r3)
            java.lang.String r3 = com.bytedance.sdk.openadsdk.core.model.feP.Eq
            int r3 = r1.optInt(r3, r13)
            r11.Xfp((int) r3)
            java.lang.String r3 = com.bytedance.sdk.openadsdk.core.model.feP.vDE
            int r3 = r1.optInt(r3, r13)
            r11.SSI((int) r3)
            java.lang.String r3 = com.bytedance.sdk.openadsdk.core.model.feP.EM
            int r3 = r1.optInt(r3, r13)
            r11.hi((int) r3)
            java.lang.String r3 = "target_url"
            java.lang.String r3 = r1.optString(r3)
            r11.ID((java.lang.String) r3)
            java.lang.String r3 = "ad_id"
            java.lang.String r3 = r1.optString(r3)
            r11.iEF((java.lang.String) r3)
            java.lang.String r3 = "app_log_url"
            java.lang.String r3 = r1.optString(r3)
            r11.Xfp((java.lang.String) r3)
            java.lang.String r3 = "source"
            java.lang.String r3 = r1.optString(r3)
            r11.YWK((java.lang.String) r3)
            java.lang.String r3 = "app_name"
            java.lang.String r3 = r1.optString(r3)
            r11.uQ((java.lang.String) r3)
            java.lang.String r3 = "dislike_control"
            int r3 = r1.optInt(r3, r13)
            r11.by((int) r3)
            java.lang.String r3 = "play_bar_show_time"
            r7 = -200(0xffffffffffffff38, float:NaN)
            int r3 = r1.optInt(r3, r7)
            r11.Dv((int) r3)
            java.lang.String r3 = "gecko_id"
            java.lang.String r3 = r1.optString(r3)
            r11.SSI((java.lang.String) r3)
            java.lang.String r3 = "set_click_type"
            boolean r7 = r1.has(r3)
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r7 == 0) goto L_0x010b
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            java.lang.String r7 = "cta"
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r14 = r3.optDouble(r7, r14)
            r11.vDE((double) r14)
            java.lang.String r7 = "other"
            double r14 = r3.optDouble(r7, r8)
            r11.Is((double) r14)
        L_0x010b:
            java.lang.String r3 = "extension"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            r11.rJU((org.json.JSONObject) r3)
            if (r3 == 0) goto L_0x011e
            com.bytedance.sdk.openadsdk.core.model.sWS r7 = new com.bytedance.sdk.openadsdk.core.model.sWS
            r7.<init>(r3)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.sWS) r7)
        L_0x011e:
            java.lang.String r3 = "icon"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            java.lang.String r7 = "screenshot"
            boolean r7 = r1.optBoolean(r7, r13)
            r11.VH((boolean) r7)
            java.lang.String r7 = "play_bar_style"
            int r7 = r1.optInt(r7, r13)
            r11.uQ((int) r7)
            java.lang.String r7 = "market_url"
            java.lang.String r14 = ""
            java.lang.String r7 = r1.optString(r7, r14)
            r11.hi((java.lang.String) r7)
            java.lang.String r7 = "video_adaptation"
            int r7 = r1.optInt(r7, r13)
            r11.sWS((int) r7)
            java.lang.String r7 = "feed_video_opentype"
            int r7 = r1.optInt(r7, r13)
            r11.eAq((int) r7)
            java.lang.String r7 = "session_params"
            org.json.JSONObject r7 = r1.optJSONObject(r7)
            r11.Eq((org.json.JSONObject) r7)
            java.lang.String r7 = "dynamic_configs"
            org.json.JSONObject r7 = r1.optJSONObject(r7)
            r11.EM((org.json.JSONObject) r7)
            if (r7 == 0) goto L_0x018a
            java.lang.String r10 = "speed_config"
            org.json.JSONObject r7 = r7.optJSONObject(r10)
            if (r7 == 0) goto L_0x018a
            com.bytedance.sdk.openadsdk.core.model.hi r10 = new com.bytedance.sdk.openadsdk.core.model.hi
            r10.<init>()
            java.lang.String r15 = "speed"
            double r8 = r7.optDouble(r15, r8)
            float r8 = (float) r8
            r10.Is((float) r8)
            java.lang.String r8 = "type"
            int r7 = r7.optInt(r8, r13)
            r10.Is((int) r7)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.hi) r10)
        L_0x018a:
            java.lang.String r7 = "auction_price"
            java.lang.String r7 = r1.optString(r7, r14)
            r11.Bm((java.lang.String) r7)
            java.lang.String r7 = "mrc_report"
            int r7 = r1.optInt(r7, r13)
            r11.sp(r7)
            java.lang.String r7 = "isMrcReportFinish"
            boolean r7 = r1.optBoolean(r7, r13)
            if (r7 == 0) goto L_0x01a7
            r11.vB()
        L_0x01a7:
            java.lang.String r7 = "render"
            org.json.JSONObject r7 = r1.optJSONObject(r7)
            if (r7 == 0) goto L_0x01d5
            java.lang.String r8 = "render_sequence"
            int r8 = r7.optInt(r8, r13)
            r11.vZ((int) r8)
            java.lang.String r8 = "backup_render_control"
            int r8 = r7.optInt(r8, r12)
            r11.Bm((int) r8)
            java.lang.String r8 = "reserve_time"
            r9 = 100
            int r8 = r7.optInt(r8, r9)
            r11.Ayh(r8)
            java.lang.String r8 = "render_thread"
            int r7 = r7.optInt(r8, r13)
            r11.Vf(r7)
        L_0x01d5:
            if (r2 == 0) goto L_0x01da
            int r2 = r2.VH
            goto L_0x01db
        L_0x01da:
            r2 = r12
        L_0x01db:
            java.lang.String r7 = "render_control"
            int r2 = r1.optInt(r7, r2)
            r11.nO((int) r2)
            java.lang.String r2 = "width"
            java.lang.String r15 = "height"
            java.lang.String r7 = "url"
            if (r3 == 0) goto L_0x0209
            com.bytedance.sdk.openadsdk.core.model.YWK r8 = new com.bytedance.sdk.openadsdk.core.model.YWK
            r8.<init>()
            java.lang.String r9 = r3.optString(r7)
            r8.Is((java.lang.String) r9)
            int r9 = r3.optInt(r15)
            r8.vDE((int) r9)
            int r3 = r3.optInt(r2)
            r8.Is((int) r3)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.YWK) r8)
        L_0x0209:
            java.lang.String r3 = "reward_data"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            if (r3 == 0) goto L_0x0223
            java.lang.String r8 = "reward_amount"
            int r8 = r3.optInt(r8, r13)
            r11.Da((int) r8)
            java.lang.String r8 = "reward_name"
            java.lang.String r3 = r3.optString(r8, r14)
            r11.eAq((java.lang.String) r3)
        L_0x0223:
            java.lang.String r3 = "cover_image"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            if (r3 == 0) goto L_0x0248
            com.bytedance.sdk.openadsdk.core.model.YWK r8 = new com.bytedance.sdk.openadsdk.core.model.YWK
            r8.<init>()
            java.lang.String r9 = r3.optString(r7)
            r8.Is((java.lang.String) r9)
            int r9 = r3.optInt(r15)
            r8.vDE((int) r9)
            int r3 = r3.optInt(r2)
            r8.Is((int) r3)
            r11.vDE((com.bytedance.sdk.openadsdk.core.model.YWK) r8)
        L_0x0248:
            java.lang.String r3 = "image"
            org.json.JSONArray r3 = r1.optJSONArray(r3)
            if (r3 == 0) goto L_0x028e
            r8 = r13
        L_0x0251:
            int r9 = r3.length()
            if (r8 >= r9) goto L_0x028e
            com.bytedance.sdk.openadsdk.core.model.YWK r9 = new com.bytedance.sdk.openadsdk.core.model.YWK
            r9.<init>()
            org.json.JSONObject r10 = r3.optJSONObject(r8)
            java.lang.String r4 = r10.optString(r7)
            r9.Is((java.lang.String) r4)
            int r4 = r10.optInt(r15)
            r9.vDE((int) r4)
            int r4 = r10.optInt(r2)
            r9.Is((int) r4)
            java.lang.String r4 = "image_preview"
            boolean r4 = r10.optBoolean(r4)
            r9.Is((boolean) r4)
            java.lang.String r4 = "image_key"
            java.lang.String r4 = r10.optString(r4)
            r9.vDE((java.lang.String) r4)
            r11.Eq((com.bytedance.sdk.openadsdk.core.model.YWK) r9)
            int r8 = r8 + 1
            r4 = 0
            goto L_0x0251
        L_0x028e:
            java.lang.String r3 = "show_url"
            org.json.JSONArray r3 = r1.optJSONArray(r3)
            if (r3 == 0) goto L_0x02ab
            r4 = r13
        L_0x0297:
            int r8 = r3.length()
            if (r4 >= r8) goto L_0x02ab
            java.util.List r8 = r11.rU()
            java.lang.String r9 = r3.optString(r4)
            r8.add(r9)
            int r4 = r4 + 1
            goto L_0x0297
        L_0x02ab:
            java.lang.String r3 = "click_url"
            org.json.JSONArray r3 = r1.optJSONArray(r3)
            if (r3 == 0) goto L_0x02c8
            r4 = r13
        L_0x02b4:
            int r8 = r3.length()
            if (r4 >= r8) goto L_0x02c8
            java.util.List r8 = r11.JSb()
            java.lang.String r9 = r3.optString(r4)
            r8.add(r9)
            int r4 = r4 + 1
            goto L_0x02b4
        L_0x02c8:
            java.lang.String r3 = "play_start"
            org.json.JSONArray r3 = r1.optJSONArray(r3)
            if (r3 == 0) goto L_0x02e5
            r4 = r13
        L_0x02d1:
            int r8 = r3.length()
            if (r4 >= r8) goto L_0x02e5
            java.util.List r8 = r11.HZ()
            java.lang.String r9 = r3.optString(r4)
            r8.add(r9)
            int r4 = r4 + 1
            goto L_0x02d1
        L_0x02e5:
            java.lang.String r3 = "click_area"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            if (r3 == 0) goto L_0x0325
            com.bytedance.sdk.openadsdk.core.model.VH r4 = new com.bytedance.sdk.openadsdk.core.model.VH
            r4.<init>()
            java.lang.String r8 = "click_upper_content_area"
            boolean r8 = r3.optBoolean(r8, r12)
            r4.Is = r8
            java.lang.String r8 = "click_upper_non_content_area"
            boolean r8 = r3.optBoolean(r8, r12)
            r4.vDE = r8
            java.lang.String r8 = "click_lower_content_area"
            boolean r8 = r3.optBoolean(r8, r12)
            r4.Eq = r8
            java.lang.String r8 = "click_lower_non_content_area"
            boolean r8 = r3.optBoolean(r8, r12)
            r4.EM = r8
            java.lang.String r8 = "click_button_area"
            boolean r8 = r3.optBoolean(r8, r12)
            r4.eV = r8
            java.lang.String r8 = "click_video_area"
            boolean r3 = r3.optBoolean(r8, r12)
            r4.rJU = r3
            r11.Is((com.bytedance.sdk.openadsdk.core.model.VH) r4)
        L_0x0325:
            java.lang.String r3 = "adslot"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            if (r3 == 0) goto L_0x0335
            com.bytedance.sdk.openadsdk.AdSlot r3 = vDE((org.json.JSONObject) r3)
            r11.Is((com.bytedance.sdk.openadsdk.AdSlot) r3)
            goto L_0x0338
        L_0x0335:
            r11.Is((com.bytedance.sdk.openadsdk.AdSlot) r0)
        L_0x0338:
            if (r0 == 0) goto L_0x0354
            java.util.Map r0 = r17.getRequestExtraMap()
            if (r0 == 0) goto L_0x035d
            java.lang.String r3 = "admob_watermark"
            boolean r4 = r0.containsKey(r3)
            if (r4 == 0) goto L_0x035d
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r11.nO((java.lang.String) r0)
            goto L_0x035d
        L_0x0354:
            java.lang.String r0 = "identificationOverlayContent"
            java.lang.String r0 = r1.optString(r0)
            r11.nO((java.lang.String) r0)
        L_0x035d:
            java.lang.String r0 = "intercept_flag"
            int r0 = r1.optInt(r0, r13)
            r11.ID((int) r0)
            java.lang.String r0 = "phone_num"
            java.lang.String r0 = r1.optString(r0)
            r11.Dv((java.lang.String) r0)
            java.lang.String r0 = "title"
            java.lang.String r0 = r1.optString(r0)
            r11.ySz((java.lang.String) r0)
            java.lang.String r0 = "description"
            java.lang.String r0 = r1.optString(r0)
            r11.feP((java.lang.String) r0)
            java.lang.String r0 = "button_text"
            java.lang.String r0 = r1.optString(r0)
            r11.HO((java.lang.String) r0)
            java.lang.String r0 = "ad_logo"
            int r0 = r1.optInt(r0, r12)
            r11.YWK((int) r0)
            java.lang.String r0 = "ext"
            java.lang.String r0 = r1.optString(r0)
            r11.DaZ((java.lang.String) r0)
            java.lang.String r0 = "cover_click_area"
            int r3 = r1.optInt(r0, r13)
            r11.HO((int) r3)
            java.lang.String r3 = "image_mode"
            int r3 = r1.optInt(r3)
            r11.zN((int) r3)
            java.lang.String r3 = "orientation"
            int r3 = r1.optInt(r3, r12)
            r11.vW((int) r3)
            java.lang.String r3 = "aspect_ratio"
            r8 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r3 = r1.optDouble(r3, r8)
            float r3 = (float) r3
            r11.Is((float) r3)
            int r0 = r1.optInt(r0, r13)
            r11.HO((int) r0)
            java.lang.String r0 = "app"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            java.lang.String r3 = "deep_link"
            org.json.JSONObject r3 = r1.optJSONObject(r3)
            java.lang.String r4 = "oem"
            org.json.JSONObject r4 = r1.optJSONObject(r4)
            java.lang.String r8 = "is_web_jump_ip"
            int r8 = r1.optInt(r8, r13)
            r11.vDE((int) r8)
            com.bytedance.sdk.openadsdk.core.model.DaZ r4 = com.bytedance.sdk.openadsdk.core.model.DaZ.Is((org.json.JSONObject) r4)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.DaZ) r4)
            com.bytedance.sdk.openadsdk.core.model.EM r0 = rJU(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.EM) r0)
            java.lang.String r0 = "interaction_method_params"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            java.lang.String r4 = "arbitrage_interceptor_params"
            org.json.JSONObject r4 = r1.optJSONObject(r4)
            com.bytedance.sdk.openadsdk.core.model.rJU r4 = VH(r4)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.rJU) r4)
            com.bytedance.sdk.openadsdk.core.model.Dv r4 = bTR(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.Dv) r4)
            com.bytedance.sdk.openadsdk.core.model.uQ r0 = Da(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.uQ) r0)
            com.bytedance.sdk.openadsdk.core.model.PLq r0 = PLq(r3)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.PLq) r0)
            com.bytedance.sdk.openadsdk.core.model.SSI r0 = new com.bytedance.sdk.openadsdk.core.model.SSI
            r0.<init>(r1)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.SSI) r0)
            java.lang.String r0 = "filter_words"
            org.json.JSONArray r0 = r1.optJSONArray(r0)
            if (r0 == 0) goto L_0x0448
            r3 = r13
        L_0x042c:
            int r4 = r0.length()
            if (r3 >= r4) goto L_0x0448
            org.json.JSONObject r4 = r0.optJSONObject(r3)
            com.bytedance.sdk.openadsdk.FilterWord r4 = eV(r4)
            if (r4 == 0) goto L_0x0445
            boolean r8 = r4.isValid()
            if (r8 == 0) goto L_0x0445
            r11.Is((com.bytedance.sdk.openadsdk.FilterWord) r4)
        L_0x0445:
            int r3 = r3 + 1
            goto L_0x042c
        L_0x0448:
            java.lang.String r0 = "count_down"
            int r0 = r1.optInt(r0)
            r11.aW((int) r0)
            java.lang.String r0 = "expiration_time"
            long r3 = r1.optLong(r0)
            r11.vDE((long) r3)
            java.lang.String r0 = "video_encode_type"
            int r0 = r1.optInt(r0, r13)
            r11.qE(r0)
            r11.oGK(r13)
            java.lang.String r0 = "video"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x0481
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r3 = Is((org.json.JSONObject) r0, (com.bytedance.sdk.openadsdk.core.model.feP) r11, (boolean) r12)
            r11.vDE((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r3)
            java.lang.String r4 = "multi_played_percent"
            r8 = 50
            int r0 = r0.optInt(r4, r8)
            r11.EM((int) r0)
            goto L_0x0482
        L_0x0481:
            r3 = 0
        L_0x0482:
            java.lang.String r0 = "h265_video"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x0492
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r0 = Is((org.json.JSONObject) r0, (com.bytedance.sdk.openadsdk.core.model.feP) r11, (boolean) r13)
            r11.Eq((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r0)
            goto L_0x0493
        L_0x0492:
            r0 = 0
        L_0x0493:
            int r4 = r11.JrS()
            if (r4 != 0) goto L_0x04a0
            r11.Is((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r3)
            r11.qE(r13)
            goto L_0x04dc
        L_0x04a0:
            if (r0 == 0) goto L_0x04d3
            if (r3 == 0) goto L_0x04d3
            java.lang.String r4 = r0.OooOOO0()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x04b5
            java.lang.String r4 = r3.OooOOO0()
            r0.cWbN6pumKk(r4)
        L_0x04b5:
            java.lang.String r4 = r0.OooOoOO()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L_0x04c6
            java.lang.String r4 = r3.OooOoOO()
            r0.OooOOOo(r4)
        L_0x04c6:
            int r4 = r0.BsUTWEAMAI()
            if (r4 != r6) goto L_0x04d3
            int r4 = r3.BsUTWEAMAI()
            r0.R7N8DF4OVS(r4)
        L_0x04d3:
            if (r0 == 0) goto L_0x04d9
            r11.Is((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r0)
            goto L_0x04dc
        L_0x04d9:
            r11.Is((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r3)
        L_0x04dc:
            java.lang.String r0 = "download_conf"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x04eb
            com.bytedance.sdk.openadsdk.core.model.eAq r0 = nO(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.eAq) r0)
        L_0x04eb:
            java.lang.String r0 = "media_ext"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            java.util.Map r0 = eAq(r0)
            r11.Is((java.util.Map<java.lang.String, java.lang.Object>) r0)
            java.lang.String r0 = "tpl_info"
            org.json.JSONObject r3 = r1.optJSONObject(r0)
            java.lang.String r4 = "dynamic_creative"
            if (r3 == 0) goto L_0x05b1
            com.bytedance.sdk.openadsdk.core.model.feP$Is r8 = new com.bytedance.sdk.openadsdk.core.model.feP$Is
            r8.<init>()
            java.lang.String r0 = "id"
            java.lang.String r0 = r3.optString(r0)
            r8.Eq(r0)
            java.lang.String r0 = "md5"
            java.lang.String r0 = r3.optString(r0)
            r8.EM(r0)
            java.lang.String r0 = r3.optString(r7)
            r8.eV(r0)
            java.lang.String r0 = "data"
            java.lang.String r0 = r3.optString(r0)
            r8.rJU(r0)
            java.lang.String r0 = "diff_data"
            java.lang.String r0 = r3.optString(r0)
            r8.bTR(r0)
            java.lang.String r0 = r3.optString(r4)
            r8.Da(r0)
            java.lang.String r7 = "version"
            java.lang.String r7 = r3.optString(r7)
            r8.vDE(r7)
            java.lang.String r7 = "media_view"
            java.lang.String r7 = r3.optString(r7)
            r8.VH(r7)
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ JSONException -> 0x0572 }
            r7.<init>()     // Catch:{ JSONException -> 0x0572 }
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0572 }
            r9.<init>(r0)     // Catch:{ JSONException -> 0x0572 }
            java.lang.String r0 = "tag_ids"
            org.json.JSONArray r0 = r9.optJSONArray(r0)     // Catch:{ JSONException -> 0x0572 }
            if (r0 == 0) goto L_0x0574
            r10 = r13
        L_0x055e:
            int r6 = r0.length()     // Catch:{ JSONException -> 0x0572 }
            if (r10 >= r6) goto L_0x0574
            int r6 = r0.optInt(r10)     // Catch:{ JSONException -> 0x0572 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ JSONException -> 0x0572 }
            r7.add(r6)     // Catch:{ JSONException -> 0x0572 }
            int r10 = r10 + 1
            goto L_0x055e
        L_0x0572:
            r0 = move-exception
            goto L_0x0581
        L_0x0574:
            java.lang.String r0 = "music_url"
            java.lang.String r0 = r9.optString(r0)     // Catch:{ JSONException -> 0x0572 }
            r8.Is((java.util.List<java.lang.Integer>) r7)     // Catch:{ JSONException -> 0x0572 }
            r8.Is((java.lang.String) r0)     // Catch:{ JSONException -> 0x0572 }
            goto L_0x058a
        L_0x0581:
            java.lang.String r6 = "TTAD.AdInfoFactory"
            java.lang.String r0 = r0.getMessage()
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r6, (java.lang.String) r0)
        L_0x058a:
            java.lang.String r0 = "engine_version"
            java.lang.String r0 = r3.optString(r0)
            r8.nO(r0)
            java.lang.String r0 = "ugen_url"
            java.lang.String r0 = r3.optString(r0)
            r8.PLq(r0)
            java.lang.String r0 = "ugen_md5"
            java.lang.String r0 = r3.optString(r0)
            r8.eAq(r0)
            java.lang.String r0 = "ugen_data"
            java.lang.String r0 = r3.optString(r0)
            r8.vZ(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.feP.Is) r8)
        L_0x05b1:
            java.lang.String r0 = "tpl_info_v3"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x05c0
            com.bytedance.sdk.openadsdk.core.model.aW r0 = com.bytedance.sdk.openadsdk.core.model.aW.Is(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.aW) r0)
        L_0x05c0:
            org.json.JSONObject r0 = r1.optJSONObject(r4)
            if (r0 == 0) goto L_0x05c9
            r11.vDE((org.json.JSONObject) r0)
        L_0x05c9:
            java.lang.String r0 = "creative_extra"
            java.lang.String r0 = r1.optString(r0)
            r11.sWS((java.lang.String) r0)
            java.lang.String r0 = "if_block_lp"
            int r0 = r1.optInt(r0, r13)
            r11.PLq((int) r0)
            java.lang.String r0 = "cache_sort"
            int r0 = r1.optInt(r0, r12)
            r11.ySz((int) r0)
            java.lang.String r0 = "if_sp_cache"
            int r0 = r1.optInt(r0, r13)
            r11.feP((int) r0)
            java.lang.String r0 = "splash_control"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x05fc
            com.bytedance.sdk.openadsdk.core.model.eV r0 = EM((org.json.JSONObject) r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.eV) r0)
        L_0x05fc:
            java.lang.String r0 = "is_package_open"
            int r0 = r1.optInt(r0, r12)
            r11.Tf((int) r0)
            java.lang.String r0 = "ad_info"
            r3 = 0
            java.lang.String r0 = r1.optString(r0, r3)
            r11.vZ((java.lang.String) r0)
            java.lang.String r0 = "ua_policy"
            r3 = 2
            int r0 = r1.optInt(r0, r3)
            r11.iEF((int) r0)
            java.lang.String r0 = "playable_duration_time"
            r4 = 20
            int r0 = r1.optInt(r0, r4)
            r11.JB((int) r0)
            java.lang.String r0 = "playable_endcard_close_time"
            r4 = -1
            int r0 = r1.optInt(r0, r4)
            r11.jT((int) r0)
            java.lang.String r0 = "endcard_close_time"
            int r0 = r1.optInt(r0, r4)
            r11.Zgl(r0)
            int r0 = r1.optInt(r5)
            r11.rJU((int) r0)
            java.lang.String r0 = "lp_click_type"
            int r0 = r1.optInt(r0, r4)
            r11.sO(r0)
            java.lang.String r0 = "lp_click_interval"
            int r0 = r1.optInt(r0, r4)
            long r4 = (long) r0
            r11.EM((long) r4)
            java.lang.String r0 = "dsp_html"
            java.lang.String r0 = r1.optString(r0)
            r11.zN((java.lang.String) r0)
            java.lang.String r0 = "image_stay"
            int r0 = r1.optInt(r0, r13)
            r11.eV((int) r0)
            java.lang.String r0 = "dsp_material_type"
            int r0 = r1.optInt(r0, r13)
            r4 = 3
            if (r0 < 0) goto L_0x066e
            if (r0 <= r4) goto L_0x066f
        L_0x066e:
            r0 = r13
        L_0x066f:
            if (r0 != 0) goto L_0x0683
            java.lang.String r5 = "is_vast"
            boolean r5 = r1.optBoolean(r5, r13)
            if (r5 == 0) goto L_0x067a
            r0 = r12
        L_0x067a:
            java.lang.String r5 = "is_html"
            boolean r5 = r1.optBoolean(r5, r13)
            if (r5 == 0) goto L_0x0683
            goto L_0x0684
        L_0x0683:
            r3 = r0
        L_0x0684:
            r11.UYW(r3)
            if (r3 == r12) goto L_0x068b
            if (r3 != r4) goto L_0x06f7
        L_0x068b:
            int r0 = r11.sYD()
            if (r0 >= 0) goto L_0x06a4
            com.bytedance.sdk.openadsdk.AdSlot r0 = r11.yy()
            if (r0 == 0) goto L_0x06a0
            com.bytedance.sdk.openadsdk.AdSlot r0 = r11.yy()
            int r0 = r0.getDurationSlotType()
            goto L_0x06a4
        L_0x06a0:
            int r0 = r11.WE()
        L_0x06a4:
            java.lang.String r3 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r0)
            java.lang.String r4 = "vast_json"
            boolean r5 = r1.has(r4)
            if (r5 == 0) goto L_0x06b9
            org.json.JSONObject r0 = r1.optJSONObject(r4)
            com.bytedance.sdk.openadsdk.core.PLq.Is r0 = com.bytedance.sdk.openadsdk.core.PLq.Is.Is((org.json.JSONObject) r0)
            goto L_0x06eb
        L_0x06b9:
            java.lang.String r4 = "dsp_vast"
            java.lang.String r4 = r1.optString(r4)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x06ca
            Is((com.bytedance.sdk.openadsdk.core.model.feP) r11, (java.lang.String) r3)
            r1 = 0
            return r1
        L_0x06ca:
            long r8 = java.lang.System.currentTimeMillis()
            int r5 = r11.rXH()
            android.util.Pair r0 = Is((java.lang.String) r4, (int) r5, (int) r0)
            if (r0 == 0) goto L_0x06e2
            java.lang.Object r4 = r0.first
            com.bytedance.sdk.openadsdk.core.PLq.Is r4 = (com.bytedance.sdk.openadsdk.core.PLq.Is) r4
            java.lang.Object r0 = r0.second
            com.bytedance.sdk.openadsdk.core.PLq.Is.vDE$Is r0 = (com.bytedance.sdk.openadsdk.core.PLq.Is.vDE.Is) r0
            r10 = r0
            goto L_0x06e4
        L_0x06e2:
            r4 = 0
            r10 = 0
        L_0x06e4:
            r5 = r11
            r6 = r3
            r7 = r4
            Is(r5, r6, r7, r8, r10)
            r0 = r4
        L_0x06eb:
            if (r0 == 0) goto L_0x06f0
            r0.rJU(r3)
        L_0x06f0:
            if (r0 != 0) goto L_0x06f4
            r3 = 0
            return r3
        L_0x06f4:
            Is((com.bytedance.sdk.openadsdk.core.PLq.Is) r0, (com.bytedance.sdk.openadsdk.core.model.feP) r11)
        L_0x06f7:
            java.lang.String r0 = "deep_link_appname"
            java.lang.String r0 = r1.optString(r0, r14)
            r11.aW((java.lang.String) r0)
            java.lang.String r0 = "landing_page_download_clicktype"
            int r0 = r1.optInt(r0, r12)
            r11.OD(r0)
            java.lang.String r0 = "dsp_style"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x0719
            com.bytedance.sdk.openadsdk.core.model.vZ r3 = new com.bytedance.sdk.openadsdk.core.model.vZ
            r3.<init>(r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.model.vZ) r3)
        L_0x0719:
            java.lang.String r0 = "dsp_adchoices"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x0733
            java.lang.String r3 = "adchoices_icon"
            java.lang.String r3 = r0.optString(r3, r14)
            r11.bTR((java.lang.String) r3)
            java.lang.String r3 = "adchoices_url"
            java.lang.String r0 = r0.optString(r3, r14)
            r11.Da((java.lang.String) r0)
        L_0x0733:
            java.lang.String r0 = "gdid_encrypted"
            java.lang.String r0 = r1.optString(r0)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L_0x0742
            r11.VH((java.lang.String) r0)
        L_0x0742:
            r11.OD()
            java.lang.String r0 = "ugen"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x076b
            java.lang.String r3 = "endcard"
            org.json.JSONObject r0 = r0.optJSONObject(r3)
            if (r0 == 0) goto L_0x076b
            com.bytedance.sdk.openadsdk.core.nO.Da.Is r3 = Eq((org.json.JSONObject) r0)
            r11.Is((com.bytedance.sdk.openadsdk.core.nO.Da.Is) r3)
            java.lang.String r3 = "overlay"
            org.json.JSONObject r0 = r0.optJSONObject(r3)
            if (r0 == 0) goto L_0x076b
            com.bytedance.sdk.openadsdk.core.nO.Da.Is r0 = Eq((org.json.JSONObject) r0)
            r11.vDE((com.bytedance.sdk.openadsdk.core.nO.Da.Is) r0)
        L_0x076b:
            java.lang.String r0 = "preload_h5_type"
            int r0 = r1.optInt(r0, r13)
            r11.Eq((int) r0)
            java.lang.String r0 = "hasReportShow"
            boolean r0 = r1.optBoolean(r0, r13)
            r11.bTR((boolean) r0)
            java.lang.String r0 = "endcard_creative"
            java.lang.String r0 = r1.optString(r0, r14)
            r11.PLq((java.lang.String) r0)
            java.lang.String r0 = "ad_label"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            r11.bTR((org.json.JSONObject) r0)
            java.lang.String r0 = "ev"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x07c0
            java.lang.String r3 = "enable"
            boolean r4 = com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is
            boolean r3 = r0.optBoolean(r3, r4)
            r11.Bm((boolean) r3)
            java.lang.String r3 = "wait_time"
            int r4 = com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE
            int r3 = r0.optInt(r3, r4)
            r11.vNj(r3)
            java.lang.String r3 = "label"
            java.lang.String r4 = com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Eq
            java.lang.String r0 = r0.optString(r3, r4)
            r11.JB((java.lang.String) r0)
            com.bytedance.sdk.openadsdk.Xfp.Is.vDE r0 = new com.bytedance.sdk.openadsdk.Xfp.Is.vDE
            r0.<init>(r11)
            r11.Is((com.bytedance.sdk.openadsdk.Xfp.Is.vDE) r0)
        L_0x07c0:
            java.lang.String r0 = "banner"
            boolean r3 = r1.has(r0)
            if (r3 == 0) goto L_0x07de
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto L_0x07de
            int r1 = r0.optInt(r2, r13)
            int r0 = r0.optInt(r15, r13)
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r2 = new com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize
            r2.<init>(r1, r0)
            r11.Is((com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize) r2)
        L_0x07de:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.Is(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.Xfp, com.bytedance.sdk.openadsdk.core.model.Is):com.bytedance.sdk.openadsdk.core.model.feP");
    }

    private static void Is(JSONObject jSONObject, feP fep) {
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("iv_skip_time", -1);
            int optInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (optInt != -1) {
                fep.qeX(optInt);
            }
            if (optInt2 != -1) {
                fep.Dr(optInt2);
            }
        }
    }

    private static void Is(feP fep, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            Eq.vDE(fep, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static void Is(feP fep, String str, com.bytedance.sdk.openadsdk.core.PLq.Is is, long j, vDE.Is is2) {
        final com.bytedance.sdk.openadsdk.core.PLq.Is is3 = is;
        final long j2 = j;
        final vDE.Is is4 = is2;
        final feP fep2 = fep;
        final String str2 = str;
        Eq.Is((Da) new Da("vast_parser") {
            /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
            /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x009c */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r9 = this;
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x00ab }
                    r0.<init>()     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.Is r1 = r2     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r2 = "load_vast_fail"
                    java.lang.String r3 = "reason_code"
                    java.lang.String r4 = "error_code"
                    if (r1 == 0) goto L_0x005d
                    java.lang.String r1 = r1.VH()     // Catch:{ Exception -> 0x00ab }
                    boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x00ab }
                    if (r1 != 0) goto L_0x0055
                    com.bytedance.sdk.openadsdk.core.PLq.Is r1 = r2     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r1 = r1.rJU()     // Catch:{ Exception -> 0x00ab }
                    boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x00ab }
                    if (r1 != 0) goto L_0x0055
                    com.bytedance.sdk.openadsdk.core.PLq.Is r1 = r2     // Catch:{ Exception -> 0x00ab }
                    double r5 = r1.Da()     // Catch:{ Exception -> 0x00ab }
                    r7 = 0
                    int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r1 > 0) goto L_0x0032
                    goto L_0x0055
                L_0x0032:
                    java.lang.String r1 = "duration"
                    long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00ab }
                    long r5 = r3     // Catch:{ Exception -> 0x00ab }
                    long r2 = r2 - r5
                    r0.put(r1, r2)     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.Is.vDE$Is r1 = r5     // Catch:{ Exception -> 0x00ab }
                    if (r1 == 0) goto L_0x0052
                    java.lang.String r2 = "wrapper_count"
                    int r1 = r1.vDE     // Catch:{ Exception -> 0x00ab }
                    r0.put(r2, r1)     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r1 = "impression_links_null"
                    com.bytedance.sdk.openadsdk.core.PLq.Is.vDE$Is r2 = r5     // Catch:{ Exception -> 0x00ab }
                    boolean r2 = r2.Eq     // Catch:{ Exception -> 0x00ab }
                    r0.put(r1, r2)     // Catch:{ Exception -> 0x00ab }
                L_0x0052:
                    java.lang.String r2 = "load_vast_success"
                    goto L_0x006a
                L_0x0055:
                    r1 = -3
                    r0.put(r3, r1)     // Catch:{ Exception -> 0x00ab }
                    r0.put(r4, r1)     // Catch:{ Exception -> 0x00ab }
                    goto L_0x006a
                L_0x005d:
                    r1 = -2
                    r0.put(r3, r1)     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.Is.vDE$Is r1 = r5     // Catch:{ Exception -> 0x00ab }
                    if (r1 == 0) goto L_0x006a
                    int r1 = r1.Is     // Catch:{ Exception -> 0x00ab }
                    r0.put(r4, r1)     // Catch:{ Exception -> 0x00ab }
                L_0x006a:
                    com.bytedance.sdk.openadsdk.core.model.feP r1 = r6     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r3 = r7     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1, (java.lang.String) r3, (java.lang.String) r2, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r2     // Catch:{ Exception -> 0x00ab }
                    if (r0 == 0) goto L_0x00ab
                    com.bytedance.sdk.openadsdk.core.PLq.vDE r0 = r0.vDE()     // Catch:{ Exception -> 0x00ab }
                    if (r0 == 0) goto L_0x00ab
                    com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r2     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.vDE r0 = r0.vDE()     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r0 = r0.rJU()     // Catch:{ Exception -> 0x00ab }
                    boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x00ab }
                    if (r0 == 0) goto L_0x00ab
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x00ab }
                    r0.<init>()     // Catch:{ Exception -> 0x00ab }
                    r1 = 1000(0x3e8, float:1.401E-42)
                    r0.put(r4, r1)     // Catch:{ all -> 0x009c }
                    java.lang.String r1 = "description"
                    java.lang.String r2 = "1000:Image url is null"
                    r0.put(r1, r2)     // Catch:{ all -> 0x009c }
                L_0x009c:
                    com.bytedance.sdk.openadsdk.core.model.feP r1 = r6     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r2 = r7     // Catch:{ Exception -> 0x00ab }
                    java.lang.String r3 = "load_vast_icon_fail"
                    com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r1, (java.lang.String) r2, (java.lang.String) r3, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x00ab }
                    com.bytedance.sdk.openadsdk.core.PLq.Is r0 = r2     // Catch:{ Exception -> 0x00ab }
                    r1 = 0
                    r0.Is((com.bytedance.sdk.openadsdk.core.PLq.vDE) r1)     // Catch:{ Exception -> 0x00ab }
                L_0x00ab:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.AnonymousClass2.run():void");
            }
        });
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.PLq.Is, vDE.Is> Is(String str, int i, int i2) {
        int i3;
        int i4;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i2 == 1 || i2 == 5) {
            i3 = 0;
            i4 = 0;
        } else {
            i3 = Ayh.Eq(uQ.Is());
            i4 = Ayh.eV(uQ.Is());
            if (i == 2) {
                int i5 = i4;
                i4 = i3;
                i3 = i5;
            }
        }
        com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV eVVar = new com.bytedance.sdk.openadsdk.core.PLq.Is.Is.eV(uQ.Is(), i3, i4);
        return new Pair<>(eVVar.Is(str, (List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq>) new ArrayList()), eVVar.rJU);
    }

    private static void Is(com.bytedance.sdk.openadsdk.core.PLq.Is is, feP fep) {
        is.Is(fep);
        if (!Is(fep.tm())) {
            fep.DaZ(2);
        }
        fep.nO(1);
        fep.Is(is);
        if (!TextUtils.isEmpty(is.EM())) {
            fep.ySz(is.EM());
        }
        if (!TextUtils.isEmpty(is.eV())) {
            fep.feP(is.eV());
        }
        fep.ID(is.rJU());
        fep.Is((EM) null);
        Wja3o2vx62 Zs = fep.Zs();
        if (Zs == null) {
            Zs = new Wja3o2vx62();
        }
        Zs.OooO00o(is.bTR());
        Zs.OooO0o0(is.Da());
        Zs.OooOo0O((String) null);
        Zs.OooOoO((String) null);
        Zs.cWbN6pumKk((String) null);
        fep.Is(Zs);
        if (is.vDE() != null && !TextUtils.isEmpty(is.vDE().eV())) {
            YWK ywk = new YWK();
            ywk.Is(is.vDE().eV());
            ywk.Is(is.vDE().vDE());
            ywk.vDE(is.vDE().Eq());
            fep.Is(ywk);
        } else if (fep.Kc() == null) {
            YWK ywk2 = new YWK();
            ywk2.Is("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            ywk2.Is(98);
            ywk2.vDE(98);
            fep.Is(ywk2);
        }
    }

    @Nullable
    private static Wja3o2vx62 Is(JSONObject jSONObject, feP fep, boolean z) {
        int i;
        if (jSONObject == null) {
            return null;
        }
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
        wja3o2vx62.OooOoO0(jSONObject.optInt("cover_height"));
        wja3o2vx62.OyIbF7L6XB(jSONObject.optInt("cover_width"));
        wja3o2vx62.OooO0oo(jSONObject.optString("resolution"));
        wja3o2vx62.OooO0oO(jSONObject.optLong("size"));
        double optDouble = jSONObject.optDouble("video_duration", 0.0d);
        wja3o2vx62.OooO0o0(optDouble);
        int i2 = 1;
        int optInt = jSONObject.optInt("replay_time", 1);
        if (optDouble <= 15.0d && fep.Lv() != 1 && feP.eV(fep)) {
            i2 = optInt;
        }
        wja3o2vx62.OooOOoo(i2);
        wja3o2vx62.OooOoO(jSONObject.optString("cover_url"));
        wja3o2vx62.OooO00o(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        wja3o2vx62.cWbN6pumKk(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        wja3o2vx62.OooOOOo(jSONObject.optString("playable_download_url"));
        wja3o2vx62.OooOo0O(jSONObject.optString("file_hash"));
        wja3o2vx62.eyd3OXAZgV(jSONObject.optInt("if_playable_loading_show", 0));
        wja3o2vx62.OooOO0O(jSONObject.optInt("remove_loading_page_type", 0));
        wja3o2vx62.OooO0o(jSONObject.optInt("fallback_endcard_judge", 0));
        wja3o2vx62.OooOOOO(jSONObject.optInt("video_preload_size", 307200));
        wja3o2vx62.OooOo0(jSONObject.optInt("reward_video_cached_type", 0));
        wja3o2vx62.OooOO0o(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            i = jSONObject.optInt("endcard_render", 0);
        } else {
            i = jSONObject.optInt("endcard_render", -1);
        }
        wja3o2vx62.R7N8DF4OVS(i);
        return wja3o2vx62;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0086, code lost:
        if (r0 != 50) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int Is(com.bytedance.sdk.openadsdk.core.model.feP r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto L_0x000b
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r1, (java.lang.String) r5, (int) r0)
            return r0
        L_0x000b:
            int r2 = r5.sYD()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.sp.Eq((int) r2)
            java.lang.String r3 = r5.GVh()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00bd
            java.lang.String r3 = r5.GVh()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L_0x002a
            goto L_0x00bd
        L_0x002a:
            boolean r3 = r5.jEv()
            if (r3 == 0) goto L_0x0064
            int r3 = r5.sYD()
            if (r3 >= 0) goto L_0x0047
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.yy()
            if (r3 == 0) goto L_0x0044
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.yy()
            r3.getDurationSlotType()
            goto L_0x0047
        L_0x0044:
            r5.WE()
        L_0x0047:
            boolean r3 = r5.aQC()
            if (r3 == 0) goto L_0x004f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L_0x004f:
            java.lang.String r3 = r5.wY()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x005f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r2, (java.lang.String) r3, (org.json.JSONObject) r1)
            return r0
        L_0x005f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.EM.Eq.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r2, (java.lang.String) r0, (org.json.JSONObject) r1)
        L_0x0064:
            int r0 = r5.lv()
            if (r0 != 0) goto L_0x00a9
            int r0 = r5.sLi()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L_0x009b
            r1 = 3
            if (r0 == r1) goto L_0x009b
            r1 = 4
            if (r0 == r1) goto L_0x009b
            r1 = 5
            if (r0 == r1) goto L_0x0089
            r1 = 15
            if (r0 == r1) goto L_0x0089
            r1 = 16
            if (r0 == r1) goto L_0x009b
            r1 = 50
            if (r0 == r1) goto L_0x0089
            goto L_0x00a9
        L_0x0089:
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r0 = r5.Zs()
            boolean r1 = r5.sZy()
            int r0 = Is((oOOO0O0O.o0O0OOOo.Wja3o2vx62) r0, (boolean) r1)
            if (r0 == r3) goto L_0x00a9
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r2, (int) r0)
            return r0
        L_0x009b:
            java.util.List r0 = r5.ki()
            int r0 = Is((java.util.List<com.bytedance.sdk.openadsdk.core.model.YWK>) r0)
            if (r0 == r3) goto L_0x00a9
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r2, (int) r0)
            return r0
        L_0x00a9:
            com.bytedance.sdk.openadsdk.core.settings.rJU r0 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()
            boolean r0 = r0.Xr()
            if (r0 == 0) goto L_0x00b8
            int r5 = Eq((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            goto L_0x00bc
        L_0x00b8:
            int r5 = vDE((com.bytedance.sdk.openadsdk.core.model.feP) r5)
        L_0x00bc:
            return r5
        L_0x00bd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.EM.Eq.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r2, (int) r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.vDE.Is(com.bytedance.sdk.openadsdk.core.model.feP):int");
    }

    private static int Is(PLq pLq) {
        if (pLq == null) {
            return 200;
        }
        if (TextUtils.isEmpty(pLq.Is())) {
            return 403;
        }
        if (TextUtils.isEmpty(pLq.vDE())) {
            return 404;
        }
        if (pLq.Eq() == 1 || pLq.Eq() == 2) {
            return 200;
        }
        return 405;
    }

    private static int Is(Wja3o2vx62 wja3o2vx62, boolean z) {
        if (wja3o2vx62 == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(wja3o2vx62.OooO())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z || !TextUtils.isEmpty(wja3o2vx62.OooOOo())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int Is(EM em) {
        if (em == null) {
            return 407;
        }
        if (TextUtils.isEmpty(em.Is())) {
            return 408;
        }
        if (TextUtils.isEmpty(em.Eq())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int Is(List<YWK> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (YWK next : list) {
            if (next == null) {
                return 411;
            }
            if (TextUtils.isEmpty(next.Is())) {
                return 412;
            }
        }
        return 200;
    }

    private static void Is(final ArrayList<Is> arrayList) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("multiple_ads_parsing_error", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            @Nullable
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Is is = (Is) it2.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BidResponsedEx.KEY_CID, is.Is);
                    jSONObject2.put("error_msg", is.vDE);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("multiple_ads_parsing_error").vDE(jSONObject.toString());
            }
        });
    }
}
