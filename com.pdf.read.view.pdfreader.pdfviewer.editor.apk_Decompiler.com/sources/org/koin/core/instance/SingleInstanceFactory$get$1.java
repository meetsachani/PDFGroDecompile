package org.koin.core.instance;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOOOO00o.Wja3o2vx62;

final class SingleInstanceFactory$get$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Wja3o2vx62 $context;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SingleInstanceFactory$get$1(HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$context = wja3o2vx62;
    }

    public final void invoke() {
        if (!this.this$0.BsUTWEAMAI(this.$context)) {
            HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
            hISPj7KHQ7.value = hISPj7KHQ7.HISPj7KHQ7(this.$context);
        }
    }
}
