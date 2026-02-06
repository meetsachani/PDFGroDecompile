package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionManager;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00OOooo.C2347eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AdSelectionManager$Companion$obtain$1 extends Lambda implements Function1<Context, C2347eyd3OXAZgV> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdSelectionManager$Companion$obtain$1(Context context) {
        super(1);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o00OOooo.eyd3OXAZgV, androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon] */
    public final C2347eyd3OXAZgV invoke(Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Context context2 = this.$context;
        C8255OooO0o0.OooOOO0(context2, "context");
        AdSelectionManager OooO0O0 = AdSelectionManager.get(context2);
        C8255OooO0o0.OooOO0o(OooO0O0, "get(context)");
        return new AdSelectionManagerImplCommon(OooO0O0);
    }
}
