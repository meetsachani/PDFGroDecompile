package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0O0oo0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ByteBufferChannel$readSession$1 extends Lambda implements Function1<OooO0o, Unit> {
    final /* synthetic */ Function1<OooO, Unit> $consumer;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readSession$1(Function1<? super OooO, Unit> function1, HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.$consumer = function1;
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO0o) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "$this$lookAhead");
        try {
            this.$consumer.invoke(this.this$0.readSession);
        } finally {
            this.this$0.readSession.HISPj7KHQ7();
        }
    }
}
