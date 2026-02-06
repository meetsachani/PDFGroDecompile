package androidx.activity.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.OooOOOO;
import oOOO0O0O.Oooo00O.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;

final class ReportDrawnKt$ReportDrawnWhen$1$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ OooOOOO $fullyDrawnReporter;
    final /* synthetic */ Function0<Boolean> $predicate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReportDrawnKt$ReportDrawnWhen$1$1(OooOOOO oooOOOO, Function0<Boolean> function0) {
        super(1);
        this.$fullyDrawnReporter = oooOOOO;
        this.$predicate = function0;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        if (this.$fullyDrawnReporter.BsUTWEAMAI()) {
            return new BsUTWEAMAI(0);
        }
        return new HISPj7KHQ7(new R7N8DF4OVS(this.$fullyDrawnReporter, this.$predicate), 4);
    }
}
