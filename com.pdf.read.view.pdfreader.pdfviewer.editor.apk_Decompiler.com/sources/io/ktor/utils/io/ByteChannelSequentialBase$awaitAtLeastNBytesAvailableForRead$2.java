package io.ktor.utils.io;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ int $count;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$2(Wja3o2vx62 wja3o2vx62, int i) {
        super(0);
        this.this$0 = wja3o2vx62;
        this.$count = i;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.OooO00o() < this.$count && !this.this$0.OooOo0O());
    }
}
