package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.OooO0o;
import java.text.SimpleDateFormat;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0OO {
    public final SimpleDateFormat BsUTWEAMAI = new SimpleDateFormat("HH:mm:ss");
    public o0ooOOo DxDJysLV5r;
    public final C8365OooOo0 HISPj7KHQ7;
    public final OooO0o Wja3o2vx62;
    public final String eyd3OXAZgV;

    public OooO0OO(C8577R7N8DF4OVS r7n8df4ovs, OooO0o oooO0o, String str) {
        C8255OooO0o0.OooOOO0(oooO0o, "timeProvider");
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = oooO0o;
        this.eyd3OXAZgV = str;
    }

    public final synchronized void HISPj7KHQ7(long j, Function1 function1) {
        o0ooOOo o0ooooo = this.DxDJysLV5r;
        if (o0ooooo != null) {
            Wja3o2vx62(o0ooooo);
        }
        this.DxDJysLV5r = HISPj7KHQ7.SJowARcXwM(this.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$b(this, j, function1, (C9872eyd3OXAZgV<? super d$b>) null), 3);
    }

    public final void Wja3o2vx62(o0ooOOo o0ooooo) {
        C8255OooO0o0.OooOOO0(o0ooooo, "job");
        if (o0ooooo.isActive()) {
            o0ooooo.Wja3o2vx62((CancellationException) null);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdScheduler", C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Task "), this.eyd3OXAZgV, " cancelled"), (Throwable) null, false, 12, (Object) null);
        }
    }
}
