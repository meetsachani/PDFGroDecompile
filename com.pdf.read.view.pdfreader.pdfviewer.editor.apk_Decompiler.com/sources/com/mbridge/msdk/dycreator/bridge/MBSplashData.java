package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.viewdata.base.a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class MBSplashData implements a {
    private DyOption a;

    /* renamed from: b  reason: collision with root package name */
    private String f5495b;
    private String c;
    private String d;
    private String e;
    private CampaignEx f;
    private int g;
    private int h;
    private float i;
    private float j;
    private int k = 0;

    public MBSplashData(DyOption dyOption) {
        this.a = dyOption;
        this.f = dyOption.getCampaignEx();
    }

    public String getAdClickText() {
        return this.c;
    }

    public String getAppInfo() {
        return this.f5495b;
    }

    public CampaignEx getBindData() {
        return this.f;
    }

    public int getClickType() {
        return this.k;
    }

    public String getCountDownText() {
        return this.d;
    }

    public DyOption getDyOption() {
        return this.a;
    }

    public DyOption getEffectData() {
        return this.a;
    }

    public int getLogoImage() {
        return this.h;
    }

    public String getLogoText() {
        return this.e;
    }

    public int getNoticeImage() {
        return this.g;
    }

    public float getxInScreen() {
        return this.i;
    }

    public float getyInScreen() {
        return this.j;
    }

    public void setAdClickText(String str) {
        this.c = str;
    }

    public void setAppInfo(String str) {
        this.f5495b = str;
    }

    public void setClickType(int i2) {
        this.k = i2;
    }

    public void setCountDownText(String str) {
        this.d = str;
    }

    public void setLogoImage(int i2) {
        this.h = i2;
    }

    public void setLogoText(String str) {
        this.e = str;
    }

    public void setNoticeImage(int i2) {
        this.g = i2;
    }

    public void setxInScreen(float f2) {
        this.i = f2;
    }

    public void setyInScreen(float f2) {
        this.j = f2;
    }
}
