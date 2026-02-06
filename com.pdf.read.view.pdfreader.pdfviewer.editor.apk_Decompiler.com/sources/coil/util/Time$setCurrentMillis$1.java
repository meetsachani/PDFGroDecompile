package coil.util;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class Time$setCurrentMillis$1 extends Lambda implements Function0<Long> {
    final /* synthetic */ long $currentMillis;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Time$setCurrentMillis$1(long j) {
        super(0);
        this.$currentMillis = j;
    }

    public final Long invoke() {
        return Long.valueOf(this.$currentMillis);
    }
}
