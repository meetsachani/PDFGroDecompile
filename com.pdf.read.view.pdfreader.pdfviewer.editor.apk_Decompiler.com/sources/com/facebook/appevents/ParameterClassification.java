package com.facebook.appevents;

import org.jetbrains.annotations.NotNull;

public enum ParameterClassification {
    CustomData("custom_data"),
    OperationalData("operational_data"),
    CustomAndOperationalData("custom_and_operational_data");
    
    @NotNull
    private final String value;

    private ParameterClassification(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
