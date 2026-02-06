package org.bouncycastle.crypto.util;

import oOOO0O0O.oOOO00oO.OooO00o;

public enum DERMacData$Type {
    UNILATERALU("KC_1_U"),
    UNILATERALV("KC_1_V"),
    BILATERALU("KC_2_U"),
    BILATERALV("KC_2_V");
    
    private final String enc;

    private DERMacData$Type(String str) {
        this.enc = str;
    }

    public byte[] getHeader() {
        return OooO00o.eyd3OXAZgV(this.enc);
    }
}
