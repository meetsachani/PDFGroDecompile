package oOOO0O0O.o00oOOOO;

import android.net.Uri;
import coil.fetch.HISPj7KHQ7;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOOOO.OooO0OO  reason: case insensitive filesystem */
public final class C3104OooO0OO implements C3107OyIbF7L6XB {
    private final C8218SJowARcXwM callFactory;
    private final C8218SJowARcXwM diskCache;
    private final boolean respectCacheHeaders;

    public C3104OooO0OO(C8218SJowARcXwM sJowARcXwM, C8218SJowARcXwM sJowARcXwM2, boolean z) {
        this.callFactory = sJowARcXwM;
        this.diskCache = sJowARcXwM2;
        this.respectCacheHeaders = z;
    }

    public final C3102OooO00o HISPj7KHQ7(Object obj, OooO0OO oooO0OO) {
        Uri uri = (Uri) obj;
        if (!C8255OooO0o0.OooO0o(uri.getScheme(), "http") && !C8255OooO0o0.OooO0o(uri.getScheme(), TournamentShareDialogURIBuilder.scheme)) {
            return null;
        }
        return new HISPj7KHQ7(uri.toString(), oooO0OO, this.callFactory, this.diskCache, this.respectCacheHeaders);
    }
}
