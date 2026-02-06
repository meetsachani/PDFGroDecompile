package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

public class PAGAppOpenRequest extends PAGRequest {
    private int Is;

    public int getTimeout() {
        return this.Is;
    }

    public void setTimeout(int i) {
        this.Is = i;
    }
}
