package oOOO0O0O.oO0O00o0;

import java.util.Set;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public abstract class OooOO0 {
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<OooOOO0> ALLOWED_FOR_REDIRECT = C8179OooO0oO.o00000O0(new OooOOO0[]{OooOOO0.Get, OooOOO0.Head});
    /* access modifiers changed from: private */
    @NotNull
    public static final HISPj7KHQ7 LOGGER = DxDJysLV5r.HISPj7KHQ7("io.ktor.client.plugins.HttpRedirect");

    static {
        int i = OooOOO0.HISPj7KHQ7;
    }

    public static final boolean eyd3OXAZgV(OooOOOO oooOOOO) {
        int OooO0oo = oooOOOO.OooO0oo();
        return OooO0oo == OooOOOO.MovedPermanently.OooO0oo() || OooO0oo == OooOOOO.Found.OooO0oo() || OooO0oo == OooOOOO.TemporaryRedirect.OooO0oo() || OooO0oo == OooOOOO.PermanentRedirect.OooO0oo() || OooO0oo == OooOOOO.SeeOther.OooO0oo();
    }
}
