package com.facebook.gamingservices;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.internal.TournamentJoinDialogURIBuilder;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeProtocol;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ TournamentJoinDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0O(TournamentJoinDialog tournamentJoinDialog) {
        super(tournamentJoinDialog);
        this.HISPj7KHQ7 = tournamentJoinDialog;
    }

    public final boolean HISPj7KHQ7() {
        PackageManager packageManager = FacebookSdk.getApplicationContext().getPackageManager();
        C8255OooO0o0.OooOO0o(packageManager, "getApplicationContext().packageManager");
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        return intent.resolveActivity(packageManager) != null;
    }

    public final /* bridge */ /* synthetic */ boolean canShow(Object obj, boolean z) {
        String str = (String) obj;
        return HISPj7KHQ7();
    }

    public final AppCall createAppCall(Object obj) {
        String str = (String) obj;
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        TournamentJoinDialog tournamentJoinDialog = this.HISPj7KHQ7;
        AppCall eyd3OXAZgV = tournamentJoinDialog.eyd3OXAZgV();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to present TournamentJoinDialog with an invalid access token");
        } else if (currentAccessToken.getGraphDomain() == null || FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain())) {
            NativeProtocol.setupProtocolRequestIntent(intent, eyd3OXAZgV.getCallId().toString(), "", NativeProtocol.PROTOCOL_VERSION_20210906, TournamentJoinDialogURIBuilder.INSTANCE.bundle$facebook_gamingservices_release(currentAccessToken.getApplicationId(), tournamentJoinDialog.tournamentID, tournamentJoinDialog.payload));
            eyd3OXAZgV.setRequestIntent(intent);
            return eyd3OXAZgV;
        } else {
            throw new FacebookException("Attempted to present TournamentJoinDialog while user is not gaming logged in");
        }
    }
}
