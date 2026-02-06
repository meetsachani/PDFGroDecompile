package com.bytedance.sdk.openadsdk.api.factory;

import android.util.Log;

public class SDKTypeConfig {
    private static ISDKTypeFactory Is;

    public static ISDKTypeFactory getSdkTypeFactory() {
        Log.i("SDKTypeConfig", "getSdkTypeFactory: ");
        return Is;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory iSDKTypeFactory) {
        Log.i("SDKTypeConfig", "setSdkTypeFactory: ");
        Is = iSDKTypeFactory;
    }
}
