package com.facebook.appevents.cloudbridge;

import org.jetbrains.annotations.NotNull;

public enum ConversionsAPISection {
    USER_DATA("user_data"),
    APP_DATA("app_data"),
    CUSTOM_DATA("custom_data"),
    CUSTOM_EVENTS("custom_events");
    
    @NotNull
    private final String rawValue;

    private ConversionsAPISection(String str) {
        this.rawValue = str;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
