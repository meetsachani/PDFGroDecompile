package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOO0O extends C7805OooO0o0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0O(@NotNull Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public boolean isValidAdTypeForPlacement(@NotNull o0000O00 o0000o00) {
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        return o0000o00.isInterstitial() || o0000o00.isAppOpen();
    }
}
