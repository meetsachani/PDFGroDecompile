package com.facebook.login;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.cWbN6pumKk;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.GraphRequestAsyncTask;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.Wja3o2vx62;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.common.R;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.login.LoginClient;
import com.ironsource.qt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DeviceAuthDialog extends cWbN6pumKk {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final String DEVICE_LOGIN_ENDPOINT = "device/login";
    /* access modifiers changed from: private */
    @NotNull
    public static final String DEVICE_LOGIN_STATUS_ENDPOINT = "device/login_status";
    private static final int LOGIN_ERROR_SUBCODE_AUTHORIZATION_DECLINED = 1349173;
    /* access modifiers changed from: private */
    public static final int LOGIN_ERROR_SUBCODE_AUTHORIZATION_PENDING = 1349174;
    private static final int LOGIN_ERROR_SUBCODE_CODE_EXPIRED = 1349152;
    private static final int LOGIN_ERROR_SUBCODE_EXCESSIVE_POLLING = 1349172;
    @NotNull
    private static final String REQUEST_STATE_KEY = "request_state";
    @NotNull
    private final AtomicBoolean completed = new AtomicBoolean();
    private TextView confirmationCode;
    @Nullable
    private volatile GraphRequestAsyncTask currentGraphRequestPoll;
    @Nullable
    private volatile RequestState currentRequestState;
    @Nullable
    private DeviceAuthMethodHandler deviceAuthMethodHandler;
    private TextView instructions;
    private boolean isBeingDestroyed;
    private boolean isRetry;
    private View progressBar;
    @Nullable
    private LoginClient.Request request;
    @Nullable
    private volatile ScheduledFuture<?> scheduledPoll;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final DxDJysLV5r access$handlePermissionResponse(Companion companion, JSONObject jSONObject) {
            String optString;
            companion.getClass();
            JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                String optString2 = optJSONObject.optString("permission");
                C8255OooO0o0.OooOO0o(optString2, "permission");
                if (!(optString2.length() == 0 || optString2.equals("installed") || (optString = optJSONObject.optString("status")) == null)) {
                    int hashCode = optString.hashCode();
                    if (hashCode != -1309235419) {
                        if (hashCode != 280295099) {
                            if (hashCode == 568196142 && optString.equals("declined")) {
                                arrayList2.add(optString2);
                            }
                        } else if (optString.equals("granted")) {
                            arrayList.add(optString2);
                        }
                    } else if (optString.equals("expired")) {
                        arrayList3.add(optString2);
                    }
                }
            }
            return new DxDJysLV5r(arrayList, arrayList2, arrayList3);
        }

        public static /* synthetic */ void getDEVICE_LOGIN_ENDPOINT$facebook_common_release$annotations() {
        }

        public static /* synthetic */ void getDEVICE_LOGIN_STATUS_ENDPOINT$facebook_common_release$annotations() {
        }

        public static /* synthetic */ void getLOGIN_ERROR_SUBCODE_AUTHORIZATION_PENDING$facebook_common_release$annotations() {
        }

        @NotNull
        public final String getDEVICE_LOGIN_ENDPOINT$facebook_common_release() {
            return DeviceAuthDialog.DEVICE_LOGIN_ENDPOINT;
        }

        @NotNull
        public final String getDEVICE_LOGIN_STATUS_ENDPOINT$facebook_common_release() {
            return DeviceAuthDialog.DEVICE_LOGIN_STATUS_ENDPOINT;
        }

        public final int getLOGIN_ERROR_SUBCODE_AUTHORIZATION_PENDING$facebook_common_release() {
            return DeviceAuthDialog.LOGIN_ERROR_SUBCODE_AUTHORIZATION_PENDING;
        }
    }

    public static final class RequestState implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<RequestState> CREATOR = new Object();
        @Nullable
        private String authorizationUri;
        private long interval;
        private long lastPoll;
        @Nullable
        private String requestCode;
        @Nullable
        private String userCode;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }
        }

        /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable$Creator<com.facebook.login.DeviceAuthDialog$RequestState>, java.lang.Object] */
        static {
            new Companion((C8263OyIbF7L6XB) null);
        }

        public RequestState(Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            this.authorizationUri = parcel.readString();
            this.userCode = parcel.readString();
            this.requestCode = parcel.readString();
            this.interval = parcel.readLong();
            this.lastPoll = parcel.readLong();
        }

        public final String BsUTWEAMAI() {
            return this.requestCode;
        }

        public final String HISPj7KHQ7() {
            return this.authorizationUri;
        }

        public final void OooO00o(String str) {
            this.userCode = str;
            this.authorizationUri = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{str}, 1));
        }

        public final boolean OooO0OO() {
            return this.lastPoll != 0 && (OooOOO0.Wja3o2vx62() - this.lastPoll) - (this.interval * 1000) < 0;
        }

        public final void OyIbF7L6XB(String str) {
            this.requestCode = str;
        }

        public final String R7N8DF4OVS() {
            return this.userCode;
        }

        public final void SJowARcXwM(long j) {
            this.lastPoll = j;
        }

        public final void cWbN6pumKk(long j) {
            this.interval = j;
        }

        public final int describeContents() {
            return 0;
        }

        public final long eyd3OXAZgV() {
            return this.interval;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            C8255OooO0o0.OooOOO0(parcel, "dest");
            parcel.writeString(this.authorizationUri);
            parcel.writeString(this.userCode);
            parcel.writeString(this.requestCode);
            parcel.writeLong(this.interval);
            parcel.writeLong(this.lastPoll);
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, com.facebook.login.DeviceAuthDialog$RequestState] */
    public static void BsUTWEAMAI(DeviceAuthDialog deviceAuthDialog, GraphResponse graphResponse) {
        FacebookException facebookException;
        C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        if (!deviceAuthDialog.isBeingDestroyed) {
            if (graphResponse.getError() != null) {
                FacebookRequestError error = graphResponse.getError();
                if (error == null || (facebookException = error.getException()) == null) {
                    facebookException = new FacebookException();
                }
                deviceAuthDialog.OooO0OO(facebookException);
                return;
            }
            JSONObject jSONObject = graphResponse.getJSONObject();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            ? obj = new Object();
            try {
                obj.OooO00o(jSONObject.getString("user_code"));
                obj.OyIbF7L6XB(jSONObject.getString("code"));
                obj.cWbN6pumKk(jSONObject.getLong("interval"));
                deviceAuthDialog.OooO0oO(obj);
            } catch (JSONException e) {
                deviceAuthDialog.OooO0OO(new FacebookException((Throwable) e));
            }
        }
    }

    public static void R7N8DF4OVS(DeviceAuthDialog deviceAuthDialog) {
        C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
        View OooO00o = deviceAuthDialog.OooO00o(false);
        Dialog dialog = deviceAuthDialog.getDialog();
        if (dialog != null) {
            dialog.setContentView(OooO00o);
        }
        LoginClient.Request request2 = deviceAuthDialog.request;
        if (request2 != null) {
            deviceAuthDialog.startLogin(request2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006d, code lost:
        r1 = r1.getSmartLoginOptions();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void SJowARcXwM(com.facebook.login.DeviceAuthDialog r13, java.lang.String r14, java.util.Date r15, java.util.Date r16, com.facebook.GraphResponse r17) {
        /*
            r8 = r13
            java.lang.String r0 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "response"
            r1 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.completed
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0017
            goto L_0x010b
        L_0x0017:
            com.facebook.FacebookRequestError r0 = r17.getError()
            if (r0 == 0) goto L_0x002d
            com.facebook.FacebookException r0 = r0.getException()
            if (r0 != 0) goto L_0x0028
            com.facebook.FacebookException r0 = new com.facebook.FacebookException
            r0.<init>()
        L_0x0028:
            r13.OooO0OO(r0)
            goto L_0x010b
        L_0x002d:
            org.json.JSONObject r0 = r17.getJSONObject()     // Catch:{ JSONException -> 0x0039 }
            if (r0 != 0) goto L_0x003c
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0039 }
            r0.<init>()     // Catch:{ JSONException -> 0x0039 }
            goto L_0x003c
        L_0x0039:
            r0 = move-exception
            goto L_0x0103
        L_0x003c:
            java.lang.String r1 = "id"
            java.lang.String r3 = r0.getString(r1)     // Catch:{ JSONException -> 0x0039 }
            java.lang.String r1 = "jsonObject.getString(\"id\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r1)     // Catch:{ JSONException -> 0x0039 }
            com.facebook.login.DeviceAuthDialog$Companion r1 = Companion     // Catch:{ JSONException -> 0x0039 }
            com.facebook.login.DxDJysLV5r r4 = com.facebook.login.DeviceAuthDialog.Companion.access$handlePermissionResponse(r1, r0)     // Catch:{ JSONException -> 0x0039 }
            java.lang.String r1 = "name"
            java.lang.String r0 = r0.getString(r1)     // Catch:{ JSONException -> 0x0039 }
            java.lang.String r1 = "jsonObject.getString(\"name\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ JSONException -> 0x0039 }
            com.facebook.login.DeviceAuthDialog$RequestState r1 = r8.currentRequestState
            if (r1 == 0) goto L_0x0063
            java.lang.String r1 = r1.R7N8DF4OVS()
            com.facebook.devicerequests.internal.DeviceRequestsHelper.cleanUpAdvertisementService(r1)
        L_0x0063:
            java.lang.String r1 = com.facebook.FacebookSdk.getApplicationId()
            com.facebook.internal.FetchedAppSettings r1 = com.facebook.internal.FetchedAppSettingsManager.getAppSettingsWithoutQuery(r1)
            if (r1 == 0) goto L_0x007e
            java.util.EnumSet r1 = r1.getSmartLoginOptions()
            if (r1 == 0) goto L_0x007e
            com.facebook.internal.SmartLoginOption r2 = com.facebook.internal.SmartLoginOption.RequireConfirm
            boolean r1 = r1.contains(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L_0x007f
        L_0x007e:
            r1 = 0
        L_0x007f:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x00f8
            boolean r1 = r8.isRetry
            if (r1 != 0) goto L_0x00f8
            r1 = 1
            r8.isRetry = r1
            android.content.res.Resources r2 = r13.getResources()
            int r5 = com.facebook.common.R.string.com_facebook_smart_login_confirmation_title
            java.lang.String r2 = r2.getString(r5)
            java.lang.String r5 = "resources.getString(R.st…login_confirmation_title)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            android.content.res.Resources r5 = r13.getResources()
            int r6 = com.facebook.common.R.string.com_facebook_smart_login_confirmation_continue_as
            java.lang.String r5 = r5.getString(r6)
            java.lang.String r6 = "resources.getString(R.st…confirmation_continue_as)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            android.content.res.Resources r6 = r13.getResources()
            int r7 = com.facebook.common.R.string.com_facebook_smart_login_confirmation_cancel
            java.lang.String r9 = r6.getString(r7)
            java.lang.String r6 = "resources.getString(R.st…ogin_confirmation_cancel)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = java.lang.String.format(r5, r0)
            android.app.AlertDialog$Builder r10 = new android.app.AlertDialog$Builder
            android.content.Context r5 = r13.getContext()
            r10.<init>(r5)
            android.app.AlertDialog$Builder r2 = r10.setMessage(r2)
            android.app.AlertDialog$Builder r11 = r2.setCancelable(r1)
            com.facebook.login.Wja3o2vx62 r12 = new com.facebook.login.Wja3o2vx62
            r1 = r12
            r2 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7)
            android.app.AlertDialog$Builder r0 = r11.setNegativeButton(r0, r12)
            com.facebook.login.eyd3OXAZgV r1 = new com.facebook.login.eyd3OXAZgV
            r2 = 0
            r1.<init>(r13, r2)
            r0.setPositiveButton(r9, r1)
            android.app.AlertDialog r0 = r10.create()
            r0.show()
            goto L_0x010b
        L_0x00f8:
            r1 = r13
            r2 = r3
            r3 = r4
            r4 = r14
            r5 = r15
            r6 = r16
            r1.OyIbF7L6XB(r2, r3, r4, r5, r6)
            goto L_0x010b
        L_0x0103:
            com.facebook.FacebookException r1 = new com.facebook.FacebookException
            r1.<init>((java.lang.Throwable) r0)
            r13.OooO0OO(r1)
        L_0x010b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.DeviceAuthDialog.SJowARcXwM(com.facebook.login.DeviceAuthDialog, java.lang.String, java.util.Date, java.util.Date, com.facebook.GraphResponse):void");
    }

    public static void cWbN6pumKk(DeviceAuthDialog deviceAuthDialog, GraphResponse graphResponse) {
        FacebookException facebookException;
        C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
        if (!deviceAuthDialog.completed.get()) {
            FacebookRequestError error = graphResponse.getError();
            if (error != null) {
                int subErrorCode = error.getSubErrorCode();
                if (subErrorCode == LOGIN_ERROR_SUBCODE_AUTHORIZATION_PENDING || subErrorCode == LOGIN_ERROR_SUBCODE_EXCESSIVE_POLLING) {
                    deviceAuthDialog.OooO0o();
                } else if (subErrorCode == LOGIN_ERROR_SUBCODE_CODE_EXPIRED) {
                    RequestState requestState = deviceAuthDialog.currentRequestState;
                    if (requestState != null) {
                        DeviceRequestsHelper.cleanUpAdvertisementService(requestState.R7N8DF4OVS());
                    }
                    LoginClient.Request request2 = deviceAuthDialog.request;
                    if (request2 != null) {
                        deviceAuthDialog.startLogin(request2);
                    } else {
                        deviceAuthDialog.OooO0O0();
                    }
                } else if (subErrorCode == LOGIN_ERROR_SUBCODE_AUTHORIZATION_DECLINED) {
                    deviceAuthDialog.OooO0O0();
                } else {
                    FacebookRequestError error2 = graphResponse.getError();
                    if (error2 == null || (facebookException = error2.getException()) == null) {
                        facebookException = new FacebookException();
                    }
                    deviceAuthDialog.OooO0OO(facebookException);
                }
            } else {
                try {
                    JSONObject jSONObject = graphResponse.getJSONObject();
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    String string = jSONObject.getString("access_token");
                    C8255OooO0o0.OooOO0o(string, "resultObject.getString(\"access_token\")");
                    deviceAuthDialog.OooO0Oo(string, jSONObject.getLong(AccessToken.EXPIRES_IN_KEY), Long.valueOf(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME)));
                } catch (JSONException e) {
                    deviceAuthDialog.OooO0OO(new FacebookException((Throwable) e));
                }
            }
        }
    }

    public final View OooO00o(boolean z) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        C8255OooO0o0.OooOO0o(layoutInflater, "requireActivity().layoutInflater");
        View inflate = layoutInflater.inflate(z ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        C8255OooO0o0.OooOO0o(inflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View findViewById = inflate.findViewById(R.id.progress_bar);
        C8255OooO0o0.OooOO0o(findViewById, "view.findViewById(R.id.progress_bar)");
        this.progressBar = findViewById;
        View findViewById2 = inflate.findViewById(R.id.confirmation_code);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.confirmationCode = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.cancel_button);
        C8255OooO0o0.OooOO0O(findViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) findViewById3).setOnClickListener(new com.facebook.cWbN6pumKk(this, 2));
        View findViewById4 = inflate.findViewById(R.id.com_facebook_device_auth_instructions);
        C8255OooO0o0.OooOO0O(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById4;
        this.instructions = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return inflate;
    }

    public final void OooO0O0() {
        if (this.completed.compareAndSet(false, true)) {
            RequestState requestState = this.currentRequestState;
            if (requestState != null) {
                DeviceRequestsHelper.cleanUpAdvertisementService(requestState.R7N8DF4OVS());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler2 = this.deviceAuthMethodHandler;
            if (deviceAuthMethodHandler2 != null) {
                deviceAuthMethodHandler2.onCancel();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void OooO0OO(FacebookException facebookException) {
        if (this.completed.compareAndSet(false, true)) {
            RequestState requestState = this.currentRequestState;
            if (requestState != null) {
                DeviceRequestsHelper.cleanUpAdvertisementService(requestState.R7N8DF4OVS());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler2 = this.deviceAuthMethodHandler;
            if (deviceAuthMethodHandler2 != null) {
                deviceAuthMethodHandler2.onError(facebookException);
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void OooO0Oo(String str, long j, Long l) {
        Date date;
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r(GraphRequest.FIELDS_PARAM, "id,permissions,name");
        Date date2 = null;
        if (j != 0) {
            date = new Date((j * 1000) + OooOOO0.Wja3o2vx62());
        } else {
            date = null;
        }
        if (l.longValue() != 0) {
            date2 = new Date(l.longValue() * 1000);
        }
        GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest(new AccessToken(str, FacebookSdk.getApplicationId(), "0", (Collection) null, (Collection) null, (Collection) null, (AccessTokenSource) null, date, (Date) null, date2, (String) null, 1024, (C8263OyIbF7L6XB) null), TournamentShareDialogURIBuilder.f4084me, new Wja3o2vx62(this, str, date, date2, 2));
        newGraphPathRequest.setHttpMethod(HttpMethod.GET);
        newGraphPathRequest.setParameters(DxDJysLV5r);
        newGraphPathRequest.executeAsync();
    }

    public final void OooO0o() {
        RequestState requestState = this.currentRequestState;
        Long valueOf = requestState != null ? Long.valueOf(requestState.eyd3OXAZgV()) : null;
        if (valueOf != null) {
            this.scheduledPoll = DeviceAuthMethodHandler.Companion.getBackgroundExecutor().schedule(new DxDJysLV5r(this, 9), valueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    public final void OooO0o0() {
        RequestState requestState = this.currentRequestState;
        if (requestState != null) {
            requestState.SJowARcXwM(OooOOO0.Wja3o2vx62());
        }
        Bundle bundle = new Bundle();
        RequestState requestState2 = this.currentRequestState;
        bundle.putString("code", requestState2 != null ? requestState2.BsUTWEAMAI() : null);
        bundle.putString("access_token", getApplicationAccessToken());
        this.currentGraphRequestPoll = GraphRequest.Companion.newPostRequestWithBundle((AccessToken) null, DEVICE_LOGIN_STATUS_ENDPOINT, bundle, new HISPj7KHQ7(this, 0)).executeAsync();
    }

    public final void OooO0oO(RequestState requestState) {
        this.currentRequestState = requestState;
        TextView textView = this.confirmationCode;
        if (textView != null) {
            textView.setText(requestState.R7N8DF4OVS());
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), DeviceRequestsHelper.generateQRCode(requestState.HISPj7KHQ7()));
            TextView textView2 = this.instructions;
            if (textView2 != null) {
                textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
                TextView textView3 = this.confirmationCode;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                    View view = this.progressBar;
                    if (view != null) {
                        view.setVisibility(8);
                        if (!this.isRetry && DeviceRequestsHelper.startAdvertisementService(requestState.R7N8DF4OVS())) {
                            new InternalAppEventsLogger(getContext()).logEventImplicitly(AnalyticsEvents.EVENT_SMART_LOGIN_SERVICE);
                        }
                        if (requestState.OooO0OO()) {
                            OooO0o();
                        } else {
                            OooO0o0();
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("progressBar");
                        throw null;
                    }
                } else {
                    C8255OooO0o0.Ooooo00("confirmationCode");
                    throw null;
                }
            } else {
                C8255OooO0o0.Ooooo00("instructions");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("confirmationCode");
            throw null;
        }
    }

    public final void OyIbF7L6XB(String str, DxDJysLV5r dxDJysLV5r, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler2 = this.deviceAuthMethodHandler;
        if (deviceAuthMethodHandler2 != null) {
            deviceAuthMethodHandler2.onSuccess(str2, FacebookSdk.getApplicationId(), str, dxDJysLV5r.eyd3OXAZgV(), dxDJysLV5r.HISPj7KHQ7(), dxDJysLV5r.Wja3o2vx62(), AccessTokenSource.DEVICE_AUTH, date, (Date) null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Nullable
    public Map<String, String> additionalDeviceInfo() {
        return null;
    }

    @NotNull
    public String getApplicationAccessToken() {
        return Validate.hasAppID() + '|' + Validate.hasClientToken();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        DeviceAuthDialog$onCreateDialog$dialog$1 deviceAuthDialog$onCreateDialog$dialog$1 = new DeviceAuthDialog$onCreateDialog$dialog$1(this, requireActivity(), R.style.com_facebook_auth_dialog);
        deviceAuthDialog$onCreateDialog$dialog$1.setContentView(OooO00o(DeviceRequestsHelper.isAvailable() && !this.isRetry));
        return deviceAuthDialog$onCreateDialog$dialog$1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x001c, code lost:
        r3 = r3.getLoginClient();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull android.view.LayoutInflater r2, @org.jetbrains.annotations.Nullable android.view.ViewGroup r3, @org.jetbrains.annotations.Nullable android.os.Bundle r4) {
        /*
            r1 = this;
            java.lang.String r0 = "inflater"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            android.view.View r2 = super.onCreateView(r2, r3, r4)
            androidx.fragment.app.FragmentActivity r3 = r1.requireActivity()
            java.lang.String r0 = "null cannot be cast to non-null type com.facebook.FacebookActivity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r0)
            com.facebook.FacebookActivity r3 = (com.facebook.FacebookActivity) r3
            androidx.fragment.app.Fragment r3 = r3.getCurrentFragment()
            com.facebook.login.LoginFragment r3 = (com.facebook.login.LoginFragment) r3
            if (r3 == 0) goto L_0x0027
            com.facebook.login.LoginClient r3 = r3.getLoginClient()
            if (r3 == 0) goto L_0x0027
            com.facebook.login.LoginMethodHandler r3 = r3.getCurrentHandler()
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            com.facebook.login.DeviceAuthMethodHandler r3 = (com.facebook.login.DeviceAuthMethodHandler) r3
            r1.deviceAuthMethodHandler = r3
            if (r4 == 0) goto L_0x003b
            java.lang.String r3 = "request_state"
            android.os.Parcelable r3 = r4.getParcelable(r3)
            com.facebook.login.DeviceAuthDialog$RequestState r3 = (com.facebook.login.DeviceAuthDialog.RequestState) r3
            if (r3 == 0) goto L_0x003b
            r1.OooO0oO(r3)
        L_0x003b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.DeviceAuthDialog.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void onDestroyView() {
        this.isBeingDestroyed = true;
        this.completed.set(true);
        super.onDestroyView();
        GraphRequestAsyncTask graphRequestAsyncTask = this.currentGraphRequestPoll;
        if (graphRequestAsyncTask != null) {
            graphRequestAsyncTask.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture = this.scheduledPoll;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        C8255OooO0o0.OooOOO0(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (!this.isBeingDestroyed) {
            OooO0O0();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (this.currentRequestState != null) {
            bundle.putParcelable(REQUEST_STATE_KEY, this.currentRequestState);
        }
    }

    public void startLogin(@NotNull LoginClient.Request request2) {
        C8255OooO0o0.OooOOO0(request2, "request");
        this.request = request2;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request2.getPermissions()));
        Utility.putNonEmptyString(bundle, ServerProtocol.DIALOG_PARAM_REDIRECT_URI, request2.getDeviceRedirectUriString());
        Utility.putNonEmptyString(bundle, DeviceRequestsHelper.DEVICE_TARGET_USER_ID, request2.getDeviceAuthTargetUserId());
        bundle.putString("access_token", getApplicationAccessToken());
        Map<String, String> additionalDeviceInfo = additionalDeviceInfo();
        bundle.putString(DeviceRequestsHelper.DEVICE_INFO_PARAM, DeviceRequestsHelper.getDeviceInfo(additionalDeviceInfo != null ? HISPj7KHQ7.OooO0o(additionalDeviceInfo) : null));
        GraphRequest.Companion.newPostRequestWithBundle((AccessToken) null, DEVICE_LOGIN_ENDPOINT, bundle, new HISPj7KHQ7(this, 1)).executeAsync();
    }
}
