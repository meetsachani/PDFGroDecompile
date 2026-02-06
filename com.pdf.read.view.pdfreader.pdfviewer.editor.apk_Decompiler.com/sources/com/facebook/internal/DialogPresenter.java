package com.facebook.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.result.HISPj7KHQ7;
import com.facebook.CallbackManager;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.NativeProtocol;
import com.ironsource.d9;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DialogPresenter {
    @NotNull
    public static final DialogPresenter INSTANCE = new Object();

    public interface ParameterProvider {
        @Nullable
        Bundle getLegacyParameters();

        @Nullable
        Bundle getParameters();
    }

    public static final boolean canPresentNativeDialogWithFeature(@NotNull DialogFeature dialogFeature) {
        C8255OooO0o0.OooOOO0(dialogFeature, "feature");
        return getProtocolVersionForNativeDialog(dialogFeature).getProtocolVersion() != -1;
    }

    public static final boolean canPresentWebFallbackDialogWithFeature(@NotNull DialogFeature dialogFeature) {
        C8255OooO0o0.OooOOO0(dialogFeature, "feature");
        INSTANCE.getClass();
        FetchedAppSettings.DialogFeatureConfig dialogFeatureConfig = FetchedAppSettings.Companion.getDialogFeatureConfig(FacebookSdk.getApplicationId(), dialogFeature.getAction(), dialogFeature.name());
        return (dialogFeatureConfig != null ? dialogFeatureConfig.getFallbackUrl() : null) != null;
    }

    @NotNull
    public static final NativeProtocol.ProtocolVersionQueryResult getProtocolVersionForNativeDialog(@NotNull DialogFeature dialogFeature) {
        int[] iArr;
        C8255OooO0o0.OooOOO0(dialogFeature, "feature");
        String applicationId = FacebookSdk.getApplicationId();
        String action = dialogFeature.getAction();
        INSTANCE.getClass();
        FetchedAppSettings.DialogFeatureConfig dialogFeatureConfig = FetchedAppSettings.Companion.getDialogFeatureConfig(applicationId, action, dialogFeature.name());
        if (dialogFeatureConfig == null || (iArr = dialogFeatureConfig.getVersionSpec()) == null) {
            iArr = new int[]{dialogFeature.getMinVersion()};
        }
        return NativeProtocol.getLatestAvailableProtocolVersionForAction(action, iArr);
    }

    public static final void logDialogActivity(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        C8255OooO0o0.OooOOO0(str2, "outcome");
        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(context);
        Bundle bundle = new Bundle();
        bundle.putString(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME, str2);
        internalAppEventsLogger.logEventImplicitly(str, bundle);
    }

    public static final void present(@NotNull AppCall appCall, @NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(activity, "activity");
        activity.startActivityForResult(appCall.getRequestIntent(), appCall.getRequestCode());
        appCall.setPending();
    }

    public static final void setupAppCallForCannotShowError(@NotNull AppCall appCall) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        setupAppCallForValidationError(appCall, new FacebookException("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    public static final void setupAppCallForCustomTabDialog(@NotNull AppCall appCall, @Nullable String str, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        Validate.hasCustomTabRedirectActivity(FacebookSdk.getApplicationContext(), CustomTabUtils.getDefaultRedirectURI());
        Validate.hasInternetPermissions(FacebookSdk.getApplicationContext());
        Intent intent = new Intent(FacebookSdk.getApplicationContext(), CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.EXTRA_ACTION, str);
        intent.putExtra(CustomTabMainActivity.EXTRA_PARAMS, bundle);
        intent.putExtra(CustomTabMainActivity.EXTRA_CHROME_PACKAGE, CustomTabUtils.getChromePackage());
        NativeProtocol.setupProtocolRequestIntent(intent, appCall.getCallId().toString(), str, NativeProtocol.getLatestKnownVersion(), (Bundle) null);
        appCall.setRequestIntent(intent);
    }

    public static final void setupAppCallForErrorResult(@NotNull AppCall appCall, @Nullable FacebookException facebookException) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        if (facebookException != null) {
            Validate.hasFacebookActivity(FacebookSdk.getApplicationContext());
            Intent intent = new Intent();
            intent.setClass(FacebookSdk.getApplicationContext(), FacebookActivity.class);
            intent.setAction(FacebookActivity.PASS_THROUGH_CANCEL_ACTION);
            NativeProtocol.setupProtocolRequestIntent(intent, appCall.getCallId().toString(), (String) null, NativeProtocol.getLatestKnownVersion(), NativeProtocol.createBundleForException(facebookException));
            appCall.setRequestIntent(intent);
        }
    }

    public static final void setupAppCallForNativeDialog(@NotNull AppCall appCall, @NotNull ParameterProvider parameterProvider, @NotNull DialogFeature dialogFeature) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(parameterProvider, "parameterProvider");
        C8255OooO0o0.OooOOO0(dialogFeature, "feature");
        Context applicationContext = FacebookSdk.getApplicationContext();
        String action = dialogFeature.getAction();
        NativeProtocol.ProtocolVersionQueryResult protocolVersionForNativeDialog = getProtocolVersionForNativeDialog(dialogFeature);
        int protocolVersion = protocolVersionForNativeDialog.getProtocolVersion();
        if (protocolVersion != -1) {
            Bundle parameters = NativeProtocol.isVersionCompatibleWithBucketedIntent(protocolVersion) ? parameterProvider.getParameters() : parameterProvider.getLegacyParameters();
            if (parameters == null) {
                parameters = new Bundle();
            }
            Intent createPlatformActivityIntent = NativeProtocol.createPlatformActivityIntent(applicationContext, appCall.getCallId().toString(), action, protocolVersionForNativeDialog, parameters);
            if (createPlatformActivityIntent != null) {
                appCall.setRequestIntent(createPlatformActivityIntent);
                return;
            }
            throw new FacebookException("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        throw new FacebookException("Cannot present this dialog. This likely means that the Facebook app is not installed.");
    }

    public static final void setupAppCallForValidationError(@NotNull AppCall appCall, @Nullable FacebookException facebookException) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        setupAppCallForErrorResult(appCall, facebookException);
    }

    public static final void setupAppCallForWebDialog(@NotNull AppCall appCall, @Nullable String str, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        Validate.hasFacebookActivity(FacebookSdk.getApplicationContext());
        Validate.hasInternetPermissions(FacebookSdk.getApplicationContext());
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle("params", bundle);
        Intent intent = new Intent();
        NativeProtocol.setupProtocolRequestIntent(intent, appCall.getCallId().toString(), str, NativeProtocol.getLatestKnownVersion(), bundle2);
        intent.setClass(FacebookSdk.getApplicationContext(), FacebookActivity.class);
        intent.setAction(FacebookDialogFragment.TAG);
        appCall.setRequestIntent(intent);
    }

    public static final void setupAppCallForWebFallbackDialog(@NotNull AppCall appCall, @Nullable Bundle bundle, @NotNull DialogFeature dialogFeature) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(dialogFeature, "feature");
        Validate.hasFacebookActivity(FacebookSdk.getApplicationContext());
        Validate.hasInternetPermissions(FacebookSdk.getApplicationContext());
        String name = dialogFeature.name();
        INSTANCE.getClass();
        FetchedAppSettings.DialogFeatureConfig dialogFeatureConfig = FetchedAppSettings.Companion.getDialogFeatureConfig(FacebookSdk.getApplicationId(), dialogFeature.getAction(), dialogFeature.name());
        Uri fallbackUrl = dialogFeatureConfig != null ? dialogFeatureConfig.getFallbackUrl() : null;
        if (fallbackUrl != null) {
            int latestKnownVersion = NativeProtocol.getLatestKnownVersion();
            String uuid = appCall.getCallId().toString();
            C8255OooO0o0.OooOO0o(uuid, "appCall.callId.toString()");
            Bundle queryParamsForPlatformActivityIntentWebFallback = ServerProtocol.getQueryParamsForPlatformActivityIntentWebFallback(uuid, latestKnownVersion, bundle);
            if (queryParamsForPlatformActivityIntentWebFallback != null) {
                Uri buildUri = fallbackUrl.isRelative() ? Utility.buildUri(ServerProtocol.getDialogAuthority(), fallbackUrl.toString(), queryParamsForPlatformActivityIntentWebFallback) : Utility.buildUri(fallbackUrl.getAuthority(), fallbackUrl.getPath(), queryParamsForPlatformActivityIntentWebFallback);
                Bundle bundle2 = new Bundle();
                bundle2.putString("url", buildUri.toString());
                bundle2.putBoolean(NativeProtocol.WEB_DIALOG_IS_FALLBACK, true);
                Intent intent = new Intent();
                NativeProtocol.setupProtocolRequestIntent(intent, appCall.getCallId().toString(), dialogFeature.getAction(), NativeProtocol.getLatestKnownVersion(), bundle2);
                intent.setClass(FacebookSdk.getApplicationContext(), FacebookActivity.class);
                intent.setAction(FacebookDialogFragment.TAG);
                appCall.setRequestIntent(intent);
                return;
            }
            throw new FacebookException("Unable to fetch the app's key-hash");
        }
        throw new FacebookException(OooOOO0.eyd3OXAZgV('\'', "Unable to fetch the Url for the DialogFeature : '", name));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, oOOO0O0O.Oooo0O0.Wja3o2vx62] */
    public static final void startActivityForResultWithAndroidX(@NotNull HISPj7KHQ7 hISPj7KHQ7, @Nullable CallbackManager callbackManager, @NotNull Intent intent, int i) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "registry");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        T OooO00o = hISPj7KHQ7.OooO00o(C2371HISPj7KHQ7.cWbN6pumKk(i, "facebook-dialog-request-"), new Object(), new BsUTWEAMAI(callbackManager, i, ref$ObjectRef));
        ref$ObjectRef.element = OooO00o;
        OooO00o.Wja3o2vx62(intent);
    }

    public static final void present(@NotNull AppCall appCall, @NotNull FragmentWrapper fragmentWrapper) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragmentWrapper");
        fragmentWrapper.startActivityForResult(appCall.getRequestIntent(), appCall.getRequestCode());
        appCall.setPending();
    }

    public static final void present(@NotNull AppCall appCall, @NotNull HISPj7KHQ7 hISPj7KHQ7, @Nullable CallbackManager callbackManager) {
        C8255OooO0o0.OooOOO0(appCall, "appCall");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "registry");
        Intent requestIntent = appCall.getRequestIntent();
        if (requestIntent != null) {
            startActivityForResultWithAndroidX(hISPj7KHQ7, callbackManager, requestIntent, appCall.getRequestCode());
            appCall.setPending();
        }
    }
}
