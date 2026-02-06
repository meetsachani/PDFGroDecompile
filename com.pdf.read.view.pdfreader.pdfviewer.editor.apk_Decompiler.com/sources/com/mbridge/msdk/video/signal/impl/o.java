package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.videocommon.setting.b;
import com.mbridge.msdk.videocommon.setting.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class o extends p {
    private Activity a;

    /* renamed from: b  reason: collision with root package name */
    private MBridgeContainerView f6236b;

    public o(Activity activity, MBridgeContainerView mBridgeContainerView) {
        this.a = activity;
        this.f6236b = mBridgeContainerView;
    }

    public void a(String str) {
        super.a(str);
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                if (str.equals(d9.h.C)) {
                    this.a.setRequestedOrientation(0);
                } else if (str.equals(d9.h.D)) {
                    this.a.setRequestedOrientation(1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String b() {
        if (this.f6236b == null) {
            super.b();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f6236b.getCampaign());
                String unitID = this.f6236b.getUnitID();
                c b2 = b(unitID);
                JSONObject jSONObject = new JSONObject();
                if (b2 != null) {
                    jSONObject = b2.H();
                }
                o0.a("JSRewardVideoV1", "getEndScreenInfo success campaign = " + this.f6236b.getCampaign());
                return a(arrayList, unitID, "MAL_16.9.81,3.0.1", jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.b();
    }

    public void handlerPlayableException(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.handlerPlayableException(str);
        try {
            if (this.a != null && !TextUtils.isEmpty(str) && (mBridgeContainerView = this.f6236b) != null) {
                mBridgeContainerView.handlerPlayableException(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void notifyCloseBtn(int i) {
        super.notifyCloseBtn(i);
        MBridgeContainerView mBridgeContainerView = this.f6236b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.notifyCloseBtn(i);
        }
    }

    public void toggleCloseBtn(int i) {
        super.toggleCloseBtn(i);
        MBridgeContainerView mBridgeContainerView = this.f6236b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.toggleCloseBtn(i);
        }
    }

    public void triggerCloseBtn(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.triggerCloseBtn(str);
        try {
            if (this.a != null && !TextUtils.isEmpty(str) && str.equals("click") && (mBridgeContainerView = this.f6236b) != null) {
                mBridgeContainerView.triggerCloseBtn(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private String a(List<CampaignEx> list, String str, String str2, JSONObject jSONObject) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("campaignList", parseCamplistToJson);
                    a(jSONObject2);
                    jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject2.put("sdk_info", str2);
                    jSONObject2.put("unitSetting", jSONObject);
                    if (h.b() != null) {
                        String e = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b());
                        if (!TextUtils.isEmpty(e)) {
                            JSONObject jSONObject3 = new JSONObject(e);
                            a(jSONObject3, str);
                            String c = h.b().c(str);
                            if (!TextUtils.isEmpty(c)) {
                                jSONObject3.put("ivreward", new JSONObject(c));
                            }
                            jSONObject2.put("appSetting", jSONObject3);
                        }
                    }
                    return jSONObject2.toString();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    private c b(String str) {
        if (b.b() == null) {
            return null;
        }
        return b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), str);
    }

    private void a(JSONObject jSONObject, String str) {
        try {
            Context d = com.mbridge.msdk.foundation.controller.c.m().d();
            String obj = w0.a(d, "MBridge_ConfirmTitle" + str, "").toString();
            String obj2 = w0.a(d, "MBridge_ConfirmContent" + str, "").toString();
            String obj3 = w0.a(d, "MBridge_CancelText" + str, "").toString();
            String obj4 = w0.a(d, "MBridge_ConfirmText" + str, "").toString();
            if (!TextUtils.isEmpty(obj)) {
                jSONObject.put("confirm_title", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                jSONObject.put("confirm_description", obj2);
            }
            if (!TextUtils.isEmpty(obj3)) {
                jSONObject.put("confirm_t", obj3);
            }
            if (!TextUtils.isEmpty(obj4)) {
                jSONObject.put("confirm_c_play", obj4);
            }
            if (!TextUtils.isEmpty(obj4)) {
                jSONObject.put("confirm_c_rv", obj4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
