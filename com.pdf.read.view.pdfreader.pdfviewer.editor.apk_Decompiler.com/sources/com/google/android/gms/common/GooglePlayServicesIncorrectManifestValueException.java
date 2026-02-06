package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

@KeepName
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i) {
        super(i, C5436HISPj7KHQ7.BsUTWEAMAI(GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE, i, "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"));
    }
}
