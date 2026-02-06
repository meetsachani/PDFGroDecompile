package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.customaudience.CustomAudienceManager;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo00.DxDJysLV5r;
import oOOO0O0O.o00Oo00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CustomAudienceManager$Companion$obtain$1 extends Lambda implements Function1<Context, HISPj7KHQ7> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CustomAudienceManager$Companion$obtain$1(Context context) {
        super(1);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o00Oo00.DxDJysLV5r, oOOO0O0O.o00Oo00.HISPj7KHQ7] */
    public final HISPj7KHQ7 invoke(Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Context context2 = this.$context;
        C8255OooO0o0.OooOOO0(context2, "context");
        CustomAudienceManager OooO0Oo = CustomAudienceManager.get(context2);
        C8255OooO0o0.OooOO0o(OooO0Oo, "get(context)");
        return new DxDJysLV5r(OooO0Oo);
    }
}
