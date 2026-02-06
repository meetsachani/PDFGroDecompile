package com.mbridge.msdk.out;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.util.b;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import org.json.JSONObject;

public class MBBidRewardVideoHandler implements BaseExtraInterfaceForHandler {
    private static final String TAG = "MBBidRewardVideoHandler";
    private String cancelText;
    private String confirmContent;
    private String confirmText;
    private String confirmTitle;
    private a controller;
    private boolean isConfigAlertDialogTextController = false;
    private boolean isRewardPlusOpen = false;
    private boolean isSetListenerController = false;
    private int isSilent = 2;
    private g listener = null;
    private String placementId;
    private String unitId;

    public MBBidRewardVideoHandler(Context context, String str, String str2) {
        if (c.m().d() == null && context != null) {
            c.m().b(context);
        }
        if (context instanceof Activity) {
            c.m().a(context);
        }
        initData(str, str2);
    }

    private void checkAndCreateController() {
        if (this.controller == null) {
            initMBBidRewardVideoHandler(this.placementId, this.unitId);
        }
        configController();
    }

    private void configController() {
        if (this.controller != null) {
            if (this.isSetListenerController) {
                if (b.a()) {
                    this.controller.a((InterVideoOutListener) new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener, this.unitId, true));
                } else {
                    this.controller.a((InterVideoOutListener) new com.mbridge.msdk.video.bt.module.orglistener.a(this.listener));
                }
                this.isSetListenerController = false;
            }
            this.controller.f(this.isRewardPlusOpen);
            if (this.isConfigAlertDialogTextController) {
                this.controller.a(this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
                this.isConfigAlertDialogTextController = false;
            }
        }
    }

    private void initData(String str, String str2) {
        String e = t0.e(str2);
        if (!TextUtils.isEmpty(e)) {
            t0.b(str2, e);
        }
        this.placementId = str;
        this.unitId = str2;
        checkAndCreateController();
    }

    private void initMBBidRewardVideoHandler(String str, String str2) {
        try {
            if (this.controller == null) {
                a aVar = new a();
                this.controller = aVar;
                aVar.d(false);
                this.controller.e(true);
                this.controller.c(str, str2);
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage(), th);
        }
    }

    public void clearVideoCache() {
        try {
            a aVar = this.controller;
            if (aVar != null) {
                aVar.e();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.controller;
        return aVar != null ? aVar.j() : "";
    }

    public String getRequestId() {
        a aVar = this.controller;
        return aVar != null ? aVar.m() : "";
    }

    public boolean isBidReady() {
        checkAndCreateController();
        a aVar = this.controller;
        if (aVar != null) {
            return aVar.c(true);
        }
        return false;
    }

    public void loadFromBid(String str) {
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.a(true, str, d.b().a(1, 94, this.unitId, true, 2));
        }
    }

    public void playVideoMute(int i) {
        this.isSilent = i;
        a aVar = this.controller;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.confirmTitle = str;
        this.confirmContent = str2;
        this.confirmText = str3;
        this.cancelText = str4;
        this.isConfigAlertDialogTextController = true;
        MBridgeGlobalCommon.setAlertDialogText(this.unitId, str, str2, str3, str4);
    }

    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.unitId, jSONObject);
    }

    public void setRewardPlus(boolean z) {
        this.isRewardPlusOpen = z;
        a aVar = this.controller;
        if (aVar != null) {
            aVar.f(z);
        }
    }

    public void setRewardVideoListener(g gVar) {
        this.listener = gVar;
        this.isSetListenerController = true;
        a aVar = this.controller;
        if (aVar != null && !aVar.u()) {
            if (b.a()) {
                this.controller.a((InterVideoOutListener) new com.mbridge.msdk.video.bt.module.orglistener.a(gVar, this.unitId, true));
            } else {
                this.controller.a((InterVideoOutListener) new com.mbridge.msdk.video.bt.module.orglistener.a(gVar));
            }
            this.isSetListenerController = false;
        }
    }

    public void showFromBid() {
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.a((String) null, (String) null, (String) null, d.b().a(1, 94, this.unitId, false, -1));
        }
    }

    public void showFromBid(String str) {
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.a((String) null, str, (String) null, d.b().a(1, 94, this.unitId, false, -1));
        }
    }

    public void showFromBid(String str, String str2) {
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.a((String) null, str, str2, d.b().a(1, 94, this.unitId, false, -1));
        }
    }

    public MBBidRewardVideoHandler(String str, String str2) {
        initData(str, str2);
    }
}
