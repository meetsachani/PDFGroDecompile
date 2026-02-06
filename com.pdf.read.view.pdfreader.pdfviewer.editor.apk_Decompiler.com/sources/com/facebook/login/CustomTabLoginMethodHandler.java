package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessTokenSource;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookSdk;
import com.facebook.internal.CustomTab;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.InstagramCustomTab;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.login.LoginClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    private static final int API_EC_DIALOG_CANCEL = 4201;
    private static final int CHALLENGE_LENGTH = 20;
    @NotNull
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new Object();
    private static final int CUSTOM_TAB_REQUEST_CODE = 1;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String OAUTH_DIALOG = "oauth";
    public static boolean calledThroughLoggedOutAppSwitch;
    @Nullable
    private String currentPackage;
    @Nullable
    private String expectedChallenge;
    @NotNull
    private final String nameForLogging;
    @NotNull
    private final AccessTokenSource tokenSource;
    @NotNull
    private String validRedirectURI;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        C8255OooO0o0.OooOOO0(loginClient, "loginClient");
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.expectedChallenge = Utility.generateRandomString(20);
        calledThroughLoggedOutAppSwitch = false;
        this.validRedirectURI = CustomTabUtils.getValidRedirectURI(super.BsUTWEAMAI());
    }

    public final String BsUTWEAMAI() {
        return this.validRedirectURI;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onActivityResult(int r7, int r8, @org.jetbrains.annotations.Nullable android.content.Intent r9) {
        /*
            r6 = this;
            r0 = 0
            if (r9 == 0) goto L_0x0010
            java.lang.String r1 = com.facebook.CustomTabMainActivity.NO_ACTIVITY_EXCEPTION
            boolean r1 = r9.getBooleanExtra(r1, r0)
            if (r1 == 0) goto L_0x0010
            boolean r7 = super.onActivityResult(r7, r8, r9)
            return r7
        L_0x0010:
            r1 = 1
            if (r7 == r1) goto L_0x0018
            boolean r7 = super.onActivityResult(r7, r8, r9)
            return r7
        L_0x0018:
            com.facebook.login.LoginClient r7 = r6.getLoginClient()
            com.facebook.login.LoginClient$Request r7 = r7.getPendingRequest()
            if (r7 != 0) goto L_0x0023
            return r0
        L_0x0023:
            r2 = -1
            r3 = 0
            if (r8 != r2) goto L_0x0114
            if (r9 == 0) goto L_0x0030
            java.lang.String r8 = com.facebook.CustomTabMainActivity.EXTRA_URL
            java.lang.String r8 = r9.getStringExtra(r8)
            goto L_0x0031
        L_0x0030:
            r8 = r3
        L_0x0031:
            if (r8 == 0) goto L_0x0113
            java.lang.String r9 = "fbconnect://cct."
            boolean r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r8, r9, r0)
            if (r9 != 0) goto L_0x0045
            java.lang.String r9 = super.BsUTWEAMAI()
            boolean r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r8, r9, r0)
            if (r9 == 0) goto L_0x0113
        L_0x0045:
            android.net.Uri r8 = android.net.Uri.parse(r8)
            java.lang.String r9 = r8.getQuery()
            android.os.Bundle r9 = com.facebook.internal.Utility.parseUrlQueryString(r9)
            java.lang.String r8 = r8.getFragment()
            android.os.Bundle r8 = com.facebook.internal.Utility.parseUrlQueryString(r8)
            r9.putAll(r8)
            java.lang.String r8 = "state"
            java.lang.String r8 = r9.getString(r8)     // Catch:{ JSONException -> 0x0076 }
            if (r8 != 0) goto L_0x0065
            goto L_0x0076
        L_0x0065:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0076 }
            r4.<init>(r8)     // Catch:{ JSONException -> 0x0076 }
            java.lang.String r8 = "7_challenge"
            java.lang.String r8 = r4.getString(r8)     // Catch:{ JSONException -> 0x0076 }
            java.lang.String r4 = r6.expectedChallenge     // Catch:{ JSONException -> 0x0076 }
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r4)     // Catch:{ JSONException -> 0x0076 }
        L_0x0076:
            if (r0 != 0) goto L_0x0084
            com.facebook.FacebookException r8 = new com.facebook.FacebookException
            java.lang.String r9 = "Invalid state parameter"
            r8.<init>((java.lang.String) r9)
            super.onComplete(r7, r3, r8)
            goto L_0x0113
        L_0x0084:
            java.lang.String r8 = "error"
            java.lang.String r8 = r9.getString(r8)
            if (r8 != 0) goto L_0x0092
            java.lang.String r8 = "error_type"
            java.lang.String r8 = r9.getString(r8)
        L_0x0092:
            java.lang.String r0 = "error_msg"
            java.lang.String r0 = r9.getString(r0)
            if (r0 != 0) goto L_0x00a0
            java.lang.String r0 = "error_message"
            java.lang.String r0 = r9.getString(r0)
        L_0x00a0:
            if (r0 != 0) goto L_0x00a8
            java.lang.String r0 = "error_description"
            java.lang.String r0 = r9.getString(r0)
        L_0x00a8:
            java.lang.String r4 = "error_code"
            java.lang.String r4 = r9.getString(r4)
            if (r4 == 0) goto L_0x00b5
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x00b5 }
            goto L_0x00b6
        L_0x00b5:
            r4 = r2
        L_0x00b6:
            boolean r5 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r8)
            if (r5 == 0) goto L_0x00de
            boolean r5 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r0)
            if (r5 == 0) goto L_0x00de
            if (r4 != r2) goto L_0x00de
            java.lang.String r8 = "access_token"
            boolean r8 = r9.containsKey(r8)
            if (r8 == 0) goto L_0x00d0
            super.onComplete(r7, r9, r3)
            goto L_0x0113
        L_0x00d0:
            java.util.concurrent.Executor r8 = com.facebook.FacebookSdk.getExecutor()
            com.facebook.bolts.SJowARcXwM r0 = new com.facebook.bolts.SJowARcXwM
            r2 = 1
            r0.<init>(r6, r2, r7, r9)
            r8.execute(r0)
            goto L_0x0113
        L_0x00de:
            if (r8 == 0) goto L_0x00f9
            java.lang.String r9 = "access_denied"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L_0x00f0
            java.lang.String r9 = "OAuthAccessDeniedException"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x00f9
        L_0x00f0:
            com.facebook.FacebookOperationCanceledException r8 = new com.facebook.FacebookOperationCanceledException
            r8.<init>()
            super.onComplete(r7, r3, r8)
            goto L_0x0113
        L_0x00f9:
            r9 = 4201(0x1069, float:5.887E-42)
            if (r4 != r9) goto L_0x0106
            com.facebook.FacebookOperationCanceledException r8 = new com.facebook.FacebookOperationCanceledException
            r8.<init>()
            super.onComplete(r7, r3, r8)
            goto L_0x0113
        L_0x0106:
            com.facebook.FacebookRequestError r9 = new com.facebook.FacebookRequestError
            r9.<init>(r4, r8, r0)
            com.facebook.FacebookServiceException r8 = new com.facebook.FacebookServiceException
            r8.<init>(r9, r0)
            super.onComplete(r7, r3, r8)
        L_0x0113:
            return r1
        L_0x0114:
            com.facebook.FacebookOperationCanceledException r8 = new com.facebook.FacebookOperationCanceledException
            r8.<init>()
            super.onComplete(r7, r3, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.CustomTabLoginMethodHandler.onActivityResult(int, int, android.content.Intent):boolean");
    }

    public void putChallengeParam(@NotNull JSONObject jSONObject) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "param");
        jSONObject.put(LoginLogger.EVENT_PARAM_CHALLENGE, this.expectedChallenge);
    }

    public int tryAuthorize(@NotNull LoginClient.Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        LoginClient loginClient = getLoginClient();
        if (this.validRedirectURI.length() == 0) {
            return 0;
        }
        Bundle SJowARcXwM = SJowARcXwM(request);
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, BsUTWEAMAI());
        if (request.isInstagramLogin()) {
            SJowARcXwM.putString("app_id", request.getApplicationId());
        } else {
            SJowARcXwM.putString("client_id", request.getApplicationId());
        }
        SJowARcXwM.putString("e2e", LoginClient.Companion.getE2E());
        if (request.isInstagramLogin()) {
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, ServerProtocol.DIALOG_RESPONSE_TYPE_TOKEN_AND_SCOPES);
        } else {
            if (request.getPermissions().contains("openid")) {
                SJowARcXwM.putString("nonce", request.getNonce());
            }
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, ServerProtocol.DIALOG_RESPONSE_TYPE_ID_TOKEN_AND_SIGNED_REQUEST);
        }
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_CODE_CHALLENGE, request.getCodeChallenge());
        CodeChallengeMethod codeChallengeMethod = request.getCodeChallengeMethod();
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_CODE_CHALLENGE_METHOD, codeChallengeMethod != null ? codeChallengeMethod.name() : null);
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_RETURN_SCOPES, "true");
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_AUTH_TYPE, request.getAuthType());
        SJowARcXwM.putString("login_behavior", request.getLoginBehavior().name());
        SJowARcXwM.putString("sdk", "android-" + FacebookSdk.getSdkVersion());
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_SSO_DEVICE, "chrome_custom_tab");
        String str = "0";
        SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_CUSTOM_TABS_PREFETCHING, FacebookSdk.hasCustomTabsPrefetching ? "1" : str);
        if (request.isFamilyLogin()) {
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_FX_APP, request.getLoginTargetApp().toString());
        }
        if (request.shouldSkipAccountDeduplication()) {
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_SKIP_DEDUPE, "true");
        }
        if (request.getMessengerPageId() != null) {
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_MESSENGER_PAGE_ID, request.getMessengerPageId());
            if (request.getResetMessengerState()) {
                str = "1";
            }
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_RESET_MESSENGER_STATE, str);
        }
        if (calledThroughLoggedOutAppSwitch) {
            SJowARcXwM.putString(ServerProtocol.DIALOG_PARAM_CCT_OVER_LOGGED_OUT_APP_SWITCH, "1");
        }
        if (FacebookSdk.hasCustomTabsPrefetching) {
            if (request.isInstagramLogin()) {
                CustomTabPrefetchHelper.Companion.mayLaunchUrl(InstagramCustomTab.Companion.getURIForAction(OAUTH_DIALOG, SJowARcXwM));
            } else {
                CustomTabPrefetchHelper.Companion.mayLaunchUrl(CustomTab.Companion.getURIForAction(OAUTH_DIALOG, SJowARcXwM));
            }
        }
        FragmentActivity activity = loginClient.getActivity();
        if (activity == null) {
            return 0;
        }
        Intent intent = new Intent(activity, CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.EXTRA_ACTION, OAUTH_DIALOG);
        intent.putExtra(CustomTabMainActivity.EXTRA_PARAMS, SJowARcXwM);
        String str2 = CustomTabMainActivity.EXTRA_CHROME_PACKAGE;
        String str3 = this.currentPackage;
        if (str3 == null) {
            str3 = CustomTabUtils.getChromePackage();
            this.currentPackage = str3;
        }
        intent.putExtra(str2, str3);
        intent.putExtra(CustomTabMainActivity.EXTRA_TARGET_APP, request.getLoginTargetApp().toString());
        Fragment fragment = loginClient.getFragment();
        if (fragment != null) {
            fragment.startActivityForResult(intent, 1);
        }
        return 1;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.expectedChallenge);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "source");
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.expectedChallenge = parcel.readString();
        this.validRedirectURI = CustomTabUtils.getValidRedirectURI(super.BsUTWEAMAI());
    }
}
