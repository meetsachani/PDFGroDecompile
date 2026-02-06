package com.moloco.sdk;

public enum MetricsRequest$SDKInitTrackingRequest$InitStatusCase {
    SUCCESS(1),
    FAILURE(2),
    INITSTATUS_NOT_SET(0);
    
    private final int value;

    private MetricsRequest$SDKInitTrackingRequest$InitStatusCase(int i) {
        this.value = i;
    }

    public static MetricsRequest$SDKInitTrackingRequest$InitStatusCase forNumber(int i) {
        if (i == 0) {
            return INITSTATUS_NOT_SET;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i != 2) {
            return null;
        }
        return FAILURE;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static MetricsRequest$SDKInitTrackingRequest$InitStatusCase valueOf(int i) {
        return forNumber(i);
    }
}
