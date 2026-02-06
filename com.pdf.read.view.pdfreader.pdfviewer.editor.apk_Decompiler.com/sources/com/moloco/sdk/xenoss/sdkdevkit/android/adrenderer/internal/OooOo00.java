package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class OooOo00 implements OooO0OO {
    public final C6914OooO0oO o0000OO;
    public final Context o0000OO0;
    public final C6921OooOOo o0000OOO;
    public final BsUTWEAMAI o0000OOo;
    public final HISPj7KHQ7 o0000Oo;
    public final cWbN6pumKk o0000Oo0;
    public final i o0000OoO = i.MRAID;
    public boolean o0000o;
    public final C8577R7N8DF4OVS o0000o0;
    public eyd3OXAZgV o0000o0O;
    public R7N8DF4OVS o0000o0o;
    public final C7031OooOo0o o0000oO0;
    public final C7031OooOo0o o0000oOO;
    public final C7031OooOo0o o0000oOo;
    public final C7031OooOo0o o0000oo0;

    public OooOo00(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 hISPj7KHQ7, C6921OooOOo oooOOo, C6922OooOOo0 oooOOo0, OooO00o oooO00o) {
        HISPj7KHQ7 hISPj7KHQ72 = MraidActivity.o0000OoO;
        this.o0000OO0 = context;
        this.o0000OO = hISPj7KHQ7;
        this.o0000OOO = oooOOo;
        this.o0000OOo = oooOOo0;
        this.o0000Oo0 = oooO00o;
        this.o0000Oo = hISPj7KHQ72;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.o0000o0 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000oO0 = HISPj7KHQ7;
        this.o0000oOO = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000oOo = HISPj7KHQ72;
        this.o0000oo0 = HISPj7KHQ72;
    }

    public final void HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv) {
        this.o0000o0O = eyd3oxazgv;
        u$a u_a = new u$a(this);
        BsUTWEAMAI bsUTWEAMAI = this.o0000OOo;
        bsUTWEAMAI.getClass();
        bsUTWEAMAI.o0000OOo = u_a;
        this.o0000OOO.HISPj7KHQ7(j, eyd3oxazgv);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000o0, (CancellationException) null);
        this.o0000OOo.destroy();
        Boolean bool = Boolean.FALSE;
        C7031OooOo0o oooOo0o = this.o0000oO0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, bool);
    }

    public final i getCreativeType() {
        return this.o0000OoO;
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000OOO.o0000Oo;
    }

    public final C8501OooooOo k() {
        return this.o0000oo0;
    }

    public final C8501OooooOo m() {
        return this.o0000oOO;
    }
}
