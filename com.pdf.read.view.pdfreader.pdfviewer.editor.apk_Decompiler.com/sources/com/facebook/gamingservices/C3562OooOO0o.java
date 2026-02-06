package com.facebook.gamingservices;

import android.content.Intent;
import android.net.Uri;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.AppCall;
import com.facebook.internal.FacebookDialogBase;

/* renamed from: com.facebook.gamingservices.OooOO0o  reason: case insensitive filesystem */
public final class C3562OooOO0o extends FacebookDialogBase.ModeHandler {
    public final /* synthetic */ TournamentShareDialog HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3562OooOO0o(TournamentShareDialog tournamentShareDialog) {
        super(tournamentShareDialog);
        this.HISPj7KHQ7 = tournamentShareDialog;
    }

    public final /* bridge */ /* synthetic */ boolean canShow(Object obj, boolean z) {
        TournamentConfig tournamentConfig = (TournamentConfig) obj;
        return true;
    }

    public final AppCall createAppCall(Object obj) {
        Uri uri;
        TournamentConfig tournamentConfig = (TournamentConfig) obj;
        TournamentShareDialog tournamentShareDialog = this.HISPj7KHQ7;
        AppCall eyd3OXAZgV = tournamentShareDialog.eyd3OXAZgV();
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to share tournament with an invalid access token");
        } else if (currentAccessToken.getGraphDomain() == null || FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain())) {
            Number score = tournamentShareDialog.getScore();
            if (score != null) {
                if (tournamentConfig != null) {
                    uri = TournamentShareDialogURIBuilder.INSTANCE.uriForCreating$facebook_gamingservices_release(tournamentConfig, score, currentAccessToken.getApplicationId());
                } else {
                    Tournament tournament = tournamentShareDialog.getTournament();
                    uri = tournament != null ? TournamentShareDialogURIBuilder.INSTANCE.uriForUpdating$facebook_gamingservices_release(tournament.identifier, score, currentAccessToken.getApplicationId()) : null;
                }
                tournamentShareDialog.cWbN6pumKk(new Intent("android.intent.action.VIEW", uri), tournamentShareDialog.getRequestCode());
                return eyd3OXAZgV;
            }
            throw new FacebookException("Attempted to share tournament without a score");
        } else {
            throw new FacebookException("Attempted to share tournament without without gaming login");
        }
    }
}
