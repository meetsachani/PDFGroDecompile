package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooooO.C1059cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

final class LazyLayoutKt$LazyLayout$itemContentFactory$1$1 extends Lambda implements Function0<C1059cWbN6pumKk> {
    final /* synthetic */ o00000O $currentItemProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyLayoutKt$LazyLayout$itemContentFactory$1$1(o00000O o00000o) {
        super(0);
        this.$currentItemProvider = o00000o;
    }

    public final C1059cWbN6pumKk invoke() {
        return (C1059cWbN6pumKk) this.$currentItemProvider.getValue();
    }
}
