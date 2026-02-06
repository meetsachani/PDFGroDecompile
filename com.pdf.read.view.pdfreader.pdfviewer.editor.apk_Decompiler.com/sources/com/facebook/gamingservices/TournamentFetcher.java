package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.bolts.TaskCompletionSource;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class TournamentFetcher {
    @NotNull
    public final TaskCompletionSource<List<Tournament>> fetchTournaments() {
        TaskCompletionSource<List<Tournament>> taskCompletionSource = new TaskCompletionSource<>();
        Bundle bundle = new Bundle();
        AccessToken.Companion companion = AccessToken.Companion;
        AccessToken currentAccessToken = companion.getCurrentAccessToken();
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to fetch tournament with an invalid access token");
        } else if (currentAccessToken.getGraphDomain() == null || !FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain())) {
            throw new FacebookException("User is not using gaming login");
        } else {
            GraphRequest graphRequest = new GraphRequest(companion.getCurrentAccessToken(), "me/tournaments", bundle, HttpMethod.GET, new OooO(taskCompletionSource, 0), (String) null, 32, (C8263OyIbF7L6XB) null);
            graphRequest.setParameters(bundle);
            graphRequest.executeAsync();
            return taskCompletionSource;
        }
    }
}
