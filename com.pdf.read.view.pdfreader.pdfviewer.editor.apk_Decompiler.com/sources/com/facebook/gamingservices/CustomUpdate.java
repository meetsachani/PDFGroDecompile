package com.facebook.gamingservices;

import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.gamingservices.model.CustomUpdateContent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CustomUpdate {
    @NotNull
    public static final CustomUpdate INSTANCE = new Object();

    @NotNull
    public static final GraphRequest newCustomUpdateRequest(@NotNull CustomUpdateContent customUpdateContent, @Nullable GraphRequest.Callback callback) {
        C8255OooO0o0.OooOOO0(customUpdateContent, "content");
        return GraphRequest.Companion.newPostRequest(AccessToken.Companion.getCurrentAccessToken(), "me/custom_update", customUpdateContent.toGraphRequestContent(), callback);
    }
}
