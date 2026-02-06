package com.zendesk.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

public enum NumberFormatUtil$NumberSuffix {
    NONE(""),
    KILO(CampaignEx.JSON_KEY_AD_K),
    MEGA("M"),
    GIGA(RequestConfiguration.MAX_AD_CONTENT_RATING_G),
    TERA(RequestConfiguration.MAX_AD_CONTENT_RATING_T),
    PETA(C8026OyIbF7L6XB.OooO0Oo),
    EXA("E");
    
    private String suffix;

    private NumberFormatUtil$NumberSuffix(String str) {
        this.suffix = str;
    }

    public String getSuffix() {
        return this.suffix;
    }
}
