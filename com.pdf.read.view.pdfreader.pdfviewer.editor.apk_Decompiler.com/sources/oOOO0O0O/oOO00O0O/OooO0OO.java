package oOOO0O0O.oOo00o0o;

import com.vungle.ads.internal.network.VungleApiClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO {
    @NotNull
    public static final OooO0O0 Companion = new OooO0O0((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String RTA_DEBUG_ENDPOINT = "https://events.ads.vungle.com/rtadebugging";
    @NotNull
    private final VungleApiClient apiClient;

    public OooO0OO(@NotNull VungleApiClient vungleApiClient) {
        C8255OooO0o0.OooOOO0(vungleApiClient, "apiClient");
        this.apiClient = vungleApiClient;
    }

    public final void reportAdMarkup(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adm");
        this.apiClient.sendAdMarkup(str, RTA_DEBUG_ENDPOINT);
    }
}
