package com.google.ads.mediation.applovin;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.mediation.BuildConfig;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;

public class AppLovinInitializer {
    private static final String TAG = "AppLovinInitializer";
    private static AppLovinInitializer instance;
    private final AppLovinSdkWrapper appLovinSdkWrapper;

    public interface OnInitializeSuccessListener {
        void onInitializeSuccess();
    }

    private AppLovinInitializer() {
        this.appLovinSdkWrapper = new AppLovinSdkWrapper();
    }

    public static AppLovinInitializer getInstance() {
        if (instance == null) {
            instance = new AppLovinInitializer();
        }
        return instance;
    }

    public void initialize(@NonNull Context context, @NonNull String str, @NonNull final OnInitializeSuccessListener onInitializeSuccessListener) {
        this.appLovinSdkWrapper.getInstance(context).initialize(AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider(AppLovinMediationProvider.ADMOB).setPluginVersion(BuildConfig.ADAPTER_VERSION).build(), new AppLovinSdk.SdkInitializationListener() {
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                onInitializeSuccessListener.onInitializeSuccess();
            }
        });
    }

    public AppLovinSdk retrieveSdk(Context context) {
        return this.appLovinSdkWrapper.getInstance(context);
    }

    public AppLovinInitializer(AppLovinSdkWrapper appLovinSdkWrapper2) {
        this.appLovinSdkWrapper = appLovinSdkWrapper2;
    }
}
