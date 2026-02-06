package com.facebook.bolts;

import android.net.Uri;
import org.jetbrains.annotations.NotNull;

public interface AppLinkResolver {
    @NotNull
    Task<AppLink> getAppLinkFromUrlInBackground(@NotNull Uri uri);
}
