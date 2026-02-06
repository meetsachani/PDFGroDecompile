package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdk;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.Utility;
import com.facebook.login.LoginClient;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class LoginMethodHandler implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String NO_SIGNED_REQUEST_ERROR_MESSAGE = "Authorization response does not contain the signed_request";
    @NotNull
    public static final String NO_USER_ID_ERROR_MESSAGE = "Failed to retrieve user_id from signed_request";
    @NotNull
    public static final String USER_CANCELED_LOG_IN_ERROR_MESSAGE = "User canceled log in.";
    public LoginClient loginClient;
    @Nullable
    private Map<String, String> methodLoggingExtras;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @Nullable
        public final AccessToken createAccessTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) {
            String string;
            Bundle bundle2 = bundle;
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            C8255OooO0o0.OooOOO0(str, "applicationId");
            Date bundleLongAsDate = Utility.getBundleLongAsDate(bundle, NativeProtocol.EXTRA_EXPIRES_SECONDS_SINCE_EPOCH, new Date(0));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(NativeProtocol.EXTRA_PERMISSIONS);
            String string2 = bundle.getString(NativeProtocol.EXTRA_ACCESS_TOKEN);
            Date bundleLongAsDate2 = Utility.getBundleLongAsDate(bundle, NativeProtocol.EXTRA_DATA_ACCESS_EXPIRATION_TIME, new Date(0));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString(NativeProtocol.EXTRA_USER_ID)) == null || string.length() == 0) {
                return null;
            }
            return new AccessToken(string2, str, string, stringArrayList, (Collection<String>) null, (Collection<String>) null, accessTokenSource, bundleLongAsDate, new Date(), bundleLongAsDate2, bundle.getString("graph_domain"));
        }

        @Nullable
        public final AccessToken createAccessTokenFromWebBundle(@Nullable Collection<String> collection, @NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) throws FacebookException {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Bundle bundle2 = bundle;
            C8255OooO0o0.OooOOO0(bundle2, "bundle");
            C8255OooO0o0.OooOOO0(str, "applicationId");
            Date bundleLongAsDate = Utility.getBundleLongAsDate(bundle2, AccessToken.EXPIRES_IN_KEY, new Date());
            String string = bundle2.getString("access_token");
            if (string == null) {
                return null;
            }
            Date bundleLongAsDate2 = Utility.getBundleLongAsDate(bundle2, AccessToken.DATA_ACCESS_EXPIRATION_TIME, new Date(0));
            String string2 = bundle2.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                arrayList = collection;
            } else {
                String[] strArr = (String[]) OooOO0.o0000OO(string2, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList = OooOO0O.ooOO(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle2.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayList2 = null;
            } else {
                String[] strArr2 = (String[]) OooOO0.o0000OO(string3, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList2 = OooOO0O.ooOO(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle2.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayList3 = null;
            } else {
                String[] strArr3 = (String[]) OooOO0.o0000OO(string4, new String[]{","}, 0, 6).toArray(new String[0]);
                arrayList3 = OooOO0O.ooOO(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (Utility.isNullOrEmpty(string)) {
                return null;
            }
            return new AccessToken(string, str, getUserIDFromSignedRequest(bundle2.getString("signed_request")), arrayList, arrayList2, arrayList3, accessTokenSource, bundleLongAsDate, new Date(), bundleLongAsDate2, bundle2.getString("graph_domain"));
        }

        @Nullable
        public final AuthenticationToken createAuthenticationTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            String string = bundle.getString(NativeProtocol.EXTRA_AUTHENTICATION_TOKEN);
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e) {
                throw new FacebookException(e.getMessage());
            }
        }

        @Nullable
        public final AuthenticationToken createAuthenticationTokenFromWebBundle(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
            C8255OooO0o0.OooOOO0(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, str);
            } catch (Exception e) {
                throw new FacebookException(e.getMessage(), (Throwable) e);
            }
        }

        @NotNull
        public final String getUserIDFromSignedRequest(@Nullable String str) throws FacebookException {
            if (str == null || str.length() == 0) {
                throw new FacebookException(LoginMethodHandler.NO_SIGNED_REQUEST_ERROR_MESSAGE);
            }
            try {
                String[] strArr = (String[]) OooOO0.o0000OO(str, new String[]{"."}, 0, 6).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] decode = Base64.decode(strArr[1], 0);
                    C8255OooO0o0.OooOO0o(decode, "data");
                    String string = new JSONObject(new String(decode, eyd3OXAZgV.HISPj7KHQ7)).getString("user_id");
                    C8255OooO0o0.OooOO0o(string, "jsonObject.getString(\"user_id\")");
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new FacebookException(LoginMethodHandler.NO_USER_ID_ERROR_MESSAGE);
        }
    }

    public LoginMethodHandler(@NotNull LoginClient loginClient2) {
        C8255OooO0o0.OooOOO0(loginClient2, "loginClient");
        setLoginClient(loginClient2);
    }

    @Nullable
    public static final AccessToken createAccessTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) {
        return Companion.createAccessTokenFromNativeLogin(bundle, accessTokenSource, str);
    }

    @Nullable
    public static final AccessToken createAccessTokenFromWebBundle(@Nullable Collection<String> collection, @NotNull Bundle bundle, @Nullable AccessTokenSource accessTokenSource, @NotNull String str) throws FacebookException {
        return Companion.createAccessTokenFromWebBundle(collection, bundle, accessTokenSource, str);
    }

    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromNativeLogin(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        return Companion.createAuthenticationTokenFromNativeLogin(bundle, str);
    }

    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromWebBundle(@NotNull Bundle bundle, @Nullable String str) throws FacebookException {
        return Companion.createAuthenticationTokenFromWebBundle(bundle, str);
    }

    @NotNull
    public static final String getUserIDFromSignedRequest(@Nullable String str) throws FacebookException {
        return Companion.getUserIDFromSignedRequest(str);
    }

    public String BsUTWEAMAI() {
        return "fb" + FacebookSdk.getApplicationId() + "://authorize/";
    }

    public final void HISPj7KHQ7(String str, String str2) {
        if (this.methodLoggingExtras == null) {
            this.methodLoggingExtras = new HashMap();
        }
        Map<String, String> map = this.methodLoggingExtras;
        if (map != null) {
            String put = map.put(str, str2 != null ? str2.toString() : null);
        }
    }

    public final void R7N8DF4OVS(String str) {
        String str2;
        LoginClient.Request pendingRequest = getLoginClient().getPendingRequest();
        if (pendingRequest == null || (str2 = pendingRequest.getApplicationId()) == null) {
            str2 = FacebookSdk.getApplicationId();
        }
        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(getLoginClient().getActivity(), str2);
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(AnalyticsEvents.PARAMETER_WEB_LOGIN_E2E, str);
        DxDJysLV5r.putLong(AnalyticsEvents.PARAMETER_WEB_LOGIN_SWITCHBACK_TIME, System.currentTimeMillis());
        DxDJysLV5r.putString("app_id", str2);
        internalAppEventsLogger.logEventImplicitly(AnalyticsEvents.EVENT_WEB_LOGIN_COMPLETE, (Double) null, DxDJysLV5r);
    }

    public final void cWbN6pumKk(LoginClient.Request request, Bundle bundle) {
        String string = bundle.getString("code");
        if (!Utility.isNullOrEmpty(string)) {
            if (string != null) {
                String BsUTWEAMAI = BsUTWEAMAI();
                String codeVerifier = request.getCodeVerifier();
                if (codeVerifier == null) {
                    codeVerifier = "";
                }
                GraphRequest createCodeExchangeRequest = PKCEUtil.createCodeExchangeRequest(string, BsUTWEAMAI, codeVerifier);
                if (createCodeExchangeRequest != null) {
                    GraphResponse executeAndWait = createCodeExchangeRequest.executeAndWait();
                    FacebookRequestError error = executeAndWait.getError();
                    if (error == null) {
                        try {
                            JSONObject jSONObject = executeAndWait.getJSONObject();
                            String string2 = jSONObject != null ? jSONObject.getString("access_token") : null;
                            if (jSONObject == null || Utility.isNullOrEmpty(string2)) {
                                throw new FacebookException("No access token found from result");
                            }
                            bundle.putString("access_token", string2);
                            if (jSONObject.has("id_token")) {
                                bundle.putString("id_token", jSONObject.getString("id_token"));
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            throw new FacebookException("Fail to process code exchange response: " + e.getMessage());
                        }
                    } else {
                        throw new FacebookServiceException(error, error.getErrorMessage());
                    }
                }
            }
            throw new FacebookException("Failed to create code exchange request");
        }
        throw new FacebookException("No code param found from the request");
    }

    public void cancel() {
    }

    public final String eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(LoginLogger.EVENT_PARAM_AUTH_LOGGER_ID, str);
            jSONObject.put(LoginLogger.EVENT_PARAM_METHOD, getNameForLogging());
            putChallengeParam(jSONObject);
        } catch (JSONException e) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e.getMessage());
        }
        String jSONObject2 = jSONObject.toString();
        C8255OooO0o0.OooOO0o(jSONObject2, "param.toString()");
        return jSONObject2;
    }

    @NotNull
    public final LoginClient getLoginClient() {
        LoginClient loginClient2 = this.loginClient;
        if (loginClient2 != null) {
            return loginClient2;
        }
        C8255OooO0o0.Ooooo00("loginClient");
        throw null;
    }

    @Nullable
    public final Map<String, String> getMethodLoggingExtras() {
        return this.methodLoggingExtras;
    }

    @NotNull
    public abstract String getNameForLogging();

    public boolean needsInternetPermission() {
        return false;
    }

    public boolean onActivityResult(int i, int i2, @Nullable Intent intent) {
        return false;
    }

    public void putChallengeParam(@NotNull JSONObject jSONObject) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "param");
    }

    public final void setLoginClient(@NotNull LoginClient loginClient2) {
        C8255OooO0o0.OooOOO0(loginClient2, "<set-?>");
        this.loginClient = loginClient2;
    }

    public final void setMethodLoggingExtras(@Nullable Map<String, String> map) {
        this.methodLoggingExtras = map;
    }

    public boolean shouldKeepTrackOfMultipleIntents() {
        return false;
    }

    public abstract int tryAuthorize(@NotNull LoginClient.Request request);

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        Utility.writeStringMapToParcel(parcel, this.methodLoggingExtras);
    }

    public LoginMethodHandler(Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        Map<String, String> readStringMapFromParcel = Utility.readStringMapFromParcel(parcel);
        this.methodLoggingExtras = readStringMapFromParcel != null ? HISPj7KHQ7.OooO0o(readStringMapFromParcel) : null;
    }
}
