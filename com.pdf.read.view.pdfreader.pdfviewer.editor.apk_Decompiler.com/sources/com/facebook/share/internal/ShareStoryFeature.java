package com.facebook.share.internal;

import com.facebook.internal.DialogFeature;
import com.facebook.internal.NativeProtocol;
import org.jetbrains.annotations.NotNull;

public enum ShareStoryFeature implements DialogFeature {
    SHARE_STORY_ASSET(NativeProtocol.PROTOCOL_VERSION_20170417);
    
    private final int minVersion;

    private ShareStoryFeature(int i) {
        this.minVersion = i;
    }

    @NotNull
    public String getAction() {
        return NativeProtocol.ACTION_SHARE_STORY;
    }

    public int getMinVersion() {
        return this.minVersion;
    }
}
