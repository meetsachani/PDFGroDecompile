package com.tiktok.util;

import com.vungle.ads.internal.protos.Sdk$SDKError;

public enum TTConst$ApiErrorCodes {
    PARTIAL_SUCCESS(Integer.valueOf(Sdk$SDKError.Reason.AD_SERVER_ERROR_VALUE)),
    API_ERROR(40000);
    
    public Integer code;

    private TTConst$ApiErrorCodes(Integer num) {
        this.code = num;
    }
}
