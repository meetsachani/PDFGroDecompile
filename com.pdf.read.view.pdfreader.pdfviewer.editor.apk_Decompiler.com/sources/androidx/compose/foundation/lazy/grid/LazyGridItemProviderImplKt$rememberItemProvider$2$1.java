package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

final class LazyGridItemProviderImplKt$rememberItemProvider$2$1 extends Lambda implements Function0<eyd3OXAZgV> {
    final /* synthetic */ o00000O $latestContent;
    final /* synthetic */ C3036Oooo0oO $nearestItemsRangeState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridItemProviderImplKt$rememberItemProvider$2$1(o00000O o00000o, C3036Oooo0oO oooo0oO) {
        super(0);
        this.$latestContent = o00000o;
        this.$nearestItemsRangeState = oooo0oO;
    }

    public final eyd3OXAZgV invoke() {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        ((Function1) this.$latestContent.getValue()).invoke(bsUTWEAMAI);
        return new eyd3OXAZgV(bsUTWEAMAI.Wja3o2vx62(), bsUTWEAMAI.HISPj7KHQ7(), (C8302SJowARcXwM) this.$nearestItemsRangeState.getValue());
    }
}
