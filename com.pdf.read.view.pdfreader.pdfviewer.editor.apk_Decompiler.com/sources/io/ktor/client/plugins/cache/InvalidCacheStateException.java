package io.ktor.client.plugins.cache;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import io.ktor.http.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InvalidCacheStateException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InvalidCacheStateException(@NotNull SJowARcXwM sJowARcXwM) {
        super("The entry for url: " + sJowARcXwM + " was removed from cache");
        C8255OooO0o0.OooOOO0(sJowARcXwM, IronSourceConstants.REQUEST_URL);
    }
}
