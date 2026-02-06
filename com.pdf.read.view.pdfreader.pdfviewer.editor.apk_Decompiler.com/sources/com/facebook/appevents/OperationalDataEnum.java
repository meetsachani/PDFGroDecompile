package com.facebook.appevents;

import org.jetbrains.annotations.NotNull;

public enum OperationalDataEnum {
    IAPParameters("iap_parameters");
    
    @NotNull
    private final String value;

    private OperationalDataEnum(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
