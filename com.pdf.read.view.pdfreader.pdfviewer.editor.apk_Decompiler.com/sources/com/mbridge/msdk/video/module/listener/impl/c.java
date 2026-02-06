package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.videocommon.download.a;

public class c extends d {
    private IJSFactory n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(IJSFactory iJSFactory, CampaignEx campaignEx, com.mbridge.msdk.videocommon.entity.c cVar, a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        IJSFactory iJSFactory2 = iJSFactory;
        this.n = iJSFactory2;
        if (iJSFactory2 == null) {
            this.a = false;
        }
    }

    public void a(int i, Object obj) {
        if (this.a) {
            if (i != 8) {
                if (i == 105) {
                    this.n.getJSNotifyProxy().a(3, obj.toString());
                    i = -1;
                } else if (i == 107) {
                    this.n.getJSContainerModule().showVideoClickView(-1);
                    this.n.getJSVideoModule().setCover(false);
                    this.n.getJSVideoModule().setMiniEndCardState(false);
                    this.n.getJSVideoModule().videoOperate(1);
                } else if (i == 112) {
                    this.n.getJSVideoModule().setCover(true);
                    this.n.getJSVideoModule().setMiniEndCardState(true);
                    this.n.getJSVideoModule().videoOperate(2);
                } else if (i == 115) {
                    j jSVideoModule = this.n.getJSVideoModule();
                    this.n.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (!this.n.getJSContainerModule().showAlertWebView()) {
                this.n.getJSVideoModule().showAlertView();
            } else {
                this.n.getJSVideoModule().alertWebViewShowed();
            }
        }
        super.a(i, obj);
    }
}
