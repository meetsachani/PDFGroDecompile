package com.vungle.ads.internal.network;

import androidx.annotation.Keep;
import java.util.Map;
import oOOO0O0O.oO00oO0.C7478Ooooo00;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public interface VungleApi {
    @Nullable
    C8038HISPj7KHQ7 ads(@NotNull String str, @NotNull String str2, @NotNull C7478Ooooo00 ooooo00);

    @Nullable
    C8038HISPj7KHQ7 config(@NotNull String str, @NotNull String str2, @NotNull C7478Ooooo00 ooooo00);

    @NotNull
    C8038HISPj7KHQ7 pingTPAT(@NotNull String str, @NotNull String str2, @NotNull HttpMethod httpMethod, @Nullable Map<String, String> map, @Nullable RequestBody requestBody);

    @Nullable
    C8038HISPj7KHQ7 ri(@NotNull String str, @NotNull String str2, @NotNull C7478Ooooo00 ooooo00);

    @NotNull
    C8038HISPj7KHQ7 sendAdMarkup(@NotNull String str, @NotNull RequestBody requestBody);

    @NotNull
    C8038HISPj7KHQ7 sendErrors(@NotNull String str, @NotNull String str2, @NotNull RequestBody requestBody);

    @NotNull
    C8038HISPj7KHQ7 sendMetrics(@NotNull String str, @NotNull String str2, @NotNull RequestBody requestBody);
}
