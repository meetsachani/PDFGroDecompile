package com.ironsource.adqualitysdk.sdk;

public enum ISAdQualityLogLevel {
    NONE(0),
    ERROR(1),
    WARNING(2),
    INFO(3),
    DEBUG(4),
    VERBOSE(5);
    

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final int f70;

    private ISAdQualityLogLevel(int i) {
        this.f70 = i;
    }

    public static ISAdQualityLogLevel fromInt(int i) {
        if (i == 0) {
            return NONE;
        }
        if (i == 1) {
            return ERROR;
        }
        if (i == 2) {
            return WARNING;
        }
        if (i == 3) {
            return INFO;
        }
        if (i == 4) {
            return DEBUG;
        }
        if (i != 5) {
            return null;
        }
        return VERBOSE;
    }

    public final int getValue() {
        return this.f70;
    }

    public final boolean shouldPrintLog(ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i = this.f70;
        return i != NONE.f70 && i >= iSAdQualityLogLevel.f70;
    }
}
