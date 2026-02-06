package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOooo.C8519OooO00o;
import oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class BufferedChannelKt$createSegmentFunction$1 extends FunctionReferenceImpl implements Function2<Long, C8519OooO00o, C8519OooO00o> {
    public static final BufferedChannelKt$createSegmentFunction$1 INSTANCE = new BufferedChannelKt$createSegmentFunction$1();

    public BufferedChannelKt$createSegmentFunction$1() {
        super(2, C8533eyd3OXAZgV.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), (C8519OooO00o) obj2);
    }

    @NotNull
    public final C8519OooO00o invoke(long j, @NotNull C8519OooO00o oooO00o) {
        int i = C8533eyd3OXAZgV.HISPj7KHQ7;
        return new C8519OooO00o(j, oooO00o, oooO00o.OooO0oO(), 0);
    }
}
