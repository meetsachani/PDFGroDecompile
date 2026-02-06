package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class ByteChannelSequentialBase$readUTF8LineTo$3 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$readUTF8LineTo$3(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.this$0 = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.this$0.OooOo(i);
    }
}
