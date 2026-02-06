package com.mbridge.msdk.video.signal.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.signal.j;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class h implements j {
    public void alertWebViewShowed() {
        o0.a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    public void closeVideoOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "closeOperte:close=" + i + "closeViewVisible=" + i2);
    }

    public void dismissAllAlert() {
        o0.a("DefaultJSVideoModule", "dismissAllAlert");
    }

    public int getBorderViewHeight() {
        return 0;
    }

    public int getBorderViewLeft() {
        return 0;
    }

    public int getBorderViewRadius() {
        return 0;
    }

    public int getBorderViewTop() {
        return 0;
    }

    public int getBorderViewWidth() {
        return 0;
    }

    public String getCurrentProgress() {
        o0.a("DefaultJSVideoModule", "getCurrentProgress");
        return JsonUtils.EMPTY_JSON;
    }

    public void hideAlertView(int i) {
        o0.a("DefaultJSVideoModule", "hideAlertView:");
    }

    public boolean isH5Canvas() {
        return false;
    }

    public void notifyCloseBtn(int i) {
        o0.a("DefaultJSVideoModule", "notifyCloseBtn:" + i);
    }

    public void progressBarOperate(int i) {
        o0.a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + i);
    }

    public void progressOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "progressOperate:progress=" + i + "progressViewVisible=" + i2);
    }

    public void setCover(boolean z) {
        o0.a("DefaultJSVideoModule", "setCover:" + z);
    }

    public void setMiniEndCardState(boolean z) {
        o0.a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    public void setScaleFitXY(int i) {
        o0.a("DefaultJSVideoModule", "setScaleFitXY:" + i);
    }

    public void setVisible(int i) {
        o0.a("DefaultJSVideoModule", "setVisible:" + i);
    }

    public void showAlertView() {
        o0.a("DefaultJSVideoModule", "showAlertView:");
    }

    public void showIVRewardAlertView(String str) {
        o0.a("DefaultJSVideoModule", "showAlertView:");
    }

    public void showVideoLocation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "showVideoLocation:marginTop=", ",marginLeft=", ",width=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i3, ",height=", i4, ",radius=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i5, ",borderTop=", i6, ",borderTop=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i6, ",borderLeft=", i7, ",borderWidth=");
        BsUTWEAMAI.append(i8);
        BsUTWEAMAI.append(",borderHeight=");
        BsUTWEAMAI.append(i9);
        o0.a("DefaultJSVideoModule", BsUTWEAMAI.toString());
    }

    public void soundOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "soundOperate:mute=" + i + ",soundViewVisible=" + i2);
    }

    public void videoOperate(int i) {
        o0.a("DefaultJSVideoModule", "videoOperate:" + i);
    }

    public void soundOperate(int i, int i2, String str) {
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "soundOperate:mute=", ",soundViewVisible=", ",pt=");
        BsUTWEAMAI.append(str);
        o0.a("DefaultJSVideoModule", BsUTWEAMAI.toString());
    }
}
