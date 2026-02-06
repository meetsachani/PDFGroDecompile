package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000.DxDJysLV5r;
import oOOO0O0O.o0000oOo.C1355OooOOoo;
import oOOO0O0O.o0000oOo.C1356OooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TypefaceRequestCache$runCached$currentTypefaceResult$1 extends Lambda implements Function1<C1356OooOo0, Unit> {
    final /* synthetic */ C1355OooOOoo $typefaceRequest;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TypefaceRequestCache$runCached$currentTypefaceResult$1(eyd3OXAZgV eyd3oxazgv, C1355OooOOoo oooOOoo) {
        super(1);
        this.this$0 = eyd3oxazgv;
        this.$typefaceRequest = oooOOoo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1356OooOo0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1356OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "finalResult");
        DxDJysLV5r Wja3o2vx62 = this.this$0.Wja3o2vx62();
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        C1355OooOOoo oooOOoo = this.$typefaceRequest;
        synchronized (Wja3o2vx62) {
            try {
                if (oooOo0.HISPj7KHQ7()) {
                    eyd3oxazgv.resultCache.Wja3o2vx62(oooOOoo, oooOo0);
                } else {
                    eyd3oxazgv.resultCache.eyd3OXAZgV(oooOOoo);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
