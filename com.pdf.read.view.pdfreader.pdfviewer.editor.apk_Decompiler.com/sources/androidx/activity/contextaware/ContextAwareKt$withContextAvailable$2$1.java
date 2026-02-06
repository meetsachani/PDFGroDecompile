package androidx.activity.contextaware;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo00o.C0606DxDJysLV5r;
import oOOO0O0O.Oooo00o.C0607HISPj7KHQ7;
import oOOO0O0O.Oooo00o.C0609eyd3OXAZgV;

public final class ContextAwareKt$withContextAvailable$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C0609eyd3OXAZgV $listener;
    final /* synthetic */ C0607HISPj7KHQ7 $this_withContextAvailable;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextAwareKt$withContextAvailable$2$1(C0607HISPj7KHQ7 hISPj7KHQ7, C0609eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$this_withContextAvailable = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.$this_withContextAvailable.removeOnContextAvailableListener((C0606DxDJysLV5r) null);
    }
}
