package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MobileAds;
import com.inmobi.compliance.InMobiPrivacyCompliance;
import java.util.HashMap;

public class InMobiExtrasBuilder {
    public static final String COPPA = "coppa";
    public static final String THIRD_PARTY_KEY = "tp";
    public static final String THIRD_PARTY_VERSION = "tp-ver";

    @NonNull
    public static InMobiExtras build(@NonNull Context context, @Nullable Bundle bundle, @NonNull String str) {
        HashMap hashMap = new HashMap();
        if (!(bundle == null || bundle.keySet() == null)) {
            for (String next : bundle.keySet()) {
                if (!next.contains(InMobiNetworkKeys.IAB_US_PRIVACY_STRING)) {
                    hashMap.put(next, bundle.getString(next));
                }
            }
        }
        String string = context.getSharedPreferences("NonNullPackage", 0).getString(InMobiNetworkKeys.IAB_US_PRIVACY_STRING, (String) null);
        if (string != null) {
            InMobiPrivacyCompliance.setUSPrivacyString(string);
        }
        hashMap.put("tp", str);
        hashMap.put("tp-ver", MobileAds.getVersion().toString());
        if (MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() == 1) {
            hashMap.put("coppa", "1");
        } else {
            hashMap.put("coppa", "0");
        }
        return new InMobiExtras(hashMap, "");
    }
}
