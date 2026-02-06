package oOOO0O0O.oO0oOoo0;

import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo.SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoo0.OoooOOO  reason: case insensitive filesystem */
public final class C8492OoooOOO implements C8501OooooOo, C8444HISPj7KHQ7, SJowARcXwM {
    private final /* synthetic */ C8501OooooOo $$delegate_0;
    @Nullable
    private final C8395OoooOoO job;

    public C8492OoooOOO(C8501OooooOo oooooOo, C8395OoooOoO ooooOoO) {
        this.job = ooooOoO;
        this.$$delegate_0 = oooooOo;
    }

    public final C8507R7N8DF4OVS Wja3o2vx62(C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? C8497Ooooo00.DxDJysLV5r(this, sJowARcXwM, i, bufferOverflow) : this;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        return this.$$delegate_0.collect(cwbn6pumkk, eyd3oxazgv);
    }

    public final Object getValue() {
        return this.$$delegate_0.getValue();
    }
}
