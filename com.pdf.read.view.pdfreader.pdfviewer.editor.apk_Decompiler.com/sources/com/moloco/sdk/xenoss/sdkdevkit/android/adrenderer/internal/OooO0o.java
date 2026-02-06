package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.OyIbF7L6XB;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import oOOO0O0O.oO0oOoO0.o0ooOOo;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0o implements DxDJysLV5r {
    public final C8365OooOo0 o0000OO;
    public final R7N8DF4OVS o0000OO0;
    public final eyd3OXAZgV o0000OOO;
    public final OooOOO0 o0000OOo;
    public OooOOO0 o0000Oo = new OooOO0O(k.VAST_AD_LOAD_INCOMPLETE_ERROR);
    public final boolean o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public final C8492OoooOOO o0000o0;
    public o0ooOOo o0000o0O;

    public OooO0o(R7N8DF4OVS r7n8df4ovs, C8365OooOo0 oooOo0, eyd3OXAZgV eyd3oxazgv, OooOOO0 oooOOO0, boolean z) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "bid");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = oooOo0;
        this.o0000OOO = eyd3oxazgv;
        this.o0000OOo = oooOOO0;
        this.o0000Oo0 = z;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
        this.o0000OoO = HISPj7KHQ7;
        this.o0000o0 = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
    }

    public static final void Wja3o2vx62(OooO0o oooO0o, C8370OooOoO0 oooOoO0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7) {
        oooO0o.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.error$default(molocoLogger, "VastAdLoad", "Vast AD failed to load: " + hISPj7KHQ7, (Throwable) null, false, 12, (Object) null);
        ((OyIbF7L6XB) oooOoO0).Wja3o2vx62((CancellationException) null);
        oooO0o.o0000Oo = new OooOO0O(hISPj7KHQ7);
        if (eyd3oxazgv != null) {
            eyd3oxazgv.HISPj7KHQ7(hISPj7KHQ7);
        }
    }

    public final void HISPj7KHQ7(long j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV eyd3oxazgv) {
        boolean z = this.o0000Oo0;
        C8365OooOo0 oooOo0 = this.o0000OO;
        if (z) {
            o0ooOOo o0ooooo = this.o0000o0O;
            if (o0ooooo != null) {
                o0ooooo.Wja3o2vx62((CancellationException) null);
            }
            this.o0000o0O = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new f0$b(this, eyd3oxazgv, j, (C9872eyd3OXAZgV<? super f0$b>) null), 3);
            return;
        }
        o0ooOOo o0ooooo2 = this.o0000o0O;
        if (o0ooooo2 != null) {
            o0ooooo2.Wja3o2vx62((CancellationException) null);
        }
        this.o0000o0O = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new f0$a(this, eyd3oxazgv, j, (C9872eyd3OXAZgV<? super f0$a>) null), 3);
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000o0;
    }
}
