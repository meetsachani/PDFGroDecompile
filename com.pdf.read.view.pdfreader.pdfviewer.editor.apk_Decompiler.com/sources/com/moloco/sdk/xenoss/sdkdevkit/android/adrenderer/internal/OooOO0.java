package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class OooOO0 implements OooO0OO {
    public final C6914OooO0oO o0000OO;
    public final Context o0000OO0;
    public final i o0000OOO = i.VAST;
    public final C8577R7N8DF4OVS o0000OOo;
    public final C7031OooOo0o o0000Oo;
    public final OooO0o o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public final C7031OooOo0o o0000o0;
    public final C7031OooOo0o o0000o0O;

    public OooOO0(Context context, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, OooOOO0 oooOOO0, boolean z, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "bid");
        this.o0000OO0 = context;
        this.o0000OO = hISPj7KHQ7;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000OOo = HISPj7KHQ7;
        this.o0000Oo0 = new OooO0o(r7n8df4ovs, HISPj7KHQ7, eyd3oxazgv, oooOOO0, z);
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000Oo = HISPj7KHQ72;
        this.o0000OoO = HISPj7KHQ72;
        C7031OooOo0o HISPj7KHQ73 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000o0 = HISPj7KHQ73;
        this.o0000o0O = HISPj7KHQ73;
    }

    public final void HISPj7KHQ7(long j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV eyd3oxazgv) {
        this.o0000Oo0.HISPj7KHQ7(j, eyd3oxazgv);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000OOo, (CancellationException) null);
    }

    public final i getCreativeType() {
        return this.o0000OOO;
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000Oo0.o0000o0;
    }

    public final C8501OooooOo k() {
        return this.o0000o0O;
    }

    public final C8501OooooOo m() {
        return this.o0000OoO;
    }
}
