package com.moloco.sdk;

public enum MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase {
    SERVER_ERROR(1),
    CLIENT_ERROR(2),
    ERRORTYPE_NOT_SET(0);
    
    private final int value;

    private MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase(int i) {
        this.value = i;
    }

    public static MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase forNumber(int i) {
        if (i == 0) {
            return ERRORTYPE_NOT_SET;
        }
        if (i == 1) {
            return SERVER_ERROR;
        }
        if (i != 2) {
            return null;
        }
        return CLIENT_ERROR;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static MetricsRequest$SDKInitFailureTrackingRequest$ErrorTypeCase valueOf(int i) {
        return forNumber(i);
    }
}
