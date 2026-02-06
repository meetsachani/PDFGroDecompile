package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0O0oo0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class DelimitedKt$skipDelimiter$2 extends Lambda implements Function1<OooO0o, Unit> {
    final /* synthetic */ ByteBuffer $delimiter;
    final /* synthetic */ Ref$BooleanRef $found;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DelimitedKt$skipDelimiter$2(Ref$BooleanRef ref$BooleanRef, ByteBuffer byteBuffer) {
        super(1);
        this.$found = ref$BooleanRef;
        this.$delimiter = byteBuffer;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO0o) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "$this$lookAhead");
        this.$found.element = OooO0O0.SJowARcXwM(oooO0o, this.$delimiter) == this.$delimiter.remaining();
    }
}
