package com.facebook.internal;

import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.internal.NativeProtocol;

public final class OooOOO0 extends NativeProtocol.NativeAppInfo {
    public final String getLoginActivity() {
        return "com.facebook.katana.ProxyAuth";
    }

    public final String getPackage() {
        return "com.facebook.katana";
    }

    public final void onAvailableVersionsNullOrEmpty() {
        if (FacebookSdk.getApplicationContext().getApplicationInfo().targetSdkVersion >= 30) {
            Log.w(NativeProtocol.access$getTAG$p(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
        }
    }
}
