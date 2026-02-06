package kotlinx.coroutines.flow.internal;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Wja3o2vx62;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo.SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class HISPj7KHQ7 implements SJowARcXwM {
    public final int o0000OO;
    public final C9869SJowARcXwM o0000OO0;
    public final BufferOverflow o0000OOO;

    public HISPj7KHQ7(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        this.o0000OO0 = sJowARcXwM;
        this.o0000OO = i;
        this.o0000OOO = bufferOverflow;
    }

    public abstract Object BsUTWEAMAI(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV eyd3oxazgv);

    public String DxDJysLV5r() {
        return null;
    }

    public abstract HISPj7KHQ7 R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow);

    public C8525OooO0oO SJowARcXwM(C8365OooOo0 oooOo0) {
        int i = this.o0000OO;
        if (i == -3) {
            i = -2;
        }
        CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, (C9872eyd3OXAZgV<? super ChannelFlow$collectToFun$1>) null);
        C8529R7N8DF4OVS r7n8df4ovs = new C8529R7N8DF4OVS(Wja3o2vx62.Wja3o2vx62(oooOo0, this.o0000OO0), C4651Wja3o2vx62.HISPj7KHQ7(i, 4, this.o0000OOO));
        coroutineStart.invoke(channelFlow$collectToFun$1, r7n8df4ovs, r7n8df4ovs);
        return r7n8df4ovs;
    }

    public final C8507R7N8DF4OVS Wja3o2vx62(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        C9869SJowARcXwM sJowARcXwM2 = this.o0000OO0;
        C9869SJowARcXwM plus = sJowARcXwM.plus(sJowARcXwM2);
        BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow3 = this.o0000OOO;
        int i2 = this.o0000OO;
        if (bufferOverflow == bufferOverflow2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            bufferOverflow = bufferOverflow3;
        }
        return (C8255OooO0o0.OooO0o(plus, sJowARcXwM2) && i == i2 && bufferOverflow == bufferOverflow3) ? this : R7N8DF4OVS(plus, i, bufferOverflow);
    }

    public C8507R7N8DF4OVS cWbN6pumKk() {
        return null;
    }

    public Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new ChannelFlow$collect$2(cwbn6pumkk, this, (C9872eyd3OXAZgV<? super ChannelFlow$collect$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String DxDJysLV5r = DxDJysLV5r();
        if (DxDJysLV5r != null) {
            arrayList.add(DxDJysLV5r);
        }
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        C9869SJowARcXwM sJowARcXwM = this.o0000OO0;
        if (sJowARcXwM != emptyCoroutineContext) {
            arrayList.add("context=" + sJowARcXwM);
        }
        int i = this.o0000OO;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow2 = this.o0000OOO;
        if (bufferOverflow2 != bufferOverflow) {
            arrayList.add("onBufferOverflow=" + bufferOverflow2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return OooOOO0.OooO0OO(sb, OooOO0.o0000O0O(arrayList, ", ", (String) null, (String) null, (Function1) null, 62), ']');
    }
}
