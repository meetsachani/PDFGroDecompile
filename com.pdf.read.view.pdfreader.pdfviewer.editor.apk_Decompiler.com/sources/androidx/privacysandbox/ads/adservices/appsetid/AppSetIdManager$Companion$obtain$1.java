package androidx.privacysandbox.ads.adservices.appsetid;

import android.adservices.appsetid.AppSetIdManager;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00OoOoO.C2532Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AppSetIdManager$Companion$obtain$1 extends Lambda implements Function1<Context, C2532Wja3o2vx62> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppSetIdManager$Companion$obtain$1(Context context) {
        super(1);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o00OoOoO.Wja3o2vx62, androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon] */
    public final C2532Wja3o2vx62 invoke(Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Context context2 = this.$context;
        C8255OooO0o0.OooOOO0(context2, "context");
        AppSetIdManager DxDJysLV5r = AppSetIdManager.get(context2);
        C8255OooO0o0.OooOO0o(DxDJysLV5r, "get(context)");
        return new AppSetIdManagerImplCommon(DxDJysLV5r);
    }
}
