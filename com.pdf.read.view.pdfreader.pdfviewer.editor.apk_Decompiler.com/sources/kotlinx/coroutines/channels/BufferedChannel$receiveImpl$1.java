package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooo.C8519OooO00o;
import org.jetbrains.annotations.NotNull;

public final class BufferedChannel$receiveImpl$1 extends Lambda implements Function3 {
    public static final BufferedChannel$receiveImpl$1 INSTANCE = new BufferedChannel$receiveImpl$1();

    public BufferedChannel$receiveImpl$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C8519OooO00o) obj, ((Number) obj2).intValue(), ((Number) obj3).longValue());
    }

    @NotNull
    public final Void invoke(@NotNull C8519OooO00o oooO00o, int i, long j) {
        throw new IllegalStateException("unexpected".toString());
    }
}
