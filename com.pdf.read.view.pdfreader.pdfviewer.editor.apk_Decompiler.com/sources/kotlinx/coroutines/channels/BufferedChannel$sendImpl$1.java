package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooo.C8519OooO00o;
import org.jetbrains.annotations.NotNull;

public final class BufferedChannel$sendImpl$1 extends Lambda implements Function4 {
    public static final BufferedChannel$sendImpl$1 INSTANCE = new BufferedChannel$sendImpl$1();

    public BufferedChannel$sendImpl$1() {
        super(4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke((C8519OooO00o) obj, ((Number) obj2).intValue(), obj3, ((Number) obj4).longValue());
    }

    @NotNull
    public final Void invoke(@NotNull C8519OooO00o oooO00o, int i, Object obj, long j) {
        throw new IllegalStateException("unexpected".toString());
    }
}
