package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

public class PAGBiddingRequest {
    private String Eq = null;
    private PAGBannerSize Is = null;
    private String vDE = null;

    public String getAdxId() {
        return this.Eq;
    }

    public PAGBannerSize getBannerSize() {
        return this.Is;
    }

    public String getSlotId() {
        return this.vDE;
    }

    public void setAdxId(String str) {
        this.Eq = str;
    }

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.Is = pAGBannerSize;
    }

    public void setSlotId(String str) {
        this.vDE = str;
    }
}
