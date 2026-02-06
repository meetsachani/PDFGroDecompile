package com.bytedance.sdk.openadsdk.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class Is {
    public static boolean Is(PAGLoadListener pAGLoadListener) {
        if (VH.Is()) {
            return false;
        }
        if (pAGLoadListener == null) {
            return true;
        }
        pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your AM");
        return true;
    }

    public static void Is(final Da da, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        AnonymousClass1 r0 = new Runnable() {
            public void run() {
                if (!Bm.eV()) {
                    PAGLoadListener pAGLoadListener = pAGLoadListener;
                    if (pAGLoadListener != null) {
                        pAGLoadListener.onError(10000, "Please exec TTAdSdk.init before load ad");
                    }
                } else if (com.bytedance.sdk.openadsdk.core.VH.vDE().eAq()) {
                    PAGLoadListener pAGLoadListener2 = pAGLoadListener;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10004, com.bytedance.sdk.openadsdk.core.Da.Is(10004));
                    }
                } else {
                    Eq.Is((EM) new EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            com.bytedance.sdk.openadsdk.uQ.vDE.Is cWbN6pumKk = C3038OoooO.cWbN6pumKk(C7804OooO0Oo.LOAD_AD);
                            cWbN6pumKk.Eq(adSlot.getCodeId());
                            cWbN6pumKk.EM(sp.Eq(adSlot.getDurationSlotType()));
                            cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                            cWbN6pumKk.bTR(sp.Is(adSlot).toString());
                            return cWbN6pumKk;
                        }
                    });
                    jT.EM(da);
                }
            }
        };
        if (Bm.eV()) {
            r0.run();
        } else {
            Bm.vDE().post(r0);
        }
    }

    public static void Is(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> extraInfo;
        if (Bm.eV() && pAGRequest != null && builder != null && (extraInfo = pAGRequest.getExtraInfo()) != null) {
            if (extraInfo.containsKey("ad_id") && extraInfo.get("ad_id") != null) {
                builder.setAdId(extraInfo.get("ad_id").toString());
            }
            if (extraInfo.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID) != null) {
                builder.setCreativeId(extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID).toString());
            }
            if (extraInfo.containsKey("ext") && extraInfo.get("ext") != null) {
                builder.setExt(extraInfo.get("ext").toString());
            }
            if (extraInfo.containsKey("media_extra") && extraInfo.get("media_extra") != null) {
                builder.setMediaExtra(extraInfo.get("media_extra").toString());
            }
        }
    }

    public static boolean Is(String str, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty(str) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, PAGErrorCode.PAGAdErrorCodeSlotIdNULLMsg);
            return true;
        } else if (pAGRequest != null || pAGLoadListener == null) {
            return false;
        } else {
            pAGLoadListener.onError(2, PAGErrorCode.PAGAdErrorCodeRequestNULLMsg);
            return true;
        }
    }
}
