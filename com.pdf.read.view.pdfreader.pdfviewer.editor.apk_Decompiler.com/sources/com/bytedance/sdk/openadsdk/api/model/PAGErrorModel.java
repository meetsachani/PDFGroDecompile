package com.bytedance.sdk.openadsdk.api.model;

public class PAGErrorModel {
    private final int Is;
    private final String vDE;

    public PAGErrorModel(int i, String str) {
        this.Is = i;
        this.vDE = str;
    }

    public int getErrorCode() {
        return this.Is;
    }

    public String getErrorMessage() {
        return this.vDE;
    }
}
