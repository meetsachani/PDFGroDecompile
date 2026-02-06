package com.bytedance.sdk.openadsdk.api.nativeAd;

public class PAGImageItem {
    private float EM;
    private final String Eq;
    private final int Is;
    private final int vDE;

    public PAGImageItem(int i, int i2, String str, float f) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = str;
        this.EM = f;
    }

    public float getDuration() {
        return this.EM;
    }

    public int getHeight() {
        return this.Is;
    }

    public String getImageUrl() {
        return this.Eq;
    }

    public int getWidth() {
        return this.vDE;
    }

    public PAGImageItem(int i, int i2, String str) {
        this(i, i2, str, 0.0f);
    }
}
