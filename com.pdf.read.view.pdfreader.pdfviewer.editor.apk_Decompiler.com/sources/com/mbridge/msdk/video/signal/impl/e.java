package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.h;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class e implements f, h {
    public void configurationChanged(int i, int i2, int i3) {
    }

    public boolean endCardShowing() {
        o0.a("DefaultJSContainerModule", "endCardShowing");
        return true;
    }

    public void hideAlertWebview() {
        o0.a("DefaultJSContainerModule", "hideAlertWebview ,msg=");
    }

    public void ivRewardAdsWithoutVideo(String str) {
        o0.a("DefaultJSContainerModule", "ivRewardAdsWithoutVideo,params=");
    }

    public boolean miniCardShowing() {
        o0.a("DefaultJSContainerModule", "miniCardShowing");
        return false;
    }

    public void readyStatus(int i) {
        o0.a("DefaultJSContainerModule", "readyStatus:isReady=" + i);
    }

    public void resizeMiniCard(int i, int i2, int i3) {
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "showMiniCard width = ", " height = ", " radius = ");
        BsUTWEAMAI.append(i3);
        o0.a("DefaultJSContainerModule", BsUTWEAMAI.toString());
    }

    public boolean showAlertWebView() {
        o0.a("DefaultJSContainerModule", "showAlertWebView ,msg=");
        return false;
    }

    public void showEndcard(int i) {
        o0.a("DefaultJSContainerModule", "showEndcard,type=" + i);
    }

    public void showMiniCard(int i, int i2, int i3, int i4, int i5) {
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "showMiniCard top = ", " left = ", " width = ");
        OooOOO0.OooOOOo(BsUTWEAMAI, i3, " height = ", i4, " radius = ");
        BsUTWEAMAI.append(i5);
        o0.a("DefaultJSContainerModule", BsUTWEAMAI.toString());
    }

    public void showVideoClickView(int i) {
        o0.a("DefaultJSContainerModule", "showVideoClickView:" + i);
    }

    public void showVideoEndCover() {
        o0.a("DefaultJSContainerModule", "showVideoEndCover");
    }
}
