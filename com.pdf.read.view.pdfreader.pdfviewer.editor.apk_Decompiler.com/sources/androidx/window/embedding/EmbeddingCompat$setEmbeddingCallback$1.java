package androidx.window.embedding;

import androidx.window.extensions.embedding.SplitInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00o0O0.C2775OooO0oO;
import oOOO0O0O.o00o0O0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EmbeddingCompat$setEmbeddingCallback$1 extends Lambda implements Function1<List<?>, Unit> {
    final /* synthetic */ OooO0OO $embeddingCallback;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmbeddingCompat$setEmbeddingCallback$1(OooO0OO oooO0OO, eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$embeddingCallback = oooO0OO;
        this.this$0 = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<?>) (List) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(List<?> list) {
        C8255OooO0o0.OooOOO0(list, "values");
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (next instanceof SplitInfo) {
                arrayList.add(next);
            }
        }
        ((C2775OooO0oO) this.$embeddingCallback).Wja3o2vx62(this.this$0.adapter.eyd3OXAZgV(arrayList));
    }
}
