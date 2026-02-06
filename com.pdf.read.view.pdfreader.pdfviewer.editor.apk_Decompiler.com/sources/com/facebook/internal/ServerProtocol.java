package com.facebook.internal;

import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.facebook.internal.Logger;
import java.util.Arrays;
import java.util.Collection;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class ServerProtocol {
    @NotNull
    private static final String DIALOG_AUTHORITY_FORMAT = "m.%s";
    @NotNull
    public static final String DIALOG_CANCEL_URI = "fbconnect://cancel";
    @NotNull
    public static final String DIALOG_PARAM_ACCESS_TOKEN = "access_token";
    @NotNull
    public static final String DIALOG_PARAM_APP_ID = "app_id";
    @NotNull
    public static final String DIALOG_PARAM_AUTHENTICATION_TOKEN = "id_token";
    @NotNull
    public static final String DIALOG_PARAM_AUTH_TYPE = "auth_type";
    @NotNull
    public static final String DIALOG_PARAM_CBT = "cbt";
    @NotNull
    public static final String DIALOG_PARAM_CCT_OVER_LOGGED_OUT_APP_SWITCH = "cct_over_app_switch";
    @NotNull
    public static final String DIALOG_PARAM_CLIENT_ID = "client_id";
    @NotNull
    public static final String DIALOG_PARAM_CODE_CHALLENGE = "code_challenge";
    @NotNull
    public static final String DIALOG_PARAM_CODE_CHALLENGE_METHOD = "code_challenge_method";
    @NotNull
    public static final String DIALOG_PARAM_CODE_REDIRECT_URI = "code_redirect_uri";
    @NotNull
    public static final String DIALOG_PARAM_CUSTOM_TABS_PREFETCHING = "cct_prefetching";
    @NotNull
    public static final String DIALOG_PARAM_DEFAULT_AUDIENCE = "default_audience";
    @NotNull
    public static final String DIALOG_PARAM_DISPLAY = "display";
    @NotNull
    public static final String DIALOG_PARAM_DISPLAY_TOUCH = "touch";
    @NotNull
    public static final String DIALOG_PARAM_E2E = "e2e";
    @NotNull
    public static final String DIALOG_PARAM_FAIL_ON_LOGGED_OUT = "fail_on_logged_out";
    @NotNull
    public static final String DIALOG_PARAM_FX_APP = "fx_app";
    @NotNull
    public static final String DIALOG_PARAM_IES = "ies";
    @NotNull
    public static final String DIALOG_PARAM_LEGACY_OVERRIDE = "legacy_override";
    @NotNull
    public static final String DIALOG_PARAM_LOGIN_BEHAVIOR = "login_behavior";
    @NotNull
    public static final String DIALOG_PARAM_MESSENGER_PAGE_ID = "messenger_page_id";
    @NotNull
    public static final String DIALOG_PARAM_NONCE = "nonce";
    @NotNull
    public static final String DIALOG_PARAM_REDIRECT_URI = "redirect_uri";
    @NotNull
    public static final String DIALOG_PARAM_RESET_MESSENGER_STATE = "reset_messenger_state";
    @NotNull
    public static final String DIALOG_PARAM_RESPONSE_TYPE = "response_type";
    @NotNull
    public static final String DIALOG_PARAM_RETURN_SCOPES = "return_scopes";
    @NotNull
    public static final String DIALOG_PARAM_SCOPE = "scope";
    @NotNull
    public static final String DIALOG_PARAM_SDK_VERSION = "sdk";
    @NotNull
    public static final String DIALOG_PARAM_SKIP_DEDUPE = "skip_dedupe";
    @NotNull
    public static final String DIALOG_PARAM_SSO_DEVICE = "sso";
    @NotNull
    public static final String DIALOG_PARAM_STATE = "state";
    @NotNull
    public static final String DIALOG_PATH = "dialog/";
    @NotNull
    public static final String DIALOG_REDIRECT_CHROME_OS_URI = "fbconnect://chrome_os_success";
    @NotNull
    public static final String DIALOG_REDIRECT_URI = "fbconnect://success";
    @NotNull
    public static final String DIALOG_REREQUEST_AUTH_TYPE = "rerequest";
    @NotNull
    public static final String DIALOG_RESPONSE_TYPE_CODE = "code,signed_request,graph_domain";
    @NotNull
    public static final String DIALOG_RESPONSE_TYPE_ID_TOKEN_AND_SIGNED_REQUEST = "id_token,token,signed_request,graph_domain";
    @NotNull
    public static final String DIALOG_RESPONSE_TYPE_TOKEN_AND_SCOPES = "token,signed_request,graph_domain,granted_scopes";
    @NotNull
    public static final String DIALOG_RESPONSE_TYPE_TOKEN_AND_SIGNED_REQUEST = "token,signed_request,graph_domain";
    @NotNull
    public static final String DIALOG_RETURN_SCOPES_TRUE = "true";
    @NotNull
    public static final String FALLBACK_DIALOG_DISPLAY_VALUE_TOUCH = "touch";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_APP_ID = "app_id";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_BRIDGE_ARGS = "bridge_args";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_KEY_HASH = "android_key_hash";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_METHOD_ARGS = "method_args";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_METHOD_RESULTS = "method_results";
    @NotNull
    public static final String FALLBACK_DIALOG_PARAM_VERSION = "version";
    @NotNull
    private static final String GAMING_DIALOG_AUTHORITY_FORMAT = "%s";
    @NotNull
    private static final String GRAPH_URL_FORMAT = "https://graph.%s";
    @NotNull
    private static final String GRAPH_VIDEO_URL_FORMAT = "https://graph-video.%s";
    @NotNull
    public static final String INSTAGRAM_OAUTH_PATH = "oauth/authorize";
    @NotNull
    public static final ServerProtocol INSTANCE = new Object();
    private static final String TAG = "com.facebook.internal.ServerProtocol";

    @NotNull
    public static final String getDefaultAPIVersion() {
        return "v16.0";
    }

    @NotNull
    public static final String getDialogAuthority() {
        return String.format(DIALOG_AUTHORITY_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getFacebookDomain()}, 1));
    }

    @NotNull
    public static final String getErrorConnectionFailure() {
        return "CONNECTION_FAILURE";
    }

    @NotNull
    public static final Collection<String> getErrorsProxyAuthDisabled() {
        return OooOO0O.o00Ooo("service_disabled", "AndroidAuthKillSwitchException");
    }

    @NotNull
    public static final Collection<String> getErrorsUserCanceled() {
        return OooOO0O.o00Ooo("access_denied", "OAuthAccessDeniedException");
    }

    @NotNull
    public static final String getFacebookGraphUrlBase() {
        return String.format(GRAPH_URL_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getFacebookDomain()}, 1));
    }

    @NotNull
    public static final String getGamingDialogAuthority() {
        return String.format(GAMING_DIALOG_AUTHORITY_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getFacebookGamingDomain()}, 1));
    }

    @NotNull
    public static final String getGraphUrlBase() {
        return String.format(GRAPH_URL_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getGraphDomain()}, 1));
    }

    @NotNull
    public static final String getGraphUrlBaseForSubdomain(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "subdomain");
        return String.format(GRAPH_URL_FORMAT, Arrays.copyOf(new Object[]{str}, 1));
    }

    @NotNull
    public static final String getGraphVideoUrlBase() {
        return String.format(GRAPH_VIDEO_URL_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getGraphDomain()}, 1));
    }

    @NotNull
    public static final String getInstagramDialogAuthority() {
        return String.format(DIALOG_AUTHORITY_FORMAT, Arrays.copyOf(new Object[]{FacebookSdk.getInstagramDomain()}, 1));
    }

    @Nullable
    public static final Bundle getQueryParamsForPlatformActivityIntentWebFallback(@NotNull String str, int i, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(str, "callId");
        String applicationSignature = FacebookSdk.getApplicationSignature(FacebookSdk.getApplicationContext());
        if (Utility.isNullOrEmpty(applicationSignature)) {
            return null;
        }
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(FALLBACK_DIALOG_PARAM_KEY_HASH, applicationSignature);
        DxDJysLV5r.putString("app_id", FacebookSdk.getApplicationId());
        DxDJysLV5r.putInt(FALLBACK_DIALOG_PARAM_VERSION, i);
        DxDJysLV5r.putString("display", "touch");
        Bundle bundle2 = new Bundle();
        bundle2.putString("action_id", str);
        try {
            JSONObject convertToJSON = BundleJSONConverter.convertToJSON(bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            JSONObject convertToJSON2 = BundleJSONConverter.convertToJSON(bundle);
            if (convertToJSON != null) {
                if (convertToJSON2 != null) {
                    DxDJysLV5r.putString(FALLBACK_DIALOG_PARAM_BRIDGE_ARGS, convertToJSON.toString());
                    DxDJysLV5r.putString(FALLBACK_DIALOG_PARAM_METHOD_ARGS, convertToJSON2.toString());
                    return DxDJysLV5r;
                }
            }
            return null;
        } catch (JSONException e) {
            Logger.Companion companion = Logger.Companion;
            LoggingBehavior loggingBehavior = LoggingBehavior.DEVELOPER_ERRORS;
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            companion.log(loggingBehavior, 6, str2, "Error creating Url -- " + e);
            return null;
        } catch (IllegalArgumentException e2) {
            Logger.Companion companion2 = Logger.Companion;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.DEVELOPER_ERRORS;
            String str3 = TAG;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            companion2.log(loggingBehavior2, 6, str3, "Error creating Url -- " + e2);
            return null;
        }
    }
}
