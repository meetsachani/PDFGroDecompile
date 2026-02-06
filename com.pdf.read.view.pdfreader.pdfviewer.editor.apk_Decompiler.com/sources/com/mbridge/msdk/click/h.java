package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

public class h extends AppletSchemeCallBack {
    private final NativeListener.NativeTrackingListener a;

    /* renamed from: b  reason: collision with root package name */
    private final CampaignEx f5439b;
    private final AppletsModel c;
    private final a d;

    public h(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        this.a = nativeTrackingListener;
        this.f5439b = campaignEx;
        this.c = appletsModel;
        this.d = aVar;
    }

    public void onRequestFailed(int i, String str, String str2) {
        CampaignEx campaignEx = this.f5439b;
        if (campaignEx != null && this.c != null) {
            try {
                NativeListener.NativeTrackingListener nativeTrackingListener = this.a;
                if (nativeTrackingListener != null) {
                    try {
                        nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("DefaultAppletSchemeCallBack", e.getMessage());
                        }
                    }
                }
                this.c.setUserClick(false);
                this.c.setRequestingFinish();
                this.f5439b.setClickURL(str2);
                a aVar = this.d;
                if (aVar != null) {
                    try {
                        aVar.a(this.f5439b);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("DefaultAppletSchemeCallBack", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("DefaultAppletSchemeCallBack", e3.getMessage());
                }
            }
        }
    }

    public void onRequestStart() {
    }

    public void onRequestSuccess(String str) {
        CampaignEx campaignEx = this.f5439b;
        if (campaignEx != null && this.c != null) {
            try {
                NativeListener.NativeTrackingListener nativeTrackingListener = this.a;
                if (nativeTrackingListener != null) {
                    try {
                        nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("DefaultAppletSchemeCallBack", e.getMessage());
                        }
                    }
                }
                this.c.setUserClick(false);
                this.c.setRequestingFinish();
                this.f5439b.setDeepLinkUrl(str);
                a aVar = this.d;
                if (aVar != null) {
                    try {
                        aVar.a(this.f5439b);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("DefaultAppletSchemeCallBack", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("DefaultAppletSchemeCallBack", e3.getMessage());
                }
            }
        }
    }
}
