package oOOO0O0O.oO0O000o;

import io.ktor.utils.io.eyd3OXAZgV;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9930DxDJysLV5r;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import oOOO0O0O.oOo0oooO.C9937Wja3o2vx62;
import oOOO0O0O.oOo0oooO.C9939eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends C9930DxDJysLV5r {
    @NotNull
    private final C9869SJowARcXwM callContext;
    @NotNull
    private final R7N8DF4OVS content;
    /* access modifiers changed from: private */
    @NotNull
    public final C9935R7N8DF4OVS delegate;
    @NotNull
    private final Function3<Long, Long, C9872eyd3OXAZgV<? super Unit>, Object> listener;

    public HISPj7KHQ7(C9935R7N8DF4OVS r7n8df4ovs, C8395OoooOoO ooooOoO, Function3 function3) {
        R7N8DF4OVS r7n8df4ovs2;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "delegate");
        C8255OooO0o0.OooOOO0(ooooOoO, "callContext");
        this.delegate = r7n8df4ovs;
        this.callContext = ooooOoO;
        this.listener = function3;
        if (r7n8df4ovs instanceof C9937Wja3o2vx62) {
            r7n8df4ovs2 = oOOO0O0O.o00O00O.HISPj7KHQ7.Wja3o2vx62(((C9937Wja3o2vx62) r7n8df4ovs).DxDJysLV5r());
        } else if (r7n8df4ovs instanceof C9939eyd3OXAZgV) {
            R7N8DF4OVS.HISPj7KHQ7.getClass();
            r7n8df4ovs2 = eyd3OXAZgV.HISPj7KHQ7();
        } else if (r7n8df4ovs instanceof C9930DxDJysLV5r) {
            r7n8df4ovs2 = ((C9930DxDJysLV5r) r7n8df4ovs).DxDJysLV5r();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.content = r7n8df4ovs2;
    }

    public final R7N8DF4OVS DxDJysLV5r() {
        return io.ktor.client.utils.HISPj7KHQ7.HISPj7KHQ7(this.content, this.callContext, this.delegate.HISPj7KHQ7(), this.listener);
    }

    public final Long HISPj7KHQ7() {
        return this.delegate.HISPj7KHQ7();
    }

    public final DxDJysLV5r Wja3o2vx62() {
        return this.delegate.Wja3o2vx62();
    }

    public final C7701OooO0oO eyd3OXAZgV() {
        return this.delegate.eyd3OXAZgV();
    }
}
