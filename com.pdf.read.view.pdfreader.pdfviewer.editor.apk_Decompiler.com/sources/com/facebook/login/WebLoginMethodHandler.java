package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdk;
import com.facebook.FacebookServiceException;
import com.facebook.internal.Utility;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class WebLoginMethodHandler extends LoginMethodHandler {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_STORE = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY";
    @NotNull
    private static final String WEB_VIEW_AUTH_HANDLER_TOKEN_KEY = "TOKEN";
    @Nullable
    private String e2e;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        C8255OooO0o0.OooOOO0(loginClient, "loginClient");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle SJowARcXwM(com.facebook.login.LoginClient.Request r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Set r1 = r8.getPermissions()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = com.facebook.internal.Utility.isNullOrEmpty((java.util.Collection<?>) r1)
            if (r1 != 0) goto L_0x002a
            java.util.Set r1 = r8.getPermissions()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            java.lang.String r2 = "scope"
            r0.putString(r2, r1)
            r7.HISPj7KHQ7(r2, r1)
        L_0x002a:
            com.facebook.login.DefaultAudience r1 = r8.getDefaultAudience()
            if (r1 != 0) goto L_0x0032
            com.facebook.login.DefaultAudience r1 = com.facebook.login.DefaultAudience.NONE
        L_0x0032:
            java.lang.String r2 = "default_audience"
            java.lang.String r1 = r1.getNativeProtocolAudience()
            r0.putString(r2, r1)
            java.lang.String r8 = r8.getAuthId()
            java.lang.String r8 = r7.eyd3OXAZgV(r8)
            java.lang.String r1 = "state"
            r0.putString(r1, r8)
            com.facebook.AccessToken$Companion r8 = com.facebook.AccessToken.Companion
            com.facebook.AccessToken r8 = r8.getCurrentAccessToken()
            if (r8 == 0) goto L_0x0055
            java.lang.String r8 = r8.getToken()
            goto L_0x0056
        L_0x0055:
            r8 = 0
        L_0x0056:
            java.lang.String r1 = "0"
            java.lang.String r2 = "1"
            java.lang.String r3 = "access_token"
            if (r8 == 0) goto L_0x0089
            com.facebook.login.LoginClient r4 = r7.getLoginClient()
            androidx.fragment.app.FragmentActivity r4 = r4.getActivity()
            if (r4 == 0) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            android.content.Context r4 = com.facebook.FacebookSdk.getApplicationContext()
        L_0x006d:
            java.lang.String r5 = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY"
            r6 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r6)
            java.lang.String r5 = "TOKEN"
            java.lang.String r6 = ""
            java.lang.String r4 = r4.getString(r5, r6)
            boolean r4 = r8.equals(r4)
            if (r4 == 0) goto L_0x0089
            r0.putString(r3, r8)
            r7.HISPj7KHQ7(r3, r2)
            goto L_0x0099
        L_0x0089:
            com.facebook.login.LoginClient r8 = r7.getLoginClient()
            androidx.fragment.app.FragmentActivity r8 = r8.getActivity()
            if (r8 == 0) goto L_0x0096
            com.facebook.internal.Utility.clearFacebookCookies(r8)
        L_0x0096:
            r7.HISPj7KHQ7(r3, r1)
        L_0x0099:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = java.lang.String.valueOf(r3)
            java.lang.String r3 = "cbt"
            r0.putString(r3, r8)
            boolean r8 = com.facebook.FacebookSdk.getAutoLogAppEventsEnabled()
            if (r8 == 0) goto L_0x00ad
            r1 = r2
        L_0x00ad:
            java.lang.String r8 = "ies"
            r0.putString(r8, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.WebLoginMethodHandler.SJowARcXwM(com.facebook.login.LoginClient$Request):android.os.Bundle");
    }

    @NotNull
    public abstract AccessTokenSource getTokenSource();

    public void onComplete(@NotNull LoginClient.Request request, @Nullable Bundle bundle, @Nullable FacebookException facebookException) {
        LoginClient.Result result;
        String str;
        C8255OooO0o0.OooOOO0(request, "request");
        LoginClient loginClient = getLoginClient();
        this.e2e = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.e2e = bundle.getString("e2e");
            }
            try {
                LoginMethodHandler.Companion companion = LoginMethodHandler.Companion;
                AccessToken createAccessTokenFromWebBundle = companion.createAccessTokenFromWebBundle(request.getPermissions(), bundle, getTokenSource(), request.getApplicationId());
                result = LoginClient.Result.Companion.createCompositeTokenResult(loginClient.getPendingRequest(), createAccessTokenFromWebBundle, companion.createAuthenticationTokenFromWebBundle(bundle, request.getNonce()));
                if (loginClient.getActivity() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClient.getActivity()).sync();
                    } catch (Exception unused) {
                    }
                    if (createAccessTokenFromWebBundle != null) {
                        String token = createAccessTokenFromWebBundle.getToken();
                        Context activity = getLoginClient().getActivity();
                        if (activity == null) {
                            activity = FacebookSdk.getApplicationContext();
                        }
                        activity.getSharedPreferences(WEB_VIEW_AUTH_HANDLER_STORE, 0).edit().putString(WEB_VIEW_AUTH_HANDLER_TOKEN_KEY, token).apply();
                    }
                }
            } catch (FacebookException e) {
                result = LoginClient.Result.Companion.createErrorResult$default(LoginClient.Result.Companion, loginClient.getPendingRequest(), (String) null, e.getMessage(), (String) null, 8, (Object) null);
            }
        } else if (facebookException instanceof FacebookOperationCanceledException) {
            result = LoginClient.Result.Companion.createCancelResult(loginClient.getPendingRequest(), LoginMethodHandler.USER_CANCELED_LOG_IN_ERROR_MESSAGE);
        } else {
            this.e2e = null;
            String message = facebookException != null ? facebookException.getMessage() : null;
            if (facebookException instanceof FacebookServiceException) {
                FacebookRequestError requestError = ((FacebookServiceException) facebookException).getRequestError();
                str = String.valueOf(requestError.getErrorCode());
                message = requestError.toString();
            } else {
                str = null;
            }
            result = LoginClient.Result.Companion.createErrorResult(loginClient.getPendingRequest(), (String) null, message, str);
        }
        if (!Utility.isNullOrEmpty(this.e2e)) {
            R7N8DF4OVS(this.e2e);
        }
        loginClient.completeAndValidate(result);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "source");
    }
}
