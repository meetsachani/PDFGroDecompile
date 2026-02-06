package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1030OooOO0o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;

final class LazyListItemProviderImplKt$rememberItemProvider$2$1 extends Lambda implements Function0<BsUTWEAMAI> {
    final /* synthetic */ o00000O $latestContent;
    final /* synthetic */ C3036Oooo0oO $nearestItemsRangeState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListItemProviderImplKt$rememberItemProvider$2$1(o00000O o00000o, C3036Oooo0oO oooo0oO) {
        super(0);
        this.$latestContent = o00000o;
        this.$nearestItemsRangeState = oooo0oO;
    }

    public final BsUTWEAMAI invoke() {
        C1030OooOO0o oooOO0o = new C1030OooOO0o();
        ((Function1) this.$latestContent.getValue()).invoke(oooOO0o);
        return new BsUTWEAMAI(oooOO0o.Wja3o2vx62(), oooOO0o.HISPj7KHQ7(), (C8302SJowARcXwM) this.$nearestItemsRangeState.getValue());
    }
}
