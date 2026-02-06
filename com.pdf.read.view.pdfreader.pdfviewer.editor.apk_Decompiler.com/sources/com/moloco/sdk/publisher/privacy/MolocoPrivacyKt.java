package com.moloco.sdk.publisher.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00OOoo.C2331OooO0OO;
import oOOO0O0O.oO0oOo00.OooOO0;

public final class MolocoPrivacyKt {
    /* access modifiers changed from: private */
    public static final Boolean gdprApplies() {
        SharedPreferences HISPj7KHQ7 = C2331OooO0OO.HISPj7KHQ7(DxDJysLV5r.eyd3OXAZgV((Context) null));
        if (!HISPj7KHQ7.contains("IABTCF_gdprApplies")) {
            return null;
        }
        try {
            int i = HISPj7KHQ7.getInt("IABTCF_gdprApplies", 0);
            if (i == 0) {
                return Boolean.FALSE;
            }
            if (i != 1) {
                return null;
            }
            return Boolean.TRUE;
        } catch (ClassCastException unused) {
            return Boolean.valueOf(HISPj7KHQ7.getBoolean("IABTCF_gdprApplies", false));
        }
    }

    /* access modifiers changed from: private */
    public static final String getTCFConsent() {
        String string = C2331OooO0OO.HISPj7KHQ7(DxDJysLV5r.eyd3OXAZgV((Context) null)).getString("IABTCF_TCString", (String) null);
        if (string == null || OooOO0.o0000Ooo(string)) {
            return null;
        }
        return string;
    }

    /* access modifiers changed from: private */
    public static final String getUSPrivacyConsentString(String str) {
        String string = C2331OooO0OO.HISPj7KHQ7(DxDJysLV5r.eyd3OXAZgV((Context) null)).getString(InMobiNetworkKeys.IAB_US_PRIVACY_STRING, (String) null);
        return (string == null || OooOO0.o0000Ooo(string)) ? str : string;
    }
}
