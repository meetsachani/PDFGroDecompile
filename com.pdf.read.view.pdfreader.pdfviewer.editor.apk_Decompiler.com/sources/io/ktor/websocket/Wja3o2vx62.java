package io.ktor.websocket;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OO0O.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class Wja3o2vx62 {
    @NotNull
    private static final C8366OooOo00 PingerCoroutineName = new C8366OooOo00("ws-pinger");
    @NotNull
    private static final C8366OooOo00 PongerCoroutineName = new C8366OooOo00("ws-ponger");

    public static final HISPj7KHQ7 HISPj7KHQ7(C8365OooOo0 oooOo0, C8526OooO0oo oooO0oo, long j, long j2, Function2 function2) {
        C8365OooOo0 oooOo02 = oooOo0;
        C8255OooO0o0.OooOOO0(oooOo0, "<this>");
        C8255OooO0o0.OooOOO0(oooO0oo, "outgoing");
        C8397Ooooo00 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
        HISPj7KHQ7 HISPj7KHQ7 = C4651Wja3o2vx62.HISPj7KHQ7(Integer.MAX_VALUE, 6, (BufferOverflow) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(PingerCoroutineName, eyd3OXAZgV), (CoroutineStart) null, new PingPongKt$pinger$1(j, j2, function2, HISPj7KHQ7, oooO0oo, (C9872eyd3OXAZgV<? super PingPongKt$pinger$1>) null), 2);
        C9868R7N8DF4OVS r7n8df4ovs = oooOo0.getCoroutineContext().get(C8362OooOOo0.o0000OO);
        C8255OooO0o0.OooOO0(r7n8df4ovs);
        ((C8395OoooOoO) r7n8df4ovs).Oooo000(new PingPongKt$pinger$2(eyd3OXAZgV));
        return HISPj7KHQ7;
    }

    public static final HISPj7KHQ7 Wja3o2vx62(eyd3OXAZgV eyd3oxazgv, C8526OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        C8255OooO0o0.OooOOO0(oooO0oo, "outgoing");
        HISPj7KHQ7 HISPj7KHQ7 = C4651Wja3o2vx62.HISPj7KHQ7(5, 6, (BufferOverflow) null);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(eyd3oxazgv, PongerCoroutineName, (CoroutineStart) null, new PingPongKt$ponger$1(HISPj7KHQ7, oooO0oo, (C9872eyd3OXAZgV<? super PingPongKt$ponger$1>) null), 2);
        return HISPj7KHQ7;
    }
}
