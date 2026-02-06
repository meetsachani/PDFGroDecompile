package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.videocommon.download.a;
import com.mbridge.msdk.videocommon.entity.c;

public class b extends d {
    private MBridgeVideoView n;
    private MBridgeContainerView o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, c cVar, a aVar, String str, String str2, com.mbridge.msdk.video.module.listener.a aVar2, int i, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i, z);
        MBridgeVideoView mBridgeVideoView2 = mBridgeVideoView;
        MBridgeContainerView mBridgeContainerView2 = mBridgeContainerView;
        this.n = mBridgeVideoView2;
        this.o = mBridgeContainerView2;
        if (mBridgeVideoView2 == null || mBridgeContainerView2 == null) {
            this.a = false;
        }
    }

    public void a(int i, Object obj) {
        if (this.a) {
            if (i == 8) {
                MBridgeContainerView mBridgeContainerView = this.o;
                if (mBridgeContainerView == null) {
                    MBridgeVideoView mBridgeVideoView = this.n;
                    if (mBridgeVideoView != null) {
                        mBridgeVideoView.showAlertView();
                    }
                } else if (!mBridgeContainerView.showAlertWebView()) {
                    MBridgeVideoView mBridgeVideoView2 = this.n;
                    if (mBridgeVideoView2 != null) {
                        mBridgeVideoView2.showAlertView();
                    }
                } else {
                    MBridgeVideoView mBridgeVideoView3 = this.n;
                    if (mBridgeVideoView3 != null) {
                        mBridgeVideoView3.alertWebViewShowed();
                    }
                }
            } else if (i == 107) {
                this.o.showVideoClickView(-1);
                this.n.setCover(false);
                this.n.setMiniEndCardState(false);
                this.n.videoOperate(1);
            } else if (i == 112) {
                this.n.setCover(true);
                this.n.setMiniEndCardState(true);
                this.n.videoOperate(2);
            } else if (i == 115) {
                this.o.resizeMiniCard(this.n.getBorderViewWidth(), this.n.getBorderViewHeight(), this.n.getBorderViewRadius());
            }
        }
        super.a(i, obj);
    }
}
