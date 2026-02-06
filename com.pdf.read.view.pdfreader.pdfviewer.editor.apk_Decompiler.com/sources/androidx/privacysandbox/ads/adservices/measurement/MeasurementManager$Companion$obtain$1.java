package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo.C2352eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class MeasurementManager$Companion$obtain$1 extends Lambda implements Function1<Context, C2352eyd3OXAZgV> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MeasurementManager$Companion$obtain$1(Context context) {
        super(1);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon, oOOO0O0O.o00Oo.eyd3OXAZgV] */
    public final C2352eyd3OXAZgV invoke(Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Context context2 = this.$context;
        C8255OooO0o0.OooOOO0(context2, "context");
        MeasurementManager OooO0o0 = MeasurementManager.get(context2);
        C8255OooO0o0.OooOO0o(OooO0o0, "get(context)");
        return new MeasurementManagerImplCommon(OooO0o0);
    }
}
