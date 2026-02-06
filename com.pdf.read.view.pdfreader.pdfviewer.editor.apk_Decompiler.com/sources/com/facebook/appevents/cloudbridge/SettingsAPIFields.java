package com.facebook.appevents.cloudbridge;

import com.ironsource.dc;
import org.jetbrains.annotations.NotNull;

public enum SettingsAPIFields {
    URL(dc.r),
    ENABLED("is_enabled"),
    DATASETID("dataset_id"),
    ACCESSKEY("access_key");
    
    @NotNull
    private final String rawValue;

    private SettingsAPIFields(String str) {
        this.rawValue = str;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
