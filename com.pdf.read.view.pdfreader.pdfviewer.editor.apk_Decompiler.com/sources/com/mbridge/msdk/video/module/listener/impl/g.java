package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.video.module.MBridgeClickMiniCardView;
import com.mbridge.msdk.video.module.listener.a;

public class g extends i {

    /* renamed from: b  reason: collision with root package name */
    private MBridgeClickMiniCardView f6135b;

    public g(MBridgeClickMiniCardView mBridgeClickMiniCardView, a aVar) {
        super(aVar);
        this.f6135b = mBridgeClickMiniCardView;
    }

    public void a(int i, Object obj) {
        boolean z = false;
        switch (i) {
            case 100:
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f6135b;
                if (mBridgeClickMiniCardView != null) {
                    mBridgeClickMiniCardView.webviewshow();
                    MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f6135b;
                    mBridgeClickMiniCardView2.onSelfConfigurationChanged(mBridgeClickMiniCardView2.getResources().getConfiguration());
                    break;
                }
                break;
            case 101:
            case 102:
                z = true;
                break;
            case 103:
                i = 107;
                break;
        }
        if (!z) {
            super.a(i, obj);
        }
    }
}
