package com.facebook.appevents.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.internal.ShareConstants;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class AppLinkManager {
    @NotNull
    public static final String APPLINK_DATA_KEY = "al_applink_data";
    @NotNull
    public static final String APPLINK_INFO = "com.facebook.sdk.APPLINK_INFO";
    @NotNull
    public static final String CAMPAIGN_IDS_KEY = "campaign_ids";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private static volatile AppLinkManager instance;
    @NotNull
    private final C8218SJowARcXwM preferences$delegate = HISPj7KHQ7.Wja3o2vx62(AppLinkManager$preferences$2.INSTANCE);

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @Nullable
        public final AppLinkManager getInstance() {
            AppLinkManager access$getInstance$cp = AppLinkManager.access$getInstance$cp();
            if (access$getInstance$cp == null) {
                synchronized (this) {
                    if (!FacebookSdk.isInitialized()) {
                        return null;
                    }
                    access$getInstance$cp = AppLinkManager.access$getInstance$cp();
                    if (access$getInstance$cp == null) {
                        access$getInstance$cp = new AppLinkManager((C8263OyIbF7L6XB) null);
                        AppLinkManager.access$setInstance$cp(access$getInstance$cp);
                    }
                }
            }
            return access$getInstance$cp;
        }
    }

    public AppLinkManager(C8263OyIbF7L6XB oyIbF7L6XB) {
    }

    public static final /* synthetic */ AppLinkManager access$getInstance$cp() {
        Class<AppLinkManager> cls = AppLinkManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return instance;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ void access$setInstance$cp(AppLinkManager appLinkManager) {
        Class<AppLinkManager> cls = AppLinkManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                instance = appLinkManager;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final SharedPreferences HISPj7KHQ7() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Object value = this.preferences$delegate.getValue();
            C8255OooO0o0.OooOO0o(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    @Nullable
    public final String getCampaignIDFromIntentExtra(@NotNull Intent intent) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString(CAMPAIGN_IDS_KEY);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    @Nullable
    public final String getCampaignIDFromUri(@NotNull Uri uri) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            return new JSONObject(queryParameter).getString(CAMPAIGN_IDS_KEY);
        } catch (Exception unused) {
            Log.d("AppLinkManager", "Fail to parse Applink data from Uri");
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    @Nullable
    public final String getInfo(@NotNull String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "key");
            return HISPj7KHQ7().getString(str, (String) null);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void handleURL(@NotNull Activity activity) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(activity, "activity");
                Uri data = activity.getIntent().getData();
                if (data != null) {
                    Intent intent = activity.getIntent();
                    C8255OooO0o0.OooOO0o(intent, "activity.intent");
                    processCampaignIds(data, intent);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void processCampaignIds(@NotNull Uri uri, @NotNull Intent intent) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                String campaignIDFromUri = getCampaignIDFromUri(uri);
                if (campaignIDFromUri == null) {
                    campaignIDFromUri = getCampaignIDFromIntentExtra(intent);
                }
                if (campaignIDFromUri != null) {
                    HISPj7KHQ7().edit().putString(CAMPAIGN_IDS_KEY, campaignIDFromUri).apply();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.app.Application$ActivityLifecycleCallbacks, java.lang.Object] */
    public final void setupLifecycleListener(@NotNull Application application) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(application, "application");
                application.registerActivityLifecycleCallbacks(new Object());
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
