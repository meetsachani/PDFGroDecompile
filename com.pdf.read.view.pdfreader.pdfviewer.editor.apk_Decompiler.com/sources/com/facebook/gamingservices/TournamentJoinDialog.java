package com.facebook.gamingservices;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookCallback;
import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.CustomTabUtils;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.internal.instrument.crashshield.AutoHandleExceptions;
import com.ironsource.d9;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoHandleExceptions
public final class TournamentJoinDialog extends FacebookDialogBase<String, Result> {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.TournamentJoinDialog.toRequestCode();
    @NotNull
    private static final String JOIN_TOURNAMENT_ACCESS_TOKEN_KEY = "access_token";
    @NotNull
    private static final String JOIN_TOURNAMENT_ACTION = "com.facebook.games.gaming_services.DEEPLINK";
    @NotNull
    private static final String JOIN_TOURNAMENT_CONTENT_TYPE = "text/plain";
    @NotNull
    private static final String JOIN_TOURNAMENT_DIALOG = "join_tournament";
    @NotNull
    private static final String JOIN_TOURNAMENT_ERROR_MESSAGE_KEY = "error_message";
    /* access modifiers changed from: private */
    @Nullable
    public String payload;
    @Nullable
    private Number requestID;
    /* access modifiers changed from: private */
    @Nullable
    public String tournamentID;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public static final class Result {
        @Nullable
        private String payload;
        @Nullable
        private String requestID;
        @Nullable
        private String tournamentID;

        public Result(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "results");
            if (bundle.getString("request") != null) {
                this.requestID = bundle.getString("request");
            }
            this.tournamentID = bundle.getString(SDKConstants.PARAM_TOURNAMENTS_ID);
            this.payload = bundle.getString("payload");
        }

        @Nullable
        public final String getPayload() {
            return this.payload;
        }

        @Nullable
        public final String getRequestID() {
            return this.requestID;
        }

        @Nullable
        public final String getTournamentID() {
            return this.tournamentID;
        }

        public final void setPayload(@Nullable String str) {
            this.payload = str;
        }

        public final void setRequestID(@Nullable String str) {
            this.requestID = str;
        }

        public final void setTournamentID(@Nullable String str) {
            this.tournamentID = str;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentJoinDialog(@NotNull Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final List BsUTWEAMAI() {
        return OooOO0O.o00Ooo(new OooOO0O(this), new OooOO0(this));
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManagerImpl, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        callbackManagerImpl.registerCallback(getRequestCode(), new HISPj7KHQ7(3, this, new TournamentJoinDialog$registerCallbackImpl$resultProcessor$1(facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode(), (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    public final void show(@Nullable String str, @Nullable String str2) {
        this.tournamentID = str;
        this.payload = str2;
        super.showImpl(str, FacebookDialogBase.BASE_AUTOMATIC_MODE);
    }

    public void showImpl(Object obj, Object obj2) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        if (!CloudGameLoginHandler.isRunningInCloud()) {
            super.showImpl(str, obj2);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentJoinDialog(@NotNull Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    public boolean canShow(@Nullable String str) {
        if (CloudGameLoginHandler.isRunningInCloud()) {
            return false;
        }
        if (!new OooOO0O(this).HISPj7KHQ7()) {
            new OooOO0(this);
            if (CustomTabUtils.getChromePackage() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentJoinDialog(@NotNull android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }
}
