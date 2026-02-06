package com.bytedance.sdk.openadsdk.api.reward;

public class PAGRewardItem {
    private final int Is;
    private final String vDE;

    public PAGRewardItem(int i, String str) {
        this.Is = i;
        this.vDE = str;
    }

    public int getRewardAmount() {
        return this.Is;
    }

    public String getRewardName() {
        return this.vDE;
    }
}
