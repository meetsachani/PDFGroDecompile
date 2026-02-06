package androidx.activity.compose;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class BsUTWEAMAI {
    private final C8515BsUTWEAMAI channel = C4651Wja3o2vx62.HISPj7KHQ7(-2, 4, BufferOverflow.SUSPEND);
    private boolean isPredictiveBack;
    private final C8395OoooOoO job;

    public BsUTWEAMAI(C8365OooOo0 oooOo0, boolean z, Function2 function2, OooOo00 oooOo00) {
        this.isPredictiveBack = z;
        this.job = HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new OnBackInstance$job$1(oooOo00, function2, this, (C9872eyd3OXAZgV<? super OnBackInstance$job$1>) null), 3);
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        this.channel.SJowARcXwM(wja3o2vx62);
    }

    public final boolean DxDJysLV5r() {
        return this.isPredictiveBack;
    }

    public final void HISPj7KHQ7() {
        this.channel.Wja3o2vx62(new CancellationException("onBack cancelled"));
        this.job.Wja3o2vx62((CancellationException) null);
    }

    public final void R7N8DF4OVS() {
        this.isPredictiveBack = false;
    }

    public final void Wja3o2vx62() {
        this.channel.BsUTWEAMAI((Throwable) null);
    }

    public final C8515BsUTWEAMAI eyd3OXAZgV() {
        return this.channel;
    }
}
