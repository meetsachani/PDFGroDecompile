package com.mbridge.msdk.foundation.entity;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.foundation.tools.e0;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class b {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_HTML = "cam_html";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_AD_ZIP = "cam_tpl_url";
    public static final String JSON_KEY_BANNER_HTML = "cam_html";
    public static final String JSON_KEY_BANNER_URL = "cam_tpl_url";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_C_I = "c_i";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_IA_EXT1 = "ia_all_ext1";
    public static final String JSON_KEY_IA_EXT2 = "ia_all_ext2";
    public static final String JSON_KEY_IA_ICON = "ia_icon";
    public static final String JSON_KEY_IA_ORI = "ia_ori";
    public static final String JSON_KEY_IA_RST = "ia_rst";
    public static final String JSON_KEY_IA_URL = "ia_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_MOF_TEMPLATE_URL = "mof_template_url";
    public static final String JSON_KEY_MOF_TPLID = "mof_tplid";
    public static final String JSON_KEY_NSCPT = "nscpt";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_REPLACE_TMP = "replace_tmp";
    public static final String JSON_KEY_REQ_EXT_DATA = "req_ext_data";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SECOND_REQUEST_INDEX = "r_index";
    public static final String JSON_KEY_SECOND_SHOW_INDEX = "s_show_index";
    public static final String JSON_KEY_SESSION_ID = "a";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TK_TCP_PORT = "tk_tcp_port";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String KEY_IRLFA = "irlfa";
    private static final String TAG = "b";
    private int activitySwitch = 1;
    private String adHtml;
    private int adType;
    private String adZip;
    public ArrayList<CampaignEx> ads;
    private String bannerHtml;
    private String bannerUrl;
    protected StringBuffer cParams = new StringBuffer();
    private String csp;
    private String domain;
    private double ecppv;
    private String encryptPrice = "";
    private HashMap<String, String> epMap;
    private String htmlUrl;
    private String ia_all_ext1;
    private String ia_all_ext2;
    private String ia_icon;
    private int ia_ori;
    private int ia_rst;
    private String ia_url;
    private int jmDo;
    private List<Frame> listFrames;
    private String localRequestId;
    private c metricsData;
    private String msg = "";
    private String onlyImpressionUrl;
    private String parentSessionId;
    private String requestId;
    private HashMap<String, String> rks;
    private int secondRequestIndex = 0;
    private int secondShowIndex = 0;
    private String sessionId;
    private String sh;
    private int template;
    private int tokenRule;
    private String unitSize;
    private int vcn;

    /* JADX WARNING: Can't wrap try/catch for region: R(5:11|(3:15|16|17)|19|20|(1:55)(4:24|25|26|62)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005f */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0071 A[Catch:{ Exception -> 0x005d }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void getSysIDAndBKUPID(org.json.JSONObject r9) {
        /*
            com.mbridge.msdk.foundation.controller.d r0 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r0 = r0.e()
            java.lang.String r1 = "H+tU+FeXHM=="
            r2 = 0
            if (r0 == 0) goto L_0x0020
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x0020 }
            com.mbridge.msdk.foundation.same.directory.c r3 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x0020 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.directory.e.b(r3)     // Catch:{ Exception -> 0x0020 }
            java.lang.String r4 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x0020 }
            r0.<init>(r3, r4)     // Catch:{ Exception -> 0x0020 }
            com.mbridge.msdk.foundation.tools.FastKV r2 = r0.build()     // Catch:{ Exception -> 0x0020 }
        L_0x0020:
            java.lang.String r0 = "H+tU+Fz8"
            java.lang.String r3 = "H+tU+bfPhM=="
            java.lang.String r4 = "c"
            java.lang.String r5 = "b"
            if (r2 == 0) goto L_0x008c
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x005d }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x005d }
            if (r9 == 0) goto L_0x010e
            if (r1 == 0) goto L_0x010e
            java.lang.String r1 = r9.optString(r5)     // Catch:{ Exception -> 0x005d }
            boolean r6 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x005d }
            if (r6 != 0) goto L_0x005f
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005d }
            boolean r6 = android.text.TextUtils.equals(r6, r1)     // Catch:{ Exception -> 0x005d }
            if (r6 != 0) goto L_0x005f
            com.mbridge.msdk.foundation.same.a.V = r1     // Catch:{ Exception -> 0x005d }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r1 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x005d }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005d }
            r1.a((java.lang.String) r5, (java.lang.String) r6)     // Catch:{ Exception -> 0x005d }
            java.lang.String r1 = com.mbridge.msdk.foundation.tools.i0.a(r3)     // Catch:{ Exception -> 0x005f }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005f }
            r2.putString(r1, r3)     // Catch:{ Exception -> 0x005f }
            goto L_0x005f
        L_0x005d:
            r9 = move-exception
            goto L_0x0087
        L_0x005f:
            java.lang.String r9 = r9.optString(r4)     // Catch:{ Exception -> 0x005d }
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x005d }
            if (r1 != 0) goto L_0x010e
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x005d }
            boolean r1 = android.text.TextUtils.equals(r1, r9)     // Catch:{ Exception -> 0x005d }
            if (r1 != 0) goto L_0x010e
            com.mbridge.msdk.foundation.same.a.g = r9     // Catch:{ Exception -> 0x005d }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r9 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x005d }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x005d }
            r9.a((java.lang.String) r4, (java.lang.String) r1)     // Catch:{ Exception -> 0x005d }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x010e }
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x010e }
            r2.putString(r9, r0)     // Catch:{ Exception -> 0x010e }
            goto L_0x010e
        L_0x0087:
            r9.printStackTrace()
            goto L_0x010e
        L_0x008c:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00d1 }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x00d1 }
            if (r9 == 0) goto L_0x010e
            if (r2 == 0) goto L_0x010e
            java.lang.String r6 = r9.optString(r5)     // Catch:{ Exception -> 0x00d1 }
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x00d1 }
            r8 = 0
            if (r7 != 0) goto L_0x00d3
            java.lang.String r7 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            boolean r7 = android.text.TextUtils.equals(r7, r6)     // Catch:{ Exception -> 0x00d1 }
            if (r7 != 0) goto L_0x00d3
            com.mbridge.msdk.foundation.same.a.V = r6     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r6 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r7 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            r6.a((java.lang.String) r5, (java.lang.String) r7)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r5 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x00d1 }
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r8)     // Catch:{ Exception -> 0x00d1 }
            if (r5 == 0) goto L_0x00d3
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.i0.a(r3)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            r5.putString(r3, r6)     // Catch:{ Exception -> 0x00d1 }
            r5.apply()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00d3
        L_0x00d1:
            r9 = move-exception
            goto L_0x010b
        L_0x00d3:
            java.lang.String r9 = r9.optString(r4)     // Catch:{ Exception -> 0x00d1 }
            boolean r3 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x00d1 }
            if (r3 != 0) goto L_0x010e
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            boolean r3 = android.text.TextUtils.equals(r3, r9)     // Catch:{ Exception -> 0x00d1 }
            if (r3 != 0) goto L_0x010e
            com.mbridge.msdk.foundation.same.a.g = r9     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r9 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            r9.a((java.lang.String) r4, (java.lang.String) r3)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x00d1 }
            android.content.SharedPreferences r9 = r2.getSharedPreferences(r9, r8)     // Catch:{ Exception -> 0x00d1 }
            if (r9 == 0) goto L_0x010e
            android.content.SharedPreferences$Editor r9 = r9.edit()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            r9.putString(r0, r1)     // Catch:{ Exception -> 0x00d1 }
            r9.apply()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x010e
        L_0x010b:
            r9.printStackTrace()
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.entity.b.getSysIDAndBKUPID(org.json.JSONObject):void");
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        return parseCampaignUnit(jSONObject, "");
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject) {
        return parseV5CampaignUnit(jSONObject, "");
    }

    public abstract String assembCParams();

    public int getActivitySwitch() {
        return this.activitySwitch;
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public String getCsp() {
        return this.csp;
    }

    public String getDomain() {
        return this.domain;
    }

    public double getEcppv() {
        return this.ecppv;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public HashMap<String, String> getEpMap() {
        return this.epMap;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getIa_all_ext1() {
        return this.ia_all_ext1;
    }

    public String getIa_all_ext2() {
        return this.ia_all_ext2;
    }

    public String getIa_icon() {
        return this.ia_icon;
    }

    public int getIa_ori() {
        return this.ia_ori;
    }

    public int getIa_rst() {
        return this.ia_rst;
    }

    public String getIa_url() {
        return this.ia_url;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public c getMetricsData() {
        return this.metricsData;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public String getRequestId() {
        try {
            if (!TextUtils.isEmpty(this.requestId)) {
                return this.requestId;
            }
            if (TextUtils.isEmpty(this.onlyImpressionUrl)) {
                return "";
            }
            Uri parse = Uri.parse(this.onlyImpressionUrl);
            if (parse != null) {
                this.requestId = parse.getQueryParameter(CampaignEx.JSON_KEY_AD_K);
            }
            return this.requestId;
        } catch (Exception unused) {
            return "";
        }
    }

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public int getSecondRequestIndex() {
        return this.secondRequestIndex;
    }

    public int getSecondShowIndex() {
        return this.secondShowIndex;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSh() {
        return this.sh;
    }

    public int getTemplate() {
        return this.template;
    }

    public int getTokenRule() {
        int i = this.tokenRule;
        if (i == 1) {
            return i;
        }
        return 0;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public int getVcn() {
        int i = this.vcn;
        if (i > 1) {
            return i;
        }
        return 1;
    }

    public Object nullToEmpty(Object obj) {
        return obj == null ? "" : obj;
    }

    public void setActivitySwitch(int i) {
        this.activitySwitch = i;
    }

    public void setAdHtml(String str) {
        this.adHtml = str;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setAdZip(String str) {
        this.adZip = str;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public void setBannerHtml(String str) {
        this.bannerHtml = str;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public void setCsp(String str) {
        this.csp = str;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setEcppv(double d) {
        this.ecppv = d;
    }

    public void setEncryptPrice(String str) {
        this.encryptPrice = str;
    }

    public void setEpMap(HashMap<String, String> hashMap) {
        this.epMap = hashMap;
    }

    public void setHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public void setIa_all_ext1(String str) {
        this.ia_all_ext1 = str;
    }

    public void setIa_all_ext2(String str) {
        this.ia_all_ext2 = str;
    }

    public void setIa_icon(String str) {
        this.ia_icon = str;
    }

    public void setIa_ori(int i) {
        this.ia_ori = i;
    }

    public void setIa_rst(int i) {
        this.ia_rst = i;
    }

    public void setIa_url(String str) {
        this.ia_url = str;
    }

    public void setJmDo(int i) {
        this.jmDo = i;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public void setLocalRequestId(String str) {
        this.localRequestId = str;
        Iterator<CampaignEx> it2 = getAds().iterator();
        while (it2.hasNext()) {
            it2.next().setLocalRequestId(str);
        }
    }

    public void setMetricsData(c cVar) {
        this.metricsData = cVar;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOnlyImpressionUrl(String str) {
        this.onlyImpressionUrl = str;
    }

    public void setParentSessionId(String str) {
        this.parentSessionId = str;
    }

    public void setRks(HashMap<String, String> hashMap) {
        this.rks = hashMap;
    }

    public void setSecondRequestIndex(int i) {
        this.secondRequestIndex = i;
    }

    public void setSecondShowIndex(int i) {
        this.secondShowIndex = i;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSh(String str) {
        this.sh = str;
    }

    public void setTemplate(int i) {
        this.template = i;
    }

    public void setTokenRule(int i) {
        this.tokenRule = i;
    }

    public void setUnitSize(String str) {
        this.unitSize = str;
    }

    public void setVcn(int i) {
        this.vcn = i;
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject, String str) {
        CampaignUnit campaignUnit;
        String str2;
        String str3;
        String str4;
        int i;
        ArrayList arrayList;
        CampaignUnit campaignUnit2;
        int i2;
        String str5;
        String str6;
        int i3;
        String str7;
        JSONObject jSONObject2 = jSONObject;
        String str8 = JSON_KEY_ADS;
        String str9 = "ad_type";
        String str10 = JSON_KEY_PARENT_SESSION_ID;
        String str11 = "a";
        String str12 = CampaignEx.JSON_KEY_ECPPV;
        String str13 = JSON_KEY_ONLY_IMPRESSION_URL;
        if (jSONObject2 != null) {
            try {
                CampaignUnit campaignUnit3 = new CampaignUnit();
                try {
                    String optString = jSONObject2.optString(JSON_KEY_RKS);
                    if (!TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject3 = new JSONObject(optString);
                        Iterator<String> keys = jSONObject3.keys();
                        HashMap hashMap = new HashMap();
                        while (keys != null && keys.hasNext()) {
                            String next = keys.next();
                            hashMap.put(next, jSONObject3.optString(next));
                        }
                        campaignUnit3.setRks(hashMap);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("encrypt_p", "");
                        hashMap2.put(KEY_IRLFA, "");
                        campaignUnit3.setEpMap(hashMap2);
                    }
                    JSONObject optJSONObject = jSONObject2.optJSONObject(JSON_KEY_REQ_EXT_DATA);
                    int optInt = jSONObject2.optInt(JSON_KEY_NSCPT, 1);
                    String optString2 = jSONObject2.optString(JSON_KEY_MOF_TEMPLATE_URL, "");
                    int optInt2 = jSONObject2.optInt(JSON_KEY_MOF_TPLID, 0);
                    if (optJSONObject != null) {
                        str2 = optJSONObject.toString();
                    } else {
                        str2 = "";
                    }
                    new JSONArray();
                    JSONArray optJSONArray = jSONObject2.optJSONArray("pv_urls");
                    if (optJSONArray == null || optJSONArray.length() <= 0) {
                        str4 = str2;
                        str3 = "";
                        i = optInt2;
                        arrayList = null;
                    } else {
                        i = optInt2;
                        str4 = str2;
                        ArrayList arrayList2 = new ArrayList(optJSONArray.length());
                        str3 = "";
                        for (int i4 = 0; i4 < optJSONArray.length(); i4++) {
                            arrayList2.add(optJSONArray.getString(i4));
                        }
                        arrayList = arrayList2;
                    }
                    com.mbridge.msdk.foundation.db.middle.b.a().a(jSONObject2.optJSONObject(JSON_KEY_REPLACE_TMP), true);
                    getSysIDAndBKUPID(jSONObject);
                    campaignUnit3.setSessionId(jSONObject2.optString(str11));
                    campaignUnit3.setParentSessionId(jSONObject2.optString(str10));
                    campaignUnit3.setAdType(jSONObject2.optInt(str9));
                    campaignUnit3.setUnitSize(jSONObject2.optString(JSON_KEY_UNIT_SIZE));
                    campaignUnit3.setHtmlUrl(jSONObject2.optString(JSON_KEY_HTML_URL));
                    campaignUnit3.setOnlyImpressionUrl(jSONObject2.optString(str13));
                    campaignUnit3.setActivitySwitch(jSONObject2.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH));
                    campaignUnit3.setEcppv(jSONObject2.optDouble(str12));
                    campaignUnit3.setTemplate(jSONObject2.optInt("template"));
                    campaignUnit3.setJmDo(jSONObject2.optInt(JSON_KEY_JM_DO));
                    campaignUnit3.setIa_icon(jSONObject2.optString("ia_icon"));
                    campaignUnit3.setIa_rst(jSONObject2.optInt("ia_rst"));
                    campaignUnit3.setIa_url(jSONObject2.optString("ia_url"));
                    campaignUnit3.setIa_ori(jSONObject2.optInt("ia_ori"));
                    campaignUnit3.setIa_all_ext1(jSONObject2.optString(JSON_KEY_IA_EXT1));
                    campaignUnit3.setIa_all_ext2(jSONObject2.optString(JSON_KEY_IA_EXT2));
                    campaignUnit3.setVcn(jSONObject2.optInt("vcn"));
                    campaignUnit3.setTokenRule(jSONObject2.optInt("token_r"));
                    campaignUnit3.setEncryptPrice(jSONObject2.optString("encrypt_p"));
                    campaignUnit3.setSecondRequestIndex(jSONObject2.optInt("r_index", 0));
                    campaignUnit3.setSecondShowIndex(jSONObject2.optInt("s_show_index", 0));
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray(str8);
                    JSONArray optJSONArray3 = jSONObject2.optJSONArray(JSON_KEY_FRAME_ADS);
                    String optString3 = jSONObject2.optString(JSON_KEY_C_I, str3);
                    e0.a().a(optString3);
                    String str14 = "web env is not support";
                    CampaignUnit campaignUnit4 = campaignUnit3;
                    String str15 = JSON_KEY_END_SCREEN_URL;
                    if (optJSONArray3 != null) {
                        try {
                            if (optJSONArray3.length() > 0) {
                                String str16 = "template";
                                ArrayList arrayList3 = new ArrayList();
                                int i5 = 0;
                                while (i5 < optJSONArray3.length()) {
                                    JSONObject optJSONObject2 = optJSONArray3.optJSONObject(i5);
                                    int i6 = i5;
                                    JSONArray jSONArray = optJSONObject2.getJSONArray(str8);
                                    String str17 = str8;
                                    ArrayList arrayList4 = new ArrayList();
                                    String str18 = str11;
                                    JSONArray jSONArray2 = optJSONArray3;
                                    int i7 = 0;
                                    while (i7 < jSONArray.length()) {
                                        JSONObject optJSONObject3 = jSONArray.optJSONObject(i7);
                                        String optString4 = jSONObject2.optString(str13);
                                        String optString5 = jSONObject2.optString(JSON_KEY_HTML_URL);
                                        String optString6 = jSONObject2.optString(str15);
                                        String optString7 = jSONObject2.optString(str12);
                                        JSONObject jSONObject4 = optJSONObject2;
                                        ArrayList arrayList5 = arrayList3;
                                        String str19 = optString4;
                                        String str20 = str14;
                                        int i8 = optInt;
                                        int i9 = i;
                                        JSONArray jSONArray3 = jSONArray;
                                        String str21 = optString3;
                                        String str22 = optString2;
                                        campaignUnit2 = campaignUnit4;
                                        String str23 = str12;
                                        String str24 = str15;
                                        try {
                                            CampaignEx parseCampaign = CampaignEx.parseCampaign(optJSONObject3, str19, optString5, optString6, false, campaignUnit2, str, optString7);
                                            if (parseCampaign != null) {
                                                parseCampaign.setNetAddress(str21);
                                                parseCampaign.setKeyIaUrl(campaignUnit2.getIa_url());
                                                parseCampaign.setKeyIaOri(campaignUnit2.getIa_ori());
                                                parseCampaign.setKeyIaRst(campaignUnit2.getIa_rst());
                                                parseCampaign.setKeyIaIcon(campaignUnit2.getIa_icon());
                                                parseCampaign.setAdType(jSONObject2.optInt(str9));
                                                parseCampaign.setIa_ext1(jSONObject2.optString(CampaignEx.KEY_IA_EXT1));
                                                parseCampaign.setIa_ext2(jSONObject2.optString(CampaignEx.KEY_IA_EXT2));
                                                parseCampaign.setAc_s(jSONObject2.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                                parseCampaign.setVcn(campaignUnit2.getVcn());
                                                parseCampaign.setTokenRule(campaignUnit2.getTokenRule());
                                                parseCampaign.setEncryptPrice(campaignUnit2.getEncryptPrice());
                                                int i10 = i9;
                                                parseCampaign.setMof_tplid(i10);
                                                str6 = str22;
                                                parseCampaign.setMof_template_url(str6);
                                                i3 = i8;
                                                parseCampaign.setNscpt(i3);
                                                parseCampaign.setPv_urls(arrayList);
                                                str7 = str4;
                                                parseCampaign.setReq_ext_data(str7);
                                                arrayList4.add(parseCampaign);
                                                i9 = i10;
                                                campaignUnit = campaignUnit2;
                                                str5 = str20;
                                            } else {
                                                str7 = str4;
                                                campaignUnit = campaignUnit2;
                                                i3 = i8;
                                                str5 = str20;
                                                str6 = str22;
                                                try {
                                                    campaignUnit.setMsg(str5);
                                                } catch (Exception unused) {
                                                }
                                            }
                                            i7++;
                                            str4 = str7;
                                            optInt = i3;
                                            optString2 = str6;
                                            str14 = str5;
                                            arrayList3 = arrayList5;
                                            optJSONObject2 = jSONObject4;
                                            i = i9;
                                            optString3 = str21;
                                            str15 = str24;
                                            jSONArray = jSONArray3;
                                            str12 = str23;
                                            campaignUnit4 = campaignUnit;
                                        } catch (Exception unused2) {
                                            campaignUnit = campaignUnit2;
                                        }
                                    }
                                    CampaignUnit campaignUnit5 = campaignUnit4;
                                    String str25 = str12;
                                    String str26 = str15;
                                    String str27 = str14;
                                    int i11 = optInt;
                                    Frame frame = new Frame();
                                    String str28 = str9;
                                    frame.setParentSessionId(jSONObject2.optString(str10));
                                    String str29 = str10;
                                    String str30 = str18;
                                    frame.setSessionId(jSONObject2.optString(str30));
                                    frame.setCampaigns(arrayList4);
                                    String str31 = str16;
                                    frame.setTemplate(optJSONObject2.optInt(str31));
                                    ArrayList arrayList6 = arrayList3;
                                    arrayList6.add(frame);
                                    str16 = str31;
                                    arrayList3 = arrayList6;
                                    str4 = str4;
                                    optString2 = optString2;
                                    str10 = str29;
                                    str8 = str17;
                                    i = i;
                                    optString3 = optString3;
                                    i5 = i6 + 1;
                                    optInt = i11;
                                    str14 = str27;
                                    str11 = str30;
                                    str15 = str26;
                                    str9 = str28;
                                    str12 = str25;
                                    campaignUnit4 = campaignUnit5;
                                    optJSONArray3 = jSONArray2;
                                }
                                campaignUnit = campaignUnit4;
                                campaignUnit.setListFrames(arrayList3);
                                return campaignUnit;
                            }
                        } catch (Exception unused3) {
                            campaignUnit = campaignUnit4;
                        }
                    }
                    String str32 = optString3;
                    String str33 = optString2;
                    int i12 = i;
                    String str34 = str4;
                    campaignUnit = campaignUnit4;
                    String str35 = str12;
                    String str36 = str15;
                    String str37 = str14;
                    int i13 = optInt;
                    if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                        ArrayList arrayList7 = new ArrayList();
                        int i14 = 0;
                        while (i14 < optJSONArray2.length()) {
                            JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i14);
                            String optString8 = jSONObject2.optString(str13);
                            String optString9 = jSONObject2.optString(JSON_KEY_HTML_URL);
                            String optString10 = jSONObject2.optString(str36);
                            String str38 = str37;
                            String str39 = str35;
                            campaignUnit2 = campaignUnit;
                            JSONObject jSONObject5 = optJSONObject4;
                            int i15 = i13;
                            JSONArray jSONArray4 = optJSONArray2;
                            String str40 = str33;
                            String str41 = str36;
                            String str42 = str13;
                            str35 = str39;
                            int i16 = i12;
                            String str43 = str38;
                            CampaignEx parseCampaign2 = CampaignEx.parseCampaign(jSONObject5, optString8, optString9, optString10, false, campaignUnit2, str, jSONObject2.optString(str39));
                            if (parseCampaign2 != null) {
                                parseCampaign2.setNetAddress(str32);
                                parseCampaign2.setMof_tplid(i16);
                                parseCampaign2.setMof_template_url(str40);
                                i2 = i15;
                                parseCampaign2.setNscpt(i2);
                                parseCampaign2.setPv_urls(arrayList);
                                parseCampaign2.setReq_ext_data(str34);
                                parseCampaign2.setVcn(campaignUnit2.getVcn());
                                parseCampaign2.setTokenRule(campaignUnit2.getTokenRule());
                                parseCampaign2.setEncryptPrice(campaignUnit2.getEncryptPrice());
                                parseCampaign2.setAc_s(jSONObject2.optInt(CampaignEx.KEY_ACTIVITY_CHECK_SWITCH, 1));
                                arrayList7.add(parseCampaign2);
                                campaignUnit = campaignUnit2;
                            } else {
                                campaignUnit = campaignUnit2;
                                i2 = i15;
                                campaignUnit.setMsg(str43);
                            }
                            i14++;
                            str33 = str40;
                            i12 = i16;
                            str37 = str43;
                            i13 = i2;
                            optJSONArray2 = jSONArray4;
                            str36 = str41;
                            str13 = str42;
                        }
                        campaignUnit.setAds(arrayList7);
                    }
                } catch (Exception unused4) {
                    campaignUnit = campaignUnit3;
                }
                return campaignUnit;
            } catch (Exception unused5) {
            }
        }
        return null;
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject, String str) {
        return parseCampaignUnit(jSONObject, str);
    }
}
