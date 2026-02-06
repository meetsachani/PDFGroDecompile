package com.facebook.gamingservices;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookCallback;
import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.internal.instrument.crashshield.AutoHandleExceptions;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoHandleExceptions
public final class TournamentShareDialog extends FacebookDialogBase<TournamentConfig, Result> {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int defaultRequestCode = CallbackManagerImpl.RequestCodeOffset.TournamentShareDialog.toRequestCode();
    @Nullable
    private Number score;
    @Nullable
    private Tournament tournament;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public static final class Result {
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
        }

        @Nullable
        public final String getRequestID() {
            return this.requestID;
        }

        @Nullable
        public final String getTournamentID() {
            return this.tournamentID;
        }

        public final void setRequestID(@Nullable String str) {
            this.requestID = str;
        }

        public final void setTournamentID(@Nullable String str) {
            this.tournamentID = str;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentShareDialog(@NotNull Activity activity) {
        super(activity, defaultRequestCode);
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final List BsUTWEAMAI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new OooOOO0(this));
        arrayList.add(new C3562OooOO0o(this));
        return arrayList;
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManagerImpl, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        callbackManagerImpl.registerCallback(getRequestCode(), new HISPj7KHQ7(4, this, new TournamentShareDialog$registerCallbackImpl$resultProcessor$1(facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode(), (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public final Number getScore() {
        return this.score;
    }

    @Nullable
    public final Tournament getTournament() {
        return this.tournament;
    }

    public final void setScore(@Nullable Number number) {
        this.score = number;
    }

    public final void setTournament(@Nullable Tournament tournament2) {
        this.tournament = tournament2;
    }

    public final void show(@NotNull Number number, @NotNull TournamentConfig tournamentConfig) {
        C8255OooO0o0.OooOOO0(number, "score");
        C8255OooO0o0.OooOOO0(tournamentConfig, "newTournamentConfig");
        this.score = number;
        Object obj = FacebookDialogBase.BASE_AUTOMATIC_MODE;
        C8255OooO0o0.OooOOO0(obj, d9.a.t);
        if (!CloudGameLoginHandler.isRunningInCloud()) {
            super.showImpl(tournamentConfig, obj);
        }
    }

    public void showImpl(Object obj, Object obj2) {
        TournamentConfig tournamentConfig = (TournamentConfig) obj;
        C8255OooO0o0.OooOOO0(obj2, d9.a.t);
        if (!CloudGameLoginHandler.isRunningInCloud()) {
            super.showImpl(tournamentConfig, obj2);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentShareDialog(@NotNull Fragment fragment) {
        super(new FragmentWrapper(fragment), defaultRequestCode);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TournamentShareDialog(@NotNull android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), defaultRequestCode);
        C8255OooO0o0.OooOOO0(fragment, "fragment");
    }

    public final void show(@NotNull Number number, @NotNull Tournament tournament2) {
        C8255OooO0o0.OooOOO0(number, "score");
        C8255OooO0o0.OooOOO0(tournament2, "tournament");
        this.score = number;
        this.tournament = tournament2;
        Object obj = FacebookDialogBase.BASE_AUTOMATIC_MODE;
        C8255OooO0o0.OooOOO0(obj, d9.a.t);
        if (!CloudGameLoginHandler.isRunningInCloud()) {
            super.showImpl((Object) null, obj);
        }
    }
}
