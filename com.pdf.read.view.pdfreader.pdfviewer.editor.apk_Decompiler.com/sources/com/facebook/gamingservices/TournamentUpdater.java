package com.facebook.gamingservices;

import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.bolts.TaskCompletionSource;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TournamentUpdater {
    @Nullable
    public final TaskCompletionSource<Boolean> update(@NotNull Tournament tournament, @NotNull Number number) {
        C8255OooO0o0.OooOOO0(tournament, "tournament");
        C8255OooO0o0.OooOOO0(number, "score");
        return update(tournament.identifier, number);
    }

    @Nullable
    public final TaskCompletionSource<Boolean> update(@NotNull String str, @NotNull Number number) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        C8255OooO0o0.OooOOO0(number, "score");
        AccessToken currentAccessToken = AccessToken.Companion.getCurrentAccessToken();
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to fetch tournament with an invalid access token");
        } else if (currentAccessToken.getGraphDomain() == null || !FacebookSdk.GAMING.equals(currentAccessToken.getGraphDomain())) {
            throw new FacebookException("User is not using gaming login");
        } else {
            TaskCompletionSource<Boolean> taskCompletionSource = new TaskCompletionSource<>();
            String concat = str.concat("/update_score");
            Bundle bundle = new Bundle();
            bundle.putInt("score", number.intValue());
            new GraphRequest(currentAccessToken, concat, bundle, HttpMethod.POST, new OooO(taskCompletionSource, 1), (String) null, 32, (C8263OyIbF7L6XB) null).executeAsync();
            return taskCompletionSource;
        }
    }
}
