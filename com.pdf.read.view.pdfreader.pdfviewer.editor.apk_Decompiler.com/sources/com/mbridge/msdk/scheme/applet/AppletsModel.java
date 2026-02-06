package com.mbridge.msdk.scheme.applet;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.b;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.exception.a;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.scheme.report.AppletsReport;
import com.mbridge.msdk.scheme.request.AppletSchemeRequest;
import com.mbridge.msdk.scheme.response.AppletSchemeResponse;
import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class AppletsModel implements Serializable {
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_0 = "0";
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_1 = "1";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_EVENT_CALLBACK = "event_callback";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_INSTALL_CALLBACK = "install_callback";
    public static final int REQUEST_TYPE_CLICK = 1;
    public static final int REQUEST_TYPE_SHOW = 0;
    private static String TAG = "AppletsModel";
    private static final String URL_ENCODE_UTF_8 = "UTF-8";
    private static final String WX_MINIPROGRAM = "wx_miniprogram";
    private static final int WX_SCHEME_REQUEST_ERROR_CODE_44993 = 44993;
    private volatile IAppletSchemeCallBack appletSchemeCallBack;
    private final CampaignEx campaignEx;
    private String deepLink = "";
    private volatile boolean isRequestSuccess = false;
    private boolean isRequestTimesMaxPerDay = false;
    private volatile boolean isRequesting = false;
    private boolean isSupportWxScheme = false;
    private boolean isUserClick = false;
    private int lastRequestType = -1;
    private Map<String, String> params;
    private String reBuildClickUrl;
    private final String requestId;
    private final String unitID;

    public static final class DefaultAppletSchemeResponse extends AppletSchemeResponse {
        private AppletsModel appletsModel;

        public DefaultAppletSchemeResponse(AppletsModel appletsModel2) {
            this.appletsModel = appletsModel2;
        }

        public void onError(a aVar) {
            super.onError(aVar);
            AppletsModel appletsModel2 = this.appletsModel;
            if (appletsModel2 != null) {
                appletsModel2.changeRequestingState(false);
                this.appletsModel.handlerSchemeRequestNetworkError(aVar);
            }
        }

        public void onSuccess(e<JSONObject> eVar) {
            super.onSuccess(eVar);
            AppletsModel appletsModel2 = this.appletsModel;
            if (appletsModel2 != null) {
                appletsModel2.changeRequestingState(false);
                if (eVar == null || eVar.c == null) {
                    this.appletsModel.handlerRequestNetworkError();
                    return;
                }
                try {
                    this.appletsModel.handlerSchemeRequestResult(eVar);
                } catch (SchemeRequestException e) {
                    this.appletsModel.handlerSchemeRequestFailed(-2, e.getMessage());
                }
            }
        }
    }

    public static final class SchemeRequestException extends Exception {
        public SchemeRequestException(String str) {
            super(str);
        }
    }

    public AppletsModel(CampaignEx campaignEx2, String str, String str2) {
        this.campaignEx = campaignEx2;
        this.unitID = str;
        this.requestId = str2;
    }

    /* access modifiers changed from: private */
    public void changeRequestingState(boolean z) {
        this.isRequesting = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0127, code lost:
        if (r0 != null) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0129, code lost:
        r0 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x012b, code lost:
        r9 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0139, code lost:
        r8.put(r9, r0);
        r11 = r17;
        r8.put(r11, "0");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0145, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG == false) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0147, code lost:
        com.mbridge.msdk.foundation.tools.o0.a(TAG, "query: " + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01a1, code lost:
        r1 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        r1.reBuildClickUrl = reCreateClickUrl(com.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_APP + com.ironsource.d9.i.f4696b + r1 + com.ironsource.d9.i.c + "path" + com.ironsource.d9.i.f4696b + r2 + com.ironsource.d9.i.c + r9 + com.ironsource.d9.i.f4696b + r0 + com.ironsource.d9.i.c + com.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_CLICKID + com.ironsource.d9.i.f4696b + r3 + com.ironsource.d9.i.c + r11 + com.ironsource.d9.i.f4696b + "1");
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x010e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.lang.String> getAppletsParamsAndBuildRequest(com.mbridge.msdk.foundation.entity.CampaignEx r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r2 = "is_redirect"
            java.lang.String r3 = "query"
            java.lang.String r4 = "clickid"
            java.lang.String r5 = "path"
            java.lang.String r6 = "app"
            java.lang.String r7 = "create wechat app request param failed "
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r20 != 0) goto L_0x0016
            return r8
        L_0x0016:
            java.lang.String r0 = r20.getClickURL()     // Catch:{ Exception -> 0x01aa }
            android.net.Uri r9 = android.net.Uri.parse(r0)     // Catch:{ Exception -> 0x01aa }
            if (r9 == 0) goto L_0x01ac
            java.util.Set r0 = r9.getQueryParameterNames()     // Catch:{ Exception -> 0x01aa }
            if (r0 != 0) goto L_0x0028
            goto L_0x01ac
        L_0x0028:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01aa }
            r10.<init>()     // Catch:{ Exception -> 0x01aa }
            java.util.Set r0 = r9.getQueryParameterNames()     // Catch:{ Exception -> 0x01aa }
            java.util.Iterator r11 = r0.iterator()     // Catch:{ Exception -> 0x01aa }
            r0 = 0
            r12 = r0
        L_0x0037:
            boolean r0 = r11.hasNext()     // Catch:{ Exception -> 0x01aa }
            java.lang.String r13 = "UTF-8"
            java.lang.String r14 = "&"
            java.lang.String r15 = "="
            java.lang.String r16 = ""
            if (r0 == 0) goto L_0x00cd
            java.lang.Object r0 = r11.next()     // Catch:{ Exception -> 0x0078 }
            r20 = r11
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x0078 }
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x0078 }
            if (r0 != 0) goto L_0x005c
            java.lang.String r0 = "wx_miniprogram"
            boolean r0 = android.text.TextUtils.equals(r11, r0)     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x0061
        L_0x005c:
            r17 = r2
            r18 = r3
            goto L_0x00c3
        L_0x0061:
            java.lang.String r16 = r9.getQueryParameter(r11)     // Catch:{ Exception -> 0x0065 }
        L_0x0065:
            r1 = r16
            java.lang.String r0 = "event_callback"
            boolean r0 = android.text.TextUtils.equals(r11, r0)     // Catch:{ Exception -> 0x0078 }
            if (r0 != 0) goto L_0x007d
            java.lang.String r0 = "install_callback"
            boolean r0 = android.text.TextUtils.equals(r11, r0)     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x0081
            goto L_0x007d
        L_0x0078:
            r0 = move-exception
            r1 = r19
            goto L_0x01ad
        L_0x007d:
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r13)     // Catch:{ Exception -> 0x0086 }
        L_0x0081:
            r17 = r2
            r18 = r3
            goto L_0x00ab
        L_0x0086:
            r0 = move-exception
            r13 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x0081
            java.lang.String r0 = TAG     // Catch:{ Exception -> 0x0078 }
            r17 = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0078 }
            r2.<init>()     // Catch:{ Exception -> 0x0078 }
            r18 = r3
            java.lang.String r3 = "encode url for "
            r2.append(r3)     // Catch:{ Exception -> 0x0078 }
            r2.append(r1)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r3 = " failed"
            r2.append(r3)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r2, r13)     // Catch:{ Exception -> 0x0078 }
        L_0x00ab:
            r10.append(r11)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            r10.append(r1)     // Catch:{ Exception -> 0x0078 }
            java.util.Set r0 = r9.getQueryParameterNames()     // Catch:{ Exception -> 0x0078 }
            int r0 = r0.size()     // Catch:{ Exception -> 0x0078 }
            if (r12 >= r0) goto L_0x00c1
            r10.append(r14)     // Catch:{ Exception -> 0x0078 }
        L_0x00c1:
            int r12 = r12 + 1
        L_0x00c3:
            r1 = r19
            r11 = r20
            r2 = r17
            r3 = r18
            goto L_0x0037
        L_0x00cd:
            r17 = r2
            r18 = r3
            java.lang.String r0 = r9.getQueryParameter(r6)     // Catch:{ Exception -> 0x00dc }
            if (r0 != 0) goto L_0x00da
        L_0x00d7:
            r1 = r16
            goto L_0x00e8
        L_0x00da:
            r1 = r0
            goto L_0x00e8
        L_0x00dc:
            r0 = move-exception
            r1 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x00d7
            java.lang.String r0 = TAG     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r7, r1)     // Catch:{ Exception -> 0x0078 }
            goto L_0x00d7
        L_0x00e8:
            r8.put(r6, r1)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r0 = r9.getQueryParameter(r5)     // Catch:{ Exception -> 0x00f6 }
            if (r0 != 0) goto L_0x00f4
        L_0x00f1:
            r2 = r16
            goto L_0x0102
        L_0x00f4:
            r2 = r0
            goto L_0x0102
        L_0x00f6:
            r0 = move-exception
            r2 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x00f1
            java.lang.String r0 = TAG     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r7, r2)     // Catch:{ Exception -> 0x0078 }
            goto L_0x00f1
        L_0x0102:
            r8.put(r5, r2)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r0 = r9.getQueryParameter(r4)     // Catch:{ Exception -> 0x0110 }
            if (r0 != 0) goto L_0x010e
        L_0x010b:
            r3 = r16
            goto L_0x011c
        L_0x010e:
            r3 = r0
            goto L_0x011c
        L_0x0110:
            r0 = move-exception
            r3 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r0 == 0) goto L_0x010b
            java.lang.String r0 = TAG     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r7, r3)     // Catch:{ Exception -> 0x0078 }
            goto L_0x010b
        L_0x011c:
            r8.put(r4, r3)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r0 = r10.toString()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            java.lang.String r0 = java.net.URLEncoder.encode(r0, r13)     // Catch:{ UnsupportedEncodingException -> 0x012e }
            if (r0 != 0) goto L_0x012b
        L_0x0129:
            r0 = r16
        L_0x012b:
            r9 = r18
            goto L_0x0139
        L_0x012e:
            r0 = move-exception
            boolean r9 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r9 == 0) goto L_0x0129
            java.lang.String r9 = TAG     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.b(r9, r7, r0)     // Catch:{ Exception -> 0x0078 }
            goto L_0x0129
        L_0x0139:
            r8.put(r9, r0)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r10 = "0"
            r11 = r17
            r8.put(r11, r10)     // Catch:{ Exception -> 0x0078 }
            boolean r10 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0078 }
            if (r10 == 0) goto L_0x015d
            java.lang.String r10 = TAG     // Catch:{ Exception -> 0x0078 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0078 }
            r12.<init>()     // Catch:{ Exception -> 0x0078 }
            java.lang.String r13 = "query: "
            r12.append(r13)     // Catch:{ Exception -> 0x0078 }
            r12.append(r0)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x0078 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r10, (java.lang.String) r12)     // Catch:{ Exception -> 0x0078 }
        L_0x015d:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0078 }
            r10.<init>()     // Catch:{ Exception -> 0x0078 }
            r10.append(r6)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            r10.append(r1)     // Catch:{ Exception -> 0x0078 }
            r10.append(r14)     // Catch:{ Exception -> 0x0078 }
            r10.append(r5)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            r10.append(r2)     // Catch:{ Exception -> 0x0078 }
            r10.append(r14)     // Catch:{ Exception -> 0x0078 }
            r10.append(r9)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            r10.append(r0)     // Catch:{ Exception -> 0x0078 }
            r10.append(r14)     // Catch:{ Exception -> 0x0078 }
            r10.append(r4)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            r10.append(r3)     // Catch:{ Exception -> 0x0078 }
            r10.append(r14)     // Catch:{ Exception -> 0x0078 }
            r10.append(r11)     // Catch:{ Exception -> 0x0078 }
            r10.append(r15)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r0 = "1"
            r10.append(r0)     // Catch:{ Exception -> 0x0078 }
            java.lang.String r0 = r10.toString()     // Catch:{ Exception -> 0x0078 }
            r1 = r19
            java.lang.String r0 = r1.reCreateClickUrl(r0)     // Catch:{ Exception -> 0x01aa }
            r1.reBuildClickUrl = r0     // Catch:{ Exception -> 0x01aa }
            goto L_0x01b6
        L_0x01aa:
            r0 = move-exception
            goto L_0x01ad
        L_0x01ac:
            return r8
        L_0x01ad:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r2 == 0) goto L_0x01b6
            java.lang.String r2 = TAG
            com.mbridge.msdk.foundation.tools.o0.b(r2, r7, r0)
        L_0x01b6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.scheme.applet.AppletsModel.getAppletsParamsAndBuildRequest(com.mbridge.msdk.foundation.entity.CampaignEx):java.util.Map");
    }

    /* access modifiers changed from: private */
    public void handlerRequestNetworkError() {
        if (this.appletSchemeCallBack != null) {
            if (MBridgeConstans.DEBUG) {
                o0.a(TAG, "handlerRequestNetworkError response or result is null");
            }
            try {
                this.appletSchemeCallBack.onNetworkError(1, "response or result is null", this.reBuildClickUrl);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, "handler request network error exception ", e);
                }
            }
            AppletsReport.reportAppletsLoadState(c.m().d(), "response or result is null", this.unitID, this.requestId);
        }
    }

    /* access modifiers changed from: private */
    public void handlerSchemeRequestFailed(int i, String str) {
        if (this.appletSchemeCallBack != null) {
            if (MBridgeConstans.DEBUG) {
                String str2 = TAG;
                String valueOf = String.valueOf(i);
                o0.a(str2, "handlerSchemeRequestFailed network error by code " + valueOf + " and " + str);
            }
            try {
                this.appletSchemeCallBack.onAppletSchemeRequestFailed(i, str, this.reBuildClickUrl);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, "handler wx scheme failed exception  ", e);
                }
            }
            AppletsReport.reportAppletsLoadState(c.m().d(), OooOOO0.OooO0O0("network error by code ", String.valueOf(i), " and ", str), this.unitID, this.requestId);
        }
    }

    /* access modifiers changed from: private */
    public void handlerSchemeRequestNetworkError(a aVar) {
        String str;
        int i;
        if (this.appletSchemeCallBack != null) {
            if (aVar != null) {
                i = aVar.a;
                str = aVar.getMessage();
                if (i == 10) {
                    str = "request timeout";
                }
            } else {
                i = -1;
                str = "unKnown";
            }
            if (MBridgeConstans.DEBUG) {
                String str2 = TAG;
                String valueOf = String.valueOf(i);
                o0.a(str2, "handlerSchemeRequestNetworkError network error by code " + valueOf + " and " + str);
            }
            try {
                IAppletSchemeCallBack iAppletSchemeCallBack = this.appletSchemeCallBack;
                iAppletSchemeCallBack.onNetworkError(i, "network error: " + str, this.reBuildClickUrl);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, "handler wx scheme network error exception ", e);
                }
            }
            AppletsReport.reportAppletsLoadState(c.m().d(), OooOOO0.OooO0O0("network error by code ", String.valueOf(i), " and ", str), this.unitID, this.requestId);
        }
    }

    /* access modifiers changed from: private */
    public void handlerSchemeRequestResult(e<JSONObject> eVar) throws SchemeRequestException {
        JSONObject jSONObject = (JSONObject) eVar.c;
        if (MBridgeConstans.DEBUG) {
            o0.a("AppletsModel", "result: " + jSONObject.toString());
        }
        if (jSONObject.has("wx_scheme")) {
            String optString = jSONObject.optString("wx_scheme", "");
            if (!TextUtils.isEmpty(optString)) {
                this.isRequestSuccess = true;
                handlerSchemeRequestSuccess(optString);
                return;
            }
            throw new SchemeRequestException("wx_scheme value is null");
        }
        int optInt = jSONObject.optInt("error_code", -1);
        String optString2 = jSONObject.optString("error_msg", "");
        if (optInt == WX_SCHEME_REQUEST_ERROR_CODE_44993) {
            this.isRequestTimesMaxPerDay = true;
        }
        handlerSchemeRequestFailed(optInt, optString2);
    }

    private void handlerSchemeRequestStart() {
        if (this.appletSchemeCallBack != null) {
            try {
                this.appletSchemeCallBack.onAppletSchemeRequestStart();
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, "handler wx scheme start exception ", e);
                }
            }
            AppletsReport.reportAppletsLoadState(c.m().d(), "start load wx scheme", this.unitID, this.requestId);
        }
    }

    private void handlerSchemeRequestSuccess(String str) {
        if (this.appletSchemeCallBack != null) {
            if (MBridgeConstans.DEBUG) {
                C5436HISPj7KHQ7.OooO("handlerSchemeRequestSuccess: ", str, TAG);
            }
            try {
                this.deepLink = str;
                this.appletSchemeCallBack.onAppletSchemeRequestSuccess(str);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, "handler wx scheme success exception ", e);
                }
            }
            AppletsReport.reportAppletsLoadState(c.m().d(), "request wx scheme success", this.unitID, this.requestId);
        }
    }

    private boolean isCanRequestByClickUrl(String str) {
        try {
            CampaignEx campaignEx2 = this.campaignEx;
            if (campaignEx2 == null) {
                return false;
            }
            String clickURL = campaignEx2.getClickURL();
            if (TextUtils.isEmpty(clickURL)) {
                return false;
            }
            return TextUtils.equals(z0.a(clickURL, "wx_miniprogram"), str);
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            o0.b(TAG, "query wx_miniprogram from click url exception ", e);
            return false;
        }
    }

    private boolean isCanRequestByLinkType() {
        CampaignEx campaignEx2 = this.campaignEx;
        if (campaignEx2 == null) {
            return false;
        }
        int linkType = campaignEx2.getLinkType();
        return linkType == 8 || linkType == 9;
    }

    private boolean isCanRequestByTemplateUrl(String str) {
        CampaignEx.c rewardTemplateMode;
        try {
            CampaignEx campaignEx2 = this.campaignEx;
            if (campaignEx2 == null || (rewardTemplateMode = campaignEx2.getRewardTemplateMode()) == null) {
                return false;
            }
            if (TextUtils.isEmpty(rewardTemplateMode.e())) {
                return false;
            }
            return TextUtils.equals(z0.a(rewardTemplateMode.e(), MBridgeConstans.DYNAMIC_VIEW_REQ_WX_URL), str);
        } catch (Exception e) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            o0.b(TAG, "query reqwxurl from template url exception ", e);
            return false;
        }
    }

    private String reCreateClickUrl(String str) {
        return C0810OooO0o.OooOO0O(new StringBuilder(), d.h().f5585b, "?", str);
    }

    public boolean can(int i) {
        if (isRequesting() || !canRequestWxScheme(i)) {
            return false;
        }
        if (this.lastRequestType == -1) {
            return true;
        }
        if (isRequestSuccess()) {
            return false;
        }
        int i2 = this.lastRequestType;
        return (i2 == 0 && i == 1) || (i2 == 1 && i == 1 && this.isUserClick);
    }

    public boolean canRequestWxScheme(int i) {
        if (!isSupportWxScheme()) {
            return false;
        }
        return i != 0 ? i == 1 : isCanRequestByTemplateUrl("2");
    }

    public void clearRequestState() {
        this.isRequestSuccess = false;
        this.isRequesting = false;
        this.appletSchemeCallBack = null;
    }

    public String getDeepLink() {
        return this.deepLink;
    }

    public String getReBuildClickUrl() {
        return this.reBuildClickUrl;
    }

    public boolean isRequestSuccess() {
        return this.isRequestSuccess;
    }

    public boolean isRequestTimesMaxPerDay() {
        return this.isRequestTimesMaxPerDay;
    }

    public boolean isRequesting() {
        return this.isRequesting;
    }

    public boolean isSupportWxScheme() {
        if (!this.isSupportWxScheme) {
            this.isSupportWxScheme = isCanRequestByClickUrl("1") && isCanRequestByLinkType();
        }
        return this.isSupportWxScheme;
    }

    public void requestWxAppletsScheme(int i, IAppletSchemeCallBack iAppletSchemeCallBack) {
        if (this.campaignEx != null && !TextUtils.isEmpty(this.unitID)) {
            if (MBridgeConstans.DEBUG) {
                o0.b(TAG, "start request wx scheme");
            }
            this.isRequesting = true;
            if (iAppletSchemeCallBack != null) {
                this.appletSchemeCallBack = iAppletSchemeCallBack;
            }
            handlerSchemeRequestStart();
            AppletSchemeRequest appletSchemeRequest = new AppletSchemeRequest(c.m().d());
            if (this.params == null) {
                this.params = getAppletsParamsAndBuildRequest(this.campaignEx);
            }
            if (this.params != null) {
                if (isRequestTimesMaxPerDay()) {
                    handlerSchemeRequestFailed(WX_SCHEME_REQUEST_ERROR_CODE_44993, "get wxscheme failed : request times is max");
                    return;
                }
                this.lastRequestType = i;
                appletSchemeRequest.get(1, d.h().f5585b, this.params, (b) new DefaultAppletSchemeResponse(this), "applets_model", (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            }
        }
    }

    public void setAppletSchemeCallBack(IAppletSchemeCallBack iAppletSchemeCallBack) {
        this.appletSchemeCallBack = iAppletSchemeCallBack;
    }

    public void setRequestingFinish() {
        this.isRequesting = false;
    }

    public void setUserClick(boolean z) {
        this.isUserClick = z;
    }
}
