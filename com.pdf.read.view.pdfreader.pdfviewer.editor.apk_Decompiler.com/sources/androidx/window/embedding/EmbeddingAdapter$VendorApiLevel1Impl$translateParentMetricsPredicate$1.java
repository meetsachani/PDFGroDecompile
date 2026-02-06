package androidx.window.embedding;

import android.content.Context;
import android.view.WindowMetrics;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Oooo.C1573o0ooOoO;
import oOOO0O0O.o00o0O0.C2779OooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1 extends Lambda implements Function1<WindowMetrics, Boolean> {
    final /* synthetic */ Context $context;
    final /* synthetic */ C2779OooOOo $splitRule;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1(C2779OooOOo oooOOo, Context context) {
        super(1);
        this.$context = context;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(C1573o0ooOoO.OooO0OO(obj));
    }

    public final Boolean invoke(WindowMetrics windowMetrics) {
        C8255OooO0o0.OooOOO0(windowMetrics, "windowMetrics");
        throw null;
    }
}
