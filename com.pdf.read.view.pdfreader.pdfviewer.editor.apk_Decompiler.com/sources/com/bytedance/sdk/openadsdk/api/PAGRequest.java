package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

public class PAGRequest {
    private Bundle Eq = null;
    private String Is;
    private Map<String, Object> vDE;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.Eq == null) {
            this.Eq = new Bundle();
        }
        this.Eq.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.Is;
    }

    public Map<String, Object> getExtraInfo() {
        return this.vDE;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.Eq;
    }

    public void setAdString(String str) {
        this.Is = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.vDE = map;
    }
}
