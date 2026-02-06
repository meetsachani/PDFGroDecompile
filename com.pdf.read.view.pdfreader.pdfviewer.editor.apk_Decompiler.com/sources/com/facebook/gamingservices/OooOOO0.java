package com.facebook.gamingservices;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.NativeProtocol;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ TournamentShareDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOO0(TournamentShareDialog tournamentShareDialog) {
        super(tournamentShareDialog);
        this.HISPj7KHQ7 = tournamentShareDialog;
    }

    public final boolean canShow(Object obj, boolean z) {
        TournamentConfig tournamentConfig = (TournamentConfig) obj;
        PackageManager packageManager = FacebookSdk.getApplicationContext().getPackageManager();
        C8255OooO0o0.OooOO0o(packageManager, "getApplicationContext().packageManager");
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        return intent.resolveActivity(packageManager) != null;
    }

    public final AppCall createAppCall(Object obj) {
        Bundle bundle;
        TournamentConfig tournamentConfig = (TournamentConfig) obj;
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        TournamentShareDialog tournamentShareDialog = this.HISPj7KHQ7;
        AppCall eyd3OXAZgV = tournamentShareDialog.eyd3OXAZgV();
        Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
        intent.setType("text/plain");
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to share tournament with an invalid access token");
        } else if (currentAccessToken.getGraphDomain() == null || FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain())) {
            String applicationId = currentAccessToken.getApplicationId();
            Number score = tournamentShareDialog.getScore();
            if (score != null) {
                if (tournamentConfig != null) {
                    bundle = TournamentShareDialogURIBuilder.INSTANCE.bundleForCreating$facebook_gamingservices_release(tournamentConfig, score, applicationId);
                } else {
                    Tournament tournament = tournamentShareDialog.getTournament();
                    bundle = tournament != null ? TournamentShareDialogURIBuilder.INSTANCE.bundleForUpdating$facebook_gamingservices_release(tournament.identifier, score, applicationId) : null;
                }
                NativeProtocol.setupProtocolRequestIntent(intent, eyd3OXAZgV.getCallId().toString(), "", NativeProtocol.PROTOCOL_VERSION_20210906, bundle);
                eyd3OXAZgV.setRequestIntent(intent);
                return eyd3OXAZgV;
            }
            throw new FacebookException("Attempted to share tournament without a score");
        } else {
            throw new FacebookException("Attempted to share tournament while user is not gaming logged in");
        }
    }
}
